package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class bf0 extends SQLiteOpenHelper implements oc0 {
    public static SQLiteDatabase c;

    public bf0(Context context) {
        super(context, "via", (SQLiteDatabase.CursorFactory) null, 12);
        rc0.b(4194304);
    }

    @Override // defpackage.oc0
    public SQLiteDatabase a() {
        SQLiteDatabase sQLiteDatabase = c;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            c = getWritableDatabase();
        }
        return c;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        ym1.a(sQLiteDatabase);
        gn1.a(sQLiteDatabase);
        en1.k(sQLiteDatabase);
        pn1.a(sQLiteDatabase);
        tn1.g(sQLiteDatabase);
        rn1.i(sQLiteDatabase);
        an1.E(sQLiteDatabase);
        yn1.f(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ym1.c(sQLiteDatabase, i, i2);
        gn1.d(sQLiteDatabase, i, i2);
        en1.o(sQLiteDatabase, i, i2);
        pn1.d(sQLiteDatabase, i, i2);
        tn1.h(sQLiteDatabase, i, i2);
        rn1.l(sQLiteDatabase, i, i2);
        an1.L(sQLiteDatabase, i, i2);
        yn1.g(sQLiteDatabase, i, i2);
    }
}
