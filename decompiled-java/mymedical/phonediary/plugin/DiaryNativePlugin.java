package com.mymedical.phonediary.plugin;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.webkit.internal.AssetHelper;
import com.getcapacitor.Bridge;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import com.getcapacitor.annotation.PermissionCallback;
import com.mymedical.phonediary.MainActivity;
import com.mymedical.phonediary.backup.BackupFormat;
import com.mymedical.phonediary.data.ContactEntity;
import com.mymedical.phonediary.data.DiaryRepository;
import com.mymedical.phonediary.export.ExportFormat;
import com.mymedical.phonediary.export.ExportFormats;
import com.mymedical.phonediary.util.CallLogScanner;
import com.mymedical.phonediary.util.DiaryEvents;
import com.mymedical.phonediary.worker.CallLogScanWorker;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: DiaryNativePlugin.kt */
@CapacitorPlugin(name = "DiaryNative", permissions = {@Permission(alias = "phoneState", strings = {"android.permission.READ_PHONE_STATE"}), @Permission(alias = "callLog", strings = {"android.permission.READ_CALL_LOG"})})
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 G2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J*\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00172\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0017H\u0002J\b\u0010!\u001a\u00020\nH\u0002J4\u0010\"\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00172\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010'\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010(\u001a\u00020)H\u0003J\u0010\u0010*\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010+\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010(\u001a\u00020)H\u0003J\u0010\u0010,\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010-\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u001cH\u0002J\b\u00101\u001a\u00020/H\u0002J\u0010\u00102\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u00103\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u00104\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0003J\u0010\u00105\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u00106\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u00107\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u00108\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u00109\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010:\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0012\u0010;\u001a\u0004\u0018\u00010/2\u0006\u0010\r\u001a\u00020\u000eH\u0002J \u0010<\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020/H\u0002J\u0010\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020 H\u0002J\b\u0010C\u001a\u00020DH\u0002J\b\u0010E\u001a\u00020AH\u0002J\b\u0010F\u001a\u00020\nH\u0014R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/mymedical/phonediary/plugin/DiaryNativePlugin;", "Lcom/getcapacitor/Plugin;", "<init>", "()V", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "pendingRestore", "Lcom/mymedical/phonediary/backup/BackupFormat$Parsed;", "load", "", "emitBackPressed", "getContacts", NotificationCompat.CATEGORY_CALL, "Lcom/getcapacitor/PluginCall;", "getMatchingIds", "renameContact", "deleteContact", "openDialer", "openSms", "openWhatsApp", "shareContacts", "readIds", "", "", "array", "Lcom/getcapacitor/JSArray;", "writeExportFiles", "Landroid/net/Uri;", "formats", "Lcom/mymedical/phonediary/export/ExportFormat;", "contacts", "Lcom/mymedical/phonediary/data/ContactEntity;", "deleteOldExports", "openChooser", "uris", "count", "", "createBackup", "createBackupResult", "result", "Landroidx/activity/result/ActivityResult;", "pickBackup", "pickBackupResult", "applyRestore", "cancelRestore", "readLimited", "", "uri", "appVersionName", "getSetupStatus", "requestCallPermissions", "onCallPermissionsResult", "openAppSettings", "openBatterySettings", "scanCallLogNow", "setBackIntercept", "exitApp", "getSafeArea", "validPhone", "launch", "intent", "Landroid/content/Intent;", "notFoundMessage", "contactToJs", "Lcom/getcapacitor/JSObject;", "contact", "hasDiaryPermissions", "", "permissionStatus", "handleOnDestroy", "Companion", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DiaryNativePlugin extends Plugin {
    private static final int DEFAULT_PAGE_SIZE = 50;
    private static final String EXPORT_DIR = "exports";
    private static final long MAX_EXPORT_AGE_MS = 3600000;
    private static final int MAX_LIMIT = 10000;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile BackupFormat.Parsed pendingRestore;
    private static final Regex PHONE_REGEX = new Regex("^\\+[0-9]{7,15}$");
    private static final List<String> WHATSAPP_PACKAGES = CollectionsKt.listOf((Object[]) new String[]{"com.whatsapp", "com.whatsapp.w4b"});

    @Override // com.getcapacitor.Plugin
    public void load() {
        super.load();
        DiaryEvents.INSTANCE.setListener(new Function0() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit load$lambda$0;
                load$lambda$0 = DiaryNativePlugin.load$lambda$0(DiaryNativePlugin.this);
                return load$lambda$0;
            }
        });
        this.executor.execute(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                DiaryNativePlugin.load$lambda$1(DiaryNativePlugin.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit load$lambda$0(DiaryNativePlugin this$0) {
        this$0.notifyListeners("diaryChanged", new JSObject());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void load$lambda$1(DiaryNativePlugin this$0) {
        try {
            this$0.deleteOldExports();
        } catch (Exception e) {
        }
    }

    public final void emitBackPressed() {
        notifyListeners("backPressed", new JSObject());
    }

    @PluginMethod
    public final void getContacts(final PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        String string = call.getString("query", "");
        final String query = string != null ? string : "";
        Integer num = call.getInt("limit", 50);
        final int limit = RangesKt.coerceIn(num != null ? num.intValue() : 50, 1, MAX_LIMIT);
        Integer num2 = call.getInt("offset", 0);
        final int offset = RangesKt.coerceAtLeast(num2 != null ? num2.intValue() : 0, 0);
        this.executor.execute(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                DiaryNativePlugin.getContacts$lambda$0(DiaryNativePlugin.this, query, limit, offset, call);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getContacts$lambda$0(DiaryNativePlugin this$0, String $query, int $limit, int $offset, PluginCall $call) {
        try {
            DiaryRepository diaryRepository = DiaryRepository.INSTANCE;
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DiaryRepository.ContactPage page = diaryRepository.search(context, $query, $limit, $offset);
            JSArray items = new JSArray();
            for (ContactEntity contact : page.getContacts()) {
                items.put(this$0.contactToJs(contact));
            }
            JSObject result = new JSObject();
            result.put("contacts", (Object) items);
            result.put("matchCount", page.getMatchCount());
            result.put("totalCount", page.getTotalCount());
            $call.resolve(result);
        } catch (Exception e) {
            $call.reject("Could not read the diary: " + e.getMessage(), e);
        }
    }

    @PluginMethod
    public final void getMatchingIds(final PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        String string = call.getString("query", "");
        final String query = string != null ? string : "";
        this.executor.execute(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                DiaryNativePlugin.getMatchingIds$lambda$0(DiaryNativePlugin.this, query, call);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMatchingIds$lambda$0(DiaryNativePlugin this$0, String $query, PluginCall $call) {
        try {
            JSArray array = new JSArray();
            DiaryRepository diaryRepository = DiaryRepository.INSTANCE;
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Iterator<Long> it = diaryRepository.searchIds(context, $query).iterator();
            while (it.hasNext()) {
                long id = it.next().longValue();
                array.put(id);
            }
            JSObject result = new JSObject();
            result.put("ids", (Object) array);
            $call.resolve(result);
        } catch (Exception e) {
            $call.reject("Could not select all: " + e.getMessage(), e);
        }
    }

    @PluginMethod
    public final void renameContact(final PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        final Long id = call.getLong("id");
        if (id == null) {
            call.reject("Missing id.");
            return;
        }
        String string = call.getString("name", "");
        final String name = string != null ? string : "";
        this.executor.execute(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                DiaryNativePlugin.renameContact$lambda$0(DiaryNativePlugin.this, id, name, call);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renameContact$lambda$0(DiaryNativePlugin this$0, Long $id, String $name, PluginCall $call) {
        try {
            DiaryRepository diaryRepository = DiaryRepository.INSTANCE;
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ContactEntity updated = diaryRepository.rename(context, $id.longValue(), $name);
            if (updated == null) {
                $call.reject("This entry no longer exists.");
            } else {
                $call.resolve(this$0.contactToJs(updated));
            }
        } catch (Exception e) {
            $call.reject("Could not rename: " + e.getMessage(), e);
        }
    }

    @PluginMethod
    public final void deleteContact(final PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        final Long id = call.getLong("id");
        if (id == null) {
            call.reject("Missing id.");
        } else {
            this.executor.execute(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    DiaryNativePlugin.deleteContact$lambda$0(DiaryNativePlugin.this, id, call);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteContact$lambda$0(DiaryNativePlugin this$0, Long $id, PluginCall $call) {
        try {
            JSObject result = new JSObject();
            DiaryRepository diaryRepository = DiaryRepository.INSTANCE;
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            result.put("deleted", diaryRepository.delete(context, $id.longValue()));
            $call.resolve(result);
        } catch (Exception e) {
            $call.reject("Could not delete: " + e.getMessage(), e);
        }
    }

    @PluginMethod
    public final void openDialer(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        String phone = validPhone(call);
        if (phone == null) {
            return;
        }
        launch(call, new Intent("android.intent.action.DIAL", Uri.parse("tel:" + phone)), "No phone app found on this device.");
    }

    @PluginMethod
    public final void openSms(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        String phone = validPhone(call);
        if (phone == null) {
            return;
        }
        launch(call, new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + phone)), "No SMS app found on this device.");
    }

    @PluginMethod
    public final void openWhatsApp(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        String phone = validPhone(call);
        if (phone == null) {
            return;
        }
        String substring = phone.substring(1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String url = "https://wa.me/" + substring;
        for (String packageName : WHATSAPP_PACKAGES) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url)).setPackage(packageName).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
            try {
                getContext().startActivity(intent);
                call.resolve();
                return;
            } catch (ActivityNotFoundException e) {
            }
        }
        call.reject("WhatsApp is not installed on this phone.");
    }

    @PluginMethod
    public final void shareContacts(final PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        final List formats = ExportFormat.INSTANCE.fromKey(call.getString("format", "vcf"));
        if (formats == null) {
            call.reject("Unknown format.");
            return;
        }
        final boolean shareAll = Intrinsics.areEqual((Object) call.getBoolean("all", false), (Object) true);
        final JSArray idsArray = call.getArray("ids");
        this.executor.execute(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                DiaryNativePlugin.shareContacts$lambda$0(shareAll, this, idsArray, call, formats);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shareContacts$lambda$0(boolean $shareAll, DiaryNativePlugin this$0, JSArray $idsArray, PluginCall $call, List $formats) {
        List contacts;
        try {
            if ($shareAll) {
                DiaryRepository diaryRepository = DiaryRepository.INSTANCE;
                Context context = this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                contacts = diaryRepository.getAll(context);
            } else {
                DiaryRepository diaryRepository2 = DiaryRepository.INSTANCE;
                Context context2 = this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                contacts = diaryRepository2.getByIds(context2, this$0.readIds($idsArray));
            }
            if (contacts.isEmpty()) {
                $call.reject("There are no entries to share.");
            } else {
                this$0.openChooser($call, this$0.writeExportFiles($formats, contacts), $formats, contacts.size());
            }
        } catch (Exception e) {
            $call.reject("Could not prepare the file: " + e.getMessage(), e);
        }
    }

    private final List<Long> readIds(JSArray array) {
        if (array == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList ids = new ArrayList(array.length());
        int length = array.length();
        for (int i = 0; i < length; i++) {
            ids.add(Long.valueOf(array.optLong(i)));
        }
        return ids;
    }

    private final List<Uri> writeExportFiles(List<? extends ExportFormat> formats, List<ContactEntity> contacts) {
        File dir = new File(getContext().getCacheDir(), EXPORT_DIR);
        dir.mkdirs();
        deleteOldExports();
        String stamp = ExportFormats.INSTANCE.fileStamp(System.currentTimeMillis());
        List<? extends ExportFormat> list = formats;
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ExportFormat exportFormat : list) {
            File file = new File(dir, "my-medical-diary-" + stamp + "." + exportFormat.getExtension());
            FilesKt.writeBytes(file, ExportFormats.INSTANCE.build(exportFormat, contacts));
            arrayList.add(FileProvider.getUriForFile(getContext(), getContext().getPackageName() + ".fileprovider", file));
        }
        return (List) arrayList;
    }

    private final void deleteOldExports() {
        long cutoff = System.currentTimeMillis() - MAX_EXPORT_AGE_MS;
        File[] listFiles = new File(getContext().getCacheDir(), EXPORT_DIR).listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            if (file.isFile() && file.lastModified() < cutoff) {
                file.delete();
            }
        }
    }

    private final void openChooser(final PluginCall call, List<? extends Uri> uris, List<? extends ExportFormat> formats, final int count) {
        Intent send;
        final AppCompatActivity act = getActivity();
        if (act == null) {
            call.reject("The screen is not available.");
            return;
        }
        if (uris.size() == 1) {
            send = new Intent("android.intent.action.SEND");
            send.setType(formats.get(0).getMimeType());
            send.putExtra("android.intent.extra.STREAM", uris.get(0));
        } else {
            send = new Intent("android.intent.action.SEND_MULTIPLE");
            send.setType("*/*");
            send.putParcelableArrayListExtra("android.intent.extra.STREAM", new ArrayList<>(uris));
        }
        send.putExtra("android.intent.extra.SUBJECT", "My Medical Phone Diary");
        send.addFlags(1);
        ClipData clip = ClipData.newRawUri("Diary export", uris.get(0));
        int size = uris.size();
        for (int i = 1; i < size; i++) {
            clip.addItem(new ClipData.Item(uris.get(i)));
        }
        send.setClipData(clip);
        final Intent chooser = Intent.createChooser(send, "Share diary").addFlags(1);
        Intrinsics.checkNotNullExpressionValue(chooser, "addFlags(...)");
        act.runOnUiThread(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                DiaryNativePlugin.openChooser$lambda$2(AppCompatActivity.this, chooser, count, call);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openChooser$lambda$2(AppCompatActivity $act, Intent $chooser, int $count, PluginCall $call) {
        try {
            $act.startActivity($chooser);
            JSObject result = new JSObject();
            result.put("count", $count);
            $call.resolve(result);
        } catch (ActivityNotFoundException e) {
            $call.reject("No app found to share with.");
        }
    }

    @PluginMethod
    public final void createBackup(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        String stamp = ExportFormats.INSTANCE.fileStamp(System.currentTimeMillis());
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("application/json");
        intent.putExtra("android.intent.extra.TITLE", "my-medical-diary-backup-" + stamp + ".json");
        startActivityForResult(call, intent, "createBackupResult");
    }

    @ActivityCallback
    private final void createBackupResult(final PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }
        Intent data = result.getData();
        final Uri uri = data != null ? data.getData() : null;
        if (result.getResultCode() != -1 || uri == null) {
            call.reject("Cancelled.", "cancelled");
        } else {
            this.executor.execute(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    DiaryNativePlugin.createBackupResult$lambda$0(DiaryNativePlugin.this, uri, call);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createBackupResult$lambda$0(DiaryNativePlugin this$0, Uri $uri, PluginCall $call) {
        try {
            DiaryRepository diaryRepository = DiaryRepository.INSTANCE;
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DiaryRepository.Snapshot snapshot = diaryRepository.snapshot(context);
            String json = BackupFormat.INSTANCE.build(snapshot.getContacts(), snapshot.getNextSerial(), this$0.appVersionName(), System.currentTimeMillis());
            OutputStream stream = this$0.getContext().getContentResolver().openOutputStream($uri, "wt");
            if (stream == null) {
                throw new IllegalStateException("Could not open the file for writing.");
            }
            OutputStream outputStream = stream;
            try {
                byte[] bytes = json.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                outputStream.write(bytes);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
                JSObject out = new JSObject();
                out.put("count", snapshot.getContacts().size());
                $call.resolve(out);
            } finally {
            }
        } catch (Exception e) {
            $call.reject("Could not save the backup: " + e.getMessage(), e);
        }
    }

    @PluginMethod
    public final void pickBackup(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.pendingRestore = null;
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/json", AssetHelper.DEFAULT_MIME_TYPE, "application/octet-stream"});
        startActivityForResult(call, intent, "pickBackupResult");
    }

    @ActivityCallback
    private final void pickBackupResult(final PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }
        Intent data = result.getData();
        final Uri uri = data != null ? data.getData() : null;
        if (result.getResultCode() != -1 || uri == null) {
            call.reject("Cancelled.", "cancelled");
        } else {
            this.executor.execute(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    DiaryNativePlugin.pickBackupResult$lambda$0(DiaryNativePlugin.this, uri, call);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickBackupResult$lambda$0(DiaryNativePlugin this$0, Uri $uri, PluginCall $call) {
        try {
            String text = this$0.readLimited($uri);
            BackupFormat.Parsed parsed = BackupFormat.INSTANCE.parse(text);
            this$0.pendingRestore = parsed;
            JSObject out = new JSObject();
            out.put("validCount", parsed.getEntries().size());
            out.put("invalidCount", parsed.getInvalidCount());
            $call.resolve(out);
        } catch (BackupFormat.BackupException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Invalid backup file.";
            }
            $call.reject(message);
        } catch (Exception e2) {
            $call.reject("Could not read the file: " + e2.getMessage(), e2);
        }
    }

    @PluginMethod
    public final void applyRestore(final PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        final BackupFormat.Parsed parsed = this.pendingRestore;
        if (parsed == null) {
            call.reject("No backup is waiting. Choose the file again.");
        } else {
            this.executor.execute(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    DiaryNativePlugin.applyRestore$lambda$0(DiaryNativePlugin.this, parsed, call);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyRestore$lambda$0(DiaryNativePlugin this$0, BackupFormat.Parsed $parsed, PluginCall $call) {
        try {
            DiaryRepository diaryRepository = DiaryRepository.INSTANCE;
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DiaryRepository.RestoreResult outcome = diaryRepository.restore(context, $parsed);
            this$0.pendingRestore = null;
            JSObject out = new JSObject();
            out.put("added", outcome.getAdded());
            out.put("kept", outcome.getKept());
            out.put("namesUpdated", outcome.getNamesUpdated());
            out.put("skipped", $parsed.getInvalidCount());
            $call.resolve(out);
        } catch (Exception e) {
            $call.reject("Restore failed: " + e.getMessage(), e);
        }
    }

    @PluginMethod
    public final void cancelRestore(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.pendingRestore = null;
        call.resolve();
    }

    private final String readLimited(Uri uri) {
        InputStream input = getContext().getContentResolver().openInputStream(uri);
        if (input == null) {
            throw new IllegalStateException("Could not open the file.");
        }
        InputStream inputStream = input;
        try {
            InputStream inputStream2 = inputStream;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[16384];
            do {
                int read = inputStream2.read(bArr);
                if (read >= 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(byteArrayOutputStream2, "toString(...)");
                    CloseableKt.closeFinally(inputStream, null);
                    return byteArrayOutputStream2;
                }
            } while (byteArrayOutputStream.size() <= BackupFormat.MAX_FILE_BYTES);
            throw new BackupFormat.BackupException("This file is too large to be a backup (over 20 MB).");
        } finally {
        }
    }

    private final String appVersionName() {
        try {
            String str = getContext().getPackageManager().getPackageInfo(getContext().getPackageName(), 0).versionName;
            return str == null ? "1.0" : str;
        } catch (Exception e) {
            return "1.0";
        }
    }

    @PluginMethod
    public final void getSetupStatus(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        PowerManager pm = (PowerManager) getContext().getSystemService(PowerManager.class);
        JSObject result = permissionStatus();
        boolean z = false;
        if (pm != null && pm.isIgnoringBatteryOptimizations(getContext().getPackageName())) {
            z = true;
        }
        result.put("batteryExempt", z);
        result.put("sdkInt", Build.VERSION.SDK_INT);
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        result.put("manufacturer", str);
        call.resolve(result);
    }

    @PluginMethod
    public final void requestCallPermissions(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (hasRequiredPermissions()) {
            CallLogScanWorker.Companion companion = CallLogScanWorker.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.runNow(context);
            call.resolve(permissionStatus());
            return;
        }
        requestPermissionForAliases(new String[]{"phoneState", "callLog"}, call, "onCallPermissionsResult");
    }

    @PermissionCallback
    private final void onCallPermissionsResult(PluginCall call) {
        if (hasRequiredPermissions()) {
            CallLogScanWorker.Companion companion = CallLogScanWorker.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.runNow(context);
        }
        call.resolve(permissionStatus());
    }

    @PluginMethod
    public final void openAppSettings(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", getContext().getPackageName(), null));
        launch(call, intent, "Settings are not available.");
    }

    @PluginMethod
    public final void openBatterySettings(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        try {
            getContext().startActivity(new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS").addFlags(268435456));
            call.resolve();
        } catch (Exception e) {
            try {
                getContext().startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", getContext().getPackageName(), null)).addFlags(268435456));
                JSObject result = new JSObject();
                result.put("fallback", true);
                call.resolve(result);
            } catch (Exception e2) {
                call.reject("Settings are not available.");
            }
        }
    }

    @PluginMethod
    public final void scanCallLogNow(final PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.executor.execute(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DiaryNativePlugin.scanCallLogNow$lambda$0(DiaryNativePlugin.this, call);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scanCallLogNow$lambda$0(DiaryNativePlugin this$0, PluginCall $call) {
        try {
            JSObject result = new JSObject();
            CallLogScanner callLogScanner = CallLogScanner.INSTANCE;
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            result.put("saved", callLogScanner.scan(context));
            $call.resolve(result);
        } catch (Exception e) {
            $call.reject("Call log scan failed: " + e.getMessage(), e);
        }
    }

    @PluginMethod
    public final void setBackIntercept(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppCompatActivity activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (mainActivity != null) {
            mainActivity.setInterceptBack(Intrinsics.areEqual((Object) call.getBoolean("enabled", false), (Object) true));
        }
        call.resolve();
    }

    @PluginMethod
    public final void exitApp(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        call.resolve();
        AppCompatActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    DiaryNativePlugin.exitApp$lambda$0(DiaryNativePlugin.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exitApp$lambda$0(DiaryNativePlugin this$0) {
        AppCompatActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @PluginMethod
    public final void getSafeArea(final PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        final AppCompatActivity act = getActivity();
        Bridge bridge = this.bridge;
        final WebView webView = bridge != null ? bridge.getWebView() : null;
        if (act == null || webView == null) {
            JSObject result = new JSObject();
            result.put("top", 0);
            result.put("bottom", 0);
            call.resolve(result);
            return;
        }
        act.runOnUiThread(new Runnable() { // from class: com.mymedical.phonediary.plugin.DiaryNativePlugin$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                DiaryNativePlugin.getSafeArea$lambda$0(AppCompatActivity.this, webView, call);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSafeArea$lambda$0(AppCompatActivity $act, WebView $webView, PluginCall $call) {
        Insets insets;
        Insets insets2;
        View root = $act.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(root, "getDecorView(...)");
        if ($webView.getHeight() == 0) {
            JSObject early = new JSObject();
            early.put("top", 0);
            early.put("bottom", 0);
            $call.resolve(early);
            return;
        }
        WindowInsetsCompat insets3 = ViewCompat.getRootWindowInsets(root);
        int top = (insets3 == null || (insets2 = insets3.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout())) == null) ? 0 : insets2.top;
        int bottom = (insets3 == null || (insets = insets3.getInsets(WindowInsetsCompat.Type.navigationBars() | WindowInsetsCompat.Type.displayCutout())) == null) ? 0 : insets.bottom;
        int[] location = new int[2];
        $webView.getLocationInWindow(location);
        int gapAbove = location[1];
        int gapBelow = RangesKt.coerceAtLeast(root.getHeight() - (location[1] + $webView.getHeight()), 0);
        float density = $act.getResources().getDisplayMetrics().density;
        JSObject result = new JSObject();
        result.put("top", (Object) Float.valueOf(RangesKt.coerceAtLeast(top - gapAbove, 0) / density));
        result.put("bottom", (Object) Float.valueOf(RangesKt.coerceAtLeast(bottom - gapBelow, 0) / density));
        $call.resolve(result);
    }

    private final String validPhone(PluginCall call) {
        String string = call.getString("phone", "");
        String phone = StringsKt.trim((CharSequence) (string != null ? string : "")).toString();
        if (!PHONE_REGEX.matches(phone)) {
            call.reject("Invalid phone number.");
            return null;
        }
        return phone;
    }

    private final void launch(PluginCall call, Intent intent, String notFoundMessage) {
        try {
            getContext().startActivity(intent.addFlags(268435456));
            call.resolve();
        } catch (ActivityNotFoundException e) {
            call.reject(notFoundMessage);
        }
    }

    private final JSObject contactToJs(ContactEntity contact) {
        JSObject item = new JSObject();
        item.put("id", contact.getId());
        item.put("phoneNumber", contact.getPhoneNumber());
        item.put("displayName", contact.getDisplayName());
        item.put("isCustomName", contact.isCustomName());
        Integer serialNo = contact.getSerialNo();
        if (serialNo != null) {
            item.put("serialNo", serialNo.intValue());
        }
        return item;
    }

    private final boolean hasDiaryPermissions() {
        return hasPermission("android.permission.READ_PHONE_STATE") && hasPermission("android.permission.READ_CALL_LOG");
    }

    private final JSObject permissionStatus() {
        JSObject result = new JSObject();
        result.put("phoneState", hasPermission("android.permission.READ_PHONE_STATE"));
        result.put("callLog", hasPermission("android.permission.READ_CALL_LOG"));
        return result;
    }

    @Override // com.getcapacitor.Plugin
    protected void handleOnDestroy() {
        DiaryEvents.INSTANCE.setListener(null);
        this.executor.shutdown();
        super.handleOnDestroy();
    }
}
