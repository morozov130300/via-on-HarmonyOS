package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mn1 extends SQLiteOpenHelper implements w42 {
    public mn1(Context context) {
        super(context, "pass", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // defpackage.w42
    public boolean a(String str) {
        return (str == null || str.isEmpty() || n().delete("pass", "id=?", new String[]{str}) <= 0) ? false : true;
    }

    @Override // defpackage.w42
    public List b(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        if (strArr != null && strArr.length != 0) {
            SQLiteDatabase sQLiteDatabaseN = n();
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                if (str != null && !str.isEmpty()) {
                    if (sb.length() > 0) {
                        sb.append(" or ");
                    }
                    if (str.charAt(0) == '.') {
                        sb.append("substr(");
                        sb.append("name");
                        sb.append(", -");
                        sb.append(str.length());
                        sb.append(") = '");
                        sb.append(str);
                        sb.append('\'');
                    } else {
                        sb.append("name");
                        sb.append(" = '");
                        sb.append(str);
                        sb.append('\'');
                    }
                }
            }
            try {
                Cursor cursorQuery = sQLiteDatabaseN.query("pass", null, sb.toString(), null, null, null, "created_at ASC");
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(o(cursorQuery));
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
            }
        }
        return arrayList;
    }

    @Override // defpackage.w42
    public String d(String str, String str2) {
        String string = null;
        if (str != null && !str.isEmpty() && str2 != null && !str2.isEmpty()) {
            try {
                Cursor cursorQuery = n().query("pass", new String[]{"id"}, "name = ? and username = ?", new String[]{str, str2}, null, null, null, "1");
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
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return string;
    }

    @Override // defpackage.w42
    public List e() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = n().query("pass", null, null, null, null, null, "created_at ASC");
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(o(cursorQuery));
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

    @Override // defpackage.w42
    public boolean f(t22 t22Var) {
        boolean z = false;
        if (t22Var == null) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseN = n();
        try {
            sQLiteDatabaseN.beginTransaction();
            sQLiteDatabaseN.delete("pass", "name= ? and username = ?", new String[]{t22Var.c(), t22Var.h()});
            z = sQLiteDatabaseN.insert("pass", null, m(t22Var)) > 0;
            if (z) {
                sQLiteDatabaseN.setTransactionSuccessful();
            }
            return z;
        } catch (Exception e) {
            he3.j(e);
            return z;
        } finally {
            sQLiteDatabaseN.endTransaction();
        }
    }

    @Override // defpackage.w42
    public boolean g(String str, t22 t22Var) {
        if (str != null && !str.isEmpty() && t22Var != null) {
            SQLiteDatabase sQLiteDatabaseN = n();
            ContentValues contentValuesM = m(t22Var);
            contentValuesM.remove("id");
            if (sQLiteDatabaseN.update("pass", contentValuesM, "id=?", new String[]{str}) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.w42
    public t22 h(String str) {
        t22 t22VarO = null;
        if (str != null && !str.isEmpty()) {
            try {
                Cursor cursorQuery = n().query("pass", null, "id = '" + str + "'", null, null, null, null);
                try {
                    if (cursorQuery.moveToNext()) {
                        t22VarO = o(cursorQuery);
                    }
                    cursorQuery.close();
                    return t22VarO;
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
            }
        }
        return t22VarO;
    }

    @Override // defpackage.w42
    public int j() {
        int i = 0;
        try {
            Cursor cursorRawQuery = n().rawQuery("SELECT COUNT(*) FROM pass", null);
            try {
                if (cursorRawQuery.moveToFirst()) {
                    i = cursorRawQuery.getInt(0);
                }
                cursorRawQuery.close();
                return i;
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            he3.j(e);
            return i;
        }
    }

    @Override // defpackage.w42
    public boolean k(List list) {
        if (list != null && !list.isEmpty()) {
            try {
                SQLiteDatabase sQLiteDatabaseN = n();
                sQLiteDatabaseN.beginTransaction();
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        t22 t22Var = (t22) it.next();
                        sQLiteDatabaseN.delete("pass", "name= ? and username = ?", new String[]{t22Var.c(), t22Var.h()});
                        if (sQLiteDatabaseN.insert("pass", null, m(t22Var)) <= 0) {
                            return false;
                        }
                    }
                    sQLiteDatabaseN.setTransactionSuccessful();
                    return true;
                } finally {
                    sQLiteDatabaseN.endTransaction();
                }
            } catch (Exception e) {
                he3.j(e);
            }
        }
        return false;
    }

    @Override // defpackage.w42
    public List l(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            String str2 = "%" + str + "%";
            try {
                Cursor cursorQuery = n().query("pass", null, "name like ? or username like ?", new String[]{str2, str2}, null, null, "created_at ASC");
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(o(cursorQuery));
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
            }
        }
        return arrayList;
    }

    public final ContentValues m(t22 t22Var) {
        ContentValues contentValues = new ContentValues();
        if (t22Var.b() != null) {
            contentValues.put("id", t22Var.b());
        }
        contentValues.put("name", t22Var.c());
        contentValues.put("url", t22Var.g());
        contentValues.put("username", t22Var.h());
        if (t22Var.e() != null) {
            contentValues.put("password", t22Var.e());
        }
        contentValues.put("note", t22Var.d());
        contentValues.put("updated_at", Long.valueOf(t22Var.f()));
        contentValues.put("created_at", Long.valueOf(t22Var.a()));
        return contentValues;
    }

    public final SQLiteDatabase n() {
        return getWritableDatabase();
    }

    public final t22 o(Cursor cursor) {
        t22 t22Var = new t22();
        t22Var.j(cursor.getString(cursor.getColumnIndex("id")));
        t22Var.k(cursor.getString(cursor.getColumnIndex("name")));
        t22Var.o(cursor.getString(cursor.getColumnIndex("url")));
        t22Var.p(cursor.getString(cursor.getColumnIndex("username")));
        t22Var.m(cursor.getString(cursor.getColumnIndex("password")));
        t22Var.l(cursor.getString(cursor.getColumnIndex("note")));
        t22Var.n(cursor.getLong(cursor.getColumnIndex("updated_at")));
        t22Var.i(cursor.getLong(cursor.getColumnIndex("created_at")));
        return t22Var;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS pass (id TEXT PRIMARY KEY NOT NULL, name TEXT, url TEXT, username TEXT, password TEXT, note TEXT, updated_at INTEGER DEFAULT 0, created_at INTEGER DEFAULT 0);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
