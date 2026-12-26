package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qt1 extends vz1 {
    public static final lh3[] b = new lh3[0];
    public final lh3[] a;

    public qt1(Map map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new go0());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new fh3());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new io0());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new nh3());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new go0());
            arrayList.add(new io0());
            arrayList.add(new nh3());
        }
        this.a = (lh3[]) arrayList.toArray(b);
    }

    @Override // defpackage.vz1
    public sh2 c(int i, tc tcVar, Map map) throws NotFoundException {
        int[] iArrP = lh3.p(tcVar);
        for (lh3 lh3Var : this.a) {
            try {
                sh2 sh2VarM = lh3Var.m(i, tcVar, iArrP, map);
                boolean z = sh2VarM.b() == BarcodeFormat.EAN_13 && sh2VarM.f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                boolean z2 = collection == null || collection.contains(BarcodeFormat.UPC_A);
                if (!z || !z2) {
                    return sh2VarM;
                }
                sh2 sh2Var = new sh2(sh2VarM.f().substring(1), sh2VarM.c(), sh2VarM.e(), BarcodeFormat.UPC_A);
                sh2Var.g(sh2VarM.d());
                return sh2Var;
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.vz1, defpackage.de2
    public void reset() {
        for (lh3 lh3Var : this.a) {
            lh3Var.reset();
        }
    }
}
