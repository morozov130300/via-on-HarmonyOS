package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tn1 implements p03 {
    public final oc0 a;

    public tn1(oc0 oc0Var) {
        this.a = oc0Var;
    }

    public static void g(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE conf(domain TEXT NOT NULL PRIMARY KEY,data TEXT)");
    }

    public static void h(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i <= 6) {
            sQLiteDatabase.execSQL("CREATE TABLE conf(domain TEXT NOT NULL PRIMARY KEY,data TEXT)");
        }
    }

    @Override // defpackage.p03
    public void a(Map map) {
        if (map.isEmpty()) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            sQLiteDatabaseA.beginTransaction();
            ContentValues contentValues = new ContentValues();
            for (Map.Entry entry : map.entrySet()) {
                sQLiteDatabaseA.delete("conf", "domain = ?", new String[]{(String) entry.getKey()});
                if (entry.getValue() != null && !((g03) entry.getValue()).r()) {
                    contentValues.put("domain", (String) entry.getKey());
                    contentValues.put("data", q03.m((g03) entry.getValue()));
                    sQLiteDatabaseA.insert("conf", null, contentValues);
                }
            }
            sQLiteDatabaseA.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    @Override // defpackage.p03
    public void b(String str) {
        if (str.isEmpty()) {
            return;
        }
        this.a.a().delete("conf", "domain = ? ", new String[]{str});
    }

    @Override // defpackage.p03
    public boolean c(String str, String str2) {
        if (str.isEmpty() || str2.isEmpty() || str.equals(str2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            try {
                sQLiteDatabaseA.beginTransaction();
                Cursor cursorQuery = sQLiteDatabaseA.query("conf", new String[]{"domain"}, "domain = ?", new String[]{str2}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        sQLiteDatabaseA.endTransaction();
                        return false;
                    }
                    cursorQuery.close();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("domain", str2);
                    boolean z = sQLiteDatabaseA.update("conf", contentValues, "domain = ?", new String[]{str}) == 1;
                    sQLiteDatabaseA.setTransactionSuccessful();
                    sQLiteDatabaseA.endTransaction();
                    return z;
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
                he3.j(e);
                sQLiteDatabaseA.endTransaction();
                return false;
            }
        } catch (Throwable th3) {
            sQLiteDatabaseA.endTransaction();
            throw th3;
        }
    }

    @Override // defpackage.p03
    public void d(List list) {
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        sQLiteDatabaseA.beginTransaction();
        try {
            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabaseA.compileStatement("DELETE FROM conf WHERE domain = ?");
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sQLiteStatementCompileStatement.bindString(1, (String) it.next());
                    sQLiteStatementCompileStatement.executeUpdateDelete();
                }
                sQLiteDatabaseA.setTransactionSuccessful();
                if (sQLiteStatementCompileStatement != null) {
                    sQLiteStatementCompileStatement.close();
                }
                sQLiteDatabaseA.endTransaction();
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
        } catch (Throwable th3) {
            sQLiteDatabaseA.endTransaction();
            throw th3;
        }
    }

    @Override // defpackage.p03
    public Map e() {
        g03 g03VarK;
        HashMap map = new HashMap();
        try {
            Cursor cursorQuery = this.a.a().query("conf", new String[]{"domain", "data"}, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string != null && string.length() > 0 && string2 != null && (g03VarK = q03.k(string2)) != null) {
                        map.put(string, g03VarK);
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
            return map;
        } catch (Exception e) {
            he3.j(e);
            return map;
        }
    }

    @Override // defpackage.p03
    public void f(String str, g03 g03Var) {
        if (str.isEmpty()) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            sQLiteDatabaseA.beginTransaction();
            sQLiteDatabaseA.delete("conf", "domain = ?", new String[]{str});
            ContentValues contentValues = new ContentValues();
            contentValues.put("domain", str);
            contentValues.put("data", q03.m(g03Var));
            sQLiteDatabaseA.insert("conf", null, contentValues);
            sQLiteDatabaseA.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }
}
