(function () {
  "use strict";

  var PAGE_SIZE = 50;
  var SEARCH_DEBOUNCE_MS = 250;
  var REFRESH_DEBOUNCE_MS = 200;
  var SETUP_SEEN_KEY = "setupSeen";
  var CONTACT_EMAIL = "intor.kol@gmail.com";

  var byId = function (id) { return document.getElementById(id); };

  // The Capacitor runtime (js/capacitor.js) provides registerPlugin. If it is missing, fall back to the
  // plugin objects that the native bridge injects.
  var plugin = (function () {
    var cap = window.Capacitor;
    if (!cap) { return null; }
    if (typeof cap.registerPlugin === "function") { return cap.registerPlugin("DiaryNative"); }
    if (cap.Plugins && cap.Plugins.DiaryNative) { return cap.Plugins.DiaryNative; }
    return null;
  })();

  // ---------- state ----------
  var state = { query: "", loadedCount: 0, matchCount: 0, totalCount: 0 };
  var listVersion = 0;               // answers from older list requests are ignored
  var searchTimer = null;
  var refreshTimer = null;
  var toastTimer = null;
  var selectMode = false;
  var selected = new Set();          // ids of selected entries
  var dialogStack = [];              // ids of open dialogs, top = last
  var renameTarget = null;           // { id, name, isCustom, serialNo }
  var deleteTarget = null;           // { id, name }
  var shareRequest = null;           // { all, ids, label }
  var backSent = null;               // last value sent to setBackIntercept

  // ---------- helpers ----------
  function errorText(err) { return err && err.message ? err.message : String(err); }
  function isCancelled(err) { return !!err && err.code === "cancelled"; }
  function plural(count, one, many) { return count === 1 ? "1 " + one : count + " " + many; }

  function showToast(text, kind) {
    var el = byId("toast");
    if (!el) {
      el = document.createElement("div");
      el.id = "toast";
      el.setAttribute("role", "status");
      el.setAttribute("aria-live", "polite");
      document.body.appendChild(el);
    }
    el.textContent = text;
    el.className = "toast " + (kind === "error" ? "toast-error" : "toast-info");
    el.hidden = false;
    if (toastTimer !== null) { clearTimeout(toastTimer); }
    toastTimer = setTimeout(function () { el.hidden = true; toastTimer = null; }, 4000);
  }

  function safeStorageGet(key) { try { return window.localStorage.getItem(key); } catch (e) { return null; } }
  function safeStorageSet(key, value) { try { window.localStorage.setItem(key, value); } catch (e) { /* ignore */ } }

  // "+919876543210" -> "+91 98765 43210". Other numbers are shown as stored.
  function formatPhone(phone) {
    if (/^\+91\d{10}$/.test(phone)) { return "+91 " + phone.slice(3, 8) + " " + phone.slice(8); }
    return phone;
  }
  function firstLetter(name) {
    var chars = Array.from(name || "");
    return chars.length ? chars[0].toUpperCase() : "?";
  }

  // ---------- Back button: one owner of setBackIntercept ----------
  function needsBackIntercept() {
    return dialogStack.length > 0 || selectMode || state.query.trim() !== "" ||
      byId("search-input").value.trim() !== "";
  }

  function syncBack() {
    if (!plugin) { return; }
    var wanted = needsBackIntercept();
    if (wanted === backSent) { return; }
    backSent = wanted;
    plugin.setBackIntercept({ enabled: wanted }).catch(function () { backSent = null; });
  }

  function handleBack() {
    if (dialogStack.length > 0) { closeTopDialog(); return; }
    if (selectMode) { setSelectMode(false); return; }
    if (byId("search-input").value !== "" || state.query !== "") { clearSearch(); return; }
    plugin.exitApp().catch(function () { /* nothing else to do */ });
  }

  // ---------- dialogs ----------
  function openDialog(id) {
    if (dialogStack.indexOf(id) === -1) { dialogStack.push(id); }
    byId(id).hidden = false;
    document.body.classList.add("dialog-open");
    syncBack();
  }

  function closeDialog(id) {
    var index = dialogStack.indexOf(id);
    if (index !== -1) { dialogStack.splice(index, 1); }
    byId(id).hidden = true;
    if (dialogStack.length === 0) { document.body.classList.remove("dialog-open"); }
    onDialogClosed(id);
    syncBack();
  }

  function closeTopDialog() {
    if (dialogStack.length) { closeDialog(dialogStack[dialogStack.length - 1]); }
  }

  function onDialogClosed(id) {
    if (id === "format-dialog") { shareRequest = null; }
    if (id === "rename-dialog") { renameTarget = null; }
    if (id === "delete-dialog") { deleteTarget = null; }
    if (id === "restore-dialog" && !byId("restore-confirm").hidden && plugin) {
      plugin.cancelRestore().catch(function () { /* ignore */ });
    }
  }

  // ---------- list rendering (textContent only, so names can never inject HTML) ----------
  function makeChip(label, action, extraClass) {
    var button = document.createElement("button");
    button.type = "button";
    button.className = "chip" + (extraClass ? " " + extraClass : "");
    button.textContent = label;
    button.dataset.action = action;
    return button;
  }

  function buildItem(contact) {
    var li = document.createElement("li");
    li.className = "contact";
    li.dataset.id = String(contact.id);
    li.dataset.phone = contact.phoneNumber;
    li.dataset.name = contact.displayName;
    li.dataset.custom = contact.isCustomName ? "1" : "";
    li.dataset.serial = contact.serialNo == null ? "" : String(contact.serialNo);

    var main = document.createElement("div");
    main.className = "contact-main";

    var box = document.createElement("input");
    box.type = "checkbox";
    box.className = "select-box";
    box.tabIndex = -1;
    box.checked = selected.has(contact.id);

    var avatar = document.createElement("div");
    avatar.className = "avatar";
    avatar.textContent = firstLetter(contact.displayName);

    var text = document.createElement("div");
    text.className = "contact-text";
    var name = document.createElement("div");
    name.className = "contact-name";
    name.textContent = contact.displayName;
    var number = document.createElement("div");
    number.className = "contact-number";
    number.textContent = formatPhone(contact.phoneNumber);
    text.appendChild(name);
    text.appendChild(number);

    main.appendChild(box);
    main.appendChild(avatar);
    main.appendChild(text);

    var actions = document.createElement("div");
    actions.className = "contact-actions";
    actions.appendChild(makeChip("Call", "call"));
    actions.appendChild(makeChip("SMS", "sms"));
    actions.appendChild(makeChip("WhatsApp", "whatsapp"));
    actions.appendChild(makeChip("Share", "share"));
    actions.appendChild(makeChip("Rename", "rename"));
    actions.appendChild(makeChip("Delete", "delete", "danger"));

    li.appendChild(main);
    li.appendChild(actions);
    if (selected.has(contact.id)) { li.classList.add("selected"); }
    return li;
  }

  function buildItems(contacts) {
    var fragment = document.createDocumentFragment();
    for (var i = 0; i < contacts.length; i++) { fragment.appendChild(buildItem(contacts[i])); }
    return fragment;
  }

  function renderSummary() {
    var noun = state.totalCount === 1 ? "number" : "numbers";
    byId("summary").textContent = state.query.trim() !== ""
      ? state.matchCount + " of " + state.totalCount + " " + noun
      : state.totalCount + " " + noun;
  }

  function renderFooter() {
    var empty = byId("empty-state");
    if (state.matchCount === 0) {
      empty.textContent = state.totalCount === 0
        ? "No numbers yet. New incoming numbers are saved here automatically."
        : "No numbers match your search.";
      empty.hidden = false;
    } else {
      empty.hidden = true;
    }
    byId("btn-more").hidden = !(state.loadedCount < state.matchCount);
  }

  function applyCounts(page) {
    state.matchCount = page.matchCount;
    state.totalCount = page.totalCount;
    renderSummary();
    renderFooter();
  }

  async function reloadList() {
    var version = ++listVersion;
    var limit = Math.max(state.loadedCount, PAGE_SIZE);
    try {
      var page = await plugin.getContacts({ query: state.query, limit: limit, offset: 0 });
      if (version !== listVersion) { return; }
      byId("contact-list").replaceChildren(buildItems(page.contacts));
      state.loadedCount = page.contacts.length;
      applyCounts(page);
    } catch (err) {
      if (version === listVersion) { showToast("Could not load the diary: " + errorText(err), "error"); }
    }
  }

  async function loadMore() {
    var button = byId("btn-more");
    var version = ++listVersion;
    button.disabled = true;
    try {
      var page = await plugin.getContacts({ query: state.query, limit: PAGE_SIZE, offset: state.loadedCount });
      if (version !== listVersion) { return; }
      byId("contact-list").appendChild(buildItems(page.contacts));
      state.loadedCount += page.contacts.length;
      applyCounts(page);
    } catch (err) {
      if (version === listVersion) { showToast("Could not load more: " + errorText(err), "error"); }
    } finally {
      button.disabled = false;
    }
  }

  // ---------- search ----------
  function onSearchInput(event) {
    var value = event.target.value;
    syncBack();
    if (searchTimer !== null) { clearTimeout(searchTimer); }
    searchTimer = setTimeout(function () {
      searchTimer = null;
      state.query = value;
      state.loadedCount = 0;
      window.scrollTo(0, 0);
      reloadList().then(syncBack);
    }, SEARCH_DEBOUNCE_MS);
  }

  function clearSearch() {
    var input = byId("search-input");
    input.value = "";
    if (searchTimer !== null) { clearTimeout(searchTimer); searchTimer = null; }
    state.query = "";
    state.loadedCount = 0;
    window.scrollTo(0, 0);
    reloadList();
    syncBack();
  }

  // ---------- selection ----------
  function updateSelectionUi() {
    byId("selected-count").textContent = selected.size + " selected";
    byId("btn-share-selected").disabled = selected.size === 0;
    document.querySelectorAll("#contact-list li.contact").forEach(function (li) {
      var on = selected.has(Number(li.dataset.id));
      li.classList.toggle("selected", on);
      var box = li.querySelector(".select-box");
      if (box) { box.checked = on; }
    });
  }

  function setSelectMode(on) {
    selectMode = on;
    document.body.classList.toggle("selecting", on);
    byId("toolbar-normal").hidden = on;
    byId("toolbar-select").hidden = !on;
    if (!on) { selected.clear(); }
    updateSelectionUi();
    syncBack();
  }

  async function onSelectAll() {
    var button = byId("btn-select-all");
    button.disabled = true;
    try {
      // Every entry matching the current search, including rows that are not loaded yet.
      var result = await plugin.getMatchingIds({ query: state.query });
      result.ids.forEach(function (id) { selected.add(Number(id)); });
      updateSelectionUi();
    } catch (err) {
      showToast(errorText(err), "error");
    } finally {
      button.disabled = false;
    }
  }

  // ---------- list clicks ----------
  async function onListClick(event) {
    var row = event.target.closest("li.contact");
    if (!row) { return; }

    if (selectMode) {
      var id = Number(row.dataset.id);
      if (selected.has(id)) { selected.delete(id); } else { selected.add(id); }
      updateSelectionUi();
      return;
    }

    var button = event.target.closest("button[data-action]");
    if (!button) { return; }
    var action = button.dataset.action;
    var phone = row.dataset.phone;

    try {
      if (action === "call") { await plugin.openDialer({ phone: phone }); }
      else if (action === "sms") { await plugin.openSms({ phone: phone }); }
      else if (action === "whatsapp") { await plugin.openWhatsApp({ phone: phone }); }
      else if (action === "share") { openShare({ all: false, ids: [Number(row.dataset.id)], label: "1 entry" }); }
      else if (action === "rename") { openRename(row.dataset); }
      else if (action === "delete") { openDelete(row.dataset); }
    } catch (err) {
      showToast(errorText(err), "error");
    }
  }

  // ---------- rename ----------
  function openRename(data) {
    renameTarget = { id: Number(data.id), name: data.name, isCustom: data.custom === "1", serial: data.serial };
    var input = byId("rename-input");
    input.value = data.name;
    byId("rename-error").hidden = true;
    byId("rename-hint").textContent = data.serial
      ? "Leave it empty to go back to Customer " + data.serial + "."
      : "Leave it empty to get the next automatic Customer name.";
    openDialog("rename-dialog");
    setTimeout(function () { input.focus(); input.select(); }, 50);
  }

  async function onRenameSubmit(event) {
    event.preventDefault();
    if (!renameTarget) { return; }
    var target = renameTarget;
    var save = byId("rename-form").querySelector("button[type=submit]");
    save.disabled = true;
    try {
      await plugin.renameContact({ id: target.id, name: byId("rename-input").value });
      closeDialog("rename-dialog");
      showToast("Name saved.", "info");
      reloadList();
    } catch (err) {
      var el = byId("rename-error");
      el.textContent = errorText(err);
      el.hidden = false;
    } finally {
      save.disabled = false;
    }
  }

  // ---------- delete ----------
  function openDelete(data) {
    deleteTarget = { id: Number(data.id), name: data.name };
    byId("delete-text").textContent =
      "Delete " + data.name + " (" + formatPhone(data.phone) + ") from the diary?";
    openDialog("delete-dialog");
  }

  async function onDeleteConfirm() {
    if (!deleteTarget) { return; }
    var target = deleteTarget;
    var button = byId("delete-confirm");
    button.disabled = true;
    try {
      await plugin.deleteContact({ id: target.id });
      selected.delete(target.id);
      closeDialog("delete-dialog");
      showToast("Entry deleted.", "info");
      reloadList();
    } catch (err) {
      closeDialog("delete-dialog");
      showToast(errorText(err), "error");
    } finally {
      button.disabled = false;
    }
  }

  // ---------- share ----------
  function openShare(request) {
    shareRequest = request;
    byId("format-summary").textContent = request.label;
    openDialog("format-dialog");
  }

  async function onFormatPick(event) {
    var button = event.target.closest("button[data-format]");
    if (!button || !shareRequest) { return; }
    var request = shareRequest;
    closeDialog("format-dialog");
    try {
      await plugin.shareContacts({ format: button.dataset.format, all: request.all, ids: request.ids });
    } catch (err) {
      showToast(errorText(err), "error");
    }
  }

  // ---------- backup and restore ----------
  async function onCreateBackup() {
    var button = byId("btn-create-backup");
    button.disabled = true;
    try {
      var result = await plugin.createBackup();
      closeDialog("backup-dialog");
      showToast("Backup saved: " + plural(result.count, "entry", "entries") + ".", "info");
    } catch (err) {
      if (!isCancelled(err)) { showToast(errorText(err), "error"); }
    } finally {
      button.disabled = false;
    }
  }

  async function onRestorePick() {
    var button = byId("btn-restore");
    button.disabled = true;
    try {
      var info = await plugin.pickBackup();
      var text = "This backup has " + plural(info.validCount, "valid entry", "valid entries") + ".";
      if (info.invalidCount > 0) {
        text += " " + plural(info.invalidCount, "row has", "rows have") + " an invalid number and will be skipped.";
      }
      text += " Numbers already in your diary are kept, so nothing is duplicated.";
      byId("restore-title").textContent = "Restore backup?";
      byId("restore-text").textContent = text;
      byId("restore-result").hidden = true;
      byId("restore-cancel").hidden = false;
      byId("restore-confirm").hidden = false;
      byId("restore-done").hidden = true;
      closeDialog("backup-dialog");
      openDialog("restore-dialog");
    } catch (err) {
      if (!isCancelled(err)) { showToast(errorText(err), "error"); }
    } finally {
      button.disabled = false;
    }
  }

  async function onRestoreConfirm() {
    var button = byId("restore-confirm");
    button.disabled = true;
    try {
      var r = await plugin.applyRestore();
      byId("restore-title").textContent = "Restore finished";
      byId("restore-text").textContent = "";
      var list = byId("restore-result");
      list.replaceChildren();
      [
        "Added: " + r.added,
        "Already in the diary (kept): " + r.kept,
        "Names updated: " + r.namesUpdated,
        "Skipped (invalid rows): " + r.skipped
      ].forEach(function (line) {
        var li = document.createElement("li");
        li.textContent = line;
        list.appendChild(li);
      });
      list.hidden = false;
      byId("restore-cancel").hidden = true;
      byId("restore-confirm").hidden = true;
      byId("restore-done").hidden = false;
      reloadList();
    } catch (err) {
      closeDialog("restore-dialog");
      showToast(errorText(err), "error");
    } finally {
      button.disabled = false;
    }
  }

  // ---------- setup ----------
  var BATTERY_GUIDES = [
    { match: /xiaomi|redmi|poco/i, text: "Xiaomi / Redmi / POCO: open Settings, Apps, Manage apps, Automatic Number Saver. Turn on Autostart, and set Battery saver to No restrictions." },
    { match: /oppo|realme|oneplus/i, text: "Oppo / Realme / OnePlus: open App info, Battery usage, and allow background activity. Turn on Auto launch (Allow auto-launch)." },
    { match: /vivo|iqoo/i, text: "Vivo / iQOO: open Settings, Battery, Background power consumption, and allow this app. Also allow Autostart." },
    { match: /samsung/i, text: "Samsung: open Settings, Battery, Background usage limits. Remove this app from Sleeping apps and Deep sleeping apps." },
    { match: /huawei|honor/i, text: "Huawei / Honor: open Settings, Battery, App launch. Turn off Manage automatically for this app and allow all three switches." },
    { match: /.*/, text: "Open the battery settings and set this app to Unrestricted (or turn off battery optimization). On some phones there is also an Autostart or Background activity switch." }
  ];

  function setPermCell(id, granted) {
    var el = byId(id);
    el.textContent = granted ? "Granted" : "Not granted";
    el.className = granted ? "ok" : "error";
  }

  function renderSetup(status) {
    setPermCell("perm-phone", !!status.phoneState);
    setPermCell("perm-calllog", !!status.callLog);

    var granted = !!(status.phoneState && status.callLog);
    byId("permission-banner").hidden = granted;
    byId("restricted-help").hidden = granted || !(status.sdkInt >= 33);

    var battery = byId("battery-state");
    battery.textContent = status.batteryExempt ? "No limits" : "Not set";
    battery.className = status.batteryExempt ? "ok" : "error";

    if (status.appVersion) {
      byId("app-version").textContent = "v" + status.appVersion + (status.buildNumber ? " (build " + status.buildNumber + ")" : "");
    }

    var guide = BATTERY_GUIDES.find(function (g) { return g.match.test(status.manufacturer || ""); });
    byId("battery-guide").textContent = guide ? guide.text : "";
  }

  async function loadSetupStatus() {
    try {
      var status = await plugin.getSetupStatus();
      renderSetup(status);
      return status;
    } catch (err) {
      showToast("Could not read the setup status: " + errorText(err), "error");
      return null;
    }
  }

  function openSetup() {
    loadSetupStatus();
    openDialog("setup-dialog");
  }

  async function onAllowClick() {
    var button = byId("btn-allow");
    button.disabled = true;
    try {
      await plugin.requestCallPermissions();
      renderSetup(await plugin.getSetupStatus());
    } catch (err) {
      showToast("Permission request failed: " + errorText(err), "error");
    } finally {
      button.disabled = false;
    }
  }

  async function onBatteryClick() {
    try {
      var result = await plugin.openBatterySettings();
      if (result && result.fallback) {
        showToast("Opened App info. Look for Battery and choose Unrestricted.", "info");
      }
    } catch (err) {
      showToast(errorText(err), "error");
    }
  }

  async function onContactClick(event) {
    event.preventDefault();
    try { await plugin.openEmail({ email: CONTACT_EMAIL }); } catch (err) { showToast(errorText(err), "error"); }
  }

  async function onAppInfoClick() {
    try { await plugin.openAppSettings(); } catch (err) { showToast(errorText(err), "error"); }
  }

  // ---------- window insets ----------
  async function updateSafeArea() {
    try {
      var result = await plugin.getSafeArea();
      var root = document.documentElement.style;
      root.setProperty("--native-safe-top", (Number(result.top) || 0) + "px");
      root.setProperty("--native-safe-bottom", (Number(result.bottom) || 0) + "px");
    } catch (err) { /* CSS env() is the fallback */ }
  }

  // ---------- automatic refresh ----------
  function refreshNow() {
    reloadList();
    updateSafeArea();
    plugin.getSetupStatus().then(function (status) {
      byId("permission-banner").hidden = !!(status.phoneState && status.callLog);
      if (!byId("setup-dialog").hidden) { renderSetup(status); }
    }).catch(function () { /* ignore */ });
  }

  // Many triggers can fire together; they are merged into one refresh.
  function scheduleRefresh() {
    if (refreshTimer !== null) { clearTimeout(refreshTimer); }
    refreshTimer = setTimeout(function () { refreshTimer = null; refreshNow(); }, REFRESH_DEBOUNCE_MS);
  }

  function registerTriggers() {
    document.addEventListener("visibilitychange", function () { if (!document.hidden) { scheduleRefresh(); } });
    document.addEventListener("resume", scheduleRefresh);
    window.addEventListener("focus", scheduleRefresh);

    function listen(name, handler) {
      try {
        var handle = plugin.addListener(name, handler);
        if (handle && typeof handle.catch === "function") { handle.catch(function () { /* ignore */ }); }
      } catch (err) { /* ignore */ }
    }
    listen("diaryChanged", scheduleRefresh);   // a number was saved, renamed, deleted or restored
    listen("backPressed", handleBack);         // Back while a dialog, selection or search is active
  }

  // ---------- start ----------
  function init() {
    if (!plugin) {
      byId("summary").textContent = "";
      showToast("Native bridge not available (running in a plain browser).", "error");
      return;
    }

    byId("search-input").addEventListener("input", onSearchInput);
    byId("search-input").addEventListener("keydown", function (e) { if (e.key === "Enter") { e.target.blur(); } });
    byId("btn-more").addEventListener("click", loadMore);
    byId("contact-list").addEventListener("click", onListClick);

    byId("btn-select-mode").addEventListener("click", function () { setSelectMode(true); });
    byId("btn-done").addEventListener("click", function () { setSelectMode(false); });
    byId("btn-select-all").addEventListener("click", onSelectAll);
    byId("btn-clear").addEventListener("click", function () { selected.clear(); updateSelectionUi(); });
    byId("btn-share-all").addEventListener("click", function () {
      openShare({ all: true, ids: [], label: "The entire diary" });
    });
    byId("btn-share-selected").addEventListener("click", function () {
      if (selected.size === 0) { return; }
      openShare({ all: false, ids: Array.from(selected), label: plural(selected.size, "entry", "entries") + " selected" });
    });
    byId("format-list").addEventListener("click", onFormatPick);
    byId("format-cancel").addEventListener("click", function () { closeDialog("format-dialog"); });

    byId("rename-form").addEventListener("submit", onRenameSubmit);
    byId("rename-cancel").addEventListener("click", function () { closeDialog("rename-dialog"); });
    byId("delete-cancel").addEventListener("click", function () { closeDialog("delete-dialog"); });
    byId("delete-confirm").addEventListener("click", onDeleteConfirm);

    byId("btn-backup").addEventListener("click", function () { openDialog("backup-dialog"); });
    byId("backup-close").addEventListener("click", function () { closeDialog("backup-dialog"); });
    byId("btn-create-backup").addEventListener("click", onCreateBackup);
    byId("btn-restore").addEventListener("click", onRestorePick);
    byId("restore-cancel").addEventListener("click", function () { closeDialog("restore-dialog"); });
    byId("restore-confirm").addEventListener("click", onRestoreConfirm);
    byId("restore-done").addEventListener("click", function () {
      byId("restore-confirm").hidden = true; // nothing left to cancel
      closeDialog("restore-dialog");
    });

    byId("btn-setup").addEventListener("click", openSetup);
    byId("btn-banner-setup").addEventListener("click", openSetup);
    byId("setup-close").addEventListener("click", function () { closeDialog("setup-dialog"); });
    byId("btn-allow").addEventListener("click", onAllowClick);
    byId("btn-battery").addEventListener("click", onBatteryClick);
    byId("btn-app-info").addEventListener("click", onAppInfoClick);
    byId("contact-email").addEventListener("click", onContactClick);

    // A tap on the dark area outside a dialog closes it (except while a restore is waiting for a choice).
    document.querySelectorAll(".overlay").forEach(function (overlay) {
      overlay.addEventListener("click", function (event) {
        if (event.target === overlay && overlay.id !== "restore-dialog") { closeDialog(overlay.id); }
      });
    });
    document.addEventListener("keydown", function (event) { if (event.key === "Escape") { closeTopDialog(); } });

    registerTriggers();
    refreshNow();

    // First run: guide the user through setup once.
    if (!safeStorageGet(SETUP_SEEN_KEY)) {
      safeStorageSet(SETUP_SEEN_KEY, "1");
      setTimeout(openSetup, 600);
    }
  }

  document.addEventListener("DOMContentLoaded", init);
})();
