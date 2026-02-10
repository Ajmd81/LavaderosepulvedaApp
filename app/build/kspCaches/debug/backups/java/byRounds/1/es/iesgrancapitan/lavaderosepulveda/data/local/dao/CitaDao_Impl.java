package es.iesgrancapitan.lavaderosepulveda.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CitaDao_Impl implements CitaDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CitaEntity> __insertionAdapterOfCitaEntity;

  private final EntityDeletionOrUpdateAdapter<CitaEntity> __deletionAdapterOfCitaEntity;

  private final EntityDeletionOrUpdateAdapter<CitaEntity> __updateAdapterOfCitaEntity;

  private final SharedSQLiteStatement __preparedStmtOfEliminarTodasLasCitas;

  private final SharedSQLiteStatement __preparedStmtOfMarcarComoSincronizada;

  public CitaDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCitaEntity = new EntityInsertionAdapter<CitaEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `citas` (`id`,`clienteNombre`,`clienteTelefono`,`clienteEmail`,`vehiculoMatricula`,`vehiculoMarca`,`vehiculoModelo`,`tipoLavadoId`,`tipoLavado`,`precioEstimado`,`fechaHora`,`estado`,`observaciones`,`duracionEstimadaMinutos`,`fechaCreacion`,`syncedWithServer`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CitaEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getClienteNombre());
        statement.bindString(3, entity.getClienteTelefono());
        if (entity.getClienteEmail() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getClienteEmail());
        }
        statement.bindString(5, entity.getVehiculoMatricula());
        if (entity.getVehiculoMarca() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getVehiculoMarca());
        }
        if (entity.getVehiculoModelo() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getVehiculoModelo());
        }
        statement.bindString(8, entity.getTipoLavadoId());
        statement.bindString(9, entity.getTipoLavado());
        statement.bindDouble(10, entity.getPrecioEstimado());
        statement.bindString(11, entity.getFechaHora());
        statement.bindString(12, entity.getEstado());
        if (entity.getObservaciones() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getObservaciones());
        }
        statement.bindLong(14, entity.getDuracionEstimadaMinutos());
        statement.bindString(15, entity.getFechaCreacion());
        final int _tmp = entity.getSyncedWithServer() ? 1 : 0;
        statement.bindLong(16, _tmp);
      }
    };
    this.__deletionAdapterOfCitaEntity = new EntityDeletionOrUpdateAdapter<CitaEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `citas` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CitaEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfCitaEntity = new EntityDeletionOrUpdateAdapter<CitaEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `citas` SET `id` = ?,`clienteNombre` = ?,`clienteTelefono` = ?,`clienteEmail` = ?,`vehiculoMatricula` = ?,`vehiculoMarca` = ?,`vehiculoModelo` = ?,`tipoLavadoId` = ?,`tipoLavado` = ?,`precioEstimado` = ?,`fechaHora` = ?,`estado` = ?,`observaciones` = ?,`duracionEstimadaMinutos` = ?,`fechaCreacion` = ?,`syncedWithServer` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CitaEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getClienteNombre());
        statement.bindString(3, entity.getClienteTelefono());
        if (entity.getClienteEmail() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getClienteEmail());
        }
        statement.bindString(5, entity.getVehiculoMatricula());
        if (entity.getVehiculoMarca() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getVehiculoMarca());
        }
        if (entity.getVehiculoModelo() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getVehiculoModelo());
        }
        statement.bindString(8, entity.getTipoLavadoId());
        statement.bindString(9, entity.getTipoLavado());
        statement.bindDouble(10, entity.getPrecioEstimado());
        statement.bindString(11, entity.getFechaHora());
        statement.bindString(12, entity.getEstado());
        if (entity.getObservaciones() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getObservaciones());
        }
        statement.bindLong(14, entity.getDuracionEstimadaMinutos());
        statement.bindString(15, entity.getFechaCreacion());
        final int _tmp = entity.getSyncedWithServer() ? 1 : 0;
        statement.bindLong(16, _tmp);
        statement.bindLong(17, entity.getId());
      }
    };
    this.__preparedStmtOfEliminarTodasLasCitas = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM citas";
        return _query;
      }
    };
    this.__preparedStmtOfMarcarComoSincronizada = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE citas SET syncedWithServer = 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertarCita(final CitaEntity cita, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfCitaEntity.insertAndReturnId(cita);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertarCitas(final List<CitaEntity> citas,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCitaEntity.insert(citas);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object eliminarCita(final CitaEntity cita, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCitaEntity.handle(cita);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object actualizarCita(final CitaEntity cita,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCitaEntity.handle(cita);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object eliminarTodasLasCitas(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfEliminarTodasLasCitas.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfEliminarTodasLasCitas.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object marcarComoSincronizada(final long id,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarcarComoSincronizada.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfMarcarComoSincronizada.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CitaEntity>> obtenerTodasLasCitas() {
    final String _sql = "SELECT * FROM citas ORDER BY fechaHora DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"citas"}, new Callable<List<CitaEntity>>() {
      @Override
      @NonNull
      public List<CitaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfClienteNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteNombre");
          final int _cursorIndexOfClienteTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteTelefono");
          final int _cursorIndexOfClienteEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteEmail");
          final int _cursorIndexOfVehiculoMatricula = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMatricula");
          final int _cursorIndexOfVehiculoMarca = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMarca");
          final int _cursorIndexOfVehiculoModelo = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoModelo");
          final int _cursorIndexOfTipoLavadoId = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavadoId");
          final int _cursorIndexOfTipoLavado = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavado");
          final int _cursorIndexOfPrecioEstimado = CursorUtil.getColumnIndexOrThrow(_cursor, "precioEstimado");
          final int _cursorIndexOfFechaHora = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaHora");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfObservaciones = CursorUtil.getColumnIndexOrThrow(_cursor, "observaciones");
          final int _cursorIndexOfDuracionEstimadaMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracionEstimadaMinutos");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfSyncedWithServer = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedWithServer");
          final List<CitaEntity> _result = new ArrayList<CitaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CitaEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpClienteNombre;
            _tmpClienteNombre = _cursor.getString(_cursorIndexOfClienteNombre);
            final String _tmpClienteTelefono;
            _tmpClienteTelefono = _cursor.getString(_cursorIndexOfClienteTelefono);
            final String _tmpClienteEmail;
            if (_cursor.isNull(_cursorIndexOfClienteEmail)) {
              _tmpClienteEmail = null;
            } else {
              _tmpClienteEmail = _cursor.getString(_cursorIndexOfClienteEmail);
            }
            final String _tmpVehiculoMatricula;
            _tmpVehiculoMatricula = _cursor.getString(_cursorIndexOfVehiculoMatricula);
            final String _tmpVehiculoMarca;
            if (_cursor.isNull(_cursorIndexOfVehiculoMarca)) {
              _tmpVehiculoMarca = null;
            } else {
              _tmpVehiculoMarca = _cursor.getString(_cursorIndexOfVehiculoMarca);
            }
            final String _tmpVehiculoModelo;
            if (_cursor.isNull(_cursorIndexOfVehiculoModelo)) {
              _tmpVehiculoModelo = null;
            } else {
              _tmpVehiculoModelo = _cursor.getString(_cursorIndexOfVehiculoModelo);
            }
            final String _tmpTipoLavadoId;
            _tmpTipoLavadoId = _cursor.getString(_cursorIndexOfTipoLavadoId);
            final String _tmpTipoLavado;
            _tmpTipoLavado = _cursor.getString(_cursorIndexOfTipoLavado);
            final double _tmpPrecioEstimado;
            _tmpPrecioEstimado = _cursor.getDouble(_cursorIndexOfPrecioEstimado);
            final String _tmpFechaHora;
            _tmpFechaHora = _cursor.getString(_cursorIndexOfFechaHora);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpObservaciones;
            if (_cursor.isNull(_cursorIndexOfObservaciones)) {
              _tmpObservaciones = null;
            } else {
              _tmpObservaciones = _cursor.getString(_cursorIndexOfObservaciones);
            }
            final int _tmpDuracionEstimadaMinutos;
            _tmpDuracionEstimadaMinutos = _cursor.getInt(_cursorIndexOfDuracionEstimadaMinutos);
            final String _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getString(_cursorIndexOfFechaCreacion);
            final boolean _tmpSyncedWithServer;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSyncedWithServer);
            _tmpSyncedWithServer = _tmp != 0;
            _item = new CitaEntity(_tmpId,_tmpClienteNombre,_tmpClienteTelefono,_tmpClienteEmail,_tmpVehiculoMatricula,_tmpVehiculoMarca,_tmpVehiculoModelo,_tmpTipoLavadoId,_tmpTipoLavado,_tmpPrecioEstimado,_tmpFechaHora,_tmpEstado,_tmpObservaciones,_tmpDuracionEstimadaMinutos,_tmpFechaCreacion,_tmpSyncedWithServer);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<CitaEntity>> obtenerCitasPorTelefono(final String telefono) {
    final String _sql = "SELECT * FROM citas WHERE clienteTelefono = ? ORDER BY fechaHora DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, telefono);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"citas"}, new Callable<List<CitaEntity>>() {
      @Override
      @NonNull
      public List<CitaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfClienteNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteNombre");
          final int _cursorIndexOfClienteTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteTelefono");
          final int _cursorIndexOfClienteEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteEmail");
          final int _cursorIndexOfVehiculoMatricula = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMatricula");
          final int _cursorIndexOfVehiculoMarca = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMarca");
          final int _cursorIndexOfVehiculoModelo = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoModelo");
          final int _cursorIndexOfTipoLavadoId = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavadoId");
          final int _cursorIndexOfTipoLavado = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavado");
          final int _cursorIndexOfPrecioEstimado = CursorUtil.getColumnIndexOrThrow(_cursor, "precioEstimado");
          final int _cursorIndexOfFechaHora = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaHora");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfObservaciones = CursorUtil.getColumnIndexOrThrow(_cursor, "observaciones");
          final int _cursorIndexOfDuracionEstimadaMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracionEstimadaMinutos");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfSyncedWithServer = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedWithServer");
          final List<CitaEntity> _result = new ArrayList<CitaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CitaEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpClienteNombre;
            _tmpClienteNombre = _cursor.getString(_cursorIndexOfClienteNombre);
            final String _tmpClienteTelefono;
            _tmpClienteTelefono = _cursor.getString(_cursorIndexOfClienteTelefono);
            final String _tmpClienteEmail;
            if (_cursor.isNull(_cursorIndexOfClienteEmail)) {
              _tmpClienteEmail = null;
            } else {
              _tmpClienteEmail = _cursor.getString(_cursorIndexOfClienteEmail);
            }
            final String _tmpVehiculoMatricula;
            _tmpVehiculoMatricula = _cursor.getString(_cursorIndexOfVehiculoMatricula);
            final String _tmpVehiculoMarca;
            if (_cursor.isNull(_cursorIndexOfVehiculoMarca)) {
              _tmpVehiculoMarca = null;
            } else {
              _tmpVehiculoMarca = _cursor.getString(_cursorIndexOfVehiculoMarca);
            }
            final String _tmpVehiculoModelo;
            if (_cursor.isNull(_cursorIndexOfVehiculoModelo)) {
              _tmpVehiculoModelo = null;
            } else {
              _tmpVehiculoModelo = _cursor.getString(_cursorIndexOfVehiculoModelo);
            }
            final String _tmpTipoLavadoId;
            _tmpTipoLavadoId = _cursor.getString(_cursorIndexOfTipoLavadoId);
            final String _tmpTipoLavado;
            _tmpTipoLavado = _cursor.getString(_cursorIndexOfTipoLavado);
            final double _tmpPrecioEstimado;
            _tmpPrecioEstimado = _cursor.getDouble(_cursorIndexOfPrecioEstimado);
            final String _tmpFechaHora;
            _tmpFechaHora = _cursor.getString(_cursorIndexOfFechaHora);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpObservaciones;
            if (_cursor.isNull(_cursorIndexOfObservaciones)) {
              _tmpObservaciones = null;
            } else {
              _tmpObservaciones = _cursor.getString(_cursorIndexOfObservaciones);
            }
            final int _tmpDuracionEstimadaMinutos;
            _tmpDuracionEstimadaMinutos = _cursor.getInt(_cursorIndexOfDuracionEstimadaMinutos);
            final String _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getString(_cursorIndexOfFechaCreacion);
            final boolean _tmpSyncedWithServer;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSyncedWithServer);
            _tmpSyncedWithServer = _tmp != 0;
            _item = new CitaEntity(_tmpId,_tmpClienteNombre,_tmpClienteTelefono,_tmpClienteEmail,_tmpVehiculoMatricula,_tmpVehiculoMarca,_tmpVehiculoModelo,_tmpTipoLavadoId,_tmpTipoLavado,_tmpPrecioEstimado,_tmpFechaHora,_tmpEstado,_tmpObservaciones,_tmpDuracionEstimadaMinutos,_tmpFechaCreacion,_tmpSyncedWithServer);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object obtenerCitaPorId(final long id,
      final Continuation<? super CitaEntity> $completion) {
    final String _sql = "SELECT * FROM citas WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CitaEntity>() {
      @Override
      @Nullable
      public CitaEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfClienteNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteNombre");
          final int _cursorIndexOfClienteTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteTelefono");
          final int _cursorIndexOfClienteEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteEmail");
          final int _cursorIndexOfVehiculoMatricula = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMatricula");
          final int _cursorIndexOfVehiculoMarca = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMarca");
          final int _cursorIndexOfVehiculoModelo = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoModelo");
          final int _cursorIndexOfTipoLavadoId = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavadoId");
          final int _cursorIndexOfTipoLavado = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavado");
          final int _cursorIndexOfPrecioEstimado = CursorUtil.getColumnIndexOrThrow(_cursor, "precioEstimado");
          final int _cursorIndexOfFechaHora = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaHora");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfObservaciones = CursorUtil.getColumnIndexOrThrow(_cursor, "observaciones");
          final int _cursorIndexOfDuracionEstimadaMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracionEstimadaMinutos");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfSyncedWithServer = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedWithServer");
          final CitaEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpClienteNombre;
            _tmpClienteNombre = _cursor.getString(_cursorIndexOfClienteNombre);
            final String _tmpClienteTelefono;
            _tmpClienteTelefono = _cursor.getString(_cursorIndexOfClienteTelefono);
            final String _tmpClienteEmail;
            if (_cursor.isNull(_cursorIndexOfClienteEmail)) {
              _tmpClienteEmail = null;
            } else {
              _tmpClienteEmail = _cursor.getString(_cursorIndexOfClienteEmail);
            }
            final String _tmpVehiculoMatricula;
            _tmpVehiculoMatricula = _cursor.getString(_cursorIndexOfVehiculoMatricula);
            final String _tmpVehiculoMarca;
            if (_cursor.isNull(_cursorIndexOfVehiculoMarca)) {
              _tmpVehiculoMarca = null;
            } else {
              _tmpVehiculoMarca = _cursor.getString(_cursorIndexOfVehiculoMarca);
            }
            final String _tmpVehiculoModelo;
            if (_cursor.isNull(_cursorIndexOfVehiculoModelo)) {
              _tmpVehiculoModelo = null;
            } else {
              _tmpVehiculoModelo = _cursor.getString(_cursorIndexOfVehiculoModelo);
            }
            final String _tmpTipoLavadoId;
            _tmpTipoLavadoId = _cursor.getString(_cursorIndexOfTipoLavadoId);
            final String _tmpTipoLavado;
            _tmpTipoLavado = _cursor.getString(_cursorIndexOfTipoLavado);
            final double _tmpPrecioEstimado;
            _tmpPrecioEstimado = _cursor.getDouble(_cursorIndexOfPrecioEstimado);
            final String _tmpFechaHora;
            _tmpFechaHora = _cursor.getString(_cursorIndexOfFechaHora);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpObservaciones;
            if (_cursor.isNull(_cursorIndexOfObservaciones)) {
              _tmpObservaciones = null;
            } else {
              _tmpObservaciones = _cursor.getString(_cursorIndexOfObservaciones);
            }
            final int _tmpDuracionEstimadaMinutos;
            _tmpDuracionEstimadaMinutos = _cursor.getInt(_cursorIndexOfDuracionEstimadaMinutos);
            final String _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getString(_cursorIndexOfFechaCreacion);
            final boolean _tmpSyncedWithServer;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSyncedWithServer);
            _tmpSyncedWithServer = _tmp != 0;
            _result = new CitaEntity(_tmpId,_tmpClienteNombre,_tmpClienteTelefono,_tmpClienteEmail,_tmpVehiculoMatricula,_tmpVehiculoMarca,_tmpVehiculoModelo,_tmpTipoLavadoId,_tmpTipoLavado,_tmpPrecioEstimado,_tmpFechaHora,_tmpEstado,_tmpObservaciones,_tmpDuracionEstimadaMinutos,_tmpFechaCreacion,_tmpSyncedWithServer);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CitaEntity>> obtenerCitasFuturas(final String fechaActual) {
    final String _sql = "SELECT * FROM citas WHERE fechaHora >= ? ORDER BY fechaHora ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, fechaActual);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"citas"}, new Callable<List<CitaEntity>>() {
      @Override
      @NonNull
      public List<CitaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfClienteNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteNombre");
          final int _cursorIndexOfClienteTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteTelefono");
          final int _cursorIndexOfClienteEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteEmail");
          final int _cursorIndexOfVehiculoMatricula = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMatricula");
          final int _cursorIndexOfVehiculoMarca = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMarca");
          final int _cursorIndexOfVehiculoModelo = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoModelo");
          final int _cursorIndexOfTipoLavadoId = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavadoId");
          final int _cursorIndexOfTipoLavado = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavado");
          final int _cursorIndexOfPrecioEstimado = CursorUtil.getColumnIndexOrThrow(_cursor, "precioEstimado");
          final int _cursorIndexOfFechaHora = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaHora");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfObservaciones = CursorUtil.getColumnIndexOrThrow(_cursor, "observaciones");
          final int _cursorIndexOfDuracionEstimadaMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracionEstimadaMinutos");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfSyncedWithServer = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedWithServer");
          final List<CitaEntity> _result = new ArrayList<CitaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CitaEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpClienteNombre;
            _tmpClienteNombre = _cursor.getString(_cursorIndexOfClienteNombre);
            final String _tmpClienteTelefono;
            _tmpClienteTelefono = _cursor.getString(_cursorIndexOfClienteTelefono);
            final String _tmpClienteEmail;
            if (_cursor.isNull(_cursorIndexOfClienteEmail)) {
              _tmpClienteEmail = null;
            } else {
              _tmpClienteEmail = _cursor.getString(_cursorIndexOfClienteEmail);
            }
            final String _tmpVehiculoMatricula;
            _tmpVehiculoMatricula = _cursor.getString(_cursorIndexOfVehiculoMatricula);
            final String _tmpVehiculoMarca;
            if (_cursor.isNull(_cursorIndexOfVehiculoMarca)) {
              _tmpVehiculoMarca = null;
            } else {
              _tmpVehiculoMarca = _cursor.getString(_cursorIndexOfVehiculoMarca);
            }
            final String _tmpVehiculoModelo;
            if (_cursor.isNull(_cursorIndexOfVehiculoModelo)) {
              _tmpVehiculoModelo = null;
            } else {
              _tmpVehiculoModelo = _cursor.getString(_cursorIndexOfVehiculoModelo);
            }
            final String _tmpTipoLavadoId;
            _tmpTipoLavadoId = _cursor.getString(_cursorIndexOfTipoLavadoId);
            final String _tmpTipoLavado;
            _tmpTipoLavado = _cursor.getString(_cursorIndexOfTipoLavado);
            final double _tmpPrecioEstimado;
            _tmpPrecioEstimado = _cursor.getDouble(_cursorIndexOfPrecioEstimado);
            final String _tmpFechaHora;
            _tmpFechaHora = _cursor.getString(_cursorIndexOfFechaHora);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpObservaciones;
            if (_cursor.isNull(_cursorIndexOfObservaciones)) {
              _tmpObservaciones = null;
            } else {
              _tmpObservaciones = _cursor.getString(_cursorIndexOfObservaciones);
            }
            final int _tmpDuracionEstimadaMinutos;
            _tmpDuracionEstimadaMinutos = _cursor.getInt(_cursorIndexOfDuracionEstimadaMinutos);
            final String _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getString(_cursorIndexOfFechaCreacion);
            final boolean _tmpSyncedWithServer;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSyncedWithServer);
            _tmpSyncedWithServer = _tmp != 0;
            _item = new CitaEntity(_tmpId,_tmpClienteNombre,_tmpClienteTelefono,_tmpClienteEmail,_tmpVehiculoMatricula,_tmpVehiculoMarca,_tmpVehiculoModelo,_tmpTipoLavadoId,_tmpTipoLavado,_tmpPrecioEstimado,_tmpFechaHora,_tmpEstado,_tmpObservaciones,_tmpDuracionEstimadaMinutos,_tmpFechaCreacion,_tmpSyncedWithServer);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<CitaEntity>> obtenerHistorialCitas(final String fechaActual) {
    final String _sql = "SELECT * FROM citas WHERE fechaHora < ? ORDER BY fechaHora DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, fechaActual);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"citas"}, new Callable<List<CitaEntity>>() {
      @Override
      @NonNull
      public List<CitaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfClienteNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteNombre");
          final int _cursorIndexOfClienteTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteTelefono");
          final int _cursorIndexOfClienteEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteEmail");
          final int _cursorIndexOfVehiculoMatricula = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMatricula");
          final int _cursorIndexOfVehiculoMarca = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMarca");
          final int _cursorIndexOfVehiculoModelo = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoModelo");
          final int _cursorIndexOfTipoLavadoId = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavadoId");
          final int _cursorIndexOfTipoLavado = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavado");
          final int _cursorIndexOfPrecioEstimado = CursorUtil.getColumnIndexOrThrow(_cursor, "precioEstimado");
          final int _cursorIndexOfFechaHora = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaHora");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfObservaciones = CursorUtil.getColumnIndexOrThrow(_cursor, "observaciones");
          final int _cursorIndexOfDuracionEstimadaMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracionEstimadaMinutos");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfSyncedWithServer = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedWithServer");
          final List<CitaEntity> _result = new ArrayList<CitaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CitaEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpClienteNombre;
            _tmpClienteNombre = _cursor.getString(_cursorIndexOfClienteNombre);
            final String _tmpClienteTelefono;
            _tmpClienteTelefono = _cursor.getString(_cursorIndexOfClienteTelefono);
            final String _tmpClienteEmail;
            if (_cursor.isNull(_cursorIndexOfClienteEmail)) {
              _tmpClienteEmail = null;
            } else {
              _tmpClienteEmail = _cursor.getString(_cursorIndexOfClienteEmail);
            }
            final String _tmpVehiculoMatricula;
            _tmpVehiculoMatricula = _cursor.getString(_cursorIndexOfVehiculoMatricula);
            final String _tmpVehiculoMarca;
            if (_cursor.isNull(_cursorIndexOfVehiculoMarca)) {
              _tmpVehiculoMarca = null;
            } else {
              _tmpVehiculoMarca = _cursor.getString(_cursorIndexOfVehiculoMarca);
            }
            final String _tmpVehiculoModelo;
            if (_cursor.isNull(_cursorIndexOfVehiculoModelo)) {
              _tmpVehiculoModelo = null;
            } else {
              _tmpVehiculoModelo = _cursor.getString(_cursorIndexOfVehiculoModelo);
            }
            final String _tmpTipoLavadoId;
            _tmpTipoLavadoId = _cursor.getString(_cursorIndexOfTipoLavadoId);
            final String _tmpTipoLavado;
            _tmpTipoLavado = _cursor.getString(_cursorIndexOfTipoLavado);
            final double _tmpPrecioEstimado;
            _tmpPrecioEstimado = _cursor.getDouble(_cursorIndexOfPrecioEstimado);
            final String _tmpFechaHora;
            _tmpFechaHora = _cursor.getString(_cursorIndexOfFechaHora);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpObservaciones;
            if (_cursor.isNull(_cursorIndexOfObservaciones)) {
              _tmpObservaciones = null;
            } else {
              _tmpObservaciones = _cursor.getString(_cursorIndexOfObservaciones);
            }
            final int _tmpDuracionEstimadaMinutos;
            _tmpDuracionEstimadaMinutos = _cursor.getInt(_cursorIndexOfDuracionEstimadaMinutos);
            final String _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getString(_cursorIndexOfFechaCreacion);
            final boolean _tmpSyncedWithServer;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSyncedWithServer);
            _tmpSyncedWithServer = _tmp != 0;
            _item = new CitaEntity(_tmpId,_tmpClienteNombre,_tmpClienteTelefono,_tmpClienteEmail,_tmpVehiculoMatricula,_tmpVehiculoMarca,_tmpVehiculoModelo,_tmpTipoLavadoId,_tmpTipoLavado,_tmpPrecioEstimado,_tmpFechaHora,_tmpEstado,_tmpObservaciones,_tmpDuracionEstimadaMinutos,_tmpFechaCreacion,_tmpSyncedWithServer);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<CitaEntity>> obtenerCitasPorEstado(final String estado) {
    final String _sql = "SELECT * FROM citas WHERE estado = ? ORDER BY fechaHora DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, estado);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"citas"}, new Callable<List<CitaEntity>>() {
      @Override
      @NonNull
      public List<CitaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfClienteNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteNombre");
          final int _cursorIndexOfClienteTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteTelefono");
          final int _cursorIndexOfClienteEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteEmail");
          final int _cursorIndexOfVehiculoMatricula = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMatricula");
          final int _cursorIndexOfVehiculoMarca = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMarca");
          final int _cursorIndexOfVehiculoModelo = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoModelo");
          final int _cursorIndexOfTipoLavadoId = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavadoId");
          final int _cursorIndexOfTipoLavado = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavado");
          final int _cursorIndexOfPrecioEstimado = CursorUtil.getColumnIndexOrThrow(_cursor, "precioEstimado");
          final int _cursorIndexOfFechaHora = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaHora");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfObservaciones = CursorUtil.getColumnIndexOrThrow(_cursor, "observaciones");
          final int _cursorIndexOfDuracionEstimadaMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracionEstimadaMinutos");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfSyncedWithServer = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedWithServer");
          final List<CitaEntity> _result = new ArrayList<CitaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CitaEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpClienteNombre;
            _tmpClienteNombre = _cursor.getString(_cursorIndexOfClienteNombre);
            final String _tmpClienteTelefono;
            _tmpClienteTelefono = _cursor.getString(_cursorIndexOfClienteTelefono);
            final String _tmpClienteEmail;
            if (_cursor.isNull(_cursorIndexOfClienteEmail)) {
              _tmpClienteEmail = null;
            } else {
              _tmpClienteEmail = _cursor.getString(_cursorIndexOfClienteEmail);
            }
            final String _tmpVehiculoMatricula;
            _tmpVehiculoMatricula = _cursor.getString(_cursorIndexOfVehiculoMatricula);
            final String _tmpVehiculoMarca;
            if (_cursor.isNull(_cursorIndexOfVehiculoMarca)) {
              _tmpVehiculoMarca = null;
            } else {
              _tmpVehiculoMarca = _cursor.getString(_cursorIndexOfVehiculoMarca);
            }
            final String _tmpVehiculoModelo;
            if (_cursor.isNull(_cursorIndexOfVehiculoModelo)) {
              _tmpVehiculoModelo = null;
            } else {
              _tmpVehiculoModelo = _cursor.getString(_cursorIndexOfVehiculoModelo);
            }
            final String _tmpTipoLavadoId;
            _tmpTipoLavadoId = _cursor.getString(_cursorIndexOfTipoLavadoId);
            final String _tmpTipoLavado;
            _tmpTipoLavado = _cursor.getString(_cursorIndexOfTipoLavado);
            final double _tmpPrecioEstimado;
            _tmpPrecioEstimado = _cursor.getDouble(_cursorIndexOfPrecioEstimado);
            final String _tmpFechaHora;
            _tmpFechaHora = _cursor.getString(_cursorIndexOfFechaHora);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpObservaciones;
            if (_cursor.isNull(_cursorIndexOfObservaciones)) {
              _tmpObservaciones = null;
            } else {
              _tmpObservaciones = _cursor.getString(_cursorIndexOfObservaciones);
            }
            final int _tmpDuracionEstimadaMinutos;
            _tmpDuracionEstimadaMinutos = _cursor.getInt(_cursorIndexOfDuracionEstimadaMinutos);
            final String _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getString(_cursorIndexOfFechaCreacion);
            final boolean _tmpSyncedWithServer;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSyncedWithServer);
            _tmpSyncedWithServer = _tmp != 0;
            _item = new CitaEntity(_tmpId,_tmpClienteNombre,_tmpClienteTelefono,_tmpClienteEmail,_tmpVehiculoMatricula,_tmpVehiculoMarca,_tmpVehiculoModelo,_tmpTipoLavadoId,_tmpTipoLavado,_tmpPrecioEstimado,_tmpFechaHora,_tmpEstado,_tmpObservaciones,_tmpDuracionEstimadaMinutos,_tmpFechaCreacion,_tmpSyncedWithServer);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object contarCitasPorEstado(final String estado,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM citas WHERE estado = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, estado);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object obtenerCitasNoSincronizadas(
      final Continuation<? super List<CitaEntity>> $completion) {
    final String _sql = "SELECT * FROM citas WHERE syncedWithServer = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CitaEntity>>() {
      @Override
      @NonNull
      public List<CitaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfClienteNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteNombre");
          final int _cursorIndexOfClienteTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteTelefono");
          final int _cursorIndexOfClienteEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteEmail");
          final int _cursorIndexOfVehiculoMatricula = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMatricula");
          final int _cursorIndexOfVehiculoMarca = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoMarca");
          final int _cursorIndexOfVehiculoModelo = CursorUtil.getColumnIndexOrThrow(_cursor, "vehiculoModelo");
          final int _cursorIndexOfTipoLavadoId = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavadoId");
          final int _cursorIndexOfTipoLavado = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoLavado");
          final int _cursorIndexOfPrecioEstimado = CursorUtil.getColumnIndexOrThrow(_cursor, "precioEstimado");
          final int _cursorIndexOfFechaHora = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaHora");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfObservaciones = CursorUtil.getColumnIndexOrThrow(_cursor, "observaciones");
          final int _cursorIndexOfDuracionEstimadaMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracionEstimadaMinutos");
          final int _cursorIndexOfFechaCreacion = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaCreacion");
          final int _cursorIndexOfSyncedWithServer = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedWithServer");
          final List<CitaEntity> _result = new ArrayList<CitaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CitaEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpClienteNombre;
            _tmpClienteNombre = _cursor.getString(_cursorIndexOfClienteNombre);
            final String _tmpClienteTelefono;
            _tmpClienteTelefono = _cursor.getString(_cursorIndexOfClienteTelefono);
            final String _tmpClienteEmail;
            if (_cursor.isNull(_cursorIndexOfClienteEmail)) {
              _tmpClienteEmail = null;
            } else {
              _tmpClienteEmail = _cursor.getString(_cursorIndexOfClienteEmail);
            }
            final String _tmpVehiculoMatricula;
            _tmpVehiculoMatricula = _cursor.getString(_cursorIndexOfVehiculoMatricula);
            final String _tmpVehiculoMarca;
            if (_cursor.isNull(_cursorIndexOfVehiculoMarca)) {
              _tmpVehiculoMarca = null;
            } else {
              _tmpVehiculoMarca = _cursor.getString(_cursorIndexOfVehiculoMarca);
            }
            final String _tmpVehiculoModelo;
            if (_cursor.isNull(_cursorIndexOfVehiculoModelo)) {
              _tmpVehiculoModelo = null;
            } else {
              _tmpVehiculoModelo = _cursor.getString(_cursorIndexOfVehiculoModelo);
            }
            final String _tmpTipoLavadoId;
            _tmpTipoLavadoId = _cursor.getString(_cursorIndexOfTipoLavadoId);
            final String _tmpTipoLavado;
            _tmpTipoLavado = _cursor.getString(_cursorIndexOfTipoLavado);
            final double _tmpPrecioEstimado;
            _tmpPrecioEstimado = _cursor.getDouble(_cursorIndexOfPrecioEstimado);
            final String _tmpFechaHora;
            _tmpFechaHora = _cursor.getString(_cursorIndexOfFechaHora);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpObservaciones;
            if (_cursor.isNull(_cursorIndexOfObservaciones)) {
              _tmpObservaciones = null;
            } else {
              _tmpObservaciones = _cursor.getString(_cursorIndexOfObservaciones);
            }
            final int _tmpDuracionEstimadaMinutos;
            _tmpDuracionEstimadaMinutos = _cursor.getInt(_cursorIndexOfDuracionEstimadaMinutos);
            final String _tmpFechaCreacion;
            _tmpFechaCreacion = _cursor.getString(_cursorIndexOfFechaCreacion);
            final boolean _tmpSyncedWithServer;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSyncedWithServer);
            _tmpSyncedWithServer = _tmp != 0;
            _item = new CitaEntity(_tmpId,_tmpClienteNombre,_tmpClienteTelefono,_tmpClienteEmail,_tmpVehiculoMatricula,_tmpVehiculoMarca,_tmpVehiculoModelo,_tmpTipoLavadoId,_tmpTipoLavado,_tmpPrecioEstimado,_tmpFechaHora,_tmpEstado,_tmpObservaciones,_tmpDuracionEstimadaMinutos,_tmpFechaCreacion,_tmpSyncedWithServer);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
