package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rn1 implements tw2 {
    public final oc0 a;

    public rn1(oc0 oc0Var) {
        this.a = oc0Var;
    }

    public static void i(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE settings(id INTEGER PRIMARY KEY,title TEXT,content TEXT,note TEXT,flag INTEGER DEFAULT 0,type INTEGER DEFAULT 0,updated_at INTEGER DEFAULT 0,created_at INTEGER DEFAULT 0)");
    }

    public static void l(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i <= 8) {
            sQLiteDatabase.execSQL("CREATE TABLE settings(id INTEGER PRIMARY KEY,title TEXT,content TEXT,note TEXT,flag INTEGER DEFAULT 0,type INTEGER DEFAULT 0,updated_at INTEGER DEFAULT 0,created_at INTEGER DEFAULT 0)");
        }
    }

    @Override // defpackage.tw2
    public boolean a(int i) {
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        StringBuilder sb = new StringBuilder("id = ");
        sb.append(i);
        return sQLiteDatabaseA.delete("settings", sb.toString(), null) > 0;
    }

    @Override // defpackage.tw2
    public int b(rw2 rw2Var) {
        if (rw2Var == null) {
            return 0;
        }
        return (int) this.a.a().insert("settings", null, j(rw2Var));
    }

    @Override // defpackage.tw2
    public List c(int i) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.a.a().query("settings", null, "type = " + i, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    rw2 rw2VarK = k(cursorQuery);
                    if (rw2VarK != null) {
                        arrayList.add(rw2VarK);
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
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    @Override // defpackage.tw2
    public rw2 d(int i) {
        rw2 rw2VarK = null;
        try {
            Cursor cursorQuery = this.a.a().query("settings", null, "id = " + i, null, null, null, null, "1");
            try {
                if (cursorQuery.moveToNext()) {
                    rw2VarK = k(cursorQuery);
                }
                cursorQuery.close();
                return rw2VarK;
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
            return rw2VarK;
        }
    }

    @Override // defpackage.tw2
    public List e() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.a.a().query("settings", null, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    rw2 rw2VarK = k(cursorQuery);
                    if (rw2VarK != null) {
                        arrayList.add(rw2VarK);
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
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    @Override // defpackage.tw2
    public rw2 f(String str, int i) {
        if (str != null && !str.isEmpty()) {
            try {
                Cursor cursorQuery = this.a.a().query("settings", null, "type = ? and content = ?", new String[]{String.valueOf(i), str}, null, null, null, "1");
                try {
                    if (cursorQuery.moveToFirst()) {
                        rw2 rw2VarK = k(cursorQuery);
                        cursorQuery.close();
                        return rw2VarK;
                    }
                    cursorQuery.close();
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
            }
            he3.j(e);
        }
        return null;
    }

    @Override // defpackage.tw2
    public boolean g(int i, rw2 rw2Var) {
        SQLiteDatabase sQLiteDatabaseA = this.a.a();
        ContentValues contentValuesJ = j(rw2Var);
        StringBuilder sb = new StringBuilder("id = ");
        sb.append(i);
        return sQLiteDatabaseA.update("settings", contentValuesJ, sb.toString(), null) > 0;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00d4 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d6 A[ORIG_RETURN, RETURN] */
    @Override // defpackage.tw2
    public boolean h(List list) {
        int i;
        String str;
        int i2 = 0;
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
                        rw2 rw2Var = (rw2) it.next();
                        if (rw2Var != null) {
                            rw2Var.r(i2);
                            if (rw2Var.h() == 1 || rw2Var.h() == 2) {
                                try {
                                    str = "settings";
                                    try {
                                        Cursor cursorQuery = sQLiteDatabaseA.query("settings", new String[]{"content"}, "type = ? and content = ?", new String[]{String.valueOf(rw2Var.h()), rw2Var.a()}, null, null, null, "1");
                                        try {
                                            if (cursorQuery.moveToFirst()) {
                                                cursorQuery.close();
                                            } else {
                                                cursorQuery.close();
                                                sQLiteDatabaseA.delete(str, "content = ?", new String[]{rw2Var.a()});
                                            }
                                        } catch (Throwable th) {
                                            if (cursorQuery != null) {
                                                try {
                                                    cursorQuery.close();
                                                } catch (Throwable th2) {
                                                    th.addSuppressed(th2);
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        he3.j(e);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    str = "settings";
                                }
                            } else {
                                str = "settings";
                            }
                            try {
                                if (sQLiteDatabaseA.insert(str, null, j(rw2Var)) > 0) {
                                    i++;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                sQLiteDatabaseA.endTransaction();
                                if (i == list.size()) {
                                    return true;
                                }
                                return false;
                            }
                        }
                        i2 = 0;
                    } catch (Exception e4) {
                        e = e4;
                    }
                }
                sQLiteDatabaseA.setTransactionSuccessful();
            } catch (Throwable th3) {
                sQLiteDatabaseA.endTransaction();
                throw th3;
            }
        } catch (Exception e5) {
            e = e5;
            i = 0;
        }
        sQLiteDatabaseA.endTransaction();
        if (i == list.size()) {
            return true;
        }
        return false;
    }

    public final ContentValues j(rw2 rw2Var) {
        ContentValues contentValues = new ContentValues();
        if (rw2Var == null) {
            return contentValues;
        }
        if (rw2Var.d() > 0) {
            contentValues.put("id", Integer.valueOf(rw2Var.d()));
        }
        contentValues.put("title", rw2Var.g());
        contentValues.put("content", rw2Var.a());
        contentValues.put("note", rw2Var.f());
        contentValues.put("flag", Integer.valueOf(rw2Var.c()));
        contentValues.put("type", Integer.valueOf(rw2Var.h()));
        contentValues.put("updated_at", Long.valueOf(rw2Var.e()));
        contentValues.put("created_at", Long.valueOf(rw2Var.b()));
        return contentValues;
    }

    public final rw2 k(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            try {
                rw2 rw2Var = new rw2();
                rw2Var.r(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                rw2Var.u(cursor.getString(cursor.getColumnIndexOrThrow("title")));
                rw2Var.o(cursor.getString(cursor.getColumnIndexOrThrow("content")));
                rw2Var.t(cursor.getString(cursor.getColumnIndexOrThrow("note")));
                rw2Var.q(cursor.getInt(cursor.getColumnIndexOrThrow("flag")));
                rw2Var.v(cursor.getInt(cursor.getColumnIndexOrThrow("type")));
                rw2Var.s(cursor.getLong(cursor.getColumnIndexOrThrow("updated_at")));
                rw2Var.p(cursor.getLong(cursor.getColumnIndexOrThrow("created_at")));
                return rw2Var;
            } catch (Exception e) {
                he3.j(e);
            }
        }
        return null;
    }
}
