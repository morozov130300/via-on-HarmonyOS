package defpackage;

import android.content.SharedPreferences;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class y34 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final /* synthetic */ b44 e;

    public /* synthetic */ y34(b44 b44Var, String str, long j, x34 x34Var) {
        this.e = b44Var;
        c82.d("health_monitor");
        c82.a(j > 0);
        this.a = "health_monitor:start";
        this.b = "health_monitor:count";
        this.c = "health_monitor:value";
        this.d = j;
    }

    public final Pair a() {
        long jAbs;
        this.e.h();
        this.e.h();
        long jC = c();
        if (jC == 0) {
            d();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jC - this.e.a.a().a());
        }
        long j = this.d;
        if (jAbs < j) {
            return null;
        }
        if (jAbs > j + j) {
            d();
            return null;
        }
        String string = this.e.o().getString(this.c, null);
        long j2 = this.e.o().getLong(this.b, 0L);
        d();
        return (string == null || j2 <= 0) ? b44.y : new Pair(string, Long.valueOf(j2));
    }

    public final void b(String str, long j) {
        this.e.h();
        if (c() == 0) {
            d();
        }
        if (str == null) {
            str = "";
        }
        long j2 = this.e.o().getLong(this.b, 0L);
        b44 b44Var = this.e;
        if (j2 <= 0) {
            SharedPreferences.Editor editorEdit = b44Var.o().edit();
            editorEdit.putString(this.c, str);
            editorEdit.putLong(this.b, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = b44Var.a.N().u().nextLong() & Long.MAX_VALUE;
        long j3 = j2 + 1;
        long j4 = Long.MAX_VALUE / j3;
        SharedPreferences.Editor editorEdit2 = this.e.o().edit();
        if (jNextLong < j4) {
            editorEdit2.putString(this.c, str);
        }
        editorEdit2.putLong(this.b, j3);
        editorEdit2.apply();
    }

    public final long c() {
        return this.e.o().getLong(this.a, 0L);
    }

    public final void d() {
        this.e.h();
        long jA = this.e.a.a().a();
        SharedPreferences.Editor editorEdit = this.e.o().edit();
        editorEdit.remove(this.b);
        editorEdit.remove(this.c);
        editorEdit.putLong(this.a, jA);
        editorEdit.apply();
    }
}
