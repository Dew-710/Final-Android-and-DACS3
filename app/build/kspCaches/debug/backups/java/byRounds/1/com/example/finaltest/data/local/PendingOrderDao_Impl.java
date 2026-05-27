package com.example.finaltest.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.EntityUpsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.finaltest.core.sync.SyncStatus;
import java.lang.Class;
import java.lang.Exception;
import java.lang.IllegalArgumentException;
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
public final class PendingOrderDao_Impl implements PendingOrderDao {
  private final RoomDatabase __db;

  private final SharedSQLiteStatement __preparedStmtOfDelete;

  private final EntityUpsertionAdapter<PendingOrderEntity> __upsertionAdapterOfPendingOrderEntity;

  public PendingOrderDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM pending_orders WHERE clientRequestId = ?";
        return _query;
      }
    };
    this.__upsertionAdapterOfPendingOrderEntity = new EntityUpsertionAdapter<PendingOrderEntity>(new EntityInsertionAdapter<PendingOrderEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `pending_orders` (`clientRequestId`,`restaurantId`,`payload`,`syncStatus`,`createdAt`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PendingOrderEntity entity) {
        statement.bindString(1, entity.getClientRequestId());
        statement.bindString(2, entity.getRestaurantId());
        statement.bindString(3, entity.getPayload());
        statement.bindString(4, __SyncStatus_enumToString(entity.getSyncStatus()));
        statement.bindLong(5, entity.getCreatedAt());
      }
    }, new EntityDeletionOrUpdateAdapter<PendingOrderEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `pending_orders` SET `clientRequestId` = ?,`restaurantId` = ?,`payload` = ?,`syncStatus` = ?,`createdAt` = ? WHERE `clientRequestId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PendingOrderEntity entity) {
        statement.bindString(1, entity.getClientRequestId());
        statement.bindString(2, entity.getRestaurantId());
        statement.bindString(3, entity.getPayload());
        statement.bindString(4, __SyncStatus_enumToString(entity.getSyncStatus()));
        statement.bindLong(5, entity.getCreatedAt());
        statement.bindString(6, entity.getClientRequestId());
      }
    });
  }

  @Override
  public Object delete(final String clientRequestId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDelete.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, clientRequestId);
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
          __preparedStmtOfDelete.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object upsert(final PendingOrderEntity entity,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfPendingOrderEntity.upsert(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PendingOrderEntity>> observePendingOrders() {
    final String _sql = "SELECT * FROM pending_orders ORDER BY createdAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pending_orders"}, new Callable<List<PendingOrderEntity>>() {
      @Override
      @NonNull
      public List<PendingOrderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfClientRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "clientRequestId");
          final int _cursorIndexOfRestaurantId = CursorUtil.getColumnIndexOrThrow(_cursor, "restaurantId");
          final int _cursorIndexOfPayload = CursorUtil.getColumnIndexOrThrow(_cursor, "payload");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<PendingOrderEntity> _result = new ArrayList<PendingOrderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PendingOrderEntity _item;
            final String _tmpClientRequestId;
            _tmpClientRequestId = _cursor.getString(_cursorIndexOfClientRequestId);
            final String _tmpRestaurantId;
            _tmpRestaurantId = _cursor.getString(_cursorIndexOfRestaurantId);
            final String _tmpPayload;
            _tmpPayload = _cursor.getString(_cursorIndexOfPayload);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new PendingOrderEntity(_tmpClientRequestId,_tmpRestaurantId,_tmpPayload,_tmpSyncStatus,_tmpCreatedAt);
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

  private String __SyncStatus_enumToString(@NonNull final SyncStatus _value) {
    switch (_value) {
      case LOCAL_ONLY: return "LOCAL_ONLY";
      case PENDING: return "PENDING";
      case SYNCING: return "SYNCING";
      case SYNCED: return "SYNCED";
      case FAILED: return "FAILED";
      case CONFLICT: return "CONFLICT";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private SyncStatus __SyncStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "LOCAL_ONLY": return SyncStatus.LOCAL_ONLY;
      case "PENDING": return SyncStatus.PENDING;
      case "SYNCING": return SyncStatus.SYNCING;
      case "SYNCED": return SyncStatus.SYNCED;
      case "FAILED": return SyncStatus.FAILED;
      case "CONFLICT": return SyncStatus.CONFLICT;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
