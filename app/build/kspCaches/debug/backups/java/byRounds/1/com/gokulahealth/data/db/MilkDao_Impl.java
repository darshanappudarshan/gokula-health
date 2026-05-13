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
import com.gokulahealth.data.entity.MilkEntryEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Float;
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
public final class MilkDao_Impl implements MilkDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MilkEntryEntity> __insertionAdapterOfMilkEntryEntity;

  private final EntityDeletionOrUpdateAdapter<MilkEntryEntity> __deletionAdapterOfMilkEntryEntity;

  private final EntityDeletionOrUpdateAdapter<MilkEntryEntity> __updateAdapterOfMilkEntryEntity;

  public MilkDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMilkEntryEntity = new EntityInsertionAdapter<MilkEntryEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `milk_entries` (`id`,`cattle_id`,`date`,`morning_liters`,`evening_liters`,`total_liters`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MilkEntryEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getCattleId());
        statement.bindLong(3, entity.getDate());
        statement.bindDouble(4, entity.getMorningLiters());
        statement.bindDouble(5, entity.getEveningLiters());
        statement.bindDouble(6, entity.getTotalLiters());
      }
    };
    this.__deletionAdapterOfMilkEntryEntity = new EntityDeletionOrUpdateAdapter<MilkEntryEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `milk_entries` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MilkEntryEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfMilkEntryEntity = new EntityDeletionOrUpdateAdapter<MilkEntryEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `milk_entries` SET `id` = ?,`cattle_id` = ?,`date` = ?,`morning_liters` = ?,`evening_liters` = ?,`total_liters` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MilkEntryEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getCattleId());
        statement.bindLong(3, entity.getDate());
        statement.bindDouble(4, entity.getMorningLiters());
        statement.bindDouble(5, entity.getEveningLiters());
        statement.bindDouble(6, entity.getTotalLiters());
        statement.bindLong(7, entity.getId());
      }
    };
  }

  @Override
  public Object insertEntry(final MilkEntryEntity entry,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfMilkEntryEntity.insertAndReturnId(entry);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteEntry(final MilkEntryEntity entry,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfMilkEntryEntity.handle(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateEntry(final MilkEntryEntity entry,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfMilkEntryEntity.handle(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<MilkEntryEntity>> getEntriesForCattle(final int cattleId) {
    final String _sql = "SELECT * FROM milk_entries WHERE cattle_id = ? ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cattleId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"milk_entries"}, new Callable<List<MilkEntryEntity>>() {
      @Override
      @NonNull
      public List<MilkEntryEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCattleId = CursorUtil.getColumnIndexOrThrow(_cursor, "cattle_id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfMorningLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "morning_liters");
          final int _cursorIndexOfEveningLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "evening_liters");
          final int _cursorIndexOfTotalLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "total_liters");
          final List<MilkEntryEntity> _result = new ArrayList<MilkEntryEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MilkEntryEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCattleId;
            _tmpCattleId = _cursor.getInt(_cursorIndexOfCattleId);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            final float _tmpMorningLiters;
            _tmpMorningLiters = _cursor.getFloat(_cursorIndexOfMorningLiters);
            final float _tmpEveningLiters;
            _tmpEveningLiters = _cursor.getFloat(_cursorIndexOfEveningLiters);
            final float _tmpTotalLiters;
            _tmpTotalLiters = _cursor.getFloat(_cursorIndexOfTotalLiters);
            _item = new MilkEntryEntity(_tmpId,_tmpCattleId,_tmpDate,_tmpMorningLiters,_tmpEveningLiters,_tmpTotalLiters);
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
  public Flow<List<MilkEntryEntity>> getEntriesForRange(final int cattleId, final long startDate,
      final long endDate) {
    final String _sql = "\n"
            + "        SELECT * FROM milk_entries \n"
            + "        WHERE cattle_id = ? \n"
            + "        AND date BETWEEN ? AND ? \n"
            + "        ORDER BY date ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cattleId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, startDate);
    _argIndex = 3;
    _statement.bindLong(_argIndex, endDate);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"milk_entries"}, new Callable<List<MilkEntryEntity>>() {
      @Override
      @NonNull
      public List<MilkEntryEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCattleId = CursorUtil.getColumnIndexOrThrow(_cursor, "cattle_id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfMorningLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "morning_liters");
          final int _cursorIndexOfEveningLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "evening_liters");
          final int _cursorIndexOfTotalLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "total_liters");
          final List<MilkEntryEntity> _result = new ArrayList<MilkEntryEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MilkEntryEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCattleId;
            _tmpCattleId = _cursor.getInt(_cursorIndexOfCattleId);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            final float _tmpMorningLiters;
            _tmpMorningLiters = _cursor.getFloat(_cursorIndexOfMorningLiters);
            final float _tmpEveningLiters;
            _tmpEveningLiters = _cursor.getFloat(_cursorIndexOfEveningLiters);
            final float _tmpTotalLiters;
            _tmpTotalLiters = _cursor.getFloat(_cursorIndexOfTotalLiters);
            _item = new MilkEntryEntity(_tmpId,_tmpCattleId,_tmpDate,_tmpMorningLiters,_tmpEveningLiters,_tmpTotalLiters);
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
  public Flow<Float> getTotalYieldForDate(final long date) {
    final String _sql = "SELECT COALESCE(SUM(total_liters), 0) FROM milk_entries WHERE date = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, date);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"milk_entries"}, new Callable<Float>() {
      @Override
      @NonNull
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final float _tmp;
            _tmp = _cursor.getFloat(0);
            _result = _tmp;
          } else {
            _result = 0f;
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
  public Flow<Float> getYesterdayTotalYield(final long yesterday) {
    final String _sql = "\n"
            + "        SELECT COALESCE(SUM(total_liters), 0) FROM milk_entries \n"
            + "        WHERE date = ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, yesterday);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"milk_entries"}, new Callable<Float>() {
      @Override
      @NonNull
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final float _tmp;
            _tmp = _cursor.getFloat(0);
            _result = _tmp;
          } else {
            _result = 0f;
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
  public Flow<Float> getMonthlyAverage(final int cattleId, final long startDate,
      final long endDate) {
    final String _sql = "\n"
            + "        SELECT COALESCE(AVG(total_liters), 0) FROM milk_entries \n"
            + "        WHERE cattle_id = ? \n"
            + "        AND date BETWEEN ? AND ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cattleId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, startDate);
    _argIndex = 3;
    _statement.bindLong(_argIndex, endDate);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"milk_entries"}, new Callable<Float>() {
      @Override
      @NonNull
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final float _tmp;
            _tmp = _cursor.getFloat(0);
            _result = _tmp;
          } else {
            _result = 0f;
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
  public Flow<Float> getMonthlyTotal(final int cattleId, final long startDate, final long endDate) {
    final String _sql = "\n"
            + "        SELECT COALESCE(SUM(total_liters), 0) FROM milk_entries \n"
            + "        WHERE cattle_id = ? \n"
            + "        AND date BETWEEN ? AND ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cattleId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, startDate);
    _argIndex = 3;
    _statement.bindLong(_argIndex, endDate);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"milk_entries"}, new Callable<Float>() {
      @Override
      @NonNull
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final float _tmp;
            _tmp = _cursor.getFloat(0);
            _result = _tmp;
          } else {
            _result = 0f;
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
  public Object getEntryForDate(final int cattleId, final long date,
      final Continuation<? super MilkEntryEntity> $completion) {
    final String _sql = "SELECT * FROM milk_entries WHERE cattle_id = ? AND date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cattleId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, date);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<MilkEntryEntity>() {
      @Override
      @Nullable
      public MilkEntryEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCattleId = CursorUtil.getColumnIndexOrThrow(_cursor, "cattle_id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfMorningLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "morning_liters");
          final int _cursorIndexOfEveningLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "evening_liters");
          final int _cursorIndexOfTotalLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "total_liters");
          final MilkEntryEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCattleId;
            _tmpCattleId = _cursor.getInt(_cursorIndexOfCattleId);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            final float _tmpMorningLiters;
            _tmpMorningLiters = _cursor.getFloat(_cursorIndexOfMorningLiters);
            final float _tmpEveningLiters;
            _tmpEveningLiters = _cursor.getFloat(_cursorIndexOfEveningLiters);
            final float _tmpTotalLiters;
            _tmpTotalLiters = _cursor.getFloat(_cursorIndexOfTotalLiters);
            _result = new MilkEntryEntity(_tmpId,_tmpCattleId,_tmpDate,_tmpMorningLiters,_tmpEveningLiters,_tmpTotalLiters);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
