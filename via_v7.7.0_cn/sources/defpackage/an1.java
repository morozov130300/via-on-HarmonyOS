package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class an1 implements dj {
    public final oc0 a;

    public an1(oc0 oc0Var) {
        this.a = oc0Var;
    }

    public static void E(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE bookmark_items(_id TEXT PRIMARY KEY,url TEXT,title TEXT,folder_id TEXT,ordering INTEGER,last_updated_at INTEGER DEFAULT 0,created_at INTEGER DEFAULT 0)");
        sQLiteDatabase.execSQL("CREATE TABLE bookmark_folders(_id TEXT PRIMARY KEY,title TEXT,parent_folder_id TEXT,ordering INTEGER,created_at INTEGER DEFAULT 0,last_updated_at INTEGER DEFAULT 0)");
    }

    public static void G(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS bookmark_sync_receipts (state_key TEXT PRIMARY KEY, operation_id TEXT NOT NULL)");
    }

    public static void H(SQLiteDatabase sQLiteDatabase, ni niVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", niVar.b());
        contentValues.put("title", niVar.e());
        contentValues.put("parent_folder_id", f53.k(niVar.d()));
        contentValues.put("ordering", Integer.valueOf(niVar.c()));
        contentValues.put("last_updated_at", Long.valueOf(niVar.f()));
        contentValues.put("created_at", Long.valueOf(niVar.a()));
        sQLiteDatabase.insertOrThrow("bookmark_folders", null, contentValues);
    }

    public static void I(SQLiteDatabase sQLiteDatabase, wi wiVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", wiVar.c());
        contentValues.put("url", wiVar.g());
        contentValues.put("title", wiVar.e());
        contentValues.put("folder_id", f53.k(wiVar.b()));
        contentValues.put("ordering", Integer.valueOf(wiVar.d()));
        contentValues.put("last_updated_at", Long.valueOf(wiVar.f()));
        contentValues.put("created_at", Long.valueOf(wiVar.a()));
        sQLiteDatabase.insertOrThrow("bookmark_items", null, contentValues);
    }

    public static void L(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i <= 9) {
            E(sQLiteDatabase);
        }
    }

    @Override // defpackage.dj
    public Map A(String... strArr) {
        String str;
        String[] strArr2;
        String str2;
        if (strArr == null || strArr.length == 0) {
            str = null;
            strArr2 = null;
        } else {
            if (strArr.length == 1) {
                str2 = "parent_folder_id = ?";
            } else {
                str2 = "parent_folder_id in " + rc0.e(strArr.length);
            }
            strArr2 = strArr;
            str = str2;
        }
        try {
            Cursor cursorQuery = this.a.a().query("bookmark_folders", new String[]{"parent_folder_id", "COUNT(*)"}, str, strArr2, "parent_folder_id", null, null);
            try {
                HashMap map = new HashMap();
                while (cursorQuery.moveToNext()) {
                    map.put(f53.m(cursorQuery.getString(0)), Integer.valueOf(cursorQuery.getInt(1)));
                }
                cursorQuery.close();
                return map;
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
            return Collections.EMPTY_MAP;
        }
    }

    @Override // defpackage.dj
    public List B(String str, String[] strArr, int i) {
        String[] strArr2;
        String str2;
        if (str != null) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                String str3 = "%_" + strTrim + "%";
                String strConcat = strTrim.concat("%");
                if (strArr == null || strArr.length == 0) {
                    strArr2 = new String[]{str3, strConcat};
                    str2 = "title like ? or title like ?";
                } else {
                    str2 = "parent_folder_id in " + rc0.e(strArr.length) + " and (title like ? or title like ?)";
                    strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length + 2);
                    strArr2[strArr.length] = str3;
                    strArr2[strArr.length + 1] = strConcat;
                }
                try {
                    Cursor cursorQuery = this.a.a().query("bookmark_folders", new String[]{"_id", "title", "parent_folder_id", "ordering", "last_updated_at", "created_at"}, str2, strArr2, null, null, null, i <= 0 ? null : String.valueOf(i));
                    while (cursorQuery.moveToNext()) {
                        try {
                            ni niVar = new ni();
                            niVar.m(cursorQuery.getString(0));
                            niVar.p(cursorQuery.getString(1));
                            niVar.o(f53.k(cursorQuery.getString(2)));
                            niVar.n(cursorQuery.getInt(3));
                            niVar.q(cursorQuery.getLong(4));
                            niVar.l(cursorQuery.getLong(5));
                            arrayList.add(niVar);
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
        }
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.dj
    public List C(String str, String[] strArr, int i) {
        String str2;
        String[] strArr2;
        m22 m22VarD = rc0.d(str, "title", "url");
        if (m22VarD == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        if (strArr == null || strArr.length <= 0) {
            str2 = (String) m22VarD.a;
            strArr2 = (String[]) m22VarD.b;
        } else {
            str2 = "folder_id in " + rc0.e(strArr.length) + " and (" + ((String) m22VarD.a) + ")";
            strArr2 = (String[]) y6.a(strArr, (String[]) m22VarD.b);
        }
        try {
            Cursor cursorQuery = this.a.a().query("bookmark_items", new String[]{"_id", "url", "title", "folder_id", "ordering", "last_updated_at", "created_at"}, str2, strArr2, null, null, null, i <= 0 ? null : String.valueOf(i));
            try {
                F(cursorQuery);
                while (cursorQuery.moveToNext()) {
                    wi wiVar = new wi();
                    wiVar.j(cursorQuery.getString(0));
                    wiVar.n(cursorQuery.getString(1));
                    wiVar.l(cursorQuery.getString(2));
                    wiVar.i(f53.k(cursorQuery.getString(3)));
                    wiVar.k(cursorQuery.getInt(4));
                    wiVar.m(cursorQuery.getLong(5));
                    wiVar.h(cursorQuery.getLong(6));
                    arrayList.add(wiVar);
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
        } catch (Exception e) {
            he3.j(e);
            return arrayList;
        }
    }

    @Override // defpackage.dj
    public boolean D(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            sQLiteDatabaseA.beginTransaction();
            for (String str : strArr) {
                sQLiteDatabaseA.delete("bookmark_items", "folder_id = ?", new String[]{str});
            }
            sQLiteDatabaseA.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            he3.j(e);
            return false;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    public final void F(Cursor cursor) {
        rc0.a(cursor, 4194304);
    }

    public final List J() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = this.a.a().query("bookmark_folders", new String[]{"_id", "title", "parent_folder_id", "ordering", "last_updated_at", "created_at"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                ni niVar = new ni();
                niVar.m(cursorQuery.getString(0));
                niVar.p(cursorQuery.getString(1));
                niVar.o(f53.k(cursorQuery.getString(2)));
                niVar.n(cursorQuery.getInt(3));
                niVar.q(cursorQuery.getLong(4));
                niVar.l(cursorQuery.getLong(5));
                arrayList.add(niVar);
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

    public final List K() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = this.a.a().query("bookmark_items", new String[]{"_id", "url", "title", "folder_id", "ordering", "last_updated_at", "created_at"}, null, null, null, null, null);
        try {
            F(cursorQuery);
            while (cursorQuery.moveToNext()) {
                wi wiVar = new wi();
                wiVar.j(cursorQuery.getString(0));
                wiVar.n(cursorQuery.getString(1));
                wiVar.l(cursorQuery.getString(2));
                wiVar.i(f53.k(cursorQuery.getString(3)));
                wiVar.k(cursorQuery.getInt(4));
                wiVar.m(cursorQuery.getLong(5));
                wiVar.h(cursorQuery.getLong(6));
                arrayList.add(wiVar);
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
    }

    @Override // defpackage.dj
    public wi a(String str) {
        if (mi.c(str)) {
            return null;
        }
        String[] strArrF = rc0.f(str);
        try {
            Cursor cursorQuery = this.a.a().query("bookmark_items", new String[]{"_id", "url", "title", "folder_id", "ordering", "last_updated_at", "created_at"}, "url in " + rc0.e(strArrF.length), strArrF, null, null, "ordering", "1");
            try {
                F(cursorQuery);
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                wi wiVar = new wi();
                wiVar.j(cursorQuery.getString(0));
                wiVar.n(cursorQuery.getString(1));
                wiVar.l(cursorQuery.getString(2));
                wiVar.i(f53.k(cursorQuery.getString(3)));
                wiVar.k(cursorQuery.getInt(4));
                wiVar.m(cursorQuery.getLong(5));
                wiVar.h(cursorQuery.getLong(6));
                cursorQuery.close();
                return wiVar;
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
            return null;
        }
        he3.j(e);
        return null;
    }

    @Override // defpackage.dj
    public boolean b(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            sQLiteDatabaseA.beginTransaction();
            for (String str : strArr) {
                sQLiteDatabaseA.delete("bookmark_items", "_id = ?", new String[]{str});
            }
            sQLiteDatabaseA.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            he3.j(e);
            return false;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    @Override // defpackage.dj
    public boolean c(List list) {
        int i;
        if (list == null || list.isEmpty()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            try {
                sQLiteDatabaseA.beginTransaction();
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    try {
                        wi wiVar = (wi) it.next();
                        if (wiVar != null && !f53.f(wiVar.c()) && !mi.c(wiVar.g())) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("url", wiVar.g());
                            contentValues.put("title", wiVar.e());
                            contentValues.put("folder_id", wiVar.b());
                            contentValues.put("ordering", Integer.valueOf(wiVar.d()));
                            contentValues.put("last_updated_at", Long.valueOf(wiVar.f()));
                            contentValues.put("created_at", Long.valueOf(wiVar.a()));
                            sQLiteDatabaseA.update("bookmark_items", contentValues, "_id = ?", new String[]{wiVar.c()});
                            i++;
                        }
                    } catch (Exception e) {
                        e = e;
                        he3.j(e);
                    }
                }
                sQLiteDatabaseA.setTransactionSuccessful();
            } catch (Exception e2) {
                e = e2;
                i = 0;
            }
            sQLiteDatabaseA.endTransaction();
            return i == list.size();
        } catch (Throwable th) {
            sQLiteDatabaseA.endTransaction();
            throw th;
        }
    }

    @Override // defpackage.dj
    public ni d(String str) {
        if (f53.f(str)) {
            return null;
        }
        try {
            Cursor cursorQuery = this.a.a().query("bookmark_folders", new String[]{"title", "parent_folder_id", "ordering", "last_updated_at", "created_at"}, "_id = ?", new String[]{str}, null, null, "ordering", "1");
            try {
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                ni niVar = new ni();
                niVar.m(str);
                niVar.p(cursorQuery.getString(0));
                niVar.o(f53.k(cursorQuery.getString(1)));
                niVar.n(cursorQuery.getInt(2));
                niVar.q(cursorQuery.getLong(3));
                niVar.l(cursorQuery.getLong(4));
                cursorQuery.close();
                return niVar;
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
            return null;
        }
        he3.j(e);
        return null;
    }

    @Override // defpackage.dj
    public boolean e(wi wiVar) {
        int i;
        boolean z = false;
        if (wiVar == null || f53.f(wiVar.c()) || mi.c(wiVar.g())) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            try {
                sQLiteDatabaseA.beginTransaction();
                sQLiteDatabaseA.delete("bookmark_items", "url = ?", new String[]{wiVar.g()});
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT MAX(ordering) FROM bookmark_items WHERE folder_id = ?", new String[]{wiVar.b()});
                    try {
                        i = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) + 1 : 0;
                        try {
                            cursorRawQuery.close();
                        } catch (Exception e) {
                            e = e;
                            he3.j(e);
                        }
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
                } catch (Exception e2) {
                    e = e2;
                    i = 0;
                }
                wiVar.k(i);
                ContentValues contentValues = new ContentValues();
                contentValues.put("_id", wiVar.c());
                contentValues.put("url", wiVar.g());
                contentValues.put("title", wiVar.e());
                contentValues.put("folder_id", wiVar.b());
                contentValues.put("ordering", Integer.valueOf(wiVar.d()));
                contentValues.put("last_updated_at", Long.valueOf(wiVar.f()));
                contentValues.put("created_at", Long.valueOf(wiVar.a()));
                z = sQLiteDatabaseA.insert("bookmark_items", null, contentValues) > 0;
                sQLiteDatabaseA.setTransactionSuccessful();
            } catch (Exception e3) {
                he3.j(e3);
            }
            sQLiteDatabaseA.endTransaction();
            return z;
        } catch (Throwable th3) {
            sQLiteDatabaseA.endTransaction();
            throw th3;
        }
    }

    @Override // defpackage.dj
    public boolean f(List list) {
        int i;
        if (list == null || list.isEmpty()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            try {
                sQLiteDatabaseA.beginTransaction();
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    try {
                        ni niVar = (ni) it.next();
                        if (niVar != null && !f53.f(niVar.b())) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("title", niVar.e());
                            contentValues.put("parent_folder_id", niVar.d());
                            contentValues.put("ordering", Integer.valueOf(niVar.c()));
                            contentValues.put("last_updated_at", Long.valueOf(niVar.f()));
                            contentValues.put("created_at", Long.valueOf(niVar.a()));
                            sQLiteDatabaseA.update("bookmark_folders", contentValues, "_id = ?", new String[]{niVar.b()});
                            i++;
                        }
                    } catch (Exception e) {
                        e = e;
                        he3.j(e);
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
        return i == list.size();
    }

    @Override // defpackage.dj
    public int g(String str) {
        int i = 0;
        if (str == null) {
            return 0;
        }
        try {
            Cursor cursorRawQuery = this.a.a().rawQuery("SELECT MAX(ordering) FROM bookmark_folders WHERE parent_folder_id = ?", new String[]{str});
            try {
                if (cursorRawQuery.moveToNext()) {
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

    @Override // defpackage.dj
    public ni h(String str) {
        if (f53.f(str)) {
            return null;
        }
        try {
            Cursor cursorQuery = this.a.a().query("bookmark_folders", new String[]{"_id", "parent_folder_id", "ordering", "last_updated_at", "created_at"}, "title = ?", new String[]{str}, null, null, "ordering", "1");
            try {
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                ni niVar = new ni();
                niVar.m(cursorQuery.getString(0));
                niVar.p(str);
                niVar.o(f53.k(cursorQuery.getString(1)));
                niVar.n(cursorQuery.getInt(2));
                niVar.q(cursorQuery.getLong(3));
                niVar.l(cursorQuery.getLong(4));
                cursorQuery.close();
                return niVar;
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
            return null;
        }
        he3.j(e);
        return null;
    }

    @Override // defpackage.dj
    public boolean i(String str, ni niVar) {
        if (!f53.f(str) && niVar != null) {
            SQLiteDatabase sQLiteDatabaseA = this.a.a();
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("title", niVar.e());
                contentValues.put("parent_folder_id", niVar.d());
                contentValues.put("ordering", Integer.valueOf(niVar.c()));
                contentValues.put("last_updated_at", Long.valueOf(niVar.f()));
                contentValues.put("created_at", Long.valueOf(niVar.a()));
                return sQLiteDatabaseA.update("bookmark_folders", contentValues, "_id = ?", new String[]{str}) > 0;
            } catch (Exception e) {
                he3.j(e);
            }
        }
        return false;
    }

    @Override // defpackage.dj
    public List j() {
        try {
            return J();
        } catch (Exception e) {
            he3.j(e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.dj
    public boolean k(ni niVar) {
        int i;
        boolean z = false;
        if (niVar == null || f53.f(niVar.b())) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            try {
                sQLiteDatabaseA.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("select max(ordering) from bookmark_folders", null);
                    try {
                        i = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) + 1 : 0;
                        try {
                            cursorRawQuery.close();
                        } catch (Exception e) {
                            e = e;
                            he3.j(e);
                        }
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
                } catch (Exception e2) {
                    e = e2;
                    i = 0;
                }
                niVar.n(i);
                ContentValues contentValues = new ContentValues();
                contentValues.put("_id", niVar.b());
                contentValues.put("title", niVar.e());
                contentValues.put("parent_folder_id", niVar.d());
                contentValues.put("ordering", Integer.valueOf(niVar.c()));
                contentValues.put("last_updated_at", Long.valueOf(niVar.f()));
                contentValues.put("created_at", Long.valueOf(niVar.a()));
                z = sQLiteDatabaseA.insert("bookmark_folders", null, contentValues) > 0;
                sQLiteDatabaseA.setTransactionSuccessful();
            } catch (Exception e3) {
                he3.j(e3);
            }
            sQLiteDatabaseA.endTransaction();
            return z;
        } catch (Throwable th3) {
            sQLiteDatabaseA.endTransaction();
            throw th3;
        }
    }

    @Override // defpackage.dj
    public boolean l() {
        return this.a.a().delete("bookmark_folders", null, null) > 0;
    }

    @Override // defpackage.dj
    public int m(String str) {
        int i = 0;
        if (str == null) {
            return 0;
        }
        try {
            Cursor cursorRawQuery = this.a.a().rawQuery("SELECT MAX(ordering) FROM bookmark_items WHERE folder_id = ?", new String[]{str});
            try {
                if (cursorRawQuery.moveToNext()) {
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

    @Override // defpackage.dj
    public void n(m22 m22Var, m22 m22Var2, String str, String str2) {
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        sQLiteDatabaseA.beginTransaction();
        try {
            if (!new HashSet((Collection) m22Var.a).equals(new HashSet(J())) || !new HashSet((Collection) m22Var.b).equals(new HashSet(K()))) {
                throw new IllegalStateException("Bookmarks changed during sync");
            }
            sQLiteDatabaseA.delete("bookmark_items", null, null);
            sQLiteDatabaseA.delete("bookmark_folders", null, null);
            Iterator it = ((List) m22Var2.a).iterator();
            while (it.hasNext()) {
                H(sQLiteDatabaseA, (ni) it.next());
            }
            Iterator it2 = ((List) m22Var2.b).iterator();
            while (it2.hasNext()) {
                I(sQLiteDatabaseA, (wi) it2.next());
            }
            G(sQLiteDatabaseA);
            sQLiteDatabaseA.execSQL("INSERT OR REPLACE INTO bookmark_sync_receipts (state_key, operation_id) VALUES (?, ?)", new Object[]{str, str2});
            sQLiteDatabaseA.setTransactionSuccessful();
            sQLiteDatabaseA.endTransaction();
        } catch (Throwable th) {
            sQLiteDatabaseA.endTransaction();
            throw th;
        }
    }

    @Override // defpackage.dj
    public List o(String str) {
        if (str == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.a.a().query("bookmark_items", new String[]{"_id", "url", "title", "ordering", "last_updated_at", "created_at"}, "folder_id = ?", new String[]{str}, null, null, null);
            try {
                F(cursorQuery);
                while (cursorQuery.moveToNext()) {
                    wi wiVar = new wi();
                    wiVar.j(cursorQuery.getString(0));
                    wiVar.n(cursorQuery.getString(1));
                    wiVar.l(cursorQuery.getString(2));
                    wiVar.i(str);
                    wiVar.k(cursorQuery.getInt(3));
                    wiVar.m(cursorQuery.getLong(4));
                    wiVar.h(cursorQuery.getLong(5));
                    arrayList.add(wiVar);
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
        } catch (Exception e) {
            he3.j(e);
            return arrayList;
        }
    }

    @Override // defpackage.dj
    public m22 p() {
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        sQLiteDatabaseA.beginTransaction();
        try {
            return m22.a(J(), K());
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    @Override // defpackage.dj
    public boolean q(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            sQLiteDatabaseA.beginTransaction();
            for (String str : strArr) {
                sQLiteDatabaseA.delete("bookmark_folders", "_id = ?", new String[]{str});
            }
            sQLiteDatabaseA.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            he3.j(e);
            return false;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    @Override // defpackage.dj
    public boolean r(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        G(sQLiteDatabaseA);
        Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT 1 FROM bookmark_sync_receipts WHERE state_key = ? AND operation_id = ?", new String[]{str, str2});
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

    @Override // defpackage.dj
    public boolean s(String str, wi wiVar) {
        if (!f53.f(str) && wiVar != null && !mi.c(wiVar.g())) {
            SQLiteDatabase sQLiteDatabaseA = this.a.a();
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("url", wiVar.g());
                contentValues.put("title", wiVar.e());
                contentValues.put("folder_id", wiVar.b());
                contentValues.put("ordering", Integer.valueOf(wiVar.d()));
                contentValues.put("last_updated_at", Long.valueOf(wiVar.f()));
                contentValues.put("created_at", Long.valueOf(wiVar.a()));
                sQLiteDatabaseA.update("bookmark_items", contentValues, "_id = ?", new String[]{str});
                return true;
            } catch (Exception e) {
                he3.j(e);
            }
        }
        return false;
    }

    @Override // defpackage.dj
    public boolean t(String str) {
        return !f53.f(str) && this.a.a().delete("bookmark_items", "_id = ?", new String[]{str}) > 0;
    }

    @Override // defpackage.dj
    public wi u(String str) {
        if (f53.f(str)) {
            return null;
        }
        try {
            Cursor cursorQuery = this.a.a().query("bookmark_items", new String[]{"url", "title", "folder_id", "ordering", "last_updated_at", "created_at"}, "_id = ?", new String[]{str}, null, null, "ordering", "1");
            try {
                F(cursorQuery);
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                wi wiVar = new wi();
                wiVar.j(str);
                wiVar.n(cursorQuery.getString(0));
                wiVar.l(cursorQuery.getString(1));
                wiVar.i(f53.k(cursorQuery.getString(2)));
                wiVar.k(cursorQuery.getInt(3));
                wiVar.m(cursorQuery.getLong(4));
                wiVar.h(cursorQuery.getLong(5));
                cursorQuery.close();
                return wiVar;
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
            return null;
        }
        he3.j(e);
        return null;
    }

    @Override // defpackage.dj
    public List v(String str) {
        if (str == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.a.a().query("bookmark_folders", new String[]{"_id", "title", "ordering", "last_updated_at", "created_at"}, "parent_folder_id = ?", new String[]{str}, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    ni niVar = new ni();
                    niVar.m(cursorQuery.getString(0));
                    niVar.p(cursorQuery.getString(1));
                    niVar.o(str);
                    niVar.n(cursorQuery.getInt(2));
                    niVar.q(cursorQuery.getLong(3));
                    niVar.l(cursorQuery.getLong(4));
                    arrayList.add(niVar);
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

    @Override // defpackage.dj
    public List w() {
        try {
            return K();
        } catch (Exception e) {
            he3.j(e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.dj
    public boolean x() {
        return this.a.a().delete("bookmark_items", null, null) > 0;
    }

    @Override // defpackage.dj
    public Map y(String... strArr) {
        String str;
        String[] strArr2;
        String str2;
        if (strArr == null || strArr.length == 0) {
            str = null;
            strArr2 = null;
        } else {
            if (strArr.length == 1) {
                str2 = "folder_id = ?";
            } else {
                str2 = "folder_id in " + rc0.e(strArr.length);
            }
            strArr2 = strArr;
            str = str2;
        }
        try {
            Cursor cursorQuery = this.a.a().query("bookmark_items", new String[]{"folder_id", "COUNT(*)"}, str, strArr2, "folder_id", null, null);
            try {
                HashMap map = new HashMap();
                while (cursorQuery.moveToNext()) {
                    map.put(f53.m(cursorQuery.getString(0)), Integer.valueOf(cursorQuery.getInt(1)));
                }
                cursorQuery.close();
                return map;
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
            return Collections.EMPTY_MAP;
        }
    }

    @Override // defpackage.dj
    public int z(List list, List list2) {
        int i;
        if ((list == null || list.isEmpty()) && (list2 == null || list2.isEmpty())) {
            return 0;
        }
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        try {
            sQLiteDatabaseA.beginTransaction();
            if (list != null) {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    ni niVar = (ni) it.next();
                    if (!f53.f(niVar.b())) {
                        sQLiteDatabaseA.delete("bookmark_folders", "_id = ?", new String[]{niVar.b()});
                        H(sQLiteDatabaseA, niVar);
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    wi wiVar = (wi) it2.next();
                    if (!f53.f(wiVar.c()) && !mi.c(wiVar.g())) {
                        sQLiteDatabaseA.delete("bookmark_items", "_id = ? OR (url = ? AND folder_id = ?)", new String[]{wiVar.c(), wiVar.g(), f53.k(wiVar.b())});
                        I(sQLiteDatabaseA, wiVar);
                        i++;
                    }
                }
            }
            sQLiteDatabaseA.setTransactionSuccessful();
            return i;
        } catch (Exception e) {
            he3.e(e);
            return 0;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }
}
