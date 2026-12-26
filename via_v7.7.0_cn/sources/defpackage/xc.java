package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class xc {
    public static int a(int i, int i2, int i3, int i4) {
        int i5 = 1;
        if (i > 0 && i2 > 0 && i3 > 0 && i4 > 0) {
            if (i2 <= i4 && i <= i3) {
                return 1;
            }
            int i6 = i2 / 2;
            int i7 = i / 2;
            while (i6 / i5 >= i4 && i7 / i5 >= i3) {
                i5 *= 2;
            }
        }
        return i5;
    }

    public static Bitmap b(Bitmap bitmap, int i, int i2) {
        if (bitmap != null && !bitmap.isRecycled() && i2 > 0 && i > 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (height > 0 && width > 0) {
                float f = i / i2;
                float f2 = width;
                float f3 = height;
                if (f2 / f3 > f) {
                    int iMin = Math.min((int) (f3 * f), width);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (width - iMin) / 2, 0, iMin, height);
                    return height > i2 ? Bitmap.createScaledBitmap(bitmapCreateBitmap, i, i2, true) : bitmapCreateBitmap;
                }
                int iMin2 = Math.min((int) (f2 / f), height);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, 0, (height - iMin2) / 2, width, iMin2);
                return width > i ? Bitmap.createScaledBitmap(bitmapCreateBitmap2, i, i2, true) : bitmapCreateBitmap2;
            }
        }
        return null;
    }

    public static Bitmap c(String str, int i, int i2) {
        if (str == null || str.isEmpty() || i2 <= 0 || i <= 0) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = a(options.outWidth, options.outHeight, i, i2);
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        if (bitmapDecodeFile == null) {
            return null;
        }
        return b(bitmapDecodeFile, i, i2);
    }
}
