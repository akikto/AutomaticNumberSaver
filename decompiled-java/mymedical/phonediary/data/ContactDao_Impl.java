package com.mymedical.phonediary.data;

import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* compiled from: ContactDao_Impl.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\f\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u00192\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0019H\u0016J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u0019H\u0016J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/mymedical/phonediary/data/ContactDao_Impl;", "Lcom/mymedical/phonediary/data/ContactDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfContactEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/mymedical/phonediary/data/ContactEntity;", "__updateAdapterOfContactEntity", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "insertIgnore", "", "contact", "update", "", "findById", "id", "findByPhone", "phoneNumber", "", "count", "countBySerial", "serial", "search", "", "namePattern", "digits", "limit", "offset", "countMatching", "searchIds", "getAllOldestFirst", "getByIds", "ids", "deleteById", "Companion", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ContactDao_Impl implements ContactDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RoomDatabase __db;
    private final EntityInsertAdapter<ContactEntity> __insertAdapterOfContactEntity;
    private final EntityDeleteOrUpdateAdapter<ContactEntity> __updateAdapterOfContactEntity;

    public ContactDao_Impl(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfContactEntity = new EntityInsertAdapter<ContactEntity>() { // from class: com.mymedical.phonediary.data.ContactDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR IGNORE INTO `contacts` (`id`,`phone_number`,`display_name`,`is_custom_name`,`serial_no`,`created_at`) VALUES (nullif(?, 0),?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, ContactEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo118bindLong(1, entity.getId());
                statement.mo120bindText(2, entity.getPhoneNumber());
                statement.mo120bindText(3, entity.getDisplayName());
                statement.mo118bindLong(4, entity.isCustomName() ? 1L : 0L);
                if (entity.getSerialNo() != null) {
                    statement.mo118bindLong(5, r1.intValue());
                } else {
                    statement.mo119bindNull(5);
                }
                statement.mo118bindLong(6, entity.getCreatedAt());
            }
        };
        this.__updateAdapterOfContactEntity = new EntityDeleteOrUpdateAdapter<ContactEntity>() { // from class: com.mymedical.phonediary.data.ContactDao_Impl.2
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "UPDATE OR ABORT `contacts` SET `id` = ?,`phone_number` = ?,`display_name` = ?,`is_custom_name` = ?,`serial_no` = ?,`created_at` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, ContactEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo118bindLong(1, entity.getId());
                statement.mo120bindText(2, entity.getPhoneNumber());
                statement.mo120bindText(3, entity.getDisplayName());
                statement.mo118bindLong(4, entity.isCustomName() ? 1L : 0L);
                if (entity.getSerialNo() != null) {
                    statement.mo118bindLong(5, r1.intValue());
                } else {
                    statement.mo119bindNull(5);
                }
                statement.mo118bindLong(6, entity.getCreatedAt());
                statement.mo118bindLong(7, entity.getId());
            }
        };
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public long insertIgnore(final ContactEntity contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long insertIgnore$lambda$0;
                insertIgnore$lambda$0 = ContactDao_Impl.insertIgnore$lambda$0(ContactDao_Impl.this, contact, (SQLiteConnection) obj);
                return Long.valueOf(insertIgnore$lambda$0);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertIgnore$lambda$0(ContactDao_Impl this$0, ContactEntity $contact, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        long _result = this$0.__insertAdapterOfContactEntity.insertAndReturnId(_connection, $contact);
        return _result;
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public int update(final ContactEntity contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int update$lambda$0;
                update$lambda$0 = ContactDao_Impl.update$lambda$0(ContactDao_Impl.this, contact, (SQLiteConnection) obj);
                return Integer.valueOf(update$lambda$0);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int update$lambda$0(ContactDao_Impl this$0, ContactEntity $contact, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        int _result = 0 + this$0.__updateAdapterOfContactEntity.handle(_connection, $contact);
        return _result;
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public ContactEntity findById(final long id) {
        final String _sql = "SELECT * FROM contacts WHERE id = ? LIMIT 1";
        return (ContactEntity) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ContactEntity findById$lambda$0;
                findById$lambda$0 = ContactDao_Impl.findById$lambda$0(_sql, id, (SQLiteConnection) obj);
                return findById$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContactEntity findById$lambda$0(String $_sql, long $id, SQLiteConnection _connection) {
        ContactEntity _result;
        Integer _tmpSerialNo;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo118bindLong(1, $id);
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfPhoneNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone_number");
            int _columnIndexOfDisplayName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "display_name");
            int _columnIndexOfIsCustomName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_custom_name");
            int _columnIndexOfSerialNo = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "serial_no");
            int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at");
            if (_stmt.step()) {
                long _tmpId = _stmt.getLong(_columnIndexOfId);
                String _tmpPhoneNumber = _stmt.getText(_columnIndexOfPhoneNumber);
                String _tmpDisplayName = _stmt.getText(_columnIndexOfDisplayName);
                int _tmp = (int) _stmt.getLong(_columnIndexOfIsCustomName);
                boolean _tmpIsCustomName = _tmp != 0;
                if (_stmt.isNull(_columnIndexOfSerialNo)) {
                    _tmpSerialNo = null;
                } else {
                    Integer _tmpSerialNo2 = Integer.valueOf((int) _stmt.getLong(_columnIndexOfSerialNo));
                    _tmpSerialNo = _tmpSerialNo2;
                }
                long _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
                _result = new ContactEntity(_tmpId, _tmpPhoneNumber, _tmpDisplayName, _tmpIsCustomName, _tmpSerialNo, _tmpCreatedAt);
            } else {
                _result = null;
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public ContactEntity findByPhone(final String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        final String _sql = "SELECT * FROM contacts WHERE phone_number = ? LIMIT 1";
        return (ContactEntity) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ContactEntity findByPhone$lambda$0;
                findByPhone$lambda$0 = ContactDao_Impl.findByPhone$lambda$0(_sql, phoneNumber, (SQLiteConnection) obj);
                return findByPhone$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContactEntity findByPhone$lambda$0(String $_sql, String $phoneNumber, SQLiteConnection _connection) {
        ContactEntity _result;
        Integer _tmpSerialNo;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo120bindText(1, $phoneNumber);
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfPhoneNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone_number");
            int _columnIndexOfDisplayName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "display_name");
            int _columnIndexOfIsCustomName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_custom_name");
            int _columnIndexOfSerialNo = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "serial_no");
            int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at");
            if (_stmt.step()) {
                long _tmpId = _stmt.getLong(_columnIndexOfId);
                String _tmpPhoneNumber = _stmt.getText(_columnIndexOfPhoneNumber);
                String _tmpDisplayName = _stmt.getText(_columnIndexOfDisplayName);
                int _tmp = (int) _stmt.getLong(_columnIndexOfIsCustomName);
                boolean _tmpIsCustomName = _tmp != 0;
                if (_stmt.isNull(_columnIndexOfSerialNo)) {
                    _tmpSerialNo = null;
                } else {
                    Integer _tmpSerialNo2 = Integer.valueOf((int) _stmt.getLong(_columnIndexOfSerialNo));
                    _tmpSerialNo = _tmpSerialNo2;
                }
                long _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
                _result = new ContactEntity(_tmpId, _tmpPhoneNumber, _tmpDisplayName, _tmpIsCustomName, _tmpSerialNo, _tmpCreatedAt);
            } else {
                _result = null;
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public int count() {
        final String _sql = "SELECT COUNT(*) FROM contacts";
        return ((Number) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int count$lambda$0;
                count$lambda$0 = ContactDao_Impl.count$lambda$0(_sql, (SQLiteConnection) obj);
                return Integer.valueOf(count$lambda$0);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int count$lambda$0(String $_sql, SQLiteConnection _connection) {
        int _result;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            if (_stmt.step()) {
                _result = (int) _stmt.getLong(0);
            } else {
                _result = 0;
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public int countBySerial(final int serial) {
        final String _sql = "SELECT COUNT(*) FROM contacts WHERE serial_no = ?";
        return ((Number) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int countBySerial$lambda$0;
                countBySerial$lambda$0 = ContactDao_Impl.countBySerial$lambda$0(_sql, serial, (SQLiteConnection) obj);
                return Integer.valueOf(countBySerial$lambda$0);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int countBySerial$lambda$0(String $_sql, int $serial, SQLiteConnection _connection) {
        int _result;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo118bindLong(1, $serial);
            if (_stmt.step()) {
                _result = (int) _stmt.getLong(0);
            } else {
                _result = 0;
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public List<ContactEntity> search(final String namePattern, final String digits, final int limit, final int offset) {
        Intrinsics.checkNotNullParameter(namePattern, "namePattern");
        Intrinsics.checkNotNullParameter(digits, "digits");
        final String _sql = "SELECT * FROM contacts WHERE (display_name LIKE ? ESCAPE '\\' OR (? != '' AND phone_number LIKE '%' || ? || '%')) ORDER BY created_at DESC, id DESC LIMIT ? OFFSET ?";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List search$lambda$0;
                search$lambda$0 = ContactDao_Impl.search$lambda$0(_sql, namePattern, digits, limit, offset, (SQLiteConnection) obj);
                return search$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List search$lambda$0(String $_sql, String $namePattern, String $digits, int $limit, int $offset, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo120bindText(1, $namePattern);
            _stmt.mo120bindText(2, $digits);
            _stmt.mo120bindText(3, $digits);
        } catch (Throwable th) {
            th = th;
        }
        try {
            _stmt.mo118bindLong(4, $limit);
            int _argIndex = 5;
            try {
                _stmt.mo118bindLong(5, $offset);
                int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
                int _columnIndexOfPhoneNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone_number");
                int _columnIndexOfDisplayName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "display_name");
                int _columnIndexOfIsCustomName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_custom_name");
                int _columnIndexOfSerialNo = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "serial_no");
                int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at");
                List _result = new ArrayList();
                while (_stmt.step()) {
                    long _tmpId = _stmt.getLong(_columnIndexOfId);
                    String _tmpPhoneNumber = _stmt.getText(_columnIndexOfPhoneNumber);
                    String _tmpDisplayName = _stmt.getText(_columnIndexOfDisplayName);
                    int _argIndex2 = _argIndex;
                    int _tmp = (int) _stmt.getLong(_columnIndexOfIsCustomName);
                    boolean _tmpIsCustomName = _tmp != 0;
                    Integer _tmpSerialNo = _stmt.isNull(_columnIndexOfSerialNo) ? null : Integer.valueOf((int) _stmt.getLong(_columnIndexOfSerialNo));
                    long _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
                    ContactEntity _item = new ContactEntity(_tmpId, _tmpPhoneNumber, _tmpDisplayName, _tmpIsCustomName, _tmpSerialNo, _tmpCreatedAt);
                    _result.add(_item);
                    _argIndex = _argIndex2;
                }
                _stmt.close();
                return _result;
            } catch (Throwable th2) {
                th = th2;
                _stmt.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            _stmt.close();
            throw th;
        }
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public int countMatching(final String namePattern, final String digits) {
        Intrinsics.checkNotNullParameter(namePattern, "namePattern");
        Intrinsics.checkNotNullParameter(digits, "digits");
        final String _sql = "SELECT COUNT(*) FROM contacts WHERE (display_name LIKE ? ESCAPE '\\' OR (? != '' AND phone_number LIKE '%' || ? || '%'))";
        return ((Number) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int countMatching$lambda$0;
                countMatching$lambda$0 = ContactDao_Impl.countMatching$lambda$0(_sql, namePattern, digits, (SQLiteConnection) obj);
                return Integer.valueOf(countMatching$lambda$0);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int countMatching$lambda$0(String $_sql, String $namePattern, String $digits, SQLiteConnection _connection) {
        int _result;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo120bindText(1, $namePattern);
            _stmt.mo120bindText(2, $digits);
            _stmt.mo120bindText(3, $digits);
            if (_stmt.step()) {
                _result = (int) _stmt.getLong(0);
            } else {
                _result = 0;
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public List<Long> searchIds(final String namePattern, final String digits) {
        Intrinsics.checkNotNullParameter(namePattern, "namePattern");
        Intrinsics.checkNotNullParameter(digits, "digits");
        final String _sql = "SELECT id FROM contacts WHERE (display_name LIKE ? ESCAPE '\\' OR (? != '' AND phone_number LIKE '%' || ? || '%')) ORDER BY created_at DESC, id DESC";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List searchIds$lambda$0;
                searchIds$lambda$0 = ContactDao_Impl.searchIds$lambda$0(_sql, namePattern, digits, (SQLiteConnection) obj);
                return searchIds$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List searchIds$lambda$0(String $_sql, String $namePattern, String $digits, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo120bindText(1, $namePattern);
            _stmt.mo120bindText(2, $digits);
            _stmt.mo120bindText(3, $digits);
            List _result = new ArrayList();
            while (_stmt.step()) {
                long _item = _stmt.getLong(0);
                _result.add(Long.valueOf(_item));
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public List<ContactEntity> getAllOldestFirst() {
        final String _sql = "SELECT * FROM contacts ORDER BY created_at ASC, id ASC";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List allOldestFirst$lambda$0;
                allOldestFirst$lambda$0 = ContactDao_Impl.getAllOldestFirst$lambda$0(_sql, (SQLiteConnection) obj);
                return allOldestFirst$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAllOldestFirst$lambda$0(String $_sql, SQLiteConnection _connection) {
        Integer _tmpSerialNo;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfPhoneNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone_number");
            int _columnIndexOfDisplayName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "display_name");
            int _columnIndexOfIsCustomName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_custom_name");
            int _columnIndexOfSerialNo = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "serial_no");
            int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at");
            List _result = new ArrayList();
            while (_stmt.step()) {
                long _tmpId = _stmt.getLong(_columnIndexOfId);
                String _tmpPhoneNumber = _stmt.getText(_columnIndexOfPhoneNumber);
                String _tmpDisplayName = _stmt.getText(_columnIndexOfDisplayName);
                int _tmp = (int) _stmt.getLong(_columnIndexOfIsCustomName);
                boolean _tmpIsCustomName = _tmp != 0;
                if (_stmt.isNull(_columnIndexOfSerialNo)) {
                    _tmpSerialNo = null;
                } else {
                    Integer _tmpSerialNo2 = Integer.valueOf((int) _stmt.getLong(_columnIndexOfSerialNo));
                    _tmpSerialNo = _tmpSerialNo2;
                }
                long _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
                ContactEntity _item = new ContactEntity(_tmpId, _tmpPhoneNumber, _tmpDisplayName, _tmpIsCustomName, _tmpSerialNo, _tmpCreatedAt);
                _result.add(_item);
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public List<ContactEntity> getByIds(final List<Long> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        StringBuilder _stringBuilder = new StringBuilder();
        _stringBuilder.append("SELECT * FROM contacts WHERE id IN (");
        int _inputSize = ids.size();
        StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
        _stringBuilder.append(")");
        final String _sql = _stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(_sql, "toString(...)");
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List byIds$lambda$0;
                byIds$lambda$0 = ContactDao_Impl.getByIds$lambda$0(_sql, ids, (SQLiteConnection) obj);
                return byIds$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getByIds$lambda$0(String $_sql, List $ids, SQLiteConnection _connection) {
        Integer _tmpSerialNo;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        int _argIndex = 1;
        try {
            Iterator it = $ids.iterator();
            while (it.hasNext()) {
                long _item = ((Number) it.next()).longValue();
                _stmt.mo118bindLong(_argIndex, _item);
                _argIndex++;
            }
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfPhoneNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone_number");
            int _columnIndexOfDisplayName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "display_name");
            int _columnIndexOfIsCustomName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_custom_name");
            int _columnIndexOfSerialNo = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "serial_no");
            int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at");
            List _result = new ArrayList();
            while (_stmt.step()) {
                long _tmpId = _stmt.getLong(_columnIndexOfId);
                String _tmpPhoneNumber = _stmt.getText(_columnIndexOfPhoneNumber);
                String _tmpDisplayName = _stmt.getText(_columnIndexOfDisplayName);
                int _tmp = (int) _stmt.getLong(_columnIndexOfIsCustomName);
                boolean _tmpIsCustomName = _tmp != 0;
                if (_stmt.isNull(_columnIndexOfSerialNo)) {
                    _tmpSerialNo = null;
                } else {
                    Integer _tmpSerialNo2 = Integer.valueOf((int) _stmt.getLong(_columnIndexOfSerialNo));
                    _tmpSerialNo = _tmpSerialNo2;
                }
                long _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
                ContactEntity _item_1 = new ContactEntity(_tmpId, _tmpPhoneNumber, _tmpDisplayName, _tmpIsCustomName, _tmpSerialNo, _tmpCreatedAt);
                _result.add(_item_1);
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.mymedical.phonediary.data.ContactDao
    public int deleteById(final long id) {
        final String _sql = "DELETE FROM contacts WHERE id = ?";
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.mymedical.phonediary.data.ContactDao_Impl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int deleteById$lambda$0;
                deleteById$lambda$0 = ContactDao_Impl.deleteById$lambda$0(_sql, id, (SQLiteConnection) obj);
                return Integer.valueOf(deleteById$lambda$0);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deleteById$lambda$0(String $_sql, long $id, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo118bindLong(1, $id);
            _stmt.step();
            return SQLiteConnectionUtil.getTotalChangedRows(_connection);
        } finally {
            _stmt.close();
        }
    }

    /* compiled from: ContactDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mymedical/phonediary/data/ContactDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }
    }
}
