package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class fh3 extends lh3 {
    public final lh3 i = new go0();

    public static sh2 s(sh2 sh2Var) throws FormatException {
        String strF = sh2Var.f();
        if (strF.charAt(0) != '0') {
            throw FormatException.getFormatInstance();
        }
        sh2 sh2Var2 = new sh2(strF.substring(1), null, sh2Var.e(), BarcodeFormat.UPC_A);
        if (sh2Var.d() != null) {
            sh2Var2.g(sh2Var.d());
        }
        return sh2Var2;
    }

    @Override // defpackage.vz1, defpackage.de2
    public sh2 a(pc pcVar, Map map) {
        return s(this.i.a(pcVar, map));
    }

    @Override // defpackage.vz1, defpackage.de2
    public sh2 b(pc pcVar) {
        return s(this.i.b(pcVar));
    }

    @Override // defpackage.lh3, defpackage.vz1
    public sh2 c(int i, tc tcVar, Map map) {
        return s(this.i.c(i, tcVar, map));
    }

    @Override // defpackage.lh3
    public int l(tc tcVar, int[] iArr, StringBuilder sb) {
        return this.i.l(tcVar, iArr, sb);
    }

    @Override // defpackage.lh3
    public sh2 m(int i, tc tcVar, int[] iArr, Map map) {
        return s(this.i.m(i, tcVar, iArr, map));
    }

    @Override // defpackage.lh3
    public BarcodeFormat q() {
        return BarcodeFormat.UPC_A;
    }
}
