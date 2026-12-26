package defpackage;

import android.content.ContentValues;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pn1 implements xl2 {
    public final oc0 a;

    public pn1(oc0 oc0Var) {
        this.a = oc0Var;
    }

    public static void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE addons(id INTEGER PRIMARY KEY,oid INTEGER,name TEXT,author TEXT,url TEXT,info TEXT,code LONGTEXT,flag INTEGER DEFAULT 0)");
    }

    public static void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i <= 1) {
            sQLiteDatabase.execSQL("CREATE TABLE addons(id INTEGER PRIMARY KEY,oid INTEGER,name TEXT,author TEXT,url TEXT,info TEXT,code LONGTEXT)");
        }
        if (i <= 5) {
            sQLiteDatabase.execSQL("ALTER TABLE addons ADD COLUMN flag INTEGER DEFAULT 0");
            r82 r82VarJ = sg1.j();
            int[] iArrI1 = r82VarJ == null ? new int[0] : r82VarJ.i1();
            if (iArrI1.length > 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("flag", (Integer) 1);
                String[] strArr = new String[iArrI1.length];
                for (int i3 = 0; i3 < iArrI1.length; i3++) {
                    strArr[i3] = String.valueOf(iArrI1[i3]);
                }
                sQLiteDatabase.update("addons", contentValues, "id in " + rc0.e(iArrI1.length), strArr);
                r82VarJ.F1(new int[0]);
            }
        }
    }

    @Override // defpackage.xl2
    public void b() {
        this.a.a().delete("addons", null, null);
    }

    public final void c(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 28 && (cursor instanceof AbstractWindowedCursor)) {
            ((AbstractWindowedCursor) cursor).setWindow(pc0.a("largeWindow", 10485760L));
            return;
        }
        try {
            Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
            declaredField.setAccessible(true);
            declaredField.set(null, 5242880);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.xl2
    public List r() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.a.a().query("addons", new String[]{"id", "oid", "url", "name", "flag", "code"}, null, null, null, null, "id desc");
            try {
                c(cursorQuery);
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(3);
                    String string2 = cursorQuery.getString(5);
                    v2 v2Var = new v2();
                    v2Var.u(cursorQuery.getString(2));
                    v2Var.n(string2);
                    if (string == null || string.isEmpty()) {
                        string = jr2.a(yv0.a(string2));
                    }
                    v2Var.r(string);
                    v2Var.p(cursorQuery.getInt(0));
                    v2Var.s(cursorQuery.getInt(1));
                    v2Var.o(cursorQuery.getInt(4));
                    arrayList.add(v2Var);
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
            e.printStackTrace();
            return arrayList;
        }
    }
}
