package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class en1 implements hz0, i01 {
    public final oc0 a;

    public en1(oc0 oc0Var) {
        this.a = oc0Var;
    }

    public static void k(SQLiteDatabase sQLiteDatabase) {
        m(sQLiteDatabase, "favorites");
    }

    public static void m(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("CREATE TABLE " + str + "(f_id INTEGER PRIMARY KEY AUTOINCREMENT,f_url TEXT,f_title TEXT,f_order INTEGER,updated_at INTEGER DEFAULT 0,created_at INTEGER DEFAULT 0)");
    }

    public static void o(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i <= 3) {
            k(sQLiteDatabase);
            return;
        }
        if (i < 8) {
            sQLiteDatabase.execSQL("ALTER TABLE favorites ADD COLUMN updated_at INTEGER DEFAULT 0;");
            sQLiteDatabase.execSQL("ALTER TABLE favorites ADD COLUMN created_at INTEGER DEFAULT 0;");
            ContentValues contentValues = new ContentValues();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            contentValues.put("updated_at", Long.valueOf(jCurrentTimeMillis));
            contentValues.put("created_at", Long.valueOf(jCurrentTimeMillis));
            sQLiteDatabase.update("favorites", contentValues, null, null);
        }
        if (i < 12) {
            m(sQLiteDatabase, "favorites_new");
            sQLiteDatabase.execSQL("INSERT INTO favorites_new (f_id, f_url, f_title, f_order, updated_at, created_at) SELECT f_id, f_url, f_title, f_order, updated_at, created_at FROM favorites");
            sQLiteDatabase.execSQL("DROP TABLE favorites");
            sQLiteDatabase.execSQL("ALTER TABLE favorites_new RENAME TO favorites");
        }
    }

    @Override // defpackage.hz0
    public xc1 a(String str) throws Throwable {
        Exception exc;
        xc1 xc1Var;
        xc1 xc1Var2 = null;
        if (str != null) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                String[] strArrF = rc0.f(strTrim);
                try {
                    Cursor cursorQuery = this.a.a().query("favorites", new String[]{"f_id", "f_url", "f_title", "f_order"}, "f_url in " + rc0.e(strArrF.length), strArrF, null, null, null, "1");
                    try {
                        if (cursorQuery.moveToNext()) {
                            xc1Var = new xc1();
                            try {
                                xc1Var.m(cursorQuery.getInt(0));
                                xc1Var.q(cursorQuery.getString(1));
                                xc1Var.o(cursorQuery.getString(2));
                                xc1Var.n(cursorQuery.getInt(3));
                                xc1Var2 = xc1Var;
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                if (cursorQuery == null) {
                                    throw th2;
                                }
                                try {
                                    try {
                                        cursorQuery.close();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                        throw th2;
                                    }
                                } catch (Exception e) {
                                    exc = e;
                                    xc1Var2 = xc1Var;
                                    exc.printStackTrace();
                                    return xc1Var2;
                                }
                                exc = e;
                                xc1Var2 = xc1Var;
                                exc.printStackTrace();
                                return xc1Var2;
                            }
                        }
                        cursorQuery.close();
                        return xc1Var2;
                    } catch (Throwable th4) {
                        th = th4;
                        xc1Var = null;
                    }
                } catch (Exception e2) {
                    exc = e2;
                }
            }
        }
        return xc1Var2;
    }

    @Override // defpackage.i01
    public boolean b(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        n(sQLiteDatabaseA);
        Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT 1 FROM favorite_sync_receipts WHERE state_key = ? AND operation_id = ?", new String[]{str, str2});
        try {
            boolean zMoveToFirst = cursorRawQuery.moveToFirst();
            cursorRawQuery.close();
            return zMoveToFirst;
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

    @Override // defpackage.hz0
    public void c(int i) {
        this.a.a().delete("favorites", "f_id = ?", new String[]{String.valueOf(i)});
    }

    @Override // defpackage.hz0
    public int d(xc1 xc1Var) {
        int iC = -1;
        if (xc1Var == null || xc1Var.h()) {
            return -1;
        }
        boolean z = xc1Var.c() <= 0;
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            try {
                sQLiteDatabaseA.beginTransaction();
                if (z) {
                    sQLiteDatabaseA.delete("favorites", "f_url = ?", new String[]{xc1Var.g()});
                }
                int iD = xc1Var.d();
                if (z && iD == -1) {
                    try {
                        Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("select max(f_order) from favorites", null);
                        try {
                            if (cursorRawQuery.moveToNext()) {
                                iD = cursorRawQuery.getInt(0) + 1;
                            }
                            cursorRawQuery.close();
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
                        e.printStackTrace();
                    }
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("f_url", xc1Var.g());
                contentValues.put("f_title", xc1Var.e());
                contentValues.put("f_order", Integer.valueOf(iD));
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                contentValues.put("updated_at", Long.valueOf(jCurrentTimeMillis));
                if (z) {
                    contentValues.put("created_at", Long.valueOf(jCurrentTimeMillis));
                    iC = (int) sQLiteDatabaseA.insert("favorites", null, contentValues);
                } else if (sQLiteDatabaseA.update("favorites", contentValues, "f_id = ?", new String[]{String.valueOf(xc1Var.c())}) > 0) {
                    iC = xc1Var.c();
                }
                sQLiteDatabaseA.setTransactionSuccessful();
            } catch (Throwable th3) {
                sQLiteDatabaseA.endTransaction();
                throw th3;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        sQLiteDatabaseA.endTransaction();
        return iC;
    }

    @Override // defpackage.hz0
    public xc1 e(int i) throws Throwable {
        Throwable th;
        xc1 xc1Var = null;
        if (i < 0) {
            return null;
        }
        try {
            Cursor cursorQuery = this.a.a().query("favorites", new String[]{"f_url", "f_title", "f_order"}, "f_id = ?", new String[]{String.valueOf(i)}, null, null, null, "1");
            try {
                if (cursorQuery.moveToNext()) {
                    xc1 xc1Var2 = new xc1();
                    try {
                        xc1Var2.m(i);
                        xc1Var2.q(cursorQuery.getString(0));
                        xc1Var2.o(cursorQuery.getString(1));
                        xc1Var2.n(cursorQuery.getInt(2));
                        xc1Var = xc1Var2;
                    } catch (Throwable th2) {
                        th = th2;
                        xc1Var = xc1Var2;
                        if (cursorQuery == null) {
                            throw th;
                        }
                        try {
                            cursorQuery.close();
                            throw th;
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                            throw th;
                        }
                    }
                }
                cursorQuery.close();
                return xc1Var;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return xc1Var;
        }
    }

    @Override // defpackage.hz0
    public void f(int i, int i2) {
        List listH = h();
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            if (i2 > i) {
                while (i < i2) {
                    int i3 = i + 1;
                    Collections.swap(listH, i, i3);
                    i = i3;
                }
            } else {
                while (i > i2) {
                    Collections.swap(listH, i, i - 1);
                    i--;
                }
            }
            sQLiteDatabaseA.beginTransaction();
            ContentValues contentValues = new ContentValues();
            int size = listH.size();
            for (int i4 = 0; i4 < size; i4++) {
                contentValues.put("f_order", Integer.valueOf(i4));
                sQLiteDatabaseA.update("favorites", contentValues, "f_id = ?", new String[]{String.valueOf(((xc1) listH.get(i4)).c())});
            }
            sQLiteDatabaseA.setTransactionSuccessful();
            sQLiteDatabaseA.endTransaction();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    @Override // defpackage.hz0
    public void g(List list, boolean z) {
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xc1 xc1Var = (xc1) it.next();
            linkedHashMap.put(xc1Var.g(), xc1Var);
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        sQLiteDatabaseA.beginTransaction();
        try {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = sQLiteDatabaseA.query("favorites", new String[]{"f_id", "f_url"}, null, null, null, null, "f_id");
            while (true) {
                try {
                    i = 0;
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    int i2 = cursorQuery.getInt(0);
                    String string = cursorQuery.getString(1);
                    if (linkedHashMap.containsKey(string)) {
                        if (map.containsKey(string)) {
                            arrayList.add(Integer.valueOf(i2));
                        } else {
                            map.put(string, Integer.valueOf(i2));
                        }
                    } else if (z) {
                        arrayList.add(Integer.valueOf(i2));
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
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sQLiteDatabaseA.delete("favorites", "f_id = ?", new String[]{String.valueOf(((Integer) obj).intValue())});
            }
            for (xc1 xc1Var2 : linkedHashMap.values()) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("f_title", xc1Var2.e());
                contentValues.put("f_order", Integer.valueOf(xc1Var2.d()));
                Integer num = (Integer) map.get(xc1Var2.g());
                if (num == null) {
                    contentValues.put("f_url", xc1Var2.g());
                    sQLiteDatabaseA.insertOrThrow("favorites", null, contentValues);
                } else {
                    sQLiteDatabaseA.update("favorites", contentValues, "f_id = ?", new String[]{num.toString()});
                }
            }
            sQLiteDatabaseA.setTransactionSuccessful();
            sQLiteDatabaseA.endTransaction();
        } catch (Throwable th3) {
            sQLiteDatabaseA.endTransaction();
            throw th3;
        }
    }

    @Override // defpackage.hz0
    public List h() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.a.a().query("favorites", new String[]{"f_id", "f_url", "f_title", "f_order"}, null, null, null, null, "f_order, f_url");
            while (cursorQuery.moveToNext()) {
                try {
                    xc1 xc1Var = new xc1(cursorQuery.getString(1), cursorQuery.getString(2));
                    xc1Var.m(cursorQuery.getInt(0));
                    xc1Var.n(cursorQuery.getInt(3));
                    arrayList.add(xc1Var);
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

    @Override // defpackage.i01
    public boolean i(List list, List list2, String str, String str2) {
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        sQLiteDatabaseA.beginTransaction();
        try {
            if (!j().equals(list)) {
                sQLiteDatabaseA.endTransaction();
                return false;
            }
            ArrayList arrayList = new ArrayList(list2.size());
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                qa qaVar = (qa) it.next();
                xc1 xc1Var = new xc1(qaVar.c(), qaVar.b());
                xc1Var.n(qaVar.a());
                arrayList.add(xc1Var);
            }
            g(arrayList, true);
            n(sQLiteDatabaseA);
            sQLiteDatabaseA.execSQL("INSERT OR REPLACE INTO favorite_sync_receipts VALUES (?, ?)", new Object[]{str, str2});
            sQLiteDatabaseA.setTransactionSuccessful();
            sQLiteDatabaseA.endTransaction();
            xh3.e().m(true);
            return true;
        } catch (Throwable th) {
            sQLiteDatabaseA.endTransaction();
            throw th;
        }
    }

    @Override // defpackage.i01
    public List j() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = this.a.a().query("favorites", new String[]{"f_url", "f_title", "f_order"}, null, null, null, null, "f_url, f_id");
        while (cursorQuery.moveToNext()) {
            try {
                String string = cursorQuery.getString(0);
                if (string == null || string.isEmpty()) {
                    throw new IllegalStateException("Invalid local favorite URL");
                }
                arrayList.add(new qa(string, cursorQuery.isNull(1) ? "" : cursorQuery.getString(1), cursorQuery.getInt(2)));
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
    }

    @Override // defpackage.hz0
    public List l(String str, int i) {
        ArrayList arrayList = new ArrayList();
        m22 m22VarD = rc0.d(str, "f_title", "f_url");
        if (m22VarD == null) {
            return arrayList;
        }
        try {
            Cursor cursorQuery = this.a.a().query("favorites", new String[]{"f_id", "f_url", "f_title"}, (String) m22VarD.a, (String[]) m22VarD.b, null, null, "f_id desc", i <= 0 ? null : String.valueOf(i));
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(xc1.i(cursorQuery.getInt(0), cursorQuery.getString(1), cursorQuery.getString(2)));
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

    public final void n(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS favorite_sync_receipts (state_key TEXT PRIMARY KEY, operation_id TEXT NOT NULL)");
    }
}
