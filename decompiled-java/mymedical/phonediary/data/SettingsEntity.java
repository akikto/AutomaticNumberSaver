package com.mymedical.phonediary.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SettingsEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mymedical/phonediary/data/SettingsEntity;", "", "id", "", "nextSerial", "lastCallLogCheckpoint", "", "<init>", "(IIJ)V", "getId", "()I", "getNextSerial", "getLastCallLogCheckpoint", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class SettingsEntity {
    private final int id;
    private final long lastCallLogCheckpoint;
    private final int nextSerial;

    public SettingsEntity() {
        this(0, 0, 0L, 7, null);
    }

    public static /* synthetic */ SettingsEntity copy$default(SettingsEntity settingsEntity, int i, int i2, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = settingsEntity.id;
        }
        if ((i3 & 2) != 0) {
            i2 = settingsEntity.nextSerial;
        }
        if ((i3 & 4) != 0) {
            j = settingsEntity.lastCallLogCheckpoint;
        }
        return settingsEntity.copy(i, i2, j);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getNextSerial() {
        return this.nextSerial;
    }

    /* renamed from: component3, reason: from getter */
    public final long getLastCallLogCheckpoint() {
        return this.lastCallLogCheckpoint;
    }

    public final SettingsEntity copy(int id, int nextSerial, long lastCallLogCheckpoint) {
        return new SettingsEntity(id, nextSerial, lastCallLogCheckpoint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingsEntity)) {
            return false;
        }
        SettingsEntity settingsEntity = (SettingsEntity) other;
        return this.id == settingsEntity.id && this.nextSerial == settingsEntity.nextSerial && this.lastCallLogCheckpoint == settingsEntity.lastCallLogCheckpoint;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.nextSerial)) * 31) + Long.hashCode(this.lastCallLogCheckpoint);
    }

    public String toString() {
        return "SettingsEntity(id=" + this.id + ", nextSerial=" + this.nextSerial + ", lastCallLogCheckpoint=" + this.lastCallLogCheckpoint + ")";
    }

    public SettingsEntity(int id, int nextSerial, long lastCallLogCheckpoint) {
        this.id = id;
        this.nextSerial = nextSerial;
        this.lastCallLogCheckpoint = lastCallLogCheckpoint;
    }

    public /* synthetic */ SettingsEntity(int i, int i2, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1 : i, (i3 & 2) != 0 ? 1 : i2, (i3 & 4) != 0 ? 0L : j);
    }

    public final int getId() {
        return this.id;
    }

    public final int getNextSerial() {
        return this.nextSerial;
    }

    public final long getLastCallLogCheckpoint() {
        return this.lastCallLogCheckpoint;
    }
}
