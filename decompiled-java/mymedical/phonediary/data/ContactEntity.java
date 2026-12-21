package com.mymedical.phonediary.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContactEntity.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JL\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\nHÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0013R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006$"}, d2 = {"Lcom/mymedical/phonediary/data/ContactEntity;", "", "id", "", "phoneNumber", "", "displayName", "isCustomName", "", "serialNo", "", "createdAt", "<init>", "(JLjava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;J)V", "getId", "()J", "getPhoneNumber", "()Ljava/lang/String;", "getDisplayName", "()Z", "getSerialNo", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCreatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(JLjava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;J)Lcom/mymedical/phonediary/data/ContactEntity;", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ContactEntity {
    private final long createdAt;
    private final String displayName;
    private final long id;
    private final boolean isCustomName;
    private final String phoneNumber;
    private final Integer serialNo;

    public static /* synthetic */ ContactEntity copy$default(ContactEntity contactEntity, long j, String str, String str2, boolean z, Integer num, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = contactEntity.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            str = contactEntity.phoneNumber;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = contactEntity.displayName;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            z = contactEntity.isCustomName;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            num = contactEntity.serialNo;
        }
        return contactEntity.copy(j3, str3, str4, z2, num, (i & 32) != 0 ? contactEntity.createdAt : j2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsCustomName() {
        return this.isCustomName;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getSerialNo() {
        return this.serialNo;
    }

    /* renamed from: component6, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final ContactEntity copy(long id, String phoneNumber, String displayName, boolean isCustomName, Integer serialNo, long createdAt) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new ContactEntity(id, phoneNumber, displayName, isCustomName, serialNo, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactEntity)) {
            return false;
        }
        ContactEntity contactEntity = (ContactEntity) other;
        return this.id == contactEntity.id && Intrinsics.areEqual(this.phoneNumber, contactEntity.phoneNumber) && Intrinsics.areEqual(this.displayName, contactEntity.displayName) && this.isCustomName == contactEntity.isCustomName && Intrinsics.areEqual(this.serialNo, contactEntity.serialNo) && this.createdAt == contactEntity.createdAt;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.id) * 31) + this.phoneNumber.hashCode()) * 31) + this.displayName.hashCode()) * 31) + Boolean.hashCode(this.isCustomName)) * 31) + (this.serialNo == null ? 0 : this.serialNo.hashCode())) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "ContactEntity(id=" + this.id + ", phoneNumber=" + this.phoneNumber + ", displayName=" + this.displayName + ", isCustomName=" + this.isCustomName + ", serialNo=" + this.serialNo + ", createdAt=" + this.createdAt + ")";
    }

    public ContactEntity(long id, String phoneNumber, String displayName, boolean isCustomName, Integer serialNo, long createdAt) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.displayName = displayName;
        this.isCustomName = isCustomName;
        this.serialNo = serialNo;
        this.createdAt = createdAt;
    }

    public /* synthetic */ ContactEntity(long j, String str, String str2, boolean z, Integer num, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, str2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : num, j2);
    }

    public final long getId() {
        return this.id;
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
