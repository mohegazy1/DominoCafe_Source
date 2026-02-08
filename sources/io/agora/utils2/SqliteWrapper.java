package io.agora.utils2;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import android.text.TextUtils;
import com.unity3d.player.J$$ExternalSyntheticApiModelOutline0;
import io.agora.utils2.internal.Logging;
import java.io.File;
import kotlinx.coroutines.DebugKt;

/* loaded from: classes2.dex */
class SqliteWrapper {
    private static final String TAG = "SQLITE";
    private final Object lock = new Object();
    private SQLiteDatabase db = null;

    static class StorageItem {
        long actualSize;
        byte[] data;
        long expired;
        String key;

        public StorageItem() {
            this.key = null;
            this.data = null;
            this.actualSize = 0L;
            this.expired = 0L;
        }

        public StorageItem(String key, byte[] data, long size, long exp) {
            this.key = key;
            this.data = data;
            this.actualSize = size;
            this.expired = exp;
        }

        public long getActualSize() {
            return this.actualSize;
        }

        public byte[] getData() {
            return this.data;
        }

        public long getExpired() {
            return this.expired;
        }

        public String getKey() {
            return this.key;
        }
    }

    private boolean executeCommandOnPath(String path, String cmd) {
        if (!isDatabaseValid() || !isPathValid(path)) {
            return false;
        }
        synchronized (this.lock) {
            try {
                try {
                    this.db.execSQL(cmd);
                } catch (Exception unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    private boolean isDatabaseValid() {
        SQLiteDatabase sQLiteDatabase = this.db;
        return (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || this.db.isReadOnly()) ? false : true;
    }

    private boolean isPathValid(String path) {
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        for (int i = 0; i < path.length(); i++) {
            char cCharAt = path.charAt(i);
            if (cCharAt < ' ' || cCharAt > '~' || cCharAt == '\"' || cCharAt == '\'' || cCharAt == ';') {
                return false;
            }
        }
        return !path.toLowerCase().contains("sqlite_master");
    }

    public void close() {
        if (isDatabaseValid()) {
            synchronized (this.lock) {
                this.db.close();
                this.db = null;
            }
        }
    }

    boolean delete(String path, String key) {
        if (!isDatabaseValid() || !isPathValid(path) || !isPathValid(key)) {
            return false;
        }
        synchronized (this.lock) {
            try {
                this.db.execSQL("delete from \"" + path + "\" where key = \"" + key + "\";");
            } catch (Exception unused) {
                return false;
            }
        }
        return true;
    }

    public void dispose() {
        synchronized (this.lock) {
            SQLiteDatabase sQLiteDatabase = this.db;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                this.db.close();
            }
            this.db = null;
        }
    }

    boolean drop(String path) {
        return executeCommandOnPath(path, "drop table if exists \"" + path + "\";");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076 A[Catch: all -> 0x005a, TryCatch #3 {, blocks: (B:9:0x0015, B:11:0x0021, B:14:0x002b, B:35:0x0069, B:39:0x0076, B:40:0x0078, B:37:0x006d, B:15:0x002f, B:17:0x0035, B:20:0x003c, B:22:0x0041, B:25:0x004e, B:32:0x005d), top: B:46:0x0015, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.String[] findAllTableNames() {
        /*
            r8 = this;
            boolean r0 = r8.isDatabaseValid()
            r1 = 0
            if (r0 != 0) goto L11
            java.lang.String r0 = "SQLITE"
            java.lang.String r2 = "database is invalid"
            io.agora.utils2.internal.Logging.w(r0, r2)
            java.lang.String[] r0 = new java.lang.String[r1]
            return r0
        L11:
            java.lang.Object r0 = r8.lock
            monitor-enter(r0)
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r8.db     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.String r4 = "select DISTINCT tbl_name from sqlite_master;"
            java.lang.String[] r5 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            android.database.Cursor r3 = r3.rawQuery(r4, r5)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            if (r3 == 0) goto L51
            int r4 = r3.getCount()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5a
            if (r4 != 0) goto L2f
            java.lang.String r4 = "SQLITE"
            java.lang.String r5 = "findAllTableNames table count is zero"
        L2b:
            io.agora.utils2.internal.Logging.w(r4, r5)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5a
            goto L67
        L2f:
            boolean r5 = r3.isClosed()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5a
            if (r5 != 0) goto L67
            boolean r5 = r3.moveToFirst()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5a
            if (r5 != 0) goto L3c
            goto L67
        L3c:
            java.lang.String[] r2 = new java.lang.String[r4]     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5a
            r5 = 0
        L3f:
            if (r5 >= r4) goto L67
            java.lang.String r6 = r3.getString(r1)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5a
            r2[r5] = r6     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5a
            boolean r6 = r3.moveToNext()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5a
            if (r6 != 0) goto L4e
            goto L67
        L4e:
            int r5 = r5 + 1
            goto L3f
        L51:
            java.lang.String r4 = "SQLITE"
            java.lang.String r5 = "findAllTableNames cursor is null"
            goto L2b
        L56:
            r7 = r3
            r3 = r2
            r2 = r7
            goto L5d
        L5a:
            r1 = move-exception
            goto L7a
        L5c:
            r3 = r2
        L5d:
            java.lang.String r4 = "SQLITE"
            java.lang.String r5 = "findAllTableNames exception"
            io.agora.utils2.internal.Logging.w(r4, r5)     // Catch: java.lang.Throwable -> L5a
            r7 = r3
            r3 = r2
            r2 = r7
        L67:
            if (r3 == 0) goto L74
            r3.close()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L6d
            goto L74
        L6d:
            java.lang.String r3 = "SQLITE"
            java.lang.String r4 = "cursor close exception"
            io.agora.utils2.internal.Logging.w(r3, r4)     // Catch: java.lang.Throwable -> L5a
        L74:
            if (r2 != 0) goto L78
            java.lang.String[] r2 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L5a
        L78:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5a
            return r2
        L7a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5a
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.utils2.SqliteWrapper.findAllTableNames():java.lang.String[]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c4 A[Catch: all -> 0x00a9, TryCatch #3 {, blocks: (B:17:0x003f, B:20:0x004b, B:24:0x0054, B:28:0x0060, B:51:0x00b5, B:56:0x00c4, B:59:0x00c8, B:60:0x00ce, B:62:0x00d0, B:63:0x00d5, B:53:0x00b9, B:30:0x006c, B:32:0x007a, B:34:0x0080, B:37:0x0087, B:38:0x008b, B:39:0x0094, B:42:0x009d), top: B:67:0x003f, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    io.agora.utils2.SqliteWrapper.StorageItem load(java.lang.String r11, java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.utils2.SqliteWrapper.load(java.lang.String, java.lang.String, boolean):io.agora.utils2.SqliteWrapper$StorageItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0080 A[Catch: all -> 0x006d, TryCatch #3 {, blocks: (B:13:0x0020, B:15:0x002a, B:17:0x0030, B:20:0x0037, B:22:0x0040, B:26:0x0059, B:25:0x0057, B:35:0x0073, B:39:0x0080, B:40:0x0082, B:37:0x0077), top: B:44:0x0020, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    io.agora.utils2.SqliteWrapper.StorageItem[] loadWholeTable(java.lang.String r14) {
        /*
            r13 = this;
            boolean r0 = r13.isDatabaseValid()
            r1 = 0
            if (r0 != 0) goto L11
            java.lang.String r14 = "SQLITE"
            java.lang.String r0 = "database is invalid"
        Lb:
            io.agora.utils2.internal.Logging.w(r14, r0)
            io.agora.utils2.SqliteWrapper$StorageItem[] r14 = new io.agora.utils2.SqliteWrapper.StorageItem[r1]
            return r14
        L11:
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 == 0) goto L1c
            java.lang.String r14 = "SQLITE"
            java.lang.String r0 = "cmd is invalid"
            goto Lb
        L1c:
            java.lang.Object r0 = r13.lock
            monitor-enter(r0)
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r13.db     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
            java.lang.String[] r4 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
            android.database.Cursor r14 = r3.rawQuery(r14, r4)     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
            if (r14 == 0) goto L71
            boolean r3 = r14.isClosed()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            if (r3 != 0) goto L71
            boolean r3 = r14.moveToFirst()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            if (r3 != 0) goto L37
            goto L71
        L37:
            int r3 = r14.getCount()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            io.agora.utils2.SqliteWrapper$StorageItem[] r2 = new io.agora.utils2.SqliteWrapper.StorageItem[r3]     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            r4 = 0
        L3e:
            if (r4 >= r3) goto L71
            java.lang.String r6 = r14.getString(r1)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            r5 = 1
            byte[] r7 = r14.getBlob(r5)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            r5 = 2
            long r10 = r14.getLong(r5)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            int r5 = r7.length     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            r8 = 524288(0x80000, float:7.34684E-40)
            if (r5 <= r8) goto L57
            r8 = 524288(0x80000, double:2.590327E-318)
            goto L59
        L57:
            int r5 = r7.length     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            long r8 = (long) r5     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
        L59:
            io.agora.utils2.SqliteWrapper$StorageItem r12 = new io.agora.utils2.SqliteWrapper$StorageItem     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            r5 = r12
            r5.<init>(r6, r7, r8, r10)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            r2[r4] = r12     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            boolean r5 = r14.moveToNext()     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L6d
            if (r5 != 0) goto L68
            goto L71
        L68:
            int r4 = r4 + 1
            goto L3e
        L6b:
            goto L71
        L6d:
            r14 = move-exception
            goto L84
        L6f:
            r14 = r2
        L71:
            if (r14 == 0) goto L7e
            r14.close()     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L77
            goto L7e
        L77:
            java.lang.String r14 = "SQLITE"
            java.lang.String r3 = "cursor close exception"
            io.agora.utils2.internal.Logging.w(r14, r3)     // Catch: java.lang.Throwable -> L6d
        L7e:
            if (r2 != 0) goto L82
            io.agora.utils2.SqliteWrapper$StorageItem[] r2 = new io.agora.utils2.SqliteWrapper.StorageItem[r1]     // Catch: java.lang.Throwable -> L6d
        L82:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            return r2
        L84:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.utils2.SqliteWrapper.loadWholeTable(java.lang.String):io.agora.utils2.SqliteWrapper$StorageItem[]");
    }

    public boolean open(String path) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase;
        if (!isPathValid(path)) {
            return false;
        }
        synchronized (this.lock) {
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        J$$ExternalSyntheticApiModelOutline0.m681m();
                        SQLiteDatabase.OpenParams.Builder builderM671m = J$$ExternalSyntheticApiModelOutline0.m671m();
                        builderM671m.setOpenFlags(268435456);
                        builderM671m.setJournalMode(DebugKt.DEBUG_PROPERTY_VALUE_OFF);
                        sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(new File(path), builderM671m.build());
                    } else {
                        sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(path, null, 268435456);
                    }
                    this.db = sQLiteDatabaseOpenDatabase;
                    try {
                        this.db.execSQL("PRAGMA TEMP_STORE = MEMORY;");
                        this.db.execSQL("PRAGMA SYNCHRONOUS = OFF;");
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (this.db.isOpen()) {
                            this.db.close();
                        }
                        this.db = null;
                        Logging.d(TAG, "Can not open database: " + path);
                        return false;
                    }
                } catch (Exception unused) {
                    SQLiteDatabase sQLiteDatabase = this.db;
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                        this.db.close();
                    }
                    this.db = null;
                    Logging.d(TAG, "Can not open database: " + path);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    long save(String path, String key, byte[] buffer, long expired) {
        SQLiteStatement sQLiteStatementCompileStatement;
        long length = 0;
        if (!isPathValid(path) || !isPathValid(key) || buffer == null || buffer.length == 0 || buffer.length >= 524288 || !touch(path)) {
            return 0L;
        }
        synchronized (this.lock) {
            String str = "replace into \"" + path + "\" (key, value, expired) values (\"" + key + "\", ?, " + expired + ");";
            this.db.beginTransaction();
            try {
                sQLiteStatementCompileStatement = this.db.compileStatement(str);
                try {
                    sQLiteStatementCompileStatement.bindBlob(1, buffer);
                    sQLiteStatementCompileStatement.execute();
                    length = buffer.length;
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                sQLiteStatementCompileStatement = null;
            }
            this.db.setTransactionSuccessful();
            this.db.endTransaction();
            if (sQLiteStatementCompileStatement != null) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return length;
    }

    boolean touch(String path) {
        return executeCommandOnPath(path, "create table if not exists \"" + path + "\" (key text primary key, value text, expired INTEGER);");
    }
}
