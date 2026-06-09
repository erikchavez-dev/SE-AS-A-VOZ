package com.lorotradepirata.app.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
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
public final class TranslationDao_Impl implements TranslationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TranslationEntity> __insertionAdapterOfTranslationEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public TranslationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTranslationEntity = new EntityInsertionAdapter<TranslationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `translation_history` (`id`,`wordEnglish`,`wordSpanish`,`timestamp`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TranslationEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getWordEnglish() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getWordEnglish());
        }
        if (entity.getWordSpanish() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getWordSpanish());
        }
        statement.bindLong(4, entity.getTimestamp());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM translation_history";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final TranslationEntity entity,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTranslationEntity.insert(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAll.acquire();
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
          __preparedStmtOfDeleteAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<TranslationEntity>> getAll() {
    final String _sql = "SELECT * FROM translation_history ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"translation_history"}, new Callable<List<TranslationEntity>>() {
      @Override
      @NonNull
      public List<TranslationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfWordEnglish = CursorUtil.getColumnIndexOrThrow(_cursor, "wordEnglish");
          final int _cursorIndexOfWordSpanish = CursorUtil.getColumnIndexOrThrow(_cursor, "wordSpanish");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<TranslationEntity> _result = new ArrayList<TranslationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TranslationEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpWordEnglish;
            if (_cursor.isNull(_cursorIndexOfWordEnglish)) {
              _tmpWordEnglish = null;
            } else {
              _tmpWordEnglish = _cursor.getString(_cursorIndexOfWordEnglish);
            }
            final String _tmpWordSpanish;
            if (_cursor.isNull(_cursorIndexOfWordSpanish)) {
              _tmpWordSpanish = null;
            } else {
              _tmpWordSpanish = _cursor.getString(_cursorIndexOfWordSpanish);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new TranslationEntity(_tmpId,_tmpWordEnglish,_tmpWordSpanish,_tmpTimestamp);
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
