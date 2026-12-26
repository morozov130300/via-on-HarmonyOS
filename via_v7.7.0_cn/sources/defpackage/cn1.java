package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cn1 extends SQLiteOpenHelper implements q60 {
    public cn1(Context context) {
        super(context, "copilot", (SQLiteDatabase.CursorFactory) null, 4);
    }

    public final g30 Y(Cursor cursor) {
        g30 g30Var = new g30();
        g30Var.l(cursor.getString(cursor.getColumnIndex("id")));
        g30Var.p(cursor.getString(cursor.getColumnIndex("name")));
        g30Var.r(cursor.getString(cursor.getColumnIndex("url")));
        g30Var.m(cursor.getString(cursor.getColumnIndex("token")));
        g30Var.o(f53.o(cursor.getString(cursor.getColumnIndex("models")), ','));
        g30Var.k(cursor.getInt(cursor.getColumnIndex("flags")));
        g30Var.q(cursor.getLong(cursor.getColumnIndex("updated_at")));
        g30Var.j(cursor.getLong(cursor.getColumnIndex("created_at")));
        return g30Var;
    }

    @Override // defpackage.q60
    public boolean a(z40 z40Var) {
        return h0().insert("messages", null, e0(z40Var)) > 0;
    }

    @Override // defpackage.q60
    public boolean b(String str, z40 z40Var) {
        SQLiteDatabase sQLiteDatabaseH0 = h0();
        ContentValues contentValuesE0 = e0(z40Var);
        contentValuesE0.remove("id");
        return sQLiteDatabaseH0.update("messages", contentValuesE0, "id=?", new String[]{str}) > 0;
    }

    @Override // defpackage.q60
    public boolean d(String str, g70 g70Var) {
        SQLiteDatabase sQLiteDatabaseH0 = h0();
        ContentValues contentValuesG0 = g0(g70Var);
        contentValuesG0.remove("id");
        return sQLiteDatabaseH0.update("threads", contentValuesG0, "id=?", new String[]{str}) > 0;
    }

    public final ContentValues d0(g30 g30Var) {
        ContentValues contentValues = new ContentValues();
        if (g30Var.d() != null) {
            contentValues.put("id", g30Var.d());
        }
        contentValues.put("name", g30Var.g());
        contentValues.put("url", g30Var.i());
        contentValues.put("token", g30Var.e());
        contentValues.put("models", f53.g(',', g30Var.f()));
        contentValues.put("flags", Integer.valueOf(g30Var.c()));
        contentValues.put("updated_at", Long.valueOf(g30Var.h()));
        contentValues.put("created_at", Long.valueOf(g30Var.a()));
        return contentValues;
    }

    @Override // defpackage.q60
    public boolean e(String str) {
        return h0().delete("messages", "thread_id = ? and role != ?", new String[]{str, "system"}) > 0;
    }

    public final ContentValues e0(z40 z40Var) {
        ContentValues contentValues = new ContentValues();
        if (z40Var.e() != null) {
            contentValues.put("id", z40Var.e());
        }
        contentValues.put("thread_id", z40Var.h());
        contentValues.put("content", f53.m(z40Var.b()));
        contentValues.put("reasoning", z40Var.f());
        contentValues.put("role", z40Var.g());
        contentValues.put("flags", Integer.valueOf(z40Var.d()));
        contentValues.put("updated_at", Long.valueOf(z40Var.i()));
        return contentValues;
    }

    @Override // defpackage.q60
    public boolean f(g30 g30Var) {
        return h0().insert("backends", null, d0(g30Var)) > 0;
    }

    public final ContentValues f0(r60 r60Var) {
        ContentValues contentValues = new ContentValues();
        if (r60Var.d() != null) {
            contentValues.put("id", r60Var.d());
        }
        contentValues.put("name", r60Var.e());
        contentValues.put("content", r60Var.a());
        contentValues.put("required", f53.g(',', r60Var.f()));
        contentValues.put("type", Integer.valueOf(r60Var.g()));
        contentValues.put("flags", Integer.valueOf(r60Var.c()));
        contentValues.put("updated_at", Long.valueOf(r60Var.h()));
        contentValues.put("created_at", Long.valueOf(r60Var.b()));
        return contentValues;
    }

    @Override // defpackage.q60
    public g30 g(String str) {
        g30 g30VarY = null;
        try {
            Cursor cursorQuery = h0().query("backends", null, "id = '" + str + "'", null, null, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    g30VarY = Y(cursorQuery);
                }
                cursorQuery.close();
                return g30VarY;
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return g30VarY;
        }
    }

    public final ContentValues g0(g70 g70Var) {
        ContentValues contentValues = new ContentValues();
        if (g70Var.c() != null) {
            contentValues.put("id", g70Var.c());
        }
        contentValues.put("name", g70Var.d());
        contentValues.put("preview", g70Var.e());
        contentValues.put("flags", Integer.valueOf(g70Var.b()));
        contentValues.put("updated_at", Long.valueOf(g70Var.f()));
        contentValues.put("created_at", Long.valueOf(g70Var.a()));
        return contentValues;
    }

    @Override // defpackage.q60
    public boolean h(String str, g30 g30Var) {
        SQLiteDatabase sQLiteDatabaseH0 = h0();
        ContentValues contentValuesD0 = d0(g30Var);
        contentValuesD0.remove("id");
        return sQLiteDatabaseH0.update("backends", contentValuesD0, "id=?", new String[]{str}) > 0;
    }

    public final SQLiteDatabase h0() {
        return getWritableDatabase();
    }

    public final z40 i0(Cursor cursor) {
        z40 z40Var = new z40();
        z40Var.n(cursor.getString(cursor.getColumnIndex("id")));
        z40Var.q(cursor.getString(cursor.getColumnIndex("thread_id")));
        z40Var.k(cursor.getString(cursor.getColumnIndex("content")));
        z40Var.o(cursor.getString(cursor.getColumnIndex("reasoning")));
        z40Var.p(cursor.getString(cursor.getColumnIndex("role")));
        z40Var.m(cursor.getInt(cursor.getColumnIndex("flags")));
        z40Var.r(cursor.getLong(cursor.getColumnIndex("updated_at")));
        return z40Var;
    }

    @Override // defpackage.q60
    public List j(int i) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = h0().query("suggestions", null, "type = ?", new String[]{String.valueOf(i)}, null, null, "created_at ASC");
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(j0(cursorQuery));
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception e) {
            he3.j(e);
            return arrayList;
        }
    }

    public final r60 j0(Cursor cursor) {
        r60 r60Var = new r60();
        r60Var.o(cursor.getString(cursor.getColumnIndex("id")));
        r60Var.p(cursor.getString(cursor.getColumnIndex("name")));
        r60Var.l(cursor.getString(cursor.getColumnIndex("content")));
        r60Var.q(f53.o(cursor.getString(cursor.getColumnIndex("required")), ','));
        r60Var.r(cursor.getInt(cursor.getColumnIndex("type")));
        r60Var.n(cursor.getInt(cursor.getColumnIndex("flags")));
        r60Var.s(cursor.getLong(cursor.getColumnIndex("updated_at")));
        r60Var.m(cursor.getLong(cursor.getColumnIndex("created_at")));
        return r60Var;
    }

    @Override // defpackage.q60
    public boolean k(String[] strArr) {
        SQLiteDatabase sQLiteDatabaseH0 = h0();
        try {
            try {
                sQLiteDatabaseH0.beginTransaction();
                int iDelete = 0;
                for (String str : strArr) {
                    iDelete = iDelete + sQLiteDatabaseH0.delete("threads", "id=?", new String[]{str}) + sQLiteDatabaseH0.delete("messages", "thread_id=?", new String[]{str});
                }
                if (iDelete > 0) {
                    sQLiteDatabaseH0.setTransactionSuccessful();
                    return true;
                }
            } catch (Exception e) {
                he3.j(e);
            }
            return false;
        } finally {
            sQLiteDatabaseH0.endTransaction();
        }
    }

    public final g70 k0(Cursor cursor) {
        g70 g70Var = new g70();
        g70Var.i(cursor.getString(cursor.getColumnIndex("id")));
        g70Var.j(cursor.getString(cursor.getColumnIndex("name")));
        g70Var.k(cursor.getString(cursor.getColumnIndex("preview")));
        g70Var.h(cursor.getInt(cursor.getColumnIndex("flags")));
        g70Var.l(cursor.getLong(cursor.getColumnIndex("updated_at")));
        g70Var.g(cursor.getLong(cursor.getColumnIndex("created_at")));
        return g70Var;
    }

    @Override // defpackage.q60
    public boolean l(String str) {
        return h0().delete("messages", "id=?", new String[]{str}) > 0;
    }

    @Override // defpackage.q60
    public boolean m(String str) {
        return h0().delete("backends", "id=?", new String[]{str}) > 0;
    }

    @Override // defpackage.q60
    public List n() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = h0().query("threads", null, null, null, null, null, "updated_at DESC");
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(k0(cursorQuery));
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    @Override // defpackage.q60
    public z40 o(String str) {
        z40 z40VarI0 = null;
        try {
            Cursor cursorQuery = h0().query("messages", null, "id = '" + str + "'", null, null, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    z40VarI0 = i0(cursorQuery);
                }
                cursorQuery.close();
                return z40VarI0;
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return z40VarI0;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS backends (id TEXT PRIMARY KEY NOT NULL, name TEXT NOT NULL, url TEXT NOT NULL, token TEXT NOT NULL, models TEXT, flags INTEGER DEFAULT 0, updated_at INTEGER DEFAULT 0, created_at INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS threads (id TEXT PRIMARY KEY NOT NULL, name TEXT, preview TEXT, flags INTEGER DEFAULT 0, updated_at INTEGER DEFAULT 0, created_at INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS messages (id TEXT PRIMARY KEY NOT NULL, thread_id TEXT NOT NULL, content TEXT NOT NULL, reasoning TEXT, role TEXT NOT NULL, flags INTEGER DEFAULT 0, updated_at INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS suggestions (id TEXT PRIMARY KEY NOT NULL, name TEXT, content TEXT, vendors TEXT, required TEXT, type INTEGER DEFAULT 0, flags INTEGER DEFAULT 0, updated_at INTEGER DEFAULT 0, created_at INTEGER DEFAULT 0);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i <= 1) {
            sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN reasoning TEXT;");
        }
        if (i <= 2) {
            sQLiteDatabase.execSQL("ALTER TABLE backends RENAME model1 TO models;");
        }
        if (i <= 3) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS suggestions (id TEXT PRIMARY KEY NOT NULL, name TEXT, content TEXT, vendors TEXT, required TEXT, type INTEGER DEFAULT 0, flags INTEGER DEFAULT 0, updated_at INTEGER DEFAULT 0, created_at INTEGER DEFAULT 0);");
        }
    }

    @Override // defpackage.q60
    public g70 p(String str) {
        g70 g70VarK0 = null;
        try {
            Cursor cursorQuery = h0().query("threads", null, "id = '" + str + "'", null, null, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    g70VarK0 = k0(cursorQuery);
                }
                cursorQuery.close();
                return g70VarK0;
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return g70VarK0;
        }
    }

    @Override // defpackage.q60
    public List q() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = h0().query("backends", null, null, null, null, null, "created_at ASC");
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(Y(cursorQuery));
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    @Override // defpackage.q60
    public List r() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = h0().query("suggestions", null, null, null, null, null, "created_at ASC");
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(j0(cursorQuery));
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception e) {
            he3.j(e);
            return arrayList;
        }
    }

    @Override // defpackage.q60
    public boolean s(g70 g70Var) {
        return h0().insert("threads", null, g0(g70Var)) > 0;
    }

    @Override // defpackage.q60
    public boolean t(String str, r60 r60Var) {
        SQLiteDatabase sQLiteDatabaseH0 = h0();
        ContentValues contentValuesF0 = f0(r60Var);
        contentValuesF0.remove("id");
        return sQLiteDatabaseH0.update("suggestions", contentValuesF0, "id=?", new String[]{str}) > 0;
    }

    @Override // defpackage.q60
    public boolean u(r60 r60Var) {
        return h0().insert("suggestions", null, f0(r60Var)) > 0;
    }

    @Override // defpackage.q60
    public boolean v(String str) {
        return h0().delete("suggestions", "id= ?", new String[]{str}) > 0;
    }

    @Override // defpackage.q60
    public r60 w(String str) {
        r60 r60VarJ0 = null;
        try {
            Cursor cursorQuery = h0().query("suggestions", null, "id = '" + str + "'", null, null, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    r60VarJ0 = j0(cursorQuery);
                }
                cursorQuery.close();
                return r60VarJ0;
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return r60VarJ0;
        }
    }

    @Override // defpackage.q60
    public List x(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = h0().query("messages", null, "thread_id = '" + str + "'", null, null, null, "updated_at ASC");
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(i0(cursorQuery));
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }
}
