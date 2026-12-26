package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.oned.Code128Writer;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rt1 implements mr3 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BarcodeFormat.values().length];
            a = iArr;
            try {
                iArr[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[BarcodeFormat.CODABAR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @Override // defpackage.mr3
    public vc a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        mr3 jo0Var;
        switch (a.a[barcodeFormat.ordinal()]) {
            case 1:
                jo0Var = new jo0();
                break;
            case 2:
                jo0Var = new oh3();
                break;
            case 3:
                jo0Var = new ho0();
                break;
            case 4:
                jo0Var = new hh3();
                break;
            case 5:
                jo0Var = new ma2();
                break;
            case 6:
                jo0Var = new az();
                break;
            case 7:
                jo0Var = new cz();
                break;
            case 8:
                jo0Var = new Code128Writer();
                break;
            case 9:
                jo0Var = new hf1();
                break;
            case 10:
                jo0Var = new xy();
                break;
            default:
                gh3.a("No encoder available for format ", barcodeFormat);
                return null;
        }
        return jo0Var.a(str, barcodeFormat, i, i2, map);
    }
}
