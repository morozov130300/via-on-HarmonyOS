package defpackage;

import android.content.Context;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class vq {
    public static oq a(Context context, int i) {
        switch (i) {
            case 1:
                return b(context, i, mb2.g1, dc2.B8);
            case 2:
                return b(context, i, mb2.R0, dc2.L0);
            case 3:
                return b(context, i, mb2.T0, dc2.n6);
            case 4:
                return b(context, i, mb2.U, dc2.Z3);
            case 5:
                return b(context, i, mb2.V0, dc2.V6);
            case 6:
                return b(context, i, mb2.b1, dc2.Vc);
            case 7:
                return b(context, i, mb2.m, dc2.g);
            case 8:
                return b(context, i, mb2.p1, dc2.n3);
            case 9:
                return b(context, i, mb2.g2, dc2.He);
            case 10:
                return b(context, i, mb2.a1, dc2.Mc);
            case 11:
                return b(context, i, mb2.p0, dc2.B5);
            case 12:
                return b(context, i, mb2.I1, dc2.Rb);
            case 13:
                return b(context, i, mb2.i1, dc2.Zb);
            case 14:
                return b(context, i, mb2.i2, dc2.Je);
            case 15:
                return b(context, i, mb2.p2, dc2.eg);
            case 16:
                return b(context, i, mb2.w0, dc2.P5);
            case 17:
                return b(context, i, mb2.U0, dc2.C6);
            case 18:
                return b(context, i, mb2.Y0, dc2.Bb);
            case 19:
                return b(context, i, mb2.n2, dc2.w);
            case 20:
                return b(context, i, mb2.d1, dc2.u8);
            case 21:
            case 22:
            default:
                return b(context, 22, 0, 0);
            case 23:
                return b(context, i, mb2.O0, dc2.P7);
            case 24:
                return b(context, i, mb2.X0, dc2.K9);
            case 25:
                return b(context, i, mb2.Z0, dc2.ac);
            case 26:
                return b(context, i, mb2.c1, dc2.hd);
            case 27:
                return b(context, i, mb2.L1, dc2.Tc);
            case 28:
                return b(context, i, mb2.k, dc2.y0);
            case 29:
                return b(context, i, mb2.t0, dc2.pd);
            case 30:
                return b(context, i, mb2.H1, dc2.N9);
            case 31:
                return b(context, i, mb2.S0, dc2.l1);
            case 32:
                return b(context, i, mb2.v1, dc2.Ka);
            case 33:
                return b(context, i, mb2.A1, dc2.Va);
            case 34:
                return b(context, i, mb2.p, dc2.q);
            case 35:
                return b(context, i, mb2.Z, dc2.T2);
            case 36:
                return b(context, i, mb2.W0, dc2.ab);
            case 37:
                return b(context, i, mb2.q, dc2.s9);
            case 38:
                return b(context, i, mb2.x0, dc2.R5);
            case 39:
                return b(context, i, mb2.Q0, dc2.J);
            case 40:
                return b(context, i, mb2.n, dc2.i);
            case 41:
                return b(context, i, mb2.E1, dc2.jb);
        }
    }

    public static oq b(Context context, int i, int i2, int i3) {
        return new oq(i, i33.a(context, i2), i3 == 0 ? null : context.getString(i3));
    }

    public static Set c() {
        HashSet hashSet = new HashSet();
        int[] iArr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 24, 25, 26, 23, 27, 28, 29, 30, 31, 32, 33, 40, 34, 35, 36, 37, 38, 39, 41};
        for (int i = 0; i < 39; i++) {
            hashSet.add(Integer.valueOf(iArr[i]));
        }
        return hashSet;
    }
}
