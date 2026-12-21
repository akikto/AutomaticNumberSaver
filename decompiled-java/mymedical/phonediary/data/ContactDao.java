package com.mymedical.phonediary.data;

import java.util.List;
import kotlin.Metadata;

/* compiled from: ContactDao.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0003H'J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0003H'J\b\u0010\u000e\u001a\u00020\fH'J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH'J.\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH'J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH'J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH'J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H'J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012H'¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/mymedical/phonediary/data/ContactDao;", "", "insertIgnore", "", "contact", "Lcom/mymedical/phonediary/data/ContactEntity;", "findById", "id", "findByPhone", "phoneNumber", "", "update", "", "deleteById", "count", "countBySerial", "serial", "search", "", "namePattern", "digits", "limit", "offset", "countMatching", "searchIds", "getAllOldestFirst", "getByIds", "ids", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface ContactDao {
    int count();

    int countBySerial(int serial);

    int countMatching(String namePattern, String digits);

    int deleteById(long id);

    ContactEntity findById(long id);

    ContactEntity findByPhone(String phoneNumber);

    List<ContactEntity> getAllOldestFirst();

    List<ContactEntity> getByIds(List<Long> ids);

    long insertIgnore(ContactEntity contact);

    List<ContactEntity> search(String namePattern, String digits, int limit, int offset);

    List<Long> searchIds(String namePattern, String digits);

    int update(ContactEntity contact);
}
