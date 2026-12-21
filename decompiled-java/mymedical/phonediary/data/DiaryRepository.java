package com.mymedical.phonediary.data;

import android.content.Context;
import com.mymedical.phonediary.backup.BackupFormat;
import com.mymedical.phonediary.data.DiaryRepository;
import com.mymedical.phonediary.util.DiaryEvents;
import com.mymedical.phonediary.util.PhoneNumberNormalizer;
import com.mymedical.phonediary.util.SearchQuery;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DiaryRepository.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004/012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\"\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011J(\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u001b2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001b2\u0006\u0010\u000b\u001a\u00020\fJ\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001b2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001bJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010'\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010(\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0011J\u0010\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020,H\u0002J\u0012\u0010-\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/mymedical/phonediary/data/DiaryRepository;", "", "<init>", "()V", "NAME_PREFIX", "", "MAX_NAME_LENGTH", "", "lock", "saveIfNew", "Lcom/mymedical/phonediary/data/DiaryRepository$SaveResult;", "context", "Landroid/content/Context;", "rawNumber", "rename", "Lcom/mymedical/phonediary/data/ContactEntity;", "id", "", "rawName", "delete", "", "search", "Lcom/mymedical/phonediary/data/DiaryRepository$ContactPage;", "rawQuery", "limit", "offset", "searchIds", "", "getAll", "getByIds", "ids", "snapshot", "Lcom/mymedical/phonediary/data/DiaryRepository$Snapshot;", "restore", "Lcom/mymedical/phonediary/data/DiaryRepository$RestoreResult;", "parsed", "Lcom/mymedical/phonediary/backup/BackupFormat$Parsed;", "ensureCheckpoint", "", "getCheckpoint", "advanceCheckpoint", "timestamp", "takeNextSerial", "db", "Lcom/mymedical/phonediary/data/AppDatabase;", "cleanName", "raw", "SaveResult", "ContactPage", "Snapshot", "RestoreResult", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class DiaryRepository {
    private static final int MAX_NAME_LENGTH = 40;
    private static final String NAME_PREFIX = "My Medical ";
    public static final DiaryRepository INSTANCE = new DiaryRepository();
    private static final Object lock = new Object();

    /* compiled from: DiaryRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mymedical/phonediary/data/DiaryRepository$SaveResult;", "", "<init>", "(Ljava/lang/String;I)V", "SAVED", "EXISTS", "INVALID", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum SaveResult {
        SAVED,
        EXISTS,
        INVALID;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<SaveResult> getEntries() {
            return $ENTRIES;
        }
    }

    private DiaryRepository() {
    }

    /* compiled from: DiaryRepository.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mymedical/phonediary/data/DiaryRepository$ContactPage;", "", "contacts", "", "Lcom/mymedical/phonediary/data/ContactEntity;", "matchCount", "", "totalCount", "<init>", "(Ljava/util/List;II)V", "getContacts", "()Ljava/util/List;", "getMatchCount", "()I", "getTotalCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContactPage {
        private final List<ContactEntity> contacts;
        private final int matchCount;
        private final int totalCount;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ContactPage copy$default(ContactPage contactPage, List list, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = contactPage.contacts;
            }
            if ((i3 & 2) != 0) {
                i = contactPage.matchCount;
            }
            if ((i3 & 4) != 0) {
                i2 = contactPage.totalCount;
            }
            return contactPage.copy(list, i, i2);
        }

        public final List<ContactEntity> component1() {
            return this.contacts;
        }

        /* renamed from: component2, reason: from getter */
        public final int getMatchCount() {
            return this.matchCount;
        }

        /* renamed from: component3, reason: from getter */
        public final int getTotalCount() {
            return this.totalCount;
        }

        public final ContactPage copy(List<ContactEntity> contacts, int matchCount, int totalCount) {
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            return new ContactPage(contacts, matchCount, totalCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContactPage)) {
                return false;
            }
            ContactPage contactPage = (ContactPage) other;
            return Intrinsics.areEqual(this.contacts, contactPage.contacts) && this.matchCount == contactPage.matchCount && this.totalCount == contactPage.totalCount;
        }

        public int hashCode() {
            return (((this.contacts.hashCode() * 31) + Integer.hashCode(this.matchCount)) * 31) + Integer.hashCode(this.totalCount);
        }

        public String toString() {
            return "ContactPage(contacts=" + this.contacts + ", matchCount=" + this.matchCount + ", totalCount=" + this.totalCount + ")";
        }

        public ContactPage(List<ContactEntity> contacts, int matchCount, int totalCount) {
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            this.contacts = contacts;
            this.matchCount = matchCount;
            this.totalCount = totalCount;
        }

        public final List<ContactEntity> getContacts() {
            return this.contacts;
        }

        public final int getMatchCount() {
            return this.matchCount;
        }

        public final int getTotalCount() {
            return this.totalCount;
        }
    }

    /* compiled from: DiaryRepository.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/mymedical/phonediary/data/DiaryRepository$Snapshot;", "", "contacts", "", "Lcom/mymedical/phonediary/data/ContactEntity;", "nextSerial", "", "<init>", "(Ljava/util/List;I)V", "getContacts", "()Ljava/util/List;", "getNextSerial", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        private final List<ContactEntity> contacts;
        private final int nextSerial;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = snapshot.contacts;
            }
            if ((i2 & 2) != 0) {
                i = snapshot.nextSerial;
            }
            return snapshot.copy(list, i);
        }

        public final List<ContactEntity> component1() {
            return this.contacts;
        }

        /* renamed from: component2, reason: from getter */
        public final int getNextSerial() {
            return this.nextSerial;
        }

        public final Snapshot copy(List<ContactEntity> contacts, int nextSerial) {
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            return new Snapshot(contacts, nextSerial);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return Intrinsics.areEqual(this.contacts, snapshot.contacts) && this.nextSerial == snapshot.nextSerial;
        }

        public int hashCode() {
            return (this.contacts.hashCode() * 31) + Integer.hashCode(this.nextSerial);
        }

        public String toString() {
            return "Snapshot(contacts=" + this.contacts + ", nextSerial=" + this.nextSerial + ")";
        }

        public Snapshot(List<ContactEntity> contacts, int nextSerial) {
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            this.contacts = contacts;
            this.nextSerial = nextSerial;
        }

        public final List<ContactEntity> getContacts() {
            return this.contacts;
        }

        public final int getNextSerial() {
            return this.nextSerial;
        }
    }

    /* compiled from: DiaryRepository.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mymedical/phonediary/data/DiaryRepository$RestoreResult;", "", "added", "", "kept", "namesUpdated", "<init>", "(III)V", "getAdded", "()I", "getKept", "getNamesUpdated", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RestoreResult {
        private final int added;
        private final int kept;
        private final int namesUpdated;

        public static /* synthetic */ RestoreResult copy$default(RestoreResult restoreResult, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = restoreResult.added;
            }
            if ((i4 & 2) != 0) {
                i2 = restoreResult.kept;
            }
            if ((i4 & 4) != 0) {
                i3 = restoreResult.namesUpdated;
            }
            return restoreResult.copy(i, i2, i3);
        }

        /* renamed from: component1, reason: from getter */
        public final int getAdded() {
            return this.added;
        }

        /* renamed from: component2, reason: from getter */
        public final int getKept() {
            return this.kept;
        }

        /* renamed from: component3, reason: from getter */
        public final int getNamesUpdated() {
            return this.namesUpdated;
        }

        public final RestoreResult copy(int added, int kept, int namesUpdated) {
            return new RestoreResult(added, kept, namesUpdated);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RestoreResult)) {
                return false;
            }
            RestoreResult restoreResult = (RestoreResult) other;
            return this.added == restoreResult.added && this.kept == restoreResult.kept && this.namesUpdated == restoreResult.namesUpdated;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.added) * 31) + Integer.hashCode(this.kept)) * 31) + Integer.hashCode(this.namesUpdated);
        }

        public String toString() {
            return "RestoreResult(added=" + this.added + ", kept=" + this.kept + ", namesUpdated=" + this.namesUpdated + ")";
        }

        public RestoreResult(int added, int kept, int namesUpdated) {
            this.added = added;
            this.kept = kept;
            this.namesUpdated = namesUpdated;
        }

        public final int getAdded() {
            return this.added;
        }

        public final int getKept() {
            return this.kept;
        }

        public final int getNamesUpdated() {
            return this.namesUpdated;
        }
    }

    public final SaveResult saveIfNew(Context context, String rawNumber) {
        SaveResult result;
        Intrinsics.checkNotNullParameter(context, "context");
        final String number = PhoneNumberNormalizer.INSTANCE.normalize(rawNumber);
        if (number == null) {
            return SaveResult.INVALID;
        }
        final AppDatabase db = AppDatabase.INSTANCE.get(context);
        synchronized (lock) {
            result = (SaveResult) db.runInTransaction(new Callable() { // from class: com.mymedical.phonediary.data.DiaryRepository$$ExternalSyntheticLambda2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    DiaryRepository.SaveResult saveIfNew$lambda$0$0;
                    saveIfNew$lambda$0$0 = DiaryRepository.saveIfNew$lambda$0$0(AppDatabase.this, number);
                    return saveIfNew$lambda$0$0;
                }
            });
        }
        if (result == SaveResult.SAVED) {
            DiaryEvents.INSTANCE.notifyChanged();
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SaveResult saveIfNew$lambda$0$0(AppDatabase $db, String $number) {
        if ($db.contactDao().findByPhone($number) != null) {
            return SaveResult.EXISTS;
        }
        SettingsEntity settingsEntity = $db.settingsDao().get();
        int serial = settingsEntity != null ? settingsEntity.getNextSerial() : 1;
        long rowId = $db.contactDao().insertIgnore(new ContactEntity(0L, $number, NAME_PREFIX + serial, false, Integer.valueOf(serial), System.currentTimeMillis(), 1, null));
        if (rowId == -1) {
            return SaveResult.EXISTS;
        }
        $db.settingsDao().setNextSerial(serial + 1);
        return SaveResult.SAVED;
    }

    public final ContactEntity rename(Context context, final long id, final String rawName) {
        ContactEntity updated;
        Intrinsics.checkNotNullParameter(context, "context");
        final AppDatabase db = AppDatabase.INSTANCE.get(context);
        synchronized (lock) {
            updated = (ContactEntity) db.runInTransaction(new Callable() { // from class: com.mymedical.phonediary.data.DiaryRepository$$ExternalSyntheticLambda3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ContactEntity rename$lambda$0$0;
                    rename$lambda$0$0 = DiaryRepository.rename$lambda$0$0(AppDatabase.this, id, rawName);
                    return rename$lambda$0$0;
                }
            });
        }
        if (updated != null) {
            DiaryEvents.INSTANCE.notifyChanged();
        }
        return updated;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContactEntity rename$lambda$0$0(AppDatabase $db, long $id, String $rawName) {
        ContactEntity next;
        ContactEntity current = $db.contactDao().findById($id);
        if (current == null) {
            return null;
        }
        String cleaned = INSTANCE.cleanName($rawName);
        if (cleaned.length() > 0) {
            next = ContactEntity.copy$default(current, 0L, null, cleaned, true, null, 0L, 51, null);
        } else {
            Integer serialNo = current.getSerialNo();
            int serial = serialNo != null ? serialNo.intValue() : INSTANCE.takeNextSerial($db);
            next = ContactEntity.copy$default(current, 0L, null, NAME_PREFIX + serial, false, Integer.valueOf(serial), 0L, 35, null);
        }
        $db.contactDao().update(next);
        return next;
    }

    public final boolean delete(Context context, long id) {
        boolean deleted;
        Intrinsics.checkNotNullParameter(context, "context");
        AppDatabase db = AppDatabase.INSTANCE.get(context);
        synchronized (lock) {
            deleted = db.contactDao().deleteById(id) > 0;
        }
        if (deleted) {
            DiaryEvents.INSTANCE.notifyChanged();
        }
        return deleted;
    }

    public final ContactPage search(Context context, String rawQuery, final int limit, final int offset) {
        Intrinsics.checkNotNullParameter(context, "context");
        final AppDatabase db = AppDatabase.INSTANCE.get(context);
        final SearchQuery.Parsed parsed = SearchQuery.INSTANCE.parse(rawQuery);
        return (ContactPage) db.runInTransaction(new Callable() { // from class: com.mymedical.phonediary.data.DiaryRepository$$ExternalSyntheticLambda6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                DiaryRepository.ContactPage search$lambda$0;
                search$lambda$0 = DiaryRepository.search$lambda$0(AppDatabase.this, parsed, limit, offset);
                return search$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContactPage search$lambda$0(AppDatabase $db, SearchQuery.Parsed $parsed, int $limit, int $offset) {
        return new ContactPage($db.contactDao().search($parsed.getNamePattern(), $parsed.getDigits(), $limit, $offset), $db.contactDao().countMatching($parsed.getNamePattern(), $parsed.getDigits()), $db.contactDao().count());
    }

    public final List<Long> searchIds(Context context, String rawQuery) {
        Intrinsics.checkNotNullParameter(context, "context");
        SearchQuery.Parsed parsed = SearchQuery.INSTANCE.parse(rawQuery);
        return AppDatabase.INSTANCE.get(context).contactDao().searchIds(parsed.getNamePattern(), parsed.getDigits());
    }

    public final List<ContactEntity> getAll(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AppDatabase.INSTANCE.get(context).contactDao().getAllOldestFirst();
    }

    public final List<ContactEntity> getByIds(Context context, List<Long> ids) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ids, "ids");
        ContactDao dao = AppDatabase.INSTANCE.get(context).contactDao();
        Iterable chunked = CollectionsKt.chunked(CollectionsKt.distinct(ids), 500);
        Collection arrayList = new ArrayList();
        Iterator it = chunked.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, dao.getByIds((List) it.next()));
        }
        return CollectionsKt.sortedWith((List) arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.mymedical.phonediary.data.DiaryRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Comparable byIds$lambda$1;
                byIds$lambda$1 = DiaryRepository.getByIds$lambda$1((ContactEntity) obj);
                return byIds$lambda$1;
            }
        }, new Function1() { // from class: com.mymedical.phonediary.data.DiaryRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Comparable byIds$lambda$2;
                byIds$lambda$2 = DiaryRepository.getByIds$lambda$2((ContactEntity) obj);
                return byIds$lambda$2;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable getByIds$lambda$1(ContactEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getCreatedAt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable getByIds$lambda$2(ContactEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    public final Snapshot snapshot(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final AppDatabase db = AppDatabase.INSTANCE.get(context);
        return (Snapshot) db.runInTransaction(new Callable() { // from class: com.mymedical.phonediary.data.DiaryRepository$$ExternalSyntheticLambda4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                DiaryRepository.Snapshot snapshot$lambda$0;
                snapshot$lambda$0 = DiaryRepository.snapshot$lambda$0(AppDatabase.this);
                return snapshot$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Snapshot snapshot$lambda$0(AppDatabase $db) {
        List<ContactEntity> allOldestFirst = $db.contactDao().getAllOldestFirst();
        SettingsEntity settingsEntity = $db.settingsDao().get();
        return new Snapshot(allOldestFirst, settingsEntity != null ? settingsEntity.getNextSerial() : 1);
    }

    public final RestoreResult restore(Context context, final BackupFormat.Parsed parsed) {
        RestoreResult result;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parsed, "parsed");
        final AppDatabase db = AppDatabase.INSTANCE.get(context);
        synchronized (lock) {
            result = (RestoreResult) db.runInTransaction(new Callable() { // from class: com.mymedical.phonediary.data.DiaryRepository$$ExternalSyntheticLambda5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    DiaryRepository.RestoreResult restore$lambda$0$0;
                    restore$lambda$0$0 = DiaryRepository.restore$lambda$0$0(AppDatabase.this, parsed);
                    return restore$lambda$0$0;
                }
            });
        }
        DiaryEvents.INSTANCE.notifyChanged();
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final RestoreResult restore$lambda$0$0(AppDatabase $db, BackupFormat.Parsed $parsed) {
        boolean automaticName;
        String name;
        Integer serial;
        boolean z;
        long rowId;
        int added = 0;
        int kept = 0;
        int namesUpdated = 0;
        SettingsEntity settingsEntity = $db.settingsDao().get();
        int nextSerial = Math.max(settingsEntity != null ? settingsEntity.getNextSerial() : 1, $parsed.getNextSerial());
        long now = System.currentTimeMillis();
        for (BackupFormat.Entry entry : $parsed.getEntries()) {
            ContactEntity existing = $db.contactDao().findByPhone(entry.getPhoneNumber());
            String cleaned = INSTANCE.cleanName(entry.getDisplayName());
            if (existing != null) {
                kept++;
                if (!existing.isCustomName() && entry.isCustomName()) {
                    if (cleaned.length() > 0) {
                        $db.contactDao().update(ContactEntity.copy$default(existing, 0L, null, cleaned, true, null, 0L, 51, null));
                        namesUpdated++;
                    }
                }
            } else {
                Integer serial2 = entry.getSerialNo();
                if (entry.isCustomName()) {
                    if (cleaned.length() > 0) {
                        automaticName = false;
                        if (serial2 != null && $db.contactDao().countBySerial(serial2.intValue()) > 0) {
                            serial2 = Integer.valueOf(nextSerial);
                            nextSerial++;
                        }
                        if (automaticName) {
                            name = cleaned;
                            serial = serial2;
                        } else {
                            if (serial2 == null) {
                                serial2 = Integer.valueOf(nextSerial);
                                nextSerial++;
                            }
                            name = NAME_PREFIX + serial2;
                            serial = serial2;
                        }
                        ContactDao contactDao = $db.contactDao();
                        String phoneNumber = entry.getPhoneNumber();
                        if (entry.isCustomName()) {
                            if (cleaned.length() > 0) {
                                z = true;
                                rowId = contactDao.insertIgnore(new ContactEntity(0L, phoneNumber, name, z, serial, entry.getCreatedAt() > 0 ? entry.getCreatedAt() : now, 1, null));
                                if (rowId != -1) {
                                    added++;
                                }
                            }
                        }
                        z = false;
                        rowId = contactDao.insertIgnore(new ContactEntity(0L, phoneNumber, name, z, serial, entry.getCreatedAt() > 0 ? entry.getCreatedAt() : now, 1, null));
                        if (rowId != -1) {
                        }
                    }
                }
                automaticName = true;
                if (serial2 != null) {
                    serial2 = Integer.valueOf(nextSerial);
                    nextSerial++;
                }
                if (automaticName) {
                }
                ContactDao contactDao2 = $db.contactDao();
                String phoneNumber2 = entry.getPhoneNumber();
                if (entry.isCustomName()) {
                }
                z = false;
                rowId = contactDao2.insertIgnore(new ContactEntity(0L, phoneNumber2, name, z, serial, entry.getCreatedAt() > 0 ? entry.getCreatedAt() : now, 1, null));
                if (rowId != -1) {
                }
            }
        }
        $db.settingsDao().setNextSerial(nextSerial);
        return new RestoreResult(added, kept, namesUpdated);
    }

    public final void ensureCheckpoint(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppDatabase db = AppDatabase.INSTANCE.get(context);
        synchronized (lock) {
            SettingsEntity settingsEntity = db.settingsDao().get();
            if ((settingsEntity != null ? settingsEntity.getLastCallLogCheckpoint() : 0L) == 0) {
                db.settingsDao().setCheckpoint(System.currentTimeMillis());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final long getCheckpoint(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SettingsEntity settingsEntity = AppDatabase.INSTANCE.get(context).settingsDao().get();
        if (settingsEntity != null) {
            return settingsEntity.getLastCallLogCheckpoint();
        }
        return 0L;
    }

    public final void advanceCheckpoint(Context context, long timestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppDatabase db = AppDatabase.INSTANCE.get(context);
        synchronized (lock) {
            SettingsEntity settingsEntity = db.settingsDao().get();
            if (timestamp > (settingsEntity != null ? settingsEntity.getLastCallLogCheckpoint() : 0L)) {
                db.settingsDao().setCheckpoint(timestamp);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final int takeNextSerial(AppDatabase db) {
        SettingsEntity settingsEntity = db.settingsDao().get();
        int serial = settingsEntity != null ? settingsEntity.getNextSerial() : 1;
        db.settingsDao().setNextSerial(serial + 1);
        return serial;
    }

    private final String cleanName(String raw) {
        int[] limited;
        String str = raw == null ? "" : raw;
        Appendable sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (!Character.isISOControl(charAt)) {
                sb.append(charAt);
            }
        }
        String trimmed = StringsKt.trim((CharSequence) ((StringBuilder) sb).toString()).toString();
        int[] codePoints = trimmed.codePoints().toArray();
        if (codePoints.length > 40) {
            Intrinsics.checkNotNull(codePoints);
            limited = Arrays.copyOf(codePoints, 40);
            Intrinsics.checkNotNullExpressionValue(limited, "copyOf(...)");
        } else {
            limited = codePoints;
        }
        StringBuilder sb2 = new StringBuilder();
        Intrinsics.checkNotNull(limited);
        for (int i2 : limited) {
            sb2.appendCodePoint(i2);
        }
        return StringsKt.trim((CharSequence) sb2.toString()).toString();
    }
}
