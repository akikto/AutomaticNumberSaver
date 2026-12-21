package com.mymedical.phonediary.backup;

import com.mymedical.phonediary.data.ContactEntity;
import com.mymedical.phonediary.util.PhoneNumberNormalizer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: BackupFormat.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mymedical/phonediary/backup/BackupFormat;", "", "<init>", "()V", "FORMAT_NAME", "", "FORMAT_VERSION", "", "MAX_FILE_BYTES", "", "build", "contacts", "", "Lcom/mymedical/phonediary/data/ContactEntity;", "nextSerial", "appVersion", "now", "parse", "Lcom/mymedical/phonediary/backup/BackupFormat$Parsed;", "text", "MAX_SERIAL", "BackupException", "Entry", "Parsed", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BackupFormat {
    public static final String FORMAT_NAME = "my-medical-phone-diary-backup";
    public static final int FORMAT_VERSION = 1;
    public static final BackupFormat INSTANCE = new BackupFormat();
    public static final long MAX_FILE_BYTES = 20971520;
    private static final int MAX_SERIAL = 1000000000;

    private BackupFormat() {
    }

    /* compiled from: BackupFormat.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mymedical/phonediary/backup/BackupFormat$BackupException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BackupException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BackupException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* compiled from: BackupFormat.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/mymedical/phonediary/backup/BackupFormat$Entry;", "", "phoneNumber", "", "displayName", "isCustomName", "", "serialNo", "", "createdAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;J)V", "getPhoneNumber", "()Ljava/lang/String;", "getDisplayName", "()Z", "getSerialNo", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCreatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;J)Lcom/mymedical/phonediary/backup/BackupFormat$Entry;", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Entry {
        private final long createdAt;
        private final String displayName;
        private final boolean isCustomName;
        private final String phoneNumber;
        private final Integer serialNo;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, boolean z, Integer num, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.phoneNumber;
            }
            if ((i & 2) != 0) {
                str2 = entry.displayName;
            }
            if ((i & 4) != 0) {
                z = entry.isCustomName;
            }
            if ((i & 8) != 0) {
                num = entry.serialNo;
            }
            if ((i & 16) != 0) {
                j = entry.createdAt;
            }
            long j2 = j;
            return entry.copy(str, str2, z, num, j2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsCustomName() {
            return this.isCustomName;
        }

        /* renamed from: component4, reason: from getter */
        public final Integer getSerialNo() {
            return this.serialNo;
        }

        /* renamed from: component5, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final Entry copy(String phoneNumber, String displayName, boolean isCustomName, Integer serialNo, long createdAt) {
            Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            return new Entry(phoneNumber, displayName, isCustomName, serialNo, createdAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.phoneNumber, entry.phoneNumber) && Intrinsics.areEqual(this.displayName, entry.displayName) && this.isCustomName == entry.isCustomName && Intrinsics.areEqual(this.serialNo, entry.serialNo) && this.createdAt == entry.createdAt;
        }

        public int hashCode() {
            return (((((((this.phoneNumber.hashCode() * 31) + this.displayName.hashCode()) * 31) + Boolean.hashCode(this.isCustomName)) * 31) + (this.serialNo == null ? 0 : this.serialNo.hashCode())) * 31) + Long.hashCode(this.createdAt);
        }

        public String toString() {
            return "Entry(phoneNumber=" + this.phoneNumber + ", displayName=" + this.displayName + ", isCustomName=" + this.isCustomName + ", serialNo=" + this.serialNo + ", createdAt=" + this.createdAt + ")";
        }

        public Entry(String phoneNumber, String displayName, boolean isCustomName, Integer serialNo, long createdAt) {
            Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            this.phoneNumber = phoneNumber;
            this.displayName = displayName;
            this.isCustomName = isCustomName;
            this.serialNo = serialNo;
            this.createdAt = createdAt;
        }

        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final boolean isCustomName() {
            return this.isCustomName;
        }

        public final Integer getSerialNo() {
            return this.serialNo;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }
    }

    /* compiled from: BackupFormat.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mymedical/phonediary/backup/BackupFormat$Parsed;", "", "entries", "", "Lcom/mymedical/phonediary/backup/BackupFormat$Entry;", "invalidCount", "", "nextSerial", "<init>", "(Ljava/util/List;II)V", "getEntries", "()Ljava/util/List;", "getInvalidCount", "()I", "getNextSerial", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Parsed {
        private final List<Entry> entries;
        private final int invalidCount;
        private final int nextSerial;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Parsed copy$default(Parsed parsed, List list, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = parsed.entries;
            }
            if ((i3 & 2) != 0) {
                i = parsed.invalidCount;
            }
            if ((i3 & 4) != 0) {
                i2 = parsed.nextSerial;
            }
            return parsed.copy(list, i, i2);
        }

        public final List<Entry> component1() {
            return this.entries;
        }

        /* renamed from: component2, reason: from getter */
        public final int getInvalidCount() {
            return this.invalidCount;
        }

        /* renamed from: component3, reason: from getter */
        public final int getNextSerial() {
            return this.nextSerial;
        }

        public final Parsed copy(List<Entry> entries, int invalidCount, int nextSerial) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new Parsed(entries, invalidCount, nextSerial);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parsed)) {
                return false;
            }
            Parsed parsed = (Parsed) other;
            return Intrinsics.areEqual(this.entries, parsed.entries) && this.invalidCount == parsed.invalidCount && this.nextSerial == parsed.nextSerial;
        }

        public int hashCode() {
            return (((this.entries.hashCode() * 31) + Integer.hashCode(this.invalidCount)) * 31) + Integer.hashCode(this.nextSerial);
        }

        public String toString() {
            return "Parsed(entries=" + this.entries + ", invalidCount=" + this.invalidCount + ", nextSerial=" + this.nextSerial + ")";
        }

        public Parsed(List<Entry> entries, int invalidCount, int nextSerial) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.entries = entries;
            this.invalidCount = invalidCount;
            this.nextSerial = nextSerial;
        }

        public final List<Entry> getEntries() {
            return this.entries;
        }

        public final int getInvalidCount() {
            return this.invalidCount;
        }

        public final int getNextSerial() {
            return this.nextSerial;
        }
    }

    public final String build(List<ContactEntity> contacts, int nextSerial, String appVersion, long now) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        JSONArray array = new JSONArray();
        for (ContactEntity contact : contacts) {
            JSONObject item = new JSONObject();
            item.put("phone_number", contact.getPhoneNumber());
            item.put("display_name", contact.getDisplayName());
            item.put("is_custom_name", contact.isCustomName());
            if (contact.getSerialNo() != null) {
                item.put("serial_no", contact.getSerialNo().intValue());
            }
            item.put("created_at", contact.getCreatedAt());
            array.put(item);
        }
        JSONObject root = new JSONObject();
        root.put("format", FORMAT_NAME);
        root.put("format_version", 1);
        root.put("app_version", appVersion);
        root.put("created_at", now);
        root.put("next_serial", nextSerial);
        root.put("contacts", array);
        String jSONObject = root.toString(2);
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return jSONObject;
    }

    public final Parsed parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            int i = 1;
            JSONObject root = new JSONObject(StringsKt.trimStart(text, 65279));
            if (!Intrinsics.areEqual(root.optString("format"), FORMAT_NAME)) {
                throw new BackupException("This file is not a My Medical Phone Diary backup.");
            }
            if (root.optInt("format_version", -1) != 1) {
                throw new BackupException("This backup was made by a newer or unknown version of the app.");
            }
            JSONArray array = root.optJSONArray("contacts");
            if (array == null) {
                throw new BackupException("The backup has no contacts list.");
            }
            HashSet seen = new HashSet();
            ArrayList entries = new ArrayList();
            int invalid = 0;
            int highestSerial = 0;
            int i2 = 0;
            int length = array.length();
            while (i2 < length) {
                JSONObject item = array.optJSONObject(i2);
                String number = PhoneNumberNormalizer.INSTANCE.normalize((item == null || item.isNull("phone_number")) ? null : item.optString("phone_number", ""));
                if (item != null && number != null) {
                    if (seen.add(number)) {
                        Integer valueOf = Integer.valueOf(item.optInt("serial_no", 0));
                        int intValue = valueOf.intValue();
                        Integer serial = i <= intValue && intValue < 1000000001 ? valueOf : null;
                        if (serial != null && serial.intValue() > highestSerial) {
                            highestSerial = serial.intValue();
                        }
                        String optString = item.isNull("display_name") ? "" : item.optString("display_name", "");
                        Intrinsics.checkNotNull(optString);
                        entries.add(new Entry(number, optString, item.optBoolean("is_custom_name", false), serial, item.optLong("created_at", 0L)));
                    }
                    i2++;
                    i = 1;
                }
                invalid++;
                i2++;
                i = 1;
            }
            int declared = root.optInt("next_serial", 1);
            int nextSerial = Math.max(RangesKt.coerceIn(declared, 1, 1000000000), highestSerial + 1);
            return new Parsed(entries, invalid, nextSerial);
        } catch (Exception e) {
            throw new BackupException("This is not a valid backup file.");
        }
    }
}
