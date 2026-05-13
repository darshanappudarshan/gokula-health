package com.gokulahealth.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.gokulahealth.data.entity.VaccineEntity;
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
public final class VaccineDao_Impl implements VaccineDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<VaccineEntity> __insertionAdapterOfVaccineEntity;

  private final EntityDeletionOrUpdateAdapter<VaccineEntity> __deletionAdapterOfVaccineEntity;

  private final EntityDeletionOrUpdateAdapter<VaccineEntity> __updateAdapterOfVaccineEntity;

  public VaccineDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVaccineEntity = new EntityInsertionAdapter<VaccineEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `vaccines` (`id`,`cattle_id`,`vaccine_name`,`last_given_date`,`next_due_date`,`is_completed`,`notes`,`alarm_request_code`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VaccineEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getCattleId());
        statement.bindString(3, entity.getVaccineName());
        statement.bindLong(4, entity.getLastGivenDate());
        statement.bindLong(5, entity.getNextDueDate());
        final int _tmp = entity.isCompleted() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindString(7, entity.getNotes());
        statement.bindLong(8, entity.getAlarmRequestCode());
      }
    };
    this.__deletionAdapterOfVaccineEntity = new EntityDeletionOrUpdateAdapter<VaccineEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `vaccines` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VaccineEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfVaccineEntity = new EntityDeletionOrUpdateAdapter<VaccineEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `vaccines` SET `id` = ?,`cattle_id` = ?,`vaccine_name` = ?,`last_given_date` = ?,`next_due_date` = ?,`is_completed` = ?,`notes` = ?,`alarm_request_code` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VaccineEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getCattleId());
        statement.bindString(3, entity.getVaccineName());
        statement.bindLong(4, entity.getLastGivenDate());
        statement.bindLong(5, entity.getNextDueDate());
        final int _tmp = entity.isCompleted() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindString(7, entity.getNotes());
        statement.bindLong(8, entity.getAlarmRequestCode());
        statement.bindLong(9, entity.getId());
      }
    };
  }

  @Override
  public Object insertVaccine(final VaccineEntity vaccine,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfVaccineEntity.insertAndReturnId(vaccine);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteVaccine(final VaccineEntity vaccine,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfVaccineEntity.handle(vaccine);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateVaccine(final VaccineEntity vaccine,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfVaccineEntity.handle(vaccine);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<VaccineEntity>> getAllVaccines() {
    final String _sql = "SELECT * FROM vaccines ORDER BY next_due_date ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"vaccines"}, new Callable<List<VaccineEntity>>() {
      @Override
      @NonNull
      public List<VaccineEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCattleId = CursorUtil.getColumnIndexOrThrow(_cursor, "cattle_id");
          final int _cursorIndexOfVaccineName = CursorUtil.getColumnIndexOrThrow(_cursor, "vaccine_name");
          final int _cursorIndexOfLastGivenDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_given_date");
          final int _cursorIndexOfNextDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "next_due_date");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfAlarmRequestCode = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_request_code");
          final List<VaccineEntity> _result = new ArrayList<VaccineEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VaccineEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCattleId;
            _tmpCattleId = _cursor.getInt(_cursorIndexOfCattleId);
            final String _tmpVaccineName;
            _tmpVaccineName = _cursor.getString(_cursorIndexOfVaccineName);
            final long _tmpLastGivenDate;
            _tmpLastGivenDate = _cursor.getLong(_cursorIndexOfLastGivenDate);
            final long _tmpNextDueDate;
            _tmpNextDueDate = _cursor.getLong(_cursorIndexOfNextDueDate);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpAlarmRequestCode;
            _tmpAlarmRequestCode = _cursor.getInt(_cursorIndexOfAlarmRequestCode);
            _item = new VaccineEntity(_tmpId,_tmpCattleId,_tmpVaccineName,_tmpLastGivenDate,_tmpNextDueDate,_tmpIsCompleted,_tmpNotes,_tmpAlarmRequestCode);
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
  public Flow<List<VaccineEntity>> getVaccinesForCattle(final int cattleId) {
    final String _sql = "SELECT * FROM vaccines WHERE cattle_id = ? ORDER BY next_due_date ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cattleId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"vaccines"}, new Callable<List<VaccineEntity>>() {
      @Override
      @NonNull
      public List<VaccineEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCattleId = CursorUtil.getColumnIndexOrThrow(_cursor, "cattle_id");
          final int _cursorIndexOfVaccineName = CursorUtil.getColumnIndexOrThrow(_cursor, "vaccine_name");
          final int _cursorIndexOfLastGivenDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_given_date");
          final int _cursorIndexOfNextDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "next_due_date");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfAlarmRequestCode = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_request_code");
          final List<VaccineEntity> _result = new ArrayList<VaccineEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VaccineEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCattleId;
            _tmpCattleId = _cursor.getInt(_cursorIndexOfCattleId);
            final String _tmpVaccineName;
            _tmpVaccineName = _cursor.getString(_cursorIndexOfVaccineName);
            final long _tmpLastGivenDate;
            _tmpLastGivenDate = _cursor.getLong(_cursorIndexOfLastGivenDate);
            final long _tmpNextDueDate;
            _tmpNextDueDate = _cursor.getLong(_cursorIndexOfNextDueDate);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpAlarmRequestCode;
            _tmpAlarmRequestCode = _cursor.getInt(_cursorIndexOfAlarmRequestCode);
            _item = new VaccineEntity(_tmpId,_tmpCattleId,_tmpVaccineName,_tmpLastGivenDate,_tmpNextDueDate,_tmpIsCompleted,_tmpNotes,_tmpAlarmRequestCode);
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
  public Flow<VaccineEntity> getNextUpcomingVaccine(final long today) {
    final String _sql = "\n"
            + "        SELECT * FROM vaccines \n"
            + "        WHERE is_completed = 0 \n"
            + "        AND next_due_date >= ? \n"
            + "        ORDER BY next_due_date ASC \n"
            + "        LIMIT 1\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, today);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"vaccines"}, new Callable<VaccineEntity>() {
      @Override
      @Nullable
      public VaccineEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCattleId = CursorUtil.getColumnIndexOrThrow(_cursor, "cattle_id");
          final int _cursorIndexOfVaccineName = CursorUtil.getColumnIndexOrThrow(_cursor, "vaccine_name");
          final int _cursorIndexOfLastGivenDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_given_date");
          final int _cursorIndexOfNextDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "next_due_date");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfAlarmRequestCode = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_request_code");
          final VaccineEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCattleId;
            _tmpCattleId = _cursor.getInt(_cursorIndexOfCattleId);
            final String _tmpVaccineName;
            _tmpVaccineName = _cursor.getString(_cursorIndexOfVaccineName);
            final long _tmpLastGivenDate;
            _tmpLastGivenDate = _cursor.getLong(_cursorIndexOfLastGivenDate);
            final long _tmpNextDueDate;
            _tmpNextDueDate = _cursor.getLong(_cursorIndexOfNextDueDate);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpAlarmRequestCode;
            _tmpAlarmRequestCode = _cursor.getInt(_cursorIndexOfAlarmRequestCode);
            _result = new VaccineEntity(_tmpId,_tmpCattleId,_tmpVaccineName,_tmpLastGivenDate,_tmpNextDueDate,_tmpIsCompleted,_tmpNotes,_tmpAlarmRequestCode);
          } else {
            _result = null;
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
  public Flow<List<VaccineEntity>> getOverdueVaccines(final long today) {
    final String _sql = "\n"
            + "        SELECT * FROM vaccines \n"
            + "        WHERE is_completed = 0 \n"
            + "        AND next_due_date < ?\n"
            + "        ORDER BY next_due_date ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, today);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"vaccines"}, new Callable<List<VaccineEntity>>() {
      @Override
      @NonNull
      public List<VaccineEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCattleId = CursorUtil.getColumnIndexOrThrow(_cursor, "cattle_id");
          final int _cursorIndexOfVaccineName = CursorUtil.getColumnIndexOrThrow(_cursor, "vaccine_name");
          final int _cursorIndexOfLastGivenDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_given_date");
          final int _cursorIndexOfNextDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "next_due_date");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfAlarmRequestCode = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_request_code");
          final List<VaccineEntity> _result = new ArrayList<VaccineEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VaccineEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCattleId;
            _tmpCattleId = _cursor.getInt(_cursorIndexOfCattleId);
            final String _tmpVaccineName;
            _tmpVaccineName = _cursor.getString(_cursorIndexOfVaccineName);
            final long _tmpLastGivenDate;
            _tmpLastGivenDate = _cursor.getLong(_cursorIndexOfLastGivenDate);
            final long _tmpNextDueDate;
            _tmpNextDueDate = _cursor.getLong(_cursorIndexOfNextDueDate);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpAlarmRequestCode;
            _tmpAlarmRequestCode = _cursor.getInt(_cursorIndexOfAlarmRequestCode);
            _item = new VaccineEntity(_tmpId,_tmpCattleId,_tmpVaccineName,_tmpLastGivenDate,_tmpNextDueDate,_tmpIsCompleted,_tmpNotes,_tmpAlarmRequestCode);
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
  public Flow<List<VaccineEntity>> getUpcomingVaccines(final long today) {
    final String _sql = "\n"
            + "        SELECT * FROM vaccines \n"
            + "        WHERE is_completed = 0 \n"
            + "        AND next_due_date >= ? \n"
            + "        ORDER BY next_due_date ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, today);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"vaccines"}, new Callable<List<VaccineEntity>>() {
      @Override
      @NonNull
      public List<VaccineEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCattleId = CursorUtil.getColumnIndexOrThrow(_cursor, "cattle_id");
          final int _cursorIndexOfVaccineName = CursorUtil.getColumnIndexOrThrow(_cursor, "vaccine_name");
          final int _cursorIndexOfLastGivenDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_given_date");
          final int _cursorIndexOfNextDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "next_due_date");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfAlarmRequestCode = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_request_code");
          final List<VaccineEntity> _result = new ArrayList<VaccineEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VaccineEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCattleId;
            _tmpCattleId = _cursor.getInt(_cursorIndexOfCattleId);
            final String _tmpVaccineName;
            _tmpVaccineName = _cursor.getString(_cursorIndexOfVaccineName);
            final long _tmpLastGivenDate;
            _tmpLastGivenDate = _cursor.getLong(_cursorIndexOfLastGivenDate);
            final long _tmpNextDueDate;
            _tmpNextDueDate = _cursor.getLong(_cursorIndexOfNextDueDate);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpAlarmRequestCode;
            _tmpAlarmRequestCode = _cursor.getInt(_cursorIndexOfAlarmRequestCode);
            _item = new VaccineEntity(_tmpId,_tmpCattleId,_tmpVaccineName,_tmpLastGivenDate,_tmpNextDueDate,_tmpIsCompleted,_tmpNotes,_tmpAlarmRequestCode);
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
  public Object getVaccineById(final int id,
      final Continuation<? super VaccineEntity> $completion) {
    final String _sql = "SELECT * FROM vaccines WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<VaccineEntity>() {
      @Override
      @Nullable
      public VaccineEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCattleId = CursorUtil.getColumnIndexOrThrow(_cursor, "cattle_id");
          final int _cursorIndexOfVaccineName = CursorUtil.getColumnIndexOrThrow(_cursor, "vaccine_name");
          final int _cursorIndexOfLastGivenDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_given_date");
          final int _cursorIndexOfNextDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "next_due_date");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfAlarmRequestCode = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_request_code");
          final VaccineEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCattleId;
            _tmpCattleId = _cursor.getInt(_cursorIndexOfCattleId);
            final String _tmpVaccineName;
            _tmpVaccineName = _cursor.getString(_cursorIndexOfVaccineName);
            final long _tmpLastGivenDate;
            _tmpLastGivenDate = _cursor.getLong(_cursorIndexOfLastGivenDate);
            final long _tmpNextDueDate;
            _tmpNextDueDate = _cursor.getLong(_cursorIndexOfNextDueDate);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpAlarmRequestCode;
            _tmpAlarmRequestCode = _cursor.getInt(_cursorIndexOfAlarmRequestCode);
            _result = new VaccineEntity(_tmpId,_tmpCattleId,_tmpVaccineName,_tmpLastGivenDate,_tmpNextDueDate,_tmpIsCompleted,_tmpNotes,_tmpAlarmRequestCode);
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
  public Flow<Integer> getCompletedVaccineCount(final int cattleId, final long startDate,
      final long endDate) {
    final String _sql = "\n"
            + "        SELECT COUNT(*) FROM vaccines \n"
            + "        WHERE cattle_id = ? \n"
            + "        AND is_completed = 1 \n"
            + "        AND next_due_date BETWEEN ? AND ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cattleId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, startDate);
    _argIndex = 3;
    _statement.bindLong(_argIndex, endDate);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"vaccines"}, new Callable<Integer>() {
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
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<Integer> getTotalVaccineCount(final int cattleId, final long startDate,
      final long endDate) {
    final String _sql = "\n"
            + "        SELECT COUNT(*) FROM vaccines \n"
            + "        WHERE cattle_id = ? \n"
            + "        AND next_due_date BETWEEN ? AND ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cattleId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, startDate);
    _argIndex = 3;
    _statement.bindLong(_argIndex, endDate);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"vaccines"}, new Callable<Integer>() {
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
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
