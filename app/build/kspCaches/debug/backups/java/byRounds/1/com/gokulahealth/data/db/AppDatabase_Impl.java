package com.gokulahealth.data.db;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile CattleDao _cattleDao;

  private volatile MilkDao _milkDao;

  private volatile VaccineDao _vaccineDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `cattle` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ear_tag_id` TEXT NOT NULL, `name` TEXT NOT NULL, `breed` TEXT NOT NULL, `dob` INTEGER NOT NULL, `weight_kg` REAL NOT NULL, `photo_path` TEXT, `last_heat_date` INTEGER, `last_calving_date` INTEGER, `purchase_date` INTEGER, `created_at` INTEGER NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_cattle_ear_tag_id` ON `cattle` (`ear_tag_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `milk_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `cattle_id` INTEGER NOT NULL, `date` INTEGER NOT NULL, `morning_liters` REAL NOT NULL, `evening_liters` REAL NOT NULL, `total_liters` REAL NOT NULL, FOREIGN KEY(`cattle_id`) REFERENCES `cattle`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_milk_entries_cattle_id_date` ON `milk_entries` (`cattle_id`, `date`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `vaccines` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `cattle_id` INTEGER NOT NULL, `vaccine_name` TEXT NOT NULL, `last_given_date` INTEGER NOT NULL, `next_due_date` INTEGER NOT NULL, `is_completed` INTEGER NOT NULL, `notes` TEXT NOT NULL, `alarm_request_code` INTEGER NOT NULL, FOREIGN KEY(`cattle_id`) REFERENCES `cattle`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_vaccines_cattle_id` ON `vaccines` (`cattle_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '459adeef093fdf257c11ac5fb7ecff65')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `cattle`");
        db.execSQL("DROP TABLE IF EXISTS `milk_entries`");
        db.execSQL("DROP TABLE IF EXISTS `vaccines`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsCattle = new HashMap<String, TableInfo.Column>(11);
        _columnsCattle.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCattle.put("ear_tag_id", new TableInfo.Column("ear_tag_id", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCattle.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCattle.put("breed", new TableInfo.Column("breed", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCattle.put("dob", new TableInfo.Column("dob", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCattle.put("weight_kg", new TableInfo.Column("weight_kg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCattle.put("photo_path", new TableInfo.Column("photo_path", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCattle.put("last_heat_date", new TableInfo.Column("last_heat_date", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCattle.put("last_calving_date", new TableInfo.Column("last_calving_date", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCattle.put("purchase_date", new TableInfo.Column("purchase_date", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCattle.put("created_at", new TableInfo.Column("created_at", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCattle = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCattle = new HashSet<TableInfo.Index>(1);
        _indicesCattle.add(new TableInfo.Index("index_cattle_ear_tag_id", true, Arrays.asList("ear_tag_id"), Arrays.asList("ASC")));
        final TableInfo _infoCattle = new TableInfo("cattle", _columnsCattle, _foreignKeysCattle, _indicesCattle);
        final TableInfo _existingCattle = TableInfo.read(db, "cattle");
        if (!_infoCattle.equals(_existingCattle)) {
          return new RoomOpenHelper.ValidationResult(false, "cattle(com.gokulahealth.data.entity.CattleEntity).\n"
                  + " Expected:\n" + _infoCattle + "\n"
                  + " Found:\n" + _existingCattle);
        }
        final HashMap<String, TableInfo.Column> _columnsMilkEntries = new HashMap<String, TableInfo.Column>(6);
        _columnsMilkEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMilkEntries.put("cattle_id", new TableInfo.Column("cattle_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMilkEntries.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMilkEntries.put("morning_liters", new TableInfo.Column("morning_liters", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMilkEntries.put("evening_liters", new TableInfo.Column("evening_liters", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMilkEntries.put("total_liters", new TableInfo.Column("total_liters", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMilkEntries = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysMilkEntries.add(new TableInfo.ForeignKey("cattle", "CASCADE", "NO ACTION", Arrays.asList("cattle_id"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesMilkEntries = new HashSet<TableInfo.Index>(1);
        _indicesMilkEntries.add(new TableInfo.Index("index_milk_entries_cattle_id_date", true, Arrays.asList("cattle_id", "date"), Arrays.asList("ASC", "ASC")));
        final TableInfo _infoMilkEntries = new TableInfo("milk_entries", _columnsMilkEntries, _foreignKeysMilkEntries, _indicesMilkEntries);
        final TableInfo _existingMilkEntries = TableInfo.read(db, "milk_entries");
        if (!_infoMilkEntries.equals(_existingMilkEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "milk_entries(com.gokulahealth.data.entity.MilkEntryEntity).\n"
                  + " Expected:\n" + _infoMilkEntries + "\n"
                  + " Found:\n" + _existingMilkEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsVaccines = new HashMap<String, TableInfo.Column>(8);
        _columnsVaccines.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVaccines.put("cattle_id", new TableInfo.Column("cattle_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVaccines.put("vaccine_name", new TableInfo.Column("vaccine_name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVaccines.put("last_given_date", new TableInfo.Column("last_given_date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVaccines.put("next_due_date", new TableInfo.Column("next_due_date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVaccines.put("is_completed", new TableInfo.Column("is_completed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVaccines.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVaccines.put("alarm_request_code", new TableInfo.Column("alarm_request_code", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysVaccines = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysVaccines.add(new TableInfo.ForeignKey("cattle", "CASCADE", "NO ACTION", Arrays.asList("cattle_id"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesVaccines = new HashSet<TableInfo.Index>(1);
        _indicesVaccines.add(new TableInfo.Index("index_vaccines_cattle_id", false, Arrays.asList("cattle_id"), Arrays.asList("ASC")));
        final TableInfo _infoVaccines = new TableInfo("vaccines", _columnsVaccines, _foreignKeysVaccines, _indicesVaccines);
        final TableInfo _existingVaccines = TableInfo.read(db, "vaccines");
        if (!_infoVaccines.equals(_existingVaccines)) {
          return new RoomOpenHelper.ValidationResult(false, "vaccines(com.gokulahealth.data.entity.VaccineEntity).\n"
                  + " Expected:\n" + _infoVaccines + "\n"
                  + " Found:\n" + _existingVaccines);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "459adeef093fdf257c11ac5fb7ecff65", "76b4be9a22a6f9697db2aef939ed8f25");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "cattle","milk_entries","vaccines");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `cattle`");
      _db.execSQL("DELETE FROM `milk_entries`");
      _db.execSQL("DELETE FROM `vaccines`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(CattleDao.class, CattleDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MilkDao.class, MilkDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(VaccineDao.class, VaccineDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public CattleDao cattleDao() {
    if (_cattleDao != null) {
      return _cattleDao;
    } else {
      synchronized(this) {
        if(_cattleDao == null) {
          _cattleDao = new CattleDao_Impl(this);
        }
        return _cattleDao;
      }
    }
  }

  @Override
  public MilkDao milkDao() {
    if (_milkDao != null) {
      return _milkDao;
    } else {
      synchronized(this) {
        if(_milkDao == null) {
          _milkDao = new MilkDao_Impl(this);
        }
        return _milkDao;
      }
    }
  }

  @Override
  public VaccineDao vaccineDao() {
    if (_vaccineDao != null) {
      return _vaccineDao;
    } else {
      synchronized(this) {
        if(_vaccineDao == null) {
          _vaccineDao = new VaccineDao_Impl(this);
        }
        return _vaccineDao;
      }
    }
  }
}
