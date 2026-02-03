package com.taskwise.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.taskwise.data.local.entity.CategoryEntity;
import com.taskwise.data.local.entity.TaskEntity;
import com.taskwise.data.local.entity.TaskWithCategory;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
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
public final class TaskDao_Impl implements TaskDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TaskEntity> __insertionAdapterOfTaskEntity;

  private final EntityDeletionOrUpdateAdapter<TaskEntity> __deletionAdapterOfTaskEntity;

  private final EntityDeletionOrUpdateAdapter<TaskEntity> __updateAdapterOfTaskEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTaskCompletion;

  private final SharedSQLiteStatement __preparedStmtOfDeleteTaskById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllCompletedTasks;

  public TaskDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTaskEntity = new EntityInsertionAdapter<TaskEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `tasks` (`id`,`title`,`description`,`createdAt`,`updatedAt`,`categoryId`,`isCompleted`,`completedAt`,`dueDate`,`parentId`,`sortOrder`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TaskEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDescription());
        statement.bindLong(4, entity.getCreatedAt());
        statement.bindLong(5, entity.getUpdatedAt());
        statement.bindLong(6, entity.getCategoryId());
        final int _tmp = entity.isCompleted() ? 1 : 0;
        statement.bindLong(7, _tmp);
        if (entity.getCompletedAt() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getCompletedAt());
        }
        if (entity.getDueDate() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getDueDate());
        }
        if (entity.getParentId() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getParentId());
        }
        statement.bindLong(11, entity.getSortOrder());
      }
    };
    this.__deletionAdapterOfTaskEntity = new EntityDeletionOrUpdateAdapter<TaskEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `tasks` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TaskEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfTaskEntity = new EntityDeletionOrUpdateAdapter<TaskEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `tasks` SET `id` = ?,`title` = ?,`description` = ?,`createdAt` = ?,`updatedAt` = ?,`categoryId` = ?,`isCompleted` = ?,`completedAt` = ?,`dueDate` = ?,`parentId` = ?,`sortOrder` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TaskEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDescription());
        statement.bindLong(4, entity.getCreatedAt());
        statement.bindLong(5, entity.getUpdatedAt());
        statement.bindLong(6, entity.getCategoryId());
        final int _tmp = entity.isCompleted() ? 1 : 0;
        statement.bindLong(7, _tmp);
        if (entity.getCompletedAt() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getCompletedAt());
        }
        if (entity.getDueDate() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getDueDate());
        }
        if (entity.getParentId() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getParentId());
        }
        statement.bindLong(11, entity.getSortOrder());
        statement.bindLong(12, entity.getId());
      }
    };
    this.__preparedStmtOfUpdateTaskCompletion = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE tasks SET isCompleted = ?, completedAt = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteTaskById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM tasks WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllCompletedTasks = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM tasks WHERE isCompleted = 1";
        return _query;
      }
    };
  }

  @Override
  public Object insertTask(final TaskEntity task, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfTaskEntity.insertAndReturnId(task);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTask(final TaskEntity task, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfTaskEntity.handle(task);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTask(final TaskEntity task, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfTaskEntity.handle(task);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTaskCompletion(final long id, final boolean completed, final Long completedAt,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTaskCompletion.acquire();
        int _argIndex = 1;
        final int _tmp = completed ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        if (completedAt == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, completedAt);
        }
        _argIndex = 3;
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
          __preparedStmtOfUpdateTaskCompletion.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTaskById(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteTaskById.acquire();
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
          __preparedStmtOfDeleteTaskById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAllCompletedTasks(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllCompletedTasks.acquire();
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
          __preparedStmtOfDeleteAllCompletedTasks.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<TaskWithCategory>> getAllTasks() {
    final String _sql = "SELECT * FROM tasks ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"categories",
        "tasks"}, new Callable<List<TaskWithCategory>>() {
      @Override
      @NonNull
      public List<TaskWithCategory> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
            final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
            final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
            final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
            final int _cursorIndexOfParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentId");
            final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
            final LongSparseArray<CategoryEntity> _collectionCategory = new LongSparseArray<CategoryEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfCategoryId);
              _collectionCategory.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(_collectionCategory);
            final List<TaskWithCategory> _result = new ArrayList<TaskWithCategory>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final TaskWithCategory _item;
              final TaskEntity _tmpTask;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              final long _tmpCategoryId;
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
              final boolean _tmpIsCompleted;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
              _tmpIsCompleted = _tmp != 0;
              final Long _tmpCompletedAt;
              if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
                _tmpCompletedAt = null;
              } else {
                _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
              }
              final Long _tmpDueDate;
              if (_cursor.isNull(_cursorIndexOfDueDate)) {
                _tmpDueDate = null;
              } else {
                _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
              }
              final Long _tmpParentId;
              if (_cursor.isNull(_cursorIndexOfParentId)) {
                _tmpParentId = null;
              } else {
                _tmpParentId = _cursor.getLong(_cursorIndexOfParentId);
              }
              final int _tmpSortOrder;
              _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
              _tmpTask = new TaskEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpCategoryId,_tmpIsCompleted,_tmpCompletedAt,_tmpDueDate,_tmpParentId,_tmpSortOrder);
              final CategoryEntity _tmpCategory;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfCategoryId);
              _tmpCategory = _collectionCategory.get(_tmpKey_1);
              _item = new TaskWithCategory(_tmpTask,_tmpCategory);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<TaskWithCategory>> getRootTasks() {
    final String _sql = "SELECT * FROM tasks WHERE parentId IS NULL ORDER BY sortOrder ASC, createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"categories",
        "tasks"}, new Callable<List<TaskWithCategory>>() {
      @Override
      @NonNull
      public List<TaskWithCategory> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
            final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
            final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
            final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
            final int _cursorIndexOfParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentId");
            final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
            final LongSparseArray<CategoryEntity> _collectionCategory = new LongSparseArray<CategoryEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfCategoryId);
              _collectionCategory.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(_collectionCategory);
            final List<TaskWithCategory> _result = new ArrayList<TaskWithCategory>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final TaskWithCategory _item;
              final TaskEntity _tmpTask;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              final long _tmpCategoryId;
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
              final boolean _tmpIsCompleted;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
              _tmpIsCompleted = _tmp != 0;
              final Long _tmpCompletedAt;
              if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
                _tmpCompletedAt = null;
              } else {
                _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
              }
              final Long _tmpDueDate;
              if (_cursor.isNull(_cursorIndexOfDueDate)) {
                _tmpDueDate = null;
              } else {
                _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
              }
              final Long _tmpParentId;
              if (_cursor.isNull(_cursorIndexOfParentId)) {
                _tmpParentId = null;
              } else {
                _tmpParentId = _cursor.getLong(_cursorIndexOfParentId);
              }
              final int _tmpSortOrder;
              _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
              _tmpTask = new TaskEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpCategoryId,_tmpIsCompleted,_tmpCompletedAt,_tmpDueDate,_tmpParentId,_tmpSortOrder);
              final CategoryEntity _tmpCategory;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfCategoryId);
              _tmpCategory = _collectionCategory.get(_tmpKey_1);
              _item = new TaskWithCategory(_tmpTask,_tmpCategory);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<TaskWithCategory>> getChildTasks(final long parentId) {
    final String _sql = "SELECT * FROM tasks WHERE parentId = ? ORDER BY sortOrder ASC, createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, parentId);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"categories",
        "tasks"}, new Callable<List<TaskWithCategory>>() {
      @Override
      @NonNull
      public List<TaskWithCategory> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
            final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
            final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
            final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
            final int _cursorIndexOfParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentId");
            final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
            final LongSparseArray<CategoryEntity> _collectionCategory = new LongSparseArray<CategoryEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfCategoryId);
              _collectionCategory.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(_collectionCategory);
            final List<TaskWithCategory> _result = new ArrayList<TaskWithCategory>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final TaskWithCategory _item;
              final TaskEntity _tmpTask;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              final long _tmpCategoryId;
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
              final boolean _tmpIsCompleted;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
              _tmpIsCompleted = _tmp != 0;
              final Long _tmpCompletedAt;
              if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
                _tmpCompletedAt = null;
              } else {
                _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
              }
              final Long _tmpDueDate;
              if (_cursor.isNull(_cursorIndexOfDueDate)) {
                _tmpDueDate = null;
              } else {
                _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
              }
              final Long _tmpParentId;
              if (_cursor.isNull(_cursorIndexOfParentId)) {
                _tmpParentId = null;
              } else {
                _tmpParentId = _cursor.getLong(_cursorIndexOfParentId);
              }
              final int _tmpSortOrder;
              _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
              _tmpTask = new TaskEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpCategoryId,_tmpIsCompleted,_tmpCompletedAt,_tmpDueDate,_tmpParentId,_tmpSortOrder);
              final CategoryEntity _tmpCategory;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfCategoryId);
              _tmpCategory = _collectionCategory.get(_tmpKey_1);
              _item = new TaskWithCategory(_tmpTask,_tmpCategory);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getTaskById(final long id,
      final Continuation<? super TaskWithCategory> $completion) {
    final String _sql = "SELECT * FROM tasks WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, true, _cancellationSignal, new Callable<TaskWithCategory>() {
      @Override
      @Nullable
      public TaskWithCategory call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
            final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
            final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
            final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
            final int _cursorIndexOfParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentId");
            final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
            final LongSparseArray<CategoryEntity> _collectionCategory = new LongSparseArray<CategoryEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfCategoryId);
              _collectionCategory.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(_collectionCategory);
            final TaskWithCategory _result;
            if (_cursor.moveToFirst()) {
              final TaskEntity _tmpTask;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              final long _tmpCategoryId;
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
              final boolean _tmpIsCompleted;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
              _tmpIsCompleted = _tmp != 0;
              final Long _tmpCompletedAt;
              if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
                _tmpCompletedAt = null;
              } else {
                _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
              }
              final Long _tmpDueDate;
              if (_cursor.isNull(_cursorIndexOfDueDate)) {
                _tmpDueDate = null;
              } else {
                _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
              }
              final Long _tmpParentId;
              if (_cursor.isNull(_cursorIndexOfParentId)) {
                _tmpParentId = null;
              } else {
                _tmpParentId = _cursor.getLong(_cursorIndexOfParentId);
              }
              final int _tmpSortOrder;
              _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
              _tmpTask = new TaskEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpCategoryId,_tmpIsCompleted,_tmpCompletedAt,_tmpDueDate,_tmpParentId,_tmpSortOrder);
              final CategoryEntity _tmpCategory;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfCategoryId);
              _tmpCategory = _collectionCategory.get(_tmpKey_1);
              _result = new TaskWithCategory(_tmpTask,_tmpCategory);
            } else {
              _result = null;
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
            _statement.release();
          }
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<TaskWithCategory>> getTasksByCategory(final long categoryId) {
    final String _sql = "SELECT * FROM tasks WHERE categoryId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, categoryId);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"categories",
        "tasks"}, new Callable<List<TaskWithCategory>>() {
      @Override
      @NonNull
      public List<TaskWithCategory> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
            final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
            final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
            final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
            final int _cursorIndexOfParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentId");
            final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
            final LongSparseArray<CategoryEntity> _collectionCategory = new LongSparseArray<CategoryEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfCategoryId);
              _collectionCategory.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(_collectionCategory);
            final List<TaskWithCategory> _result = new ArrayList<TaskWithCategory>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final TaskWithCategory _item;
              final TaskEntity _tmpTask;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              final long _tmpCategoryId;
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
              final boolean _tmpIsCompleted;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
              _tmpIsCompleted = _tmp != 0;
              final Long _tmpCompletedAt;
              if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
                _tmpCompletedAt = null;
              } else {
                _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
              }
              final Long _tmpDueDate;
              if (_cursor.isNull(_cursorIndexOfDueDate)) {
                _tmpDueDate = null;
              } else {
                _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
              }
              final Long _tmpParentId;
              if (_cursor.isNull(_cursorIndexOfParentId)) {
                _tmpParentId = null;
              } else {
                _tmpParentId = _cursor.getLong(_cursorIndexOfParentId);
              }
              final int _tmpSortOrder;
              _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
              _tmpTask = new TaskEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpCategoryId,_tmpIsCompleted,_tmpCompletedAt,_tmpDueDate,_tmpParentId,_tmpSortOrder);
              final CategoryEntity _tmpCategory;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfCategoryId);
              _tmpCategory = _collectionCategory.get(_tmpKey_1);
              _item = new TaskWithCategory(_tmpTask,_tmpCategory);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<TaskWithCategory>> getTasksByCompletion(final boolean completed) {
    final String _sql = "SELECT * FROM tasks WHERE isCompleted = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final int _tmp = completed ? 1 : 0;
    _statement.bindLong(_argIndex, _tmp);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"categories",
        "tasks"}, new Callable<List<TaskWithCategory>>() {
      @Override
      @NonNull
      public List<TaskWithCategory> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
            final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
            final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
            final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
            final int _cursorIndexOfParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentId");
            final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
            final LongSparseArray<CategoryEntity> _collectionCategory = new LongSparseArray<CategoryEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfCategoryId);
              _collectionCategory.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(_collectionCategory);
            final List<TaskWithCategory> _result = new ArrayList<TaskWithCategory>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final TaskWithCategory _item;
              final TaskEntity _tmpTask;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              final long _tmpCategoryId;
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
              final boolean _tmpIsCompleted;
              final int _tmp_1;
              _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompleted);
              _tmpIsCompleted = _tmp_1 != 0;
              final Long _tmpCompletedAt;
              if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
                _tmpCompletedAt = null;
              } else {
                _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
              }
              final Long _tmpDueDate;
              if (_cursor.isNull(_cursorIndexOfDueDate)) {
                _tmpDueDate = null;
              } else {
                _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
              }
              final Long _tmpParentId;
              if (_cursor.isNull(_cursorIndexOfParentId)) {
                _tmpParentId = null;
              } else {
                _tmpParentId = _cursor.getLong(_cursorIndexOfParentId);
              }
              final int _tmpSortOrder;
              _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
              _tmpTask = new TaskEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpCategoryId,_tmpIsCompleted,_tmpCompletedAt,_tmpDueDate,_tmpParentId,_tmpSortOrder);
              final CategoryEntity _tmpCategory;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfCategoryId);
              _tmpCategory = _collectionCategory.get(_tmpKey_1);
              _item = new TaskWithCategory(_tmpTask,_tmpCategory);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<Integer> getTotalTaskCount() {
    final String _sql = "SELECT COUNT(*) FROM tasks";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<Integer>() {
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
  public Flow<Integer> getCompletedTaskCount() {
    final String _sql = "SELECT COUNT(*) FROM tasks WHERE isCompleted = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<Integer>() {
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
  public Flow<Integer> getCompletedTaskCountByCategory(final long categoryId) {
    final String _sql = "SELECT COUNT(*) FROM tasks WHERE categoryId = ? AND isCompleted = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, categoryId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<Integer>() {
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
  public Flow<List<TaskWithCategory>> getTasksCreatedForDate(final long startOfDay,
      final long endOfDay) {
    final String _sql = "\n"
            + "        SELECT * FROM tasks\n"
            + "        WHERE createdAt >= ? AND createdAt < ?\n"
            + "        ORDER BY createdAt DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startOfDay);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endOfDay);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"categories",
        "tasks"}, new Callable<List<TaskWithCategory>>() {
      @Override
      @NonNull
      public List<TaskWithCategory> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
            final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
            final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
            final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
            final int _cursorIndexOfParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentId");
            final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
            final LongSparseArray<CategoryEntity> _collectionCategory = new LongSparseArray<CategoryEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfCategoryId);
              _collectionCategory.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(_collectionCategory);
            final List<TaskWithCategory> _result = new ArrayList<TaskWithCategory>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final TaskWithCategory _item;
              final TaskEntity _tmpTask;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              final long _tmpCategoryId;
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
              final boolean _tmpIsCompleted;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
              _tmpIsCompleted = _tmp != 0;
              final Long _tmpCompletedAt;
              if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
                _tmpCompletedAt = null;
              } else {
                _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
              }
              final Long _tmpDueDate;
              if (_cursor.isNull(_cursorIndexOfDueDate)) {
                _tmpDueDate = null;
              } else {
                _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
              }
              final Long _tmpParentId;
              if (_cursor.isNull(_cursorIndexOfParentId)) {
                _tmpParentId = null;
              } else {
                _tmpParentId = _cursor.getLong(_cursorIndexOfParentId);
              }
              final int _tmpSortOrder;
              _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
              _tmpTask = new TaskEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpCategoryId,_tmpIsCompleted,_tmpCompletedAt,_tmpDueDate,_tmpParentId,_tmpSortOrder);
              final CategoryEntity _tmpCategory;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfCategoryId);
              _tmpCategory = _collectionCategory.get(_tmpKey_1);
              _item = new TaskWithCategory(_tmpTask,_tmpCategory);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<TaskWithCategory>> getTasksCompletedForDate(final long startOfDay,
      final long endOfDay) {
    final String _sql = "\n"
            + "        SELECT * FROM tasks\n"
            + "        WHERE completedAt >= ? AND completedAt < ?\n"
            + "        ORDER BY completedAt DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startOfDay);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endOfDay);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"categories",
        "tasks"}, new Callable<List<TaskWithCategory>>() {
      @Override
      @NonNull
      public List<TaskWithCategory> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
            final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
            final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
            final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
            final int _cursorIndexOfParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentId");
            final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
            final LongSparseArray<CategoryEntity> _collectionCategory = new LongSparseArray<CategoryEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfCategoryId);
              _collectionCategory.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(_collectionCategory);
            final List<TaskWithCategory> _result = new ArrayList<TaskWithCategory>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final TaskWithCategory _item;
              final TaskEntity _tmpTask;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              final long _tmpCategoryId;
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
              final boolean _tmpIsCompleted;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
              _tmpIsCompleted = _tmp != 0;
              final Long _tmpCompletedAt;
              if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
                _tmpCompletedAt = null;
              } else {
                _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
              }
              final Long _tmpDueDate;
              if (_cursor.isNull(_cursorIndexOfDueDate)) {
                _tmpDueDate = null;
              } else {
                _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
              }
              final Long _tmpParentId;
              if (_cursor.isNull(_cursorIndexOfParentId)) {
                _tmpParentId = null;
              } else {
                _tmpParentId = _cursor.getLong(_cursorIndexOfParentId);
              }
              final int _tmpSortOrder;
              _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
              _tmpTask = new TaskEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpCategoryId,_tmpIsCompleted,_tmpCompletedAt,_tmpDueDate,_tmpParentId,_tmpSortOrder);
              final CategoryEntity _tmpCategory;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfCategoryId);
              _tmpCategory = _collectionCategory.get(_tmpKey_1);
              _item = new TaskWithCategory(_tmpTask,_tmpCategory);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<TaskWithCategory>> getTasksForDueDate(final long startOfDay,
      final long endOfDay) {
    final String _sql = "\n"
            + "        SELECT * FROM tasks\n"
            + "        WHERE dueDate >= ? AND dueDate < ?\n"
            + "        ORDER BY createdAt DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startOfDay);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endOfDay);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"categories",
        "tasks"}, new Callable<List<TaskWithCategory>>() {
      @Override
      @NonNull
      public List<TaskWithCategory> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
            final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
            final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
            final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
            final int _cursorIndexOfParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentId");
            final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
            final LongSparseArray<CategoryEntity> _collectionCategory = new LongSparseArray<CategoryEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfCategoryId);
              _collectionCategory.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(_collectionCategory);
            final List<TaskWithCategory> _result = new ArrayList<TaskWithCategory>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final TaskWithCategory _item;
              final TaskEntity _tmpTask;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              final long _tmpCategoryId;
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
              final boolean _tmpIsCompleted;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
              _tmpIsCompleted = _tmp != 0;
              final Long _tmpCompletedAt;
              if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
                _tmpCompletedAt = null;
              } else {
                _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
              }
              final Long _tmpDueDate;
              if (_cursor.isNull(_cursorIndexOfDueDate)) {
                _tmpDueDate = null;
              } else {
                _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
              }
              final Long _tmpParentId;
              if (_cursor.isNull(_cursorIndexOfParentId)) {
                _tmpParentId = null;
              } else {
                _tmpParentId = _cursor.getLong(_cursorIndexOfParentId);
              }
              final int _tmpSortOrder;
              _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
              _tmpTask = new TaskEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpCategoryId,_tmpIsCompleted,_tmpCompletedAt,_tmpDueDate,_tmpParentId,_tmpSortOrder);
              final CategoryEntity _tmpCategory;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfCategoryId);
              _tmpCategory = _collectionCategory.get(_tmpKey_1);
              _item = new TaskWithCategory(_tmpTask,_tmpCategory);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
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

  private void __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(
      @NonNull final LongSparseArray<CategoryEntity> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, false, (map) -> {
        __fetchRelationshipcategoriesAscomTaskwiseDataLocalEntityCategoryEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`name`,`color`,`sortOrder`,`isArchived` FROM `categories` WHERE `id` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "id");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfName = 1;
      final int _cursorIndexOfColor = 2;
      final int _cursorIndexOfSortOrder = 3;
      final int _cursorIndexOfIsArchived = 4;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        if (_map.containsKey(_tmpKey)) {
          final CategoryEntity _item_1;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final String _tmpName;
          _tmpName = _cursor.getString(_cursorIndexOfName);
          final long _tmpColor;
          _tmpColor = _cursor.getLong(_cursorIndexOfColor);
          final int _tmpSortOrder;
          _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
          final boolean _tmpIsArchived;
          final int _tmp;
          _tmp = _cursor.getInt(_cursorIndexOfIsArchived);
          _tmpIsArchived = _tmp != 0;
          _item_1 = new CategoryEntity(_tmpId,_tmpName,_tmpColor,_tmpSortOrder,_tmpIsArchived);
          _map.put(_tmpKey, _item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
