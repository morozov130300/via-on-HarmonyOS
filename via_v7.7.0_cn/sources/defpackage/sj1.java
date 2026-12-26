package defpackage;

import android.os.SystemClock;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class sj1 {
    public static sj1 b;
    public final HashMap a = new HashMap();

    public static sj1 a() {
        sj1 sj1Var = b;
        if (sj1Var != null) {
            return sj1Var;
        }
        sj1 sj1Var2 = new sj1();
        b = sj1Var2;
        return sj1Var2;
    }

    public int b(String str, boolean z) {
        int i;
        if (str == null || str.isEmpty()) {
            return 0;
        }
        tj1 tj1Var = (tj1) this.a.get(str);
        if (tj1Var == null) {
            tj1Var = new tj1();
        }
        int iA = tj1Var.a(z);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jB = jElapsedRealtime - tj1Var.b(z);
        if (jB >= 60000) {
            iA = 0;
        } else if (iA < 30) {
            if (jB <= 5000) {
                i = iA + 15;
            } else if (jB <= 10000) {
                i = iA + 10;
            } else {
                i = jB <= 30000 ? iA + 2 : iA + 1;
            }
            iA = Math.min(30, i);
        }
        tj1Var.c(z, iA);
        if (iA <= 30) {
            tj1Var.d(z, jElapsedRealtime);
        }
        this.a.put(str, tj1Var);
        if (iA < 30) {
            return 0;
        }
        return iA > 30 ? 2 : 1;
    }

    public void c(String str, boolean z, boolean z2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        tj1 tj1Var = (tj1) this.a.get(str);
        if (tj1Var == null) {
            tj1Var = new tj1();
        }
        if (tj1Var.a(z) > 30) {
            return;
        }
        if (z2) {
            tj1Var.c(z, 31);
        }
        tj1Var.d(z, SystemClock.elapsedRealtime());
        this.a.put(str, tj1Var);
    }
}
