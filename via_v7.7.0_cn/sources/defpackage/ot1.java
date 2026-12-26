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
public final class ot1 extends vz1 {
    public static final vz1[] b = new vz1[0];
    public final vz1[] a;

    public ot1(Map map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new qt1(map));
            }
            if (collection.contains(BarcodeFormat.CODE_39)) {
                arrayList.add(new zy(z));
            }
            if (collection.contains(BarcodeFormat.CODE_93)) {
                arrayList.add(new bz());
            }
            if (collection.contains(BarcodeFormat.CODE_128)) {
                arrayList.add(new yy());
            }
            if (collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new gf1());
            }
            if (collection.contains(BarcodeFormat.CODABAR)) {
                arrayList.add(new wy());
            }
            if (collection.contains(BarcodeFormat.RSS_14)) {
                arrayList.add(new nc2());
            }
            if (collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                arrayList.add(new oc2());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new qt1(map));
            arrayList.add(new zy());
            arrayList.add(new wy());
            arrayList.add(new bz());
            arrayList.add(new yy());
            arrayList.add(new gf1());
            arrayList.add(new nc2());
            arrayList.add(new oc2());
        }
        this.a = (vz1[]) arrayList.toArray(b);
    }

    @Override // defpackage.vz1
    public sh2 c(int i, tc tcVar, Map map) throws NotFoundException {
        for (vz1 vz1Var : this.a) {
            try {
                return vz1Var.c(i, tcVar, map);
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.vz1, defpackage.de2
    public void reset() {
        for (vz1 vz1Var : this.a) {
            vz1Var.reset();
        }
    }
}
