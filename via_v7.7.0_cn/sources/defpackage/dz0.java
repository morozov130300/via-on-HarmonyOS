package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class dz0 {
    public static final PorterDuffColorFilter a = new PorterDuffColorFilter(-3355444, PorterDuff.Mode.MULTIPLY);

    public static String a(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf("://");
        int iIndexOf2 = iIndexOf >= 0 ? iIndexOf + 3 : str.indexOf(58) + 1;
        int iIndexOf3 = str.indexOf(47, iIndexOf2);
        if (iIndexOf3 < 0) {
            iIndexOf3 = str.indexOf(63, iIndexOf2);
        }
        if (iIndexOf3 < 0) {
            iIndexOf3 = str.length();
        }
        return str.substring(iIndexOf2, iIndexOf3);
    }

    public static String b(Context context, String str) {
        if (context == null) {
            return null;
        }
        return c(context, a(str));
    }

    public static String c(Context context, String str) {
        if (str.isEmpty()) {
            return null;
        }
        return t11.x(context, "favicons", yv0.f(str));
    }

    public static Bitmap d(Bitmap bitmap, int i, int i2, int i3) {
        int i4;
        int i5;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = width;
        float f2 = height;
        float f3 = i2;
        float f4 = i / f3;
        if (f / f2 >= f4) {
            i5 = (int) (f4 * f2);
            i4 = height;
        } else {
            i4 = (int) (f / f4);
            i5 = width;
        }
        float fMin = Math.min(f3 / i4, 1.0f);
        if (fMin < 1.0f) {
            Matrix matrix = new Matrix();
            matrix.postScale(fMin, fMin);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } else {
            i2 = i4;
            i = i5;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        RectF rectF = new RectF(new Rect(0, 0, i, i2));
        canvas.drawColor(0);
        float f5 = i3;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (i / 2.0f) - ((f * fMin) / 2.0f), (i2 / 2.0f) - ((f2 * fMin) / 2.0f), paint);
        canvas.save();
        return bitmapCreateBitmap;
    }

    public static boolean e(Bitmap bitmap, String str, int i, int i2) {
        Bitmap bitmapD;
        File file;
        File parentFile;
        if (bitmap != null && !bitmap.isRecycled() && str != null && !str.isEmpty() && (bitmapD = d(bitmap, i, i, i2)) != null && (parentFile = (file = new File(str)).getParentFile()) != null && ((parentFile.exists() || parentFile.mkdirs()) && (!file.exists() || file.delete()))) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    bitmapD.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return true;
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public static boolean f(Context context, String str, Bitmap bitmap) {
        String strB = b(context, str);
        if (strB == null || !e(bitmap, strB, sn3.f(context, 24.0f), sn3.f(context, 4.0f))) {
            return false;
        }
        cz0.i().j(str);
        return true;
    }

    public static void g(View view, Bitmap bitmap, Drawable drawable) {
        if (bitmap != null) {
            drawable = new BitmapDrawable(view.getResources(), bitmap);
            if (sg1.j().e()) {
                drawable.setColorFilter(a);
            }
        }
        if (view instanceof ImageView) {
            ((ImageView) view).setImageDrawable(drawable);
        } else {
            ((TextView) view).setCompoundDrawablesRelative(drawable, null, null, null);
        }
    }
}
