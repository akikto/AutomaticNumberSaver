package com.mymedical.phonediary.data;

import kotlin.Metadata;

/* compiled from: SettingsDao.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\bg\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H'J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tH'¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/mymedical/phonediary/data/SettingsDao;", "", "get", "Lcom/mymedical/phonediary/data/SettingsEntity;", "setNextSerial", "", "value", "", "setCheckpoint", "", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface SettingsDao {
    SettingsEntity get();

    void setCheckpoint(long value);

    void setNextSerial(int value);
}
