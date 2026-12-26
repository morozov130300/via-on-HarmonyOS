package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDoneException;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class on1 extends SQLiteOpenHelper implements wl2 {
    public static final String[] e = {"_id", "name", "version", "enabled", "icon_url", "homepage_url", "support_url", "download_url", "last_updated_at", "created_at"};
    public final File c;

    public on1(Context context) {
        super(context, "monkey", (SQLiteDatabase.CursorFactory) null, 3);
        File externalFilesDir = context.getExternalFilesDir("gm");
        this.c = new File(externalFilesDir == null ? new File(context.getFilesDir(), "gm") : externalFilesDir, "resources");
    }

    public static boolean d0(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (!d0(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static String[] r0(String str) {
        return new String[]{"_id", "script_id", str, "matches", "exclude_matches", "includes", "excludes", "run_at", "requires", "resources", "grant", "flags", "enabled", "user_overrides"};
    }

    @Override // defpackage.wl2
    public boolean Y(String str) {
        return on0.b(str, j0(str));
    }

    @Override // defpackage.wl2
    public boolean a(String str, String str2) {
        return getWritableDatabase().delete("variables", "script_id = ? AND name = ?", new String[]{str, str2}) > 0;
    }

    @Override // defpackage.wl2
    public int b(il2 il2Var) {
        he3.a("Add script: %s", il2Var.d());
        return (int) getWritableDatabase().insert("scripts", null, f0(il2Var));
    }

    @Override // defpackage.wl2
    public void d(String str, String str2, String str3) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return;
        }
        a(str, str2);
        if (str3 == null || str3.isEmpty()) {
            return;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            writableDatabase.beginTransaction();
            writableDatabase.delete("variables", "script_id = ? AND name = ?", new String[]{str, str2});
            writableDatabase.insert("variables", null, i0(str, str2, str3));
            writableDatabase.setTransactionSuccessful();
        } catch (Exception e2) {
            e2.printStackTrace();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // defpackage.wl2
    public String e(int i) {
        try {
            SQLiteStatement sQLiteStatementCompileStatement = getReadableDatabase().compileStatement("SELECT content FROM scripts WHERE _id = ?");
            try {
                sQLiteStatementCompileStatement.bindLong(1, i);
                String strSimpleQueryForString = sQLiteStatementCompileStatement.simpleQueryForString();
                sQLiteStatementCompileStatement.close();
                return strSimpleQueryForString;
            } catch (Throwable th) {
                if (sQLiteStatementCompileStatement != null) {
                    try {
                        sQLiteStatementCompileStatement.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLiteDoneException unused) {
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void e0(Cursor cursor) {
        if (Build.VERSION.SDK_INT < 28 || !(cursor instanceof AbstractWindowedCursor)) {
            return;
        }
        ((AbstractWindowedCursor) cursor).setWindow(pc0.a("test", 8388608L));
    }

    @Override // defpackage.wl2
    public br2 f(int i) {
        List listQ0 = q0("_id = " + i);
        if (listQ0.isEmpty()) {
            return null;
        }
        return (br2) listQ0.get(0);
    }

    public final ContentValues f0(il2 il2Var) {
        ContentValues contentValues = new ContentValues();
        if (il2Var == null) {
            return contentValues;
        }
        contentValues.putAll(h0(il2Var.c()));
        contentValues.putAll(g0(il2Var.a()));
        return contentValues;
    }

    @Override // defpackage.wl2
    public tq2 g(String str, String str2) {
        String[] strArr;
        String str3;
        tq2 tq2VarM0 = null;
        if ((str != null && !str.isEmpty()) || (str2 != null && !str2.isEmpty())) {
            if (str == null || str.isEmpty()) {
                strArr = new String[]{str2};
                str3 = "download_url = ?";
            } else if (str2 == null || str2.isEmpty()) {
                strArr = new String[]{str};
                str3 = "script_id = ?";
            } else {
                strArr = new String[]{str, str2};
                str3 = "script_id = ? OR download_url = ?";
            }
            try {
                Cursor cursorQuery = getReadableDatabase().query("scripts", e, str3, strArr, null, null, null);
                try {
                    if (cursorQuery.moveToNext()) {
                        tq2VarM0 = m0(cursorQuery);
                    }
                    cursorQuery.close();
                    return tq2VarM0;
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
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return tq2VarM0;
    }

    public final ContentValues g0(jl2 jl2Var) {
        ContentValues contentValues = new ContentValues();
        if (jl2Var == null) {
            return contentValues;
        }
        if (jl2Var.f() > 0) {
            contentValues.put("_id", Integer.valueOf(jl2Var.f()));
        }
        contentValues.put("script_id", jl2Var.l());
        contentValues.put("content", jl2Var.a() == null ? "" : jl2Var.a());
        contentValues.put("matches", jl2Var.h());
        contentValues.put("exclude_matches", jl2Var.b());
        contentValues.put("includes", jl2Var.g());
        contentValues.put("excludes", jl2Var.c());
        contentValues.put("run_at", Integer.valueOf(jl2Var.k()));
        contentValues.put("requires", jl2Var.i());
        contentValues.put("resources", jl2Var.j());
        contentValues.put("enabled", Integer.valueOf(jl2Var.n() ? 1 : 0));
        contentValues.put("grant", Integer.valueOf(jl2Var.e()));
        contentValues.put("flags", Integer.valueOf(jl2Var.d()));
        contentValues.put("user_overrides", jl2Var.m());
        return contentValues;
    }

    @Override // defpackage.wl2
    public String getValue(String str, String str2) {
        String strO0 = null;
        if (str != null && !str.isEmpty() && str2 != null && !str2.isEmpty()) {
            try {
                Cursor cursorQuery = getReadableDatabase().query("variables", new String[]{"value"}, "script_id = ? AND name = ?", new String[]{str, str2}, null, null, null, null);
                try {
                    if (cursorQuery.moveToNext()) {
                        strO0 = o0(cursorQuery);
                    }
                    cursorQuery.close();
                    return strO0;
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
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return strO0;
    }

    @Override // defpackage.wl2
    public String[] h(String str) {
        if (str == null || str.isEmpty()) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = getReadableDatabase().query("variables", new String[]{"name"}, "script_id = ?", new String[]{str}, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("name"));
                    if (string != null && !string.isEmpty()) {
                        arrayList.add(string);
                    }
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
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final ContentValues h0(tq2 tq2Var) {
        ContentValues contentValues = new ContentValues();
        if (tq2Var == null) {
            return contentValues;
        }
        if (tq2Var.e() > 0) {
            contentValues.put("_id", Integer.valueOf(tq2Var.e()));
        }
        contentValues.put("name", tq2Var.g());
        contentValues.put("version", tq2Var.i());
        contentValues.put("enabled", Integer.valueOf(tq2Var.j() ? 1 : 0));
        contentValues.put("icon_url", tq2Var.d());
        contentValues.put("homepage_url", tq2Var.c());
        contentValues.put("download_url", tq2Var.b());
        contentValues.put("last_updated_at", Long.valueOf(tq2Var.f()));
        contentValues.put("created_at", Long.valueOf(tq2Var.a()));
        return contentValues;
    }

    public final ContentValues i0(String str, String str2, String str3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("script_id", str);
        contentValues.put("name", str2);
        contentValues.put("value", str3);
        return contentValues;
    }

    @Override // defpackage.wl2
    public tq2 j(int i) {
        tq2 tq2VarM0 = null;
        try {
            Cursor cursorQuery = getReadableDatabase().query("scripts", e, "_id = " + i, null, null, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    tq2VarM0 = m0(cursorQuery);
                }
                cursorQuery.close();
                return tq2VarM0;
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
        } catch (Exception e2) {
            e2.printStackTrace();
            return tq2VarM0;
        }
    }

    public final File j0(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new File(this.c, k0(str));
    }

    @Override // defpackage.wl2
    public boolean k(int i, il2 il2Var) {
        if (i <= 0 || il2Var == null) {
            return false;
        }
        ContentValues contentValuesF0 = f0(il2Var);
        contentValuesF0.remove("created_at");
        if (il2Var.a() == null || il2Var.a().m() == null) {
            contentValuesF0.remove("user_overrides");
            il2Var.a().B(n0(i));
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            Cursor cursorQuery = writableDatabase.query("scripts", new String[]{"script_id"}, "_id = ?", new String[]{String.valueOf(i)}, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    writableDatabase.endTransaction();
                    return false;
                }
                String string = cursorQuery.getString(0);
                cursorQuery.close();
                if (writableDatabase.update("scripts", contentValuesF0, "_id = " + i, null) <= 0) {
                    writableDatabase.endTransaction();
                    return false;
                }
                String strD = il2Var.d();
                if (!string.equals(strD)) {
                    writableDatabase.delete("variables", "script_id = ? AND name IN (SELECT name FROM variables WHERE script_id = ?)", new String[]{strD, string});
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("script_id", strD);
                    writableDatabase.update("variables", contentValues, "script_id = ?", new String[]{string});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                return true;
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
        } catch (Throwable th3) {
            writableDatabase.endTransaction();
            throw th3;
        }
        writableDatabase.endTransaction();
        throw th3;
    }

    public final String k0(String str) {
        return eb1.a(str);
    }

    @Override // defpackage.wl2
    public boolean l(int i, boolean z) {
        he3.a("set script enabled, script: " + i + ", enalbed: " + z, new Object[0]);
        if (i <= 0) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("enabled", Integer.valueOf(z ? 1 : 0));
        SQLiteDatabase writableDatabase = getWritableDatabase();
        StringBuilder sb = new StringBuilder("_id = ");
        sb.append(i);
        return writableDatabase.update("scripts", contentValues, sb.toString(), null) > 0;
    }

    public final jl2 l0(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            try {
                jl2 jl2Var = new jl2();
                jl2Var.u(cursor.getInt(cursor.getColumnIndexOrThrow("_id")));
                jl2Var.A(cursor.getString(cursor.getColumnIndexOrThrow("script_id")));
                int columnIndex = cursor.getColumnIndex("content");
                if (columnIndex >= 0) {
                    jl2Var.o(cursor.getString(columnIndex));
                }
                jl2Var.w(cursor.getString(cursor.getColumnIndexOrThrow("matches")));
                jl2Var.q(cursor.getString(cursor.getColumnIndexOrThrow("exclude_matches")));
                jl2Var.v(cursor.getString(cursor.getColumnIndexOrThrow("includes")));
                jl2Var.r(cursor.getString(cursor.getColumnIndexOrThrow("excludes")));
                jl2Var.z(cursor.getInt(cursor.getColumnIndexOrThrow("run_at")));
                jl2Var.x(cursor.getString(cursor.getColumnIndexOrThrow("requires")));
                jl2Var.y(cursor.getString(cursor.getColumnIndexOrThrow("resources")));
                boolean z = true;
                if (cursor.getInt(cursor.getColumnIndexOrThrow("enabled")) != 1) {
                    z = false;
                }
                jl2Var.p(z);
                jl2Var.t(cursor.getInt(cursor.getColumnIndexOrThrow("grant")));
                jl2Var.s(cursor.getInt(cursor.getColumnIndexOrThrow("flags")));
                jl2Var.B(cursor.getString(cursor.getColumnIndexOrThrow("user_overrides")));
                return jl2Var;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    @Override // defpackage.wl2
    public ir2 m(int i) {
        try {
            Cursor cursorQuery = getReadableDatabase().query("scripts", new String[]{"run_at", "matches", "exclude_matches", "includes", "excludes"}, "_id = " + i, null, null, null, null);
            try {
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                ir2 ir2Var = new ir2();
                ir2Var.k(cursorQuery.getInt(0));
                ir2Var.j(cursorQuery.getString(1));
                ir2Var.g(cursorQuery.getString(2));
                ir2Var.i(cursorQuery.getString(3));
                ir2Var.h(cursorQuery.getString(4));
                cursorQuery.close();
                return ir2Var;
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
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
        e2.printStackTrace();
        return null;
    }

    public final tq2 m0(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            try {
                tq2 tq2Var = new tq2();
                tq2Var.q(cursor.getInt(cursor.getColumnIndexOrThrow("_id")));
                tq2Var.t(cursor.getString(cursor.getColumnIndexOrThrow("name")));
                tq2Var.v(cursor.getString(cursor.getColumnIndexOrThrow("version")));
                boolean z = true;
                if (cursor.getInt(cursor.getColumnIndexOrThrow("enabled")) != 1) {
                    z = false;
                }
                tq2Var.n(z);
                tq2Var.p(cursor.getString(cursor.getColumnIndexOrThrow("icon_url")));
                tq2Var.o(cursor.getString(cursor.getColumnIndexOrThrow("homepage_url")));
                tq2Var.m(cursor.getString(cursor.getColumnIndexOrThrow("download_url")));
                tq2Var.s(cursor.getLong(cursor.getColumnIndexOrThrow("last_updated_at")));
                tq2Var.l(cursor.getLong(cursor.getColumnIndexOrThrow("created_at")));
                return tq2Var;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    @Override // defpackage.wl2
    public byte[] n(String str) {
        byte[] bArrE = on0.e(str);
        return bArrE.length > 0 ? bArrE : on0.h(j0(str));
    }

    public String n0(int i) {
        String string = null;
        try {
            Cursor cursorQuery = getReadableDatabase().query("scripts", new String[]{"user_overrides"}, "_id = " + i, null, null, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(0);
                }
                cursorQuery.close();
                return string;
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
        } catch (Exception e2) {
            e2.printStackTrace();
            return string;
        }
    }

    @Override // defpackage.wl2
    public ir2 o(int i) {
        return ir2.a(n0(i));
    }

    public final String o0(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            try {
                return cursor.getString(cursor.getColumnIndexOrThrow("value"));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        he3.a("local script data source on create", new Object[0]);
        sQLiteDatabase.execSQL("CREATE TABLE scripts (_id INTEGER PRIMARY KEY, script_id TEXT NOT NULL, name TEXT, version TEXT, content TEXT NOT NULL, matches TEXT, exclude_matches TEXT, includes TEXT, excludes TEXT, run_at INTEGER DEFAULT 0, requires TEXT, resources TEXT, enabled INTEGER DEFAULT 0, flags INTEGER DEFAULT 0, grant INTEGER DEFAULT 0, icon_url TEXT, homepage_url TEXT, support_url TEXT, download_url TEXT, user_overrides TEXT, last_updated_at INTEGER DEFAULT 0, created_at INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("CREATE TABLE variables (_id INTEGER PRIMARY KEY, script_id TEXT NOT NULL, name TEXT NOT NULL, value TEXT);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        he3.a("local script data source on upgrade", new Object[0]);
        if (i <= 1) {
            sQLiteDatabase.execSQL("ALTER TABLE scripts ADD COLUMN grant INTEGER;");
            sQLiteDatabase.execSQL("UPDATE scripts SET grant = " + String.valueOf(268435455));
        }
        if (i <= 2) {
            sQLiteDatabase.execSQL("ALTER TABLE scripts ADD COLUMN user_overrides TEXT;");
        }
    }

    @Override // defpackage.wl2
    public List p() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = getReadableDatabase().query("scripts", e, null, null, null, null, "created_at DESC");
            while (cursorQuery.moveToNext()) {
                try {
                    tq2 tq2VarM0 = m0(cursorQuery);
                    if (tq2VarM0 != null) {
                        arrayList.add(tq2VarM0);
                    }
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
        } catch (Exception e2) {
            e2.printStackTrace();
            return arrayList;
        }
    }

    public int p0(int i) {
        int i2;
        int iD;
        if (i >= 1) {
            return i;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            Cursor cursorQuery = writableDatabase.query("scripts", new String[]{"_id", "content", "flags", "download_url"}, null, null, null, null, "LENGTH(content) ASC");
            try {
                e0(cursorQuery);
                while (cursorQuery.moveToNext()) {
                    il2 il2VarE = il2.e(cursorQuery.getString(1), cursorQuery.getString(3));
                    if (il2VarE != null && (iD = (il2VarE.a().d() & 2) | (i2 = cursorQuery.getInt(2))) != i2) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("flags", Integer.valueOf(iD));
                        writableDatabase.update("scripts", contentValues, "_id = ?", new String[]{cursorQuery.getString(0)});
                    }
                }
                cursorQuery.close();
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                return 1;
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
        } catch (Throwable th3) {
            writableDatabase.endTransaction();
            throw th3;
        }
    }

    @Override // defpackage.wl2
    public boolean q(int i, ir2 ir2Var) {
        if (i <= 0) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_overrides", ir2.l(ir2Var));
        SQLiteDatabase writableDatabase = getWritableDatabase();
        StringBuilder sb = new StringBuilder("_id = ");
        sb.append(i);
        return writableDatabase.update("scripts", contentValues, sb.toString(), null) > 0;
    }

    public final List q0(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = getReadableDatabase().query("scripts", r0("length(CAST(content AS BLOB)) AS content_size"), str, null, null, null, "LENGTH(content) ASC");
            try {
                e0(cursorQuery);
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("content_size");
                while (cursorQuery.moveToNext()) {
                    br2 br2VarL = br2.l(l0(cursorQuery));
                    if (br2VarL != null) {
                        br2VarL.n(cursorQuery.getInt(columnIndexOrThrow));
                        arrayList.add(br2VarL);
                    }
                }
                cursorQuery.close();
                return arrayList;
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
        } catch (Exception e2) {
            e2.printStackTrace();
            return arrayList;
        }
    }

    @Override // defpackage.wl2
    public tq2 r(String str) {
        tq2 tq2VarM0 = null;
        try {
            Cursor cursorQuery = getReadableDatabase().query("scripts", e, "script_id = ?", new String[]{str}, null, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    tq2VarM0 = m0(cursorQuery);
                }
                cursorQuery.close();
                return tq2VarM0;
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
        } catch (Exception e2) {
            e2.printStackTrace();
            return tq2VarM0;
        }
    }

    @Override // defpackage.wl2
    public boolean s(int i) {
        if (i <= 0) {
            return false;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        StringBuilder sb = new StringBuilder("_id = ");
        sb.append(i);
        return writableDatabase.delete("scripts", sb.toString(), null) > 0;
    }

    @Override // defpackage.wl2
    public boolean t(Set set) {
        int iIndexOf;
        if (set == null || set.isEmpty()) {
            boolean zD0 = d0(this.c);
            this.c.mkdirs();
            return zD0;
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(k0((String) it.next()));
        }
        File[] fileArrListFiles = this.c.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
            int i = 0;
            for (File file : fileArrListFiles) {
                String name = file.getName();
                if (!hashSet.contains(name) && (((iIndexOf = name.indexOf(46)) <= 0 || !name.endsWith(".tmp") || file.lastModified() <= jCurrentTimeMillis || !hashSet.contains(name.substring(0, iIndexOf))) && !d0(file))) {
                    i++;
                }
            }
            if (i == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wl2
    public boolean u(String str) {
        return (str == null || str.isEmpty() || getWritableDatabase().delete("variables", "script_id = ?", new String[]{str}) <= 0) ? false : true;
    }

    @Override // defpackage.wl2
    public String v(String str) {
        if (str == null || str.length() < 4 || !"http".equals(str.substring(0, 4).toLowerCase(Locale.ROOT))) {
            return null;
        }
        return j0(str).getAbsolutePath();
    }

    @Override // defpackage.wl2
    public String w(String str) {
        String strF = on0.f(str);
        return strF != null ? strF : on0.g(j0(str));
    }

    @Override // defpackage.wl2
    public List x() {
        return q0(null);
    }
}
