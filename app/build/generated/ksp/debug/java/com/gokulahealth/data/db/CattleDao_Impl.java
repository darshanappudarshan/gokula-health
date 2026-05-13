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
import com.gokulahealth.data.entity.CattleEntity;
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
public final class CattleDao_Impl implements CattleDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CattleEntity> __insertionAdapterOfCattleEntity;

  private final EntityDeletionOrUpdateAdapter<CattleEntity> __deletionAdapterOfCattleEntity;

  private final EntityDeletionOrUpdateAdapter<CattleEntity> __updateAdapterOfCattleEntity;

  public CattleDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCattleEntity = new EntityInsertionAdapter<CattleEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `cattle` (`id`,`ear_tag_id`,`name`,`breed`,`dob`,`weight_kg`,`photo_path`,`last_heat_date`,`last_calving_date`,`purchase_date`,`created_at`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CattleEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getEarTagId());
        statement.bindString(3, entity.getName());
        statement.bindString(4, entity.getBreed());
        statement.bindLong(5, entity.getDob());
        statement.bindDouble(6, entity.getWeightKg());
        if (entity.getPhotoPath() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getPhotoPath());
        }
        if (entity.getLastHeatDate() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getLastHeatDate());
        }
        if (entity.getLastCalvingDate() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getLastCalvingDate());
        }
        if (entity.getPurchaseDate() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getPurchaseDate());
        }
        statement.bindLong(11, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfCattleEntity = new EntityDeletionOrUpdateAdapter<CattleEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `cattle` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CattleEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfCattleEntity = new EntityDeletionOrUpdateAdapter<CattleEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `cattle` SET `id` = ?,`ear_tag_id` = ?,`name` = ?,`breed` = ?,`dob` = ?,`weight_kg` = ?,`photo_path` = ?,`last_heat_date` = ?,`last_calving_date` = ?,`purchase_date` = ?,`created_at` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CattleEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getEarTagId());
        statement.bindString(3, entity.getName());
        statement.bindString(4, entity.getBreed());
        statement.bindLong(5, entity.getDob());
        statement.bindDouble(6, entity.getWeightKg());
        if (entity.getPhotoPath() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getPhotoPath());
        }
        if (entity.getLastHeatDate() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getLastHeatDate());
        }
        if (entity.getLastCalvingDate() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getLastCalvingDate());
        }
        if (entity.getPurchaseDate() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getPurchaseDate());
        }
        statement.bindLong(11, entity.getCreatedAt());
        statement.bindLong(12, entity.getId());
      }
    };
  }

  @Override
  public Object insertCattle(final CattleEntity cattle,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfCattleEntity.insertAndReturnId(cattle);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteCattle(final CattleEntity cattle,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCattleEntity.handle(cattle);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateCattle(final CattleEntity cattle,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCattleEntity.handle(cattle);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CattleEntity>> getAllCattle() {
    final String _sql = "SELECT * FROM cattle ORDER BY created_at DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cattle"}, new Callable<List<CattleEntity>>() {
      @Override
      @NonNull
      public List<CattleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEarTagId = CursorUtil.getColumnIndexOrThrow(_cursor, "ear_tag_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDob = CursorUtil.getColumnIndexOrThrow(_cursor, "dob");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weight_kg");
          final int _cursorIndexOfPhotoPath = CursorUtil.getColumnIndexOrThrow(_cursor, "photo_path");
          final int _cursorIndexOfLastHeatDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_heat_date");
          final int _cursorIndexOfLastCalvingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_calving_date");
          final int _cursorIndexOfPurchaseDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchase_date");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final List<CattleEntity> _result = new ArrayList<CattleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CattleEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEarTagId;
            _tmpEarTagId = _cursor.getString(_cursorIndexOfEarTagId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpBreed;
            _tmpBreed = _cursor.getString(_cursorIndexOfBreed);
            final long _tmpDob;
            _tmpDob = _cursor.getLong(_cursorIndexOfDob);
            final float _tmpWeightKg;
            _tmpWeightKg = _cursor.getFloat(_cursorIndexOfWeightKg);
            final String _tmpPhotoPath;
            if (_cursor.isNull(_cursorIndexOfPhotoPath)) {
              _tmpPhotoPath = null;
            } else {
              _tmpPhotoPath = _cursor.getString(_cursorIndexOfPhotoPath);
            }
            final Long _tmpLastHeatDate;
            if (_cursor.isNull(_cursorIndexOfLastHeatDate)) {
              _tmpLastHeatDate = null;
            } else {
              _tmpLastHeatDate = _cursor.getLong(_cursorIndexOfLastHeatDate);
            }
            final Long _tmpLastCalvingDate;
            if (_cursor.isNull(_cursorIndexOfLastCalvingDate)) {
              _tmpLastCalvingDate = null;
            } else {
              _tmpLastCalvingDate = _cursor.getLong(_cursorIndexOfLastCalvingDate);
            }
            final Long _tmpPurchaseDate;
            if (_cursor.isNull(_cursorIndexOfPurchaseDate)) {
              _tmpPurchaseDate = null;
            } else {
              _tmpPurchaseDate = _cursor.getLong(_cursorIndexOfPurchaseDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new CattleEntity(_tmpId,_tmpEarTagId,_tmpName,_tmpBreed,_tmpDob,_tmpWeightKg,_tmpPhotoPath,_tmpLastHeatDate,_tmpLastCalvingDate,_tmpPurchaseDate,_tmpCreatedAt);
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
  public Flow<CattleEntity> getCattleById(final int id) {
    final String _sql = "SELECT * FROM cattle WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cattle"}, new Callable<CattleEntity>() {
      @Override
      @Nullable
      public CattleEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEarTagId = CursorUtil.getColumnIndexOrThrow(_cursor, "ear_tag_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDob = CursorUtil.getColumnIndexOrThrow(_cursor, "dob");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weight_kg");
          final int _cursorIndexOfPhotoPath = CursorUtil.getColumnIndexOrThrow(_cursor, "photo_path");
          final int _cursorIndexOfLastHeatDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_heat_date");
          final int _cursorIndexOfLastCalvingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_calving_date");
          final int _cursorIndexOfPurchaseDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchase_date");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final CattleEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEarTagId;
            _tmpEarTagId = _cursor.getString(_cursorIndexOfEarTagId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpBreed;
            _tmpBreed = _cursor.getString(_cursorIndexOfBreed);
            final long _tmpDob;
            _tmpDob = _cursor.getLong(_cursorIndexOfDob);
            final float _tmpWeightKg;
            _tmpWeightKg = _cursor.getFloat(_cursorIndexOfWeightKg);
            final String _tmpPhotoPath;
            if (_cursor.isNull(_cursorIndexOfPhotoPath)) {
              _tmpPhotoPath = null;
            } else {
              _tmpPhotoPath = _cursor.getString(_cursorIndexOfPhotoPath);
            }
            final Long _tmpLastHeatDate;
            if (_cursor.isNull(_cursorIndexOfLastHeatDate)) {
              _tmpLastHeatDate = null;
            } else {
              _tmpLastHeatDate = _cursor.getLong(_cursorIndexOfLastHeatDate);
            }
            final Long _tmpLastCalvingDate;
            if (_cursor.isNull(_cursorIndexOfLastCalvingDate)) {
              _tmpLastCalvingDate = null;
            } else {
              _tmpLastCalvingDate = _cursor.getLong(_cursorIndexOfLastCalvingDate);
            }
            final Long _tmpPurchaseDate;
            if (_cursor.isNull(_cursorIndexOfPurchaseDate)) {
              _tmpPurchaseDate = null;
            } else {
              _tmpPurchaseDate = _cursor.getLong(_cursorIndexOfPurchaseDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new CattleEntity(_tmpId,_tmpEarTagId,_tmpName,_tmpBreed,_tmpDob,_tmpWeightKg,_tmpPhotoPath,_tmpLastHeatDate,_tmpLastCalvingDate,_tmpPurchaseDate,_tmpCreatedAt);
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
  public Object getCattleByIdOnce(final int id,
      final Continuation<? super CattleEntity> $completion) {
    final String _sql = "SELECT * FROM cattle WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CattleEntity>() {
      @Override
      @Nullable
      public CattleEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEarTagId = CursorUtil.getColumnIndexOrThrow(_cursor, "ear_tag_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDob = CursorUtil.getColumnIndexOrThrow(_cursor, "dob");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weight_kg");
          final int _cursorIndexOfPhotoPath = CursorUtil.getColumnIndexOrThrow(_cursor, "photo_path");
          final int _cursorIndexOfLastHeatDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_heat_date");
          final int _cursorIndexOfLastCalvingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_calving_date");
          final int _cursorIndexOfPurchaseDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchase_date");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final CattleEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEarTagId;
            _tmpEarTagId = _cursor.getString(_cursorIndexOfEarTagId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpBreed;
            _tmpBreed = _cursor.getString(_cursorIndexOfBreed);
            final long _tmpDob;
            _tmpDob = _cursor.getLong(_cursorIndexOfDob);
            final float _tmpWeightKg;
            _tmpWeightKg = _cursor.getFloat(_cursorIndexOfWeightKg);
            final String _tmpPhotoPath;
            if (_cursor.isNull(_cursorIndexOfPhotoPath)) {
              _tmpPhotoPath = null;
            } else {
              _tmpPhotoPath = _cursor.getString(_cursorIndexOfPhotoPath);
            }
            final Long _tmpLastHeatDate;
            if (_cursor.isNull(_cursorIndexOfLastHeatDate)) {
              _tmpLastHeatDate = null;
            } else {
              _tmpLastHeatDate = _cursor.getLong(_cursorIndexOfLastHeatDate);
            }
            final Long _tmpLastCalvingDate;
            if (_cursor.isNull(_cursorIndexOfLastCalvingDate)) {
              _tmpLastCalvingDate = null;
            } else {
              _tmpLastCalvingDate = _cursor.getLong(_cursorIndexOfLastCalvingDate);
            }
            final Long _tmpPurchaseDate;
            if (_cursor.isNull(_cursorIndexOfPurchaseDate)) {
              _tmpPurchaseDate = null;
            } else {
              _tmpPurchaseDate = _cursor.getLong(_cursorIndexOfPurchaseDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new CattleEntity(_tmpId,_tmpEarTagId,_tmpName,_tmpBreed,_tmpDob,_tmpWeightKg,_tmpPhotoPath,_tmpLastHeatDate,_tmpLastCalvingDate,_tmpPurchaseDate,_tmpCreatedAt);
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
  public Flow<Integer> getCattleCount() {
    final String _sql = "SELECT COUNT(*) FROM cattle";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cattle"}, new Callable<Integer>() {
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
  public Object getCattleByEarTag(final String earTagId,
      final Continuation<? super CattleEntity> $completion) {
    final String _sql = "SELECT * FROM cattle WHERE ear_tag_id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, earTagId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CattleEntity>() {
      @Override
      @Nullable
      public CattleEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEarTagId = CursorUtil.getColumnIndexOrThrow(_cursor, "ear_tag_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDob = CursorUtil.getColumnIndexOrThrow(_cursor, "dob");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weight_kg");
          final int _cursorIndexOfPhotoPath = CursorUtil.getColumnIndexOrThrow(_cursor, "photo_path");
          final int _cursorIndexOfLastHeatDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_heat_date");
          final int _cursorIndexOfLastCalvingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_calving_date");
          final int _cursorIndexOfPurchaseDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchase_date");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final CattleEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEarTagId;
            _tmpEarTagId = _cursor.getString(_cursorIndexOfEarTagId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpBreed;
            _tmpBreed = _cursor.getString(_cursorIndexOfBreed);
            final long _tmpDob;
            _tmpDob = _cursor.getLong(_cursorIndexOfDob);
            final float _tmpWeightKg;
            _tmpWeightKg = _cursor.getFloat(_cursorIndexOfWeightKg);
            final String _tmpPhotoPath;
            if (_cursor.isNull(_cursorIndexOfPhotoPath)) {
              _tmpPhotoPath = null;
            } else {
              _tmpPhotoPath = _cursor.getString(_cursorIndexOfPhotoPath);
            }
            final Long _tmpLastHeatDate;
            if (_cursor.isNull(_cursorIndexOfLastHeatDate)) {
              _tmpLastHeatDate = null;
            } else {
              _tmpLastHeatDate = _cursor.getLong(_cursorIndexOfLastHeatDate);
            }
            final Long _tmpLastCalvingDate;
            if (_cursor.isNull(_cursorIndexOfLastCalvingDate)) {
              _tmpLastCalvingDate = null;
            } else {
              _tmpLastCalvingDate = _cursor.getLong(_cursorIndexOfLastCalvingDate);
            }
            final Long _tmpPurchaseDate;
            if (_cursor.isNull(_cursorIndexOfPurchaseDate)) {
              _tmpPurchaseDate = null;
            } else {
              _tmpPurchaseDate = _cursor.getLong(_cursorIndexOfPurchaseDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new CattleEntity(_tmpId,_tmpEarTagId,_tmpName,_tmpBreed,_tmpDob,_tmpWeightKg,_tmpPhotoPath,_tmpLastHeatDate,_tmpLastCalvingDate,_tmpPurchaseDate,_tmpCreatedAt);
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
  public Flow<List<CattleEntity>> getCattleInHeatWindow(final long fromDate, final long toDate) {
    final String _sql = "\n"
            + "        SELECT * FROM cattle \n"
            + "        WHERE last_heat_date IS NOT NULL \n"
            + "        AND (last_heat_date + 21 * 24 * 60 * 60 * 1000) BETWEEN ? AND ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, fromDate);
    _argIndex = 2;
    _statement.bindLong(_argIndex, toDate);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cattle"}, new Callable<List<CattleEntity>>() {
      @Override
      @NonNull
      public List<CattleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEarTagId = CursorUtil.getColumnIndexOrThrow(_cursor, "ear_tag_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDob = CursorUtil.getColumnIndexOrThrow(_cursor, "dob");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weight_kg");
          final int _cursorIndexOfPhotoPath = CursorUtil.getColumnIndexOrThrow(_cursor, "photo_path");
          final int _cursorIndexOfLastHeatDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_heat_date");
          final int _cursorIndexOfLastCalvingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_calving_date");
          final int _cursorIndexOfPurchaseDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchase_date");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final List<CattleEntity> _result = new ArrayList<CattleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CattleEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEarTagId;
            _tmpEarTagId = _cursor.getString(_cursorIndexOfEarTagId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpBreed;
            _tmpBreed = _cursor.getString(_cursorIndexOfBreed);
            final long _tmpDob;
            _tmpDob = _cursor.getLong(_cursorIndexOfDob);
            final float _tmpWeightKg;
            _tmpWeightKg = _cursor.getFloat(_cursorIndexOfWeightKg);
            final String _tmpPhotoPath;
            if (_cursor.isNull(_cursorIndexOfPhotoPath)) {
              _tmpPhotoPath = null;
            } else {
              _tmpPhotoPath = _cursor.getString(_cursorIndexOfPhotoPath);
            }
            final Long _tmpLastHeatDate;
            if (_cursor.isNull(_cursorIndexOfLastHeatDate)) {
              _tmpLastHeatDate = null;
            } else {
              _tmpLastHeatDate = _cursor.getLong(_cursorIndexOfLastHeatDate);
            }
            final Long _tmpLastCalvingDate;
            if (_cursor.isNull(_cursorIndexOfLastCalvingDate)) {
              _tmpLastCalvingDate = null;
            } else {
              _tmpLastCalvingDate = _cursor.getLong(_cursorIndexOfLastCalvingDate);
            }
            final Long _tmpPurchaseDate;
            if (_cursor.isNull(_cursorIndexOfPurchaseDate)) {
              _tmpPurchaseDate = null;
            } else {
              _tmpPurchaseDate = _cursor.getLong(_cursorIndexOfPurchaseDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new CattleEntity(_tmpId,_tmpEarTagId,_tmpName,_tmpBreed,_tmpDob,_tmpWeightKg,_tmpPhotoPath,_tmpLastHeatDate,_tmpLastCalvingDate,_tmpPurchaseDate,_tmpCreatedAt);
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
  public Flow<List<CattleEntity>> getCattleWithHeatData() {
    final String _sql = "\n"
            + "        SELECT * FROM cattle \n"
            + "        WHERE last_heat_date IS NOT NULL\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cattle"}, new Callable<List<CattleEntity>>() {
      @Override
      @NonNull
      public List<CattleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEarTagId = CursorUtil.getColumnIndexOrThrow(_cursor, "ear_tag_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDob = CursorUtil.getColumnIndexOrThrow(_cursor, "dob");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weight_kg");
          final int _cursorIndexOfPhotoPath = CursorUtil.getColumnIndexOrThrow(_cursor, "photo_path");
          final int _cursorIndexOfLastHeatDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_heat_date");
          final int _cursorIndexOfLastCalvingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_calving_date");
          final int _cursorIndexOfPurchaseDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchase_date");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final List<CattleEntity> _result = new ArrayList<CattleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CattleEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEarTagId;
            _tmpEarTagId = _cursor.getString(_cursorIndexOfEarTagId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpBreed;
            _tmpBreed = _cursor.getString(_cursorIndexOfBreed);
            final long _tmpDob;
            _tmpDob = _cursor.getLong(_cursorIndexOfDob);
            final float _tmpWeightKg;
            _tmpWeightKg = _cursor.getFloat(_cursorIndexOfWeightKg);
            final String _tmpPhotoPath;
            if (_cursor.isNull(_cursorIndexOfPhotoPath)) {
              _tmpPhotoPath = null;
            } else {
              _tmpPhotoPath = _cursor.getString(_cursorIndexOfPhotoPath);
            }
            final Long _tmpLastHeatDate;
            if (_cursor.isNull(_cursorIndexOfLastHeatDate)) {
              _tmpLastHeatDate = null;
            } else {
              _tmpLastHeatDate = _cursor.getLong(_cursorIndexOfLastHeatDate);
            }
            final Long _tmpLastCalvingDate;
            if (_cursor.isNull(_cursorIndexOfLastCalvingDate)) {
              _tmpLastCalvingDate = null;
            } else {
              _tmpLastCalvingDate = _cursor.getLong(_cursorIndexOfLastCalvingDate);
            }
            final Long _tmpPurchaseDate;
            if (_cursor.isNull(_cursorIndexOfPurchaseDate)) {
              _tmpPurchaseDate = null;
            } else {
              _tmpPurchaseDate = _cursor.getLong(_cursorIndexOfPurchaseDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new CattleEntity(_tmpId,_tmpEarTagId,_tmpName,_tmpBreed,_tmpDob,_tmpWeightKg,_tmpPhotoPath,_tmpLastHeatDate,_tmpLastCalvingDate,_tmpPurchaseDate,_tmpCreatedAt);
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
  public Flow<List<CattleEntity>> searchCattle(final String query) {
    final String _sql = "SELECT * FROM cattle WHERE name LIKE '%' || ? || '%' OR ear_tag_id LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, query);
    _argIndex = 2;
    _statement.bindString(_argIndex, query);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cattle"}, new Callable<List<CattleEntity>>() {
      @Override
      @NonNull
      public List<CattleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEarTagId = CursorUtil.getColumnIndexOrThrow(_cursor, "ear_tag_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDob = CursorUtil.getColumnIndexOrThrow(_cursor, "dob");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weight_kg");
          final int _cursorIndexOfPhotoPath = CursorUtil.getColumnIndexOrThrow(_cursor, "photo_path");
          final int _cursorIndexOfLastHeatDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_heat_date");
          final int _cursorIndexOfLastCalvingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "last_calving_date");
          final int _cursorIndexOfPurchaseDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchase_date");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final List<CattleEntity> _result = new ArrayList<CattleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CattleEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEarTagId;
            _tmpEarTagId = _cursor.getString(_cursorIndexOfEarTagId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpBreed;
            _tmpBreed = _cursor.getString(_cursorIndexOfBreed);
            final long _tmpDob;
            _tmpDob = _cursor.getLong(_cursorIndexOfDob);
            final float _tmpWeightKg;
            _tmpWeightKg = _cursor.getFloat(_cursorIndexOfWeightKg);
            final String _tmpPhotoPath;
            if (_cursor.isNull(_cursorIndexOfPhotoPath)) {
              _tmpPhotoPath = null;
            } else {
              _tmpPhotoPath = _cursor.getString(_cursorIndexOfPhotoPath);
            }
            final Long _tmpLastHeatDate;
            if (_cursor.isNull(_cursorIndexOfLastHeatDate)) {
              _tmpLastHeatDate = null;
            } else {
              _tmpLastHeatDate = _cursor.getLong(_cursorIndexOfLastHeatDate);
            }
            final Long _tmpLastCalvingDate;
            if (_cursor.isNull(_cursorIndexOfLastCalvingDate)) {
              _tmpLastCalvingDate = null;
            } else {
              _tmpLastCalvingDate = _cursor.getLong(_cursorIndexOfLastCalvingDate);
            }
            final Long _tmpPurchaseDate;
            if (_cursor.isNull(_cursorIndexOfPurchaseDate)) {
              _tmpPurchaseDate = null;
            } else {
              _tmpPurchaseDate = _cursor.getLong(_cursorIndexOfPurchaseDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new CattleEntity(_tmpId,_tmpEarTagId,_tmpName,_tmpBreed,_tmpDob,_tmpWeightKg,_tmpPhotoPath,_tmpLastHeatDate,_tmpLastCalvingDate,_tmpPurchaseDate,_tmpCreatedAt);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
