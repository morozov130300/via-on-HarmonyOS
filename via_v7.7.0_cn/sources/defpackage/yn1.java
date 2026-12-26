package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yn1 implements da3 {
    public final oc0 a;

    public yn1(oc0 oc0Var) {
        this.a = oc0Var;
    }

    public static void f(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE tabs(_id TEXT PRIMARY KEY,url TEXT,title TEXT,file_path TEXT,flags INTEGER DEFAULT 0,last_visited_at INTEGER DEFAULT 0)");
    }

    public static void g(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i <= 10) {
            f(sQLiteDatabase);
        }
    }

    @Override // defpackage.da3
    public boolean a(aa3 aa3Var) {
        boolean z = false;
        if (aa3Var == null || f53.f(aa3Var.d())) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            sQLiteDatabaseA.beginTransaction();
            sQLiteDatabaseA.delete("tabs", "_id = ?", new String[]{aa3Var.d()});
            ContentValues contentValues = new ContentValues();
            contentValues.put("_id", aa3Var.d());
            contentValues.put("url", aa3Var.g());
            contentValues.put("title", aa3Var.f());
            contentValues.put("file_path", aa3Var.b());
            contentValues.put("flags", Integer.valueOf(aa3Var.c()));
            contentValues.put("last_visited_at", Long.valueOf(aa3Var.e()));
            z = sQLiteDatabaseA.insert("tabs", null, contentValues) > 0;
            sQLiteDatabaseA.setTransactionSuccessful();
            return z;
        } catch (Exception e) {
            he3.j(e);
            return z;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    @Override // defpackage.da3
    public boolean b(String str) {
        return !f53.f(str) && this.a.a().delete("tabs", "_id = ?", new String[]{str}) > 0;
    }

    @Override // defpackage.da3
    public boolean c(List list) {
        int i;
        if (list == null || list.isEmpty()) {
            return true;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            try {
                sQLiteDatabaseA.beginTransaction();
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    try {
                        aa3 aa3Var = (aa3) it.next();
                        if (!f53.f(aa3Var.d())) {
                            sQLiteDatabaseA.delete("tabs", "_id = ?", new String[]{aa3Var.d()});
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("_id", aa3Var.d());
                            contentValues.put("url", aa3Var.g());
                            contentValues.put("title", aa3Var.f());
                            contentValues.put("file_path", aa3Var.b());
                            contentValues.put("flags", Integer.valueOf(aa3Var.c()));
                            contentValues.put("last_visited_at", Long.valueOf(aa3Var.e()));
                            sQLiteDatabaseA.insert("tabs", null, contentValues);
                            i++;
                        }
                    } catch (Exception e) {
                        e = e;
                        he3.e(e);
                    }
                }
                sQLiteDatabaseA.setTransactionSuccessful();
            } catch (Throwable th) {
                sQLiteDatabaseA.endTransaction();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
        sQLiteDatabaseA.endTransaction();
        return i > 0;
    }

    @Override // defpackage.da3
    public List d() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.a.a().query("tabs", new String[]{"_id", "url", "title", "file_path", "flags", "last_visited_at"}, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    aa3 aa3Var = new aa3();
                    aa3Var.k(cursorQuery.getString(0));
                    aa3Var.n(cursorQuery.getString(1));
                    aa3Var.m(cursorQuery.getString(2));
                    aa3Var.i(f53.k(cursorQuery.getString(3)));
                    aa3Var.j(cursorQuery.getInt(4));
                    aa3Var.l(cursorQuery.getLong(5));
                    arrayList.add(aa3Var);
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
            arrayList.clear();
            return arrayList;
        }
    }

    @Override // defpackage.da3
    public boolean e(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            try {
                sQLiteDatabaseA.beginTransaction();
                int i = 0;
                for (String str : strArr) {
                    if (!f53.f(str) && sQLiteDatabaseA.delete("tabs", "_id = ?", new String[]{str}) > 0) {
                        i++;
                    }
                }
                sQLiteDatabaseA.setTransactionSuccessful();
                sQLiteDatabaseA.endTransaction();
                return i > 0;
            } catch (Exception e) {
                he3.e(e);
                sQLiteDatabaseA.endTransaction();
                return false;
            }
        } catch (Throwable th) {
            sQLiteDatabaseA.endTransaction();
            throw th;
        }
    }
}
