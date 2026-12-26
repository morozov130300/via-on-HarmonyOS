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
public final class pt1 implements de2 {
    public static final de2[] c = new de2[0];
    public Map a;
    public de2[] b;

    @Override // defpackage.de2
    public sh2 a(pc pcVar, Map map) {
        e(map);
        return c(pcVar);
    }

    @Override // defpackage.de2
    public sh2 b(pc pcVar) {
        e(null);
        return c(pcVar);
    }

    public final sh2 c(pc pcVar) throws NotFoundException {
        de2[] de2VarArr = this.b;
        if (de2VarArr != null) {
            for (de2 de2Var : de2VarArr) {
                if (Thread.currentThread().isInterrupted()) {
                    throw NotFoundException.getNotFoundInstance();
                }
                try {
                    return de2Var.a(pcVar, this.a);
                } catch (ReaderException unused) {
                }
            }
            Map map = this.a;
            if (map != null && map.containsKey(DecodeHintType.ALSO_INVERTED)) {
                pcVar.a().g();
                for (de2 de2Var2 : this.b) {
                    if (Thread.currentThread().isInterrupted()) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    try {
                        return de2Var2.a(pcVar, this.a);
                    } catch (ReaderException unused2) {
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public sh2 d(pc pcVar) {
        if (this.b == null) {
            e(null);
        }
        return c(pcVar);
    }

    public void e(Map map) {
        this.a = map;
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z2 = collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.UPC_E) || collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.CODABAR) || collection.contains(BarcodeFormat.CODE_39) || collection.contains(BarcodeFormat.CODE_93) || collection.contains(BarcodeFormat.CODE_128) || collection.contains(BarcodeFormat.ITF) || collection.contains(BarcodeFormat.RSS_14) || collection.contains(BarcodeFormat.RSS_EXPANDED);
            if (z2 && !z) {
                arrayList.add(new ot1(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new la2());
            }
            if (z2 && z) {
                arrayList.add(new ot1(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z) {
                arrayList.add(new ot1(map));
            }
            arrayList.add(new la2());
            if (z) {
                arrayList.add(new ot1(map));
            }
        }
        this.b = (de2[]) arrayList.toArray(c);
    }

    @Override // defpackage.de2
    public void reset() {
        de2[] de2VarArr = this.b;
        if (de2VarArr != null) {
            for (de2 de2Var : de2VarArr) {
                de2Var.reset();
            }
        }
    }
}
