package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ym1 implements ah {
    public static final String[] b = {"id", "url", "title", "folder", "clickTimes", "updated_at", "created_at"};
    public final oc0 a;

    public ym1(oc0 oc0Var) {
        this.a = oc0Var;
    }

    public static void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE bookmarks(id INTEGER PRIMARY KEY,url TEXT,title TEXT,folder TEXT,clickTimes INTEGER,updated_at INTEGER DEFAULT 0,created_at INTEGER DEFAULT 0)");
    }

    public static void c(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i <= 2) {
            sQLiteDatabase.execSQL("CREATE TABLE bookmarks(id INTEGER PRIMARY KEY,url TEXT,title TEXT,folder TEXT,clickTimes INTEGER,updated_at INTEGER DEFAULT 0,created_at INTEGER DEFAULT 0)");
        }
        if (i < 8) {
            sQLiteDatabase.execSQL("ALTER TABLE bookmarks ADD COLUMN updated_at INTEGER DEFAULT 0;");
            sQLiteDatabase.execSQL("ALTER TABLE bookmarks ADD COLUMN created_at INTEGER DEFAULT 0;");
            ContentValues contentValues = new ContentValues();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            contentValues.put("updated_at", Long.valueOf(jCurrentTimeMillis));
            contentValues.put("created_at", Long.valueOf(jCurrentTimeMillis));
            sQLiteDatabase.update("bookmarks", contentValues, null, null);
        }
    }

    public final xc1 b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        xc1 xc1Var = new xc1();
        xc1Var.m(cursor.getInt(0));
        xc1Var.q(cursor.getString(1));
        xc1Var.o(cursor.getString(2));
        xc1Var.l(cursor.getString(3));
        xc1Var.n(cursor.getInt(4));
        xc1Var.p(cursor.getLong(5));
        xc1Var.k(cursor.getLong(6));
        return xc1Var;
    }

    @Override // defpackage.ah
    public List q() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.a.a().query("bookmarks", b, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    xc1 xc1VarB = b(cursorQuery);
                    if (xc1VarB != null) {
                        arrayList.add(xc1VarB);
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
}
