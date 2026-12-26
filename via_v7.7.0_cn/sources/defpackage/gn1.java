package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gn1 implements uc1 {
    public final oc0 a;

    public gn1(oc0 oc0Var) {
        this.a = oc0Var;
    }

    public static void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE history(id INTEGER PRIMARY KEY,url TEXT,title TEXT,updated_at INTEGER DEFAULT 0)");
    }

    public static void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 8) {
            sQLiteDatabase.execSQL("ALTER TABLE history ADD COLUMN updated_at INTEGER DEFAULT 0;");
            ContentValues contentValues = new ContentValues();
            contentValues.put("updated_at", Long.valueOf(System.currentTimeMillis() / 1000));
            sQLiteDatabase.update("history", contentValues, null, null);
        }
    }

    public final xc1 b(Cursor cursor) {
        return xc1.j(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getLong(3));
    }

    public final String[] c() {
        return new String[]{"id", "url", "title", "updated_at"};
    }

    @Override // defpackage.uc1
    public void f(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        String[] strArr = new String[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            strArr[i] = String.valueOf(iArr[i]);
        }
        this.a.a().delete("history", "id in " + rc0.e(iArr.length), strArr);
    }

    @Override // defpackage.uc1
    public List i() {
        ArrayList arrayList = new ArrayList();
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - 3600;
        try {
            Cursor cursorRawQuery = this.a.a().rawQuery("select count(id) from history where updated_at >= ?;", new String[]{String.valueOf(jCurrentTimeMillis)});
            while (cursorRawQuery.moveToNext()) {
                try {
                    arrayList.add(new m22(Long.valueOf(jCurrentTimeMillis), Integer.valueOf(cursorRawQuery.getInt(0))));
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
            }
            cursorRawQuery.close();
        } catch (Exception e) {
            he3.e(e);
        }
        try {
            Cursor cursorRawQuery2 = this.a.a().rawQuery("select (updated_at+" + rawOffset + ")/86400 as range_id, count(id) from history group by range_id;", null);
            while (cursorRawQuery2.moveToNext()) {
                try {
                    arrayList.add(new m22(Long.valueOf((cursorRawQuery2.getLong(0) * 86400) - ((long) rawOffset)), Integer.valueOf(cursorRawQuery2.getInt(1))));
                } catch (Throwable th3) {
                    if (cursorRawQuery2 != null) {
                        try {
                            cursorRawQuery2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            }
            cursorRawQuery2.close();
        } catch (Exception e2) {
            he3.e(e2);
        }
        return arrayList;
    }

    @Override // defpackage.uc1
    public List j(String str, int i) {
        ArrayList arrayList = new ArrayList();
        m22 m22VarD = rc0.d(str, "title", "url");
        if (m22VarD == null) {
            return arrayList;
        }
        try {
            Cursor cursorQuery = this.a.a().query("history", c(), (String) m22VarD.a, (String[]) m22VarD.b, null, null, "updated_at desc", i <= 0 ? null : String.valueOf(i));
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(b(cursorQuery));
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

    @Override // defpackage.uc1
    public int k(long j) {
        return this.a.a().delete("history", "updated_at >= ?", new String[]{String.valueOf(j)});
    }

    @Override // defpackage.uc1
    public void m(int i) {
        this.a.a().delete("history", "id = ?", new String[]{String.valueOf(i)});
    }

    @Override // defpackage.uc1
    public List n(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.a.a().query("history", c(), null, null, null, null, "updated_at DESC", "" + i + "," + i2);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(b(cursorQuery));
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

    @Override // defpackage.uc1
    public List o() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.a.a().query("history", c(), null, null, null, null, "updated_at DESC", null);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(b(cursorQuery));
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

    @Override // defpackage.uc1
    public void p(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            sQLiteDatabaseA.beginTransaction();
            sQLiteDatabaseA.delete("history", "url = ?", new String[]{str});
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", str2);
            contentValues.put("url", str);
            contentValues.put("updated_at", Long.valueOf(System.currentTimeMillis() / 1000));
            sQLiteDatabaseA.insert("history", null, contentValues);
            sQLiteDatabaseA.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    @Override // defpackage.uc1
    public void s() {
        this.a.a().delete("history", null, null);
    }

    @Override // defpackage.uc1
    public int t(List list) {
        int i = 0;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            sQLiteDatabaseA.beginTransaction();
            ContentValues contentValues = new ContentValues();
            long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - ((long) list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                xc1 xc1Var = (xc1) it.next();
                sQLiteDatabaseA.delete("history", "url = ?", new String[]{xc1Var.g()});
                contentValues.clear();
                contentValues.put("url", xc1Var.g());
                contentValues.put("title", xc1Var.e());
                contentValues.put("updated_at", Long.valueOf(xc1Var.f() == 0 ? jCurrentTimeMillis : xc1Var.f()));
                jCurrentTimeMillis++;
                if (sQLiteDatabaseA.insert("history", null, contentValues) > 0) {
                    i++;
                }
            }
            sQLiteDatabaseA.setTransactionSuccessful();
            return i;
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }
}
