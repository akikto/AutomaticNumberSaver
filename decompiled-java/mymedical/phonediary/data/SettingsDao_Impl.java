package com.mymedical.phonediary.data;

import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* compiled from: SettingsDao_Impl.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mymedical/phonediary/data/SettingsDao_Impl;", "Lcom/mymedical/phonediary/data/SettingsDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "get", "Lcom/mymedical/phonediary/data/SettingsEntity;", "setNextSerial", "", "value", "", "setCheckpoint", "", "Companion", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SettingsDao_Impl implements SettingsDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RoomDatabase __db;

    public SettingsDao_Impl(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
    }

    @Override // com.mymedical.phonediary.data.SettingsDao
    public SettingsEntity get() {
        final String _sql = "SELECT * FROM settings WHERE id = 1";
        return (SettingsEntity) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.mymedical.phonediary.data.SettingsDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SettingsEntity settingsEntity;
                settingsEntity = SettingsDao_Impl.get$lambda$0(_sql, (SQLiteConnection) obj);
                return settingsEntity;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SettingsEntity get$lambda$0(String $_sql, SQLiteConnection _connection) {
        SettingsEntity _result;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
            int _columnIndexOfNextSerial = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "next_serial");
            int _columnIndexOfLastCallLogCheckpoint = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "last_call_log_checkpoint");
            if (_stmt.step()) {
                int _tmpId = (int) _stmt.getLong(_columnIndexOfId);
                int _tmpNextSerial = (int) _stmt.getLong(_columnIndexOfNextSerial);
                long _tmpLastCallLogCheckpoint = _stmt.getLong(_columnIndexOfLastCallLogCheckpoint);
                _result = new SettingsEntity(_tmpId, _tmpNextSerial, _tmpLastCallLogCheckpoint);
            } else {
                _result = null;
            }
            return _result;
        } finally {
            _stmt.close();
        }
    }

    @Override // com.mymedical.phonediary.data.SettingsDao
    public void setNextSerial(final int value) {
        final String _sql = "UPDATE settings SET next_serial = ? WHERE id = 1";
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.mymedical.phonediary.data.SettingsDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit nextSerial$lambda$0;
                nextSerial$lambda$0 = SettingsDao_Impl.setNextSerial$lambda$0(_sql, value, (SQLiteConnection) obj);
                return nextSerial$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setNextSerial$lambda$0(String $_sql, int $value, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo118bindLong(1, $value);
            _stmt.step();
            _stmt.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            _stmt.close();
            throw th;
        }
    }

    @Override // com.mymedical.phonediary.data.SettingsDao
    public void setCheckpoint(final long value) {
        final String _sql = "UPDATE settings SET last_call_log_checkpoint = ? WHERE id = 1";
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.mymedical.phonediary.data.SettingsDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit checkpoint$lambda$0;
                checkpoint$lambda$0 = SettingsDao_Impl.setCheckpoint$lambda$0(_sql, value, (SQLiteConnection) obj);
                return checkpoint$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setCheckpoint$lambda$0(String $_sql, long $value, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement _stmt = _connection.prepare($_sql);
        try {
            _stmt.mo118bindLong(1, $value);
            _stmt.step();
            _stmt.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            _stmt.close();
            throw th;
        }
    }

    /* compiled from: SettingsDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mymedical/phonediary/data/SettingsDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
