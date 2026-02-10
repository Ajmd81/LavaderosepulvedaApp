package es.iesgrancapitan.lavaderosepulveda.data.local;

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
import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao;
import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class LavaderoDatabase_Impl extends LavaderoDatabase {
  private volatile CitaDao _citaDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `citas` (`id` INTEGER NOT NULL, `clienteNombre` TEXT NOT NULL, `clienteTelefono` TEXT NOT NULL, `clienteEmail` TEXT, `vehiculoMatricula` TEXT NOT NULL, `vehiculoMarca` TEXT, `vehiculoModelo` TEXT, `tipoLavadoId` TEXT NOT NULL, `tipoLavado` TEXT NOT NULL, `precioEstimado` REAL NOT NULL, `fechaHora` TEXT NOT NULL, `estado` TEXT NOT NULL, `observaciones` TEXT, `duracionEstimadaMinutos` INTEGER NOT NULL, `fechaCreacion` TEXT NOT NULL, `syncedWithServer` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '604795f9129bf62f0b01cd4200d9b053')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `citas`");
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
        final HashMap<String, TableInfo.Column> _columnsCitas = new HashMap<String, TableInfo.Column>(16);
        _columnsCitas.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("clienteNombre", new TableInfo.Column("clienteNombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("clienteTelefono", new TableInfo.Column("clienteTelefono", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("clienteEmail", new TableInfo.Column("clienteEmail", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("vehiculoMatricula", new TableInfo.Column("vehiculoMatricula", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("vehiculoMarca", new TableInfo.Column("vehiculoMarca", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("vehiculoModelo", new TableInfo.Column("vehiculoModelo", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("tipoLavadoId", new TableInfo.Column("tipoLavadoId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("tipoLavado", new TableInfo.Column("tipoLavado", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("precioEstimado", new TableInfo.Column("precioEstimado", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("fechaHora", new TableInfo.Column("fechaHora", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("estado", new TableInfo.Column("estado", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("observaciones", new TableInfo.Column("observaciones", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("duracionEstimadaMinutos", new TableInfo.Column("duracionEstimadaMinutos", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("fechaCreacion", new TableInfo.Column("fechaCreacion", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("syncedWithServer", new TableInfo.Column("syncedWithServer", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCitas = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCitas = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCitas = new TableInfo("citas", _columnsCitas, _foreignKeysCitas, _indicesCitas);
        final TableInfo _existingCitas = TableInfo.read(db, "citas");
        if (!_infoCitas.equals(_existingCitas)) {
          return new RoomOpenHelper.ValidationResult(false, "citas(es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity).\n"
                  + " Expected:\n" + _infoCitas + "\n"
                  + " Found:\n" + _existingCitas);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "604795f9129bf62f0b01cd4200d9b053", "6b9a01053260d9ea121bfd7f3235ecac");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "citas");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `citas`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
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
    _typeConvertersMap.put(CitaDao.class, CitaDao_Impl.getRequiredConverters());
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
  public CitaDao citaDao() {
    if (_citaDao != null) {
      return _citaDao;
    } else {
      synchronized(this) {
        if(_citaDao == null) {
          _citaDao = new CitaDao_Impl(this);
        }
        return _citaDao;
      }
    }
  }
}
