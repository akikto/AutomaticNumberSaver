package com.mymedical.phonediary.data;

import androidx.room.InvalidationTracker;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* compiled from: AppDatabase_Impl.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0016J\"\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u00120\u0010H\u0014J\u0016\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u00110\u0014H\u0016J*\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00122\u001a\u0010\u0018\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0011\u0012\u0004\u0012\u00020\u00150\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mymedical/phonediary/data/AppDatabase_Impl;", "Lcom/mymedical/phonediary/data/AppDatabase;", "<init>", "()V", "_contactDao", "Lkotlin/Lazy;", "Lcom/mymedical/phonediary/data/ContactDao;", "_settingsDao", "Lcom/mymedical/phonediary/data/SettingsDao;", "createOpenDelegate", "Landroidx/room/RoomOpenDelegate;", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "clearAllTables", "", "getRequiredTypeConverterClasses", "", "Lkotlin/reflect/KClass;", "", "getRequiredAutoMigrationSpecClasses", "", "Landroidx/room/migration/AutoMigrationSpec;", "createAutoMigrations", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "contactDao", "settingsDao", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AppDatabase_Impl extends AppDatabase {
    private final Lazy<ContactDao> _contactDao = LazyKt.lazy(new Function0() { // from class: com.mymedical.phonediary.data.AppDatabase_Impl$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ContactDao_Impl _contactDao$lambda$0;
            _contactDao$lambda$0 = AppDatabase_Impl._contactDao$lambda$0(AppDatabase_Impl.this);
            return _contactDao$lambda$0;
        }
    });
    private final Lazy<SettingsDao> _settingsDao = LazyKt.lazy(new Function0() { // from class: com.mymedical.phonediary.data.AppDatabase_Impl$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SettingsDao_Impl _settingsDao$lambda$0;
            _settingsDao$lambda$0 = AppDatabase_Impl._settingsDao$lambda$0(AppDatabase_Impl.this);
            return _settingsDao$lambda$0;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContactDao_Impl _contactDao$lambda$0(AppDatabase_Impl this$0) {
        return new ContactDao_Impl(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SettingsDao_Impl _settingsDao$lambda$0(AppDatabase_Impl this$0) {
        return new SettingsDao_Impl(this$0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.room.RoomDatabase
    public RoomOpenDelegate createOpenDelegate() {
        RoomOpenDelegate _openDelegate = new RoomOpenDelegate() { // from class: com.mymedical.phonediary.data.AppDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(1, "d0e5fce4c8ec1848524e09c250f830e0", "a2f6371242431714e870af00b5585567");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `contacts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `phone_number` TEXT NOT NULL, `display_name` TEXT NOT NULL, `is_custom_name` INTEGER NOT NULL, `serial_no` INTEGER, `created_at` INTEGER NOT NULL)");
                SQLite.execSQL(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_contacts_phone_number` ON `contacts` (`phone_number`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `settings` (`id` INTEGER NOT NULL, `next_serial` INTEGER NOT NULL, `last_call_log_checkpoint` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd0e5fce4c8ec1848524e09c250f830e0')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `contacts`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `settings`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onCreate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onOpen(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                AppDatabase_Impl.this.internalInitInvalidationTracker(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPreMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                DBUtil.dropFtsSyncTriggers(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPostMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public RoomOpenDelegate.ValidationResult onValidateSchema(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                Map _columnsContacts = new LinkedHashMap();
                _columnsContacts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsContacts.put("phone_number", new TableInfo.Column("phone_number", "TEXT", true, 0, null, 1));
                _columnsContacts.put("display_name", new TableInfo.Column("display_name", "TEXT", true, 0, null, 1));
                _columnsContacts.put("is_custom_name", new TableInfo.Column("is_custom_name", "INTEGER", true, 0, null, 1));
                _columnsContacts.put("serial_no", new TableInfo.Column("serial_no", "INTEGER", false, 0, null, 1));
                _columnsContacts.put("created_at", new TableInfo.Column("created_at", "INTEGER", true, 0, null, 1));
                Set _foreignKeysContacts = new LinkedHashSet();
                Set _indicesContacts = new LinkedHashSet();
                _indicesContacts.add(new TableInfo.Index("index_contacts_phone_number", true, CollectionsKt.listOf("phone_number"), CollectionsKt.listOf("ASC")));
                TableInfo _infoContacts = new TableInfo("contacts", _columnsContacts, _foreignKeysContacts, _indicesContacts);
                TableInfo _existingContacts = TableInfo.INSTANCE.read(connection, "contacts");
                if (!_infoContacts.equals(_existingContacts)) {
                    return new RoomOpenDelegate.ValidationResult(false, "contacts(com.mymedical.phonediary.data.ContactEntity).\n Expected:\n" + _infoContacts + "\n Found:\n" + _existingContacts);
                }
                Map _columnsSettings = new LinkedHashMap();
                _columnsSettings.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsSettings.put("next_serial", new TableInfo.Column("next_serial", "INTEGER", true, 0, null, 1));
                _columnsSettings.put("last_call_log_checkpoint", new TableInfo.Column("last_call_log_checkpoint", "INTEGER", true, 0, null, 1));
                Set _foreignKeysSettings = new LinkedHashSet();
                Set _indicesSettings = new LinkedHashSet();
                TableInfo _infoSettings = new TableInfo("settings", _columnsSettings, _foreignKeysSettings, _indicesSettings);
                TableInfo _existingSettings = TableInfo.INSTANCE.read(connection, "settings");
                if (!_infoSettings.equals(_existingSettings)) {
                    return new RoomOpenDelegate.ValidationResult(false, "settings(com.mymedical.phonediary.data.SettingsEntity).\n Expected:\n" + _infoSettings + "\n Found:\n" + _existingSettings);
                }
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
        };
        return _openDelegate;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        Map _shadowTablesMap = new LinkedHashMap();
        Map _viewTables = new LinkedHashMap();
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "contacts", "settings");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "contacts", "settings");
    }

    @Override // androidx.room.RoomDatabase
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        Map _typeConvertersMap = new LinkedHashMap();
        _typeConvertersMap.put(Reflection.getOrCreateKotlinClass(ContactDao.class), ContactDao_Impl.INSTANCE.getRequiredConverters());
        _typeConvertersMap.put(Reflection.getOrCreateKotlinClass(SettingsDao.class), SettingsDao_Impl.INSTANCE.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<KClass<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecClasses() {
        Set _autoMigrationSpecsSet = new LinkedHashSet();
        return _autoMigrationSpecsSet;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> createAutoMigrations(Map<KClass<? extends AutoMigrationSpec>, ? extends AutoMigrationSpec> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        List _autoMigrations = new ArrayList();
        return _autoMigrations;
    }

    @Override // com.mymedical.phonediary.data.AppDatabase
    public ContactDao contactDao() {
        return this._contactDao.getValue();
    }

    @Override // com.mymedical.phonediary.data.AppDatabase
    public SettingsDao settingsDao() {
        return this._settingsDao.getValue();
    }
}
