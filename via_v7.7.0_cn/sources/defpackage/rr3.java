package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.EncodeHintType;
import com.google.zxing.ReaderException;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class rr3 {
    public static final ab a = new ab();

    public static Bitmap a(String str, int i) {
        return b(str, i, null);
    }

    public static Bitmap b(String str, int i, Bitmap bitmap) {
        try {
            HashMap map = new HashMap();
            map.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            map.put(EncodeHintType.MARGIN, 1);
            Bitmap bitmapC = a.c(str, BarcodeFormat.QR_CODE, i, i, map);
            if (bitmap != null && bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
                Canvas canvas = new Canvas(bitmapC);
                Paint paint = new Paint(1);
                paint.setColor(-1);
                int iMin = str.length() < 128 ? Math.min(i / 5, 84) : Math.min(i / 7, 52);
                if (Math.min(iMin / bitmap.getHeight(), 1.0f) < 1.0f) {
                    bitmap = Bitmap.createScaledBitmap(bitmap, iMin, iMin, true);
                } else {
                    iMin = bitmap.getHeight();
                }
                float f = (i - iMin) >> 1;
                canvas.drawBitmap(bitmap, f, f, paint);
                canvas.save();
            }
            return bitmapC;
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String c(int i, int i2, int[] iArr, boolean z) throws ReaderException {
        mc2 mc2Var = new mc2(i, i2, iArr, z);
        la2 la2Var = new la2();
        HashMap map = new HashMap();
        map.put(DecodeHintType.CHARACTER_SET, "utf-8");
        map.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        map.put(DecodeHintType.POSSIBLE_FORMATS, BarcodeFormat.QR_CODE);
        try {
            return la2Var.a(new pc(new we1(mc2Var)), map).f();
        } catch (ReaderException e) {
            if (!z) {
                throw e;
            }
            boolean z2 = false;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                int i4 = iArr[i3] >>> 24;
                z2 |= i4 < 255;
                iArr[i3] = (255 - i4) * 65793;
            }
            if (z2) {
                return la2Var.a(new pc(new we1(new mc2(i, i2, iArr))), map).f();
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:34:? A[SYNTHETIC] */
    public static String d(Bitmap bitmap) throws Throwable {
        Bitmap bitmap2;
        Throwable th;
        if (bitmap == null) {
            return "";
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap2 = bitmap;
            try {
                try {
                    bitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
                    String strC = c(width, height, iArr, bitmap2.hasAlpha());
                    if (!bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    return strC;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    if (!bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    return "";
                }
            } catch (Throwable th2) {
                th = th2;
                th = th;
                if (!bitmap2.isRecycled()) {
                    throw th;
                }
                bitmap2.recycle();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bitmap2 = bitmap;
        } catch (Throwable th3) {
            th = th3;
            bitmap2 = bitmap;
            th = th;
            if (!bitmap2.isRecycled()) {
                throw th;
            }
            bitmap2.recycle();
            throw th;
        }
    }
}
