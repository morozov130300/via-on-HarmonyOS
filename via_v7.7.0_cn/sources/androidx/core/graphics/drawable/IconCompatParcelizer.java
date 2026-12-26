package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import defpackage.zl3;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(zl3 zl3Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = zl3Var.p(iconCompat.a, 1);
        iconCompat.c = zl3Var.j(iconCompat.c, 2);
        iconCompat.d = zl3Var.r(iconCompat.d, 3);
        iconCompat.e = zl3Var.p(iconCompat.e, 4);
        iconCompat.f = zl3Var.p(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) zl3Var.r(iconCompat.g, 6);
        iconCompat.i = zl3Var.t(iconCompat.i, 7);
        iconCompat.j = zl3Var.t(iconCompat.j, 8);
        iconCompat.n();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, zl3 zl3Var) {
        zl3Var.x(true, true);
        iconCompat.o(zl3Var.f());
        int i = iconCompat.a;
        if (-1 != i) {
            zl3Var.F(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            zl3Var.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            zl3Var.H(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            zl3Var.F(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            zl3Var.F(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            zl3Var.H(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            zl3Var.J(str, 7);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            zl3Var.J(str2, 8);
        }
    }
}
