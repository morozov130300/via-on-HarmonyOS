package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class if3 {
    public static boolean a(String str, String str2, String str3) {
        if (str3 != null && !str3.isEmpty() && str2 != null && !str2.isEmpty() && t11.d(str)) {
            File file = new File(str2);
            if (file.exists() && !file.isDirectory() && c(file)) {
                File file2 = new File(str, r(str3) + ".png");
                if ((!file2.exists() || file2.delete()) && file.renameTo(file2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void b(String str, String str2, String str3) throws Throwable {
        boolean zG;
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || str3 == null || str3.isEmpty() || !t11.d(str)) {
            return;
        }
        File file = new File(str, r(str3) + ".png");
        if (file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (Exception unused) {
        }
        try {
            zG = g(str2, file);
        } catch (Exception e) {
            e.printStackTrace();
            zG = false;
        }
        if (zG) {
            c(file);
        } else {
            file.delete();
        }
    }

    public static boolean c(File file) {
        if (file.exists() && !file.isDirectory()) {
            try {
                Bitmap bitmapS = s(BitmapFactory.decodeStream(new FileInputStream(file)), 144, 144);
                if (bitmapS == null) {
                    return false;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                bitmapS.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                bitmapS.recycle();
                return true;
            } catch (Exception e) {
                he3.e(e);
            }
        }
        return false;
    }

    public static boolean d(String str) {
        return t11.g(str);
    }

    public static boolean e(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return false;
        }
        File file = new File(str, r(str2) + ".png");
        return !file.exists() || file.delete();
    }

    public static boolean f(String str, Set set) {
        File[] fileArrListFiles;
        File file = new File(str);
        if (!file.isDirectory() || set == null || set.isEmpty() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return true;
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2 != null && !str2.isEmpty()) {
                hashSet.add(r(str2) + ".png");
            }
        }
        int i = 0;
        for (File file2 : fileArrListFiles) {
            if (file2.isFile() && !hashSet.contains(file2.getName()) && file2.delete()) {
                i++;
            }
        }
        return i > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    public static boolean g(String str, File file) throws Throwable {
        boolean z = false;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                str = (HttpURLConnection) new URL(str).openConnection();
                try {
                    str.setRequestMethod("GET");
                    if (str.getResponseCode() != 200) {
                        df1.a(null);
                    } else {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            InputStream inputStream = str.getInputStream();
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i <= 0) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i);
                            }
                            z = true;
                            str.disconnect();
                            df1.a(fileOutputStream2);
                        } catch (Exception e) {
                            e = e;
                            fileOutputStream = fileOutputStream2;
                            e.printStackTrace();
                            df1.a(fileOutputStream);
                            if (str != 0) {
                                str.disconnect();
                            }
                            return z;
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            df1.a(fileOutputStream);
                            if (str != 0) {
                                str.disconnect();
                            }
                            throw th;
                        }
                    }
                    str.disconnect();
                    return z;
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            str = 0;
        } catch (Throwable th3) {
            th = th3;
            str = 0;
        }
    }

    public static Bitmap h(Context context, String str, int i, int i2, int i3, int i4, int i5) {
        float f = context.getResources().getDisplayMetrics().density;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(i2);
        float f2 = i5;
        canvas.drawRoundRect(new RectF(new Rect(0, 0, i3, i4)), f2, f2, paint);
        paint.setColor(i);
        paint.setTextSize(Math.max((int) (f * 16.0f), i3 / 4));
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(str, (bitmapCreateBitmap.getWidth() - rect.width()) / 2, (bitmapCreateBitmap.getHeight() + rect.height()) / 2, paint);
        return bitmapCreateBitmap;
    }

    public static Bitmap i(String str, String str2, int i, int i2, int i3) {
        if (str2 != null && !str2.isEmpty()) {
            File file = new File(str, str2);
            if (file.exists() && !file.isDirectory()) {
                try {
                    return t(BitmapFactory.decodeStream(new FileInputStream(file)), i, i2, i3);
                } catch (Exception e) {
                    he3.e(e);
                }
            }
        }
        return null;
    }

    public static Drawable j(String str, String str2, int i, int i2, int i3) {
        return k(str, r(str2) + ".png", i, i2, i3);
    }

    public static Drawable k(String str, String str2, int i, int i2, int i3) {
        Bitmap bitmapI = i(str, str2, i, i2, i3);
        if (bitmapI == null) {
            return null;
        }
        return new BitmapDrawable(bitmapI);
    }

    public static String l(String str, String str2) {
        return new File(str, r(str2) + ".png").getAbsolutePath();
    }

    public static String m(Context context) {
        return new File(context.getFilesDir(), "icon").getAbsolutePath();
    }

    public static String n(String str) {
        StringBuilder sb = new StringBuilder(".");
        String str2 = File.separator;
        sb.append(str2);
        sb.append("icon");
        sb.append(str2);
        sb.append(r(str));
        sb.append(".png");
        return sb.toString();
    }

    public static Drawable o(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(i);
        return gradientDrawable;
    }

    public static Drawable p(Context context, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(549503168);
        gradientDrawable.setCornerRadius(i);
        gradientDrawable.setStroke(sn3.f(context, 1.0f), 1073741824, sn3.f(context, 4.0f), sn3.f(context, 4.0f));
        Drawable drawableA = i33.a(context, mb2.l);
        if (drawableA != null) {
            drawableA.setColorFilter(e00.a(context, fb2.l), PorterDuff.Mode.SRC_IN);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, drawableA});
        int iF = sn3.f(context, 12.0f);
        layerDrawable.setLayerInset(1, iF, iF, iF, iF);
        return layerDrawable;
    }

    public static Bitmap q(Context context, String str, String str2) {
        int iF = wy2.f(context);
        int iC = Build.VERSION.SDK_INT >= 26 ? 0 : (int) (((sg1.j().Q2().c() / 127.0f) * iF) / 2.0f);
        Bitmap bitmapI = i(m(context), r(str) + ".png", iF, iF, iC);
        if (bitmapI != null) {
            return bitmapI;
        }
        sj3 sj3Var = sj3.a;
        return h(context, (str2 == null || str2.isEmpty()) ? sj3Var.c(sj3Var.g(str)) : f53.a(str2), -1, uu.y(str), iF, iF, iC);
    }

    public static String r(String str) {
        if (str == null || str.isEmpty()) {
            return "untitled";
        }
        if (sj3.a.u(str)) {
            int iIndexOf = str.indexOf("://") + 3;
            int iIndexOf2 = str.indexOf(47, iIndexOf);
            if (iIndexOf2 < 0) {
                iIndexOf2 = str.indexOf(63, iIndexOf);
            }
            if (iIndexOf2 < 0) {
                iIndexOf2 = str.length();
            }
            if (iIndexOf2 > iIndexOf) {
                return str.substring(iIndexOf, iIndexOf2).toLowerCase(Locale.ROOT);
            }
        }
        return yv0.f(str.toLowerCase(Locale.ROOT));
    }

    public static Bitmap s(Bitmap bitmap, int i, int i2) {
        int i3;
        int i4;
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
            i4 = (int) (f4 * f2);
            i3 = height;
        } else {
            i3 = (int) (f / f4);
            i4 = width;
        }
        float fMin = Math.min(f3 / i3, 1.0f);
        if (fMin < 1.0f) {
            Matrix matrix = new Matrix();
            matrix.postScale(fMin, fMin);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } else {
            i2 = i3;
            i = i4;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(2);
        paint.setAntiAlias(true);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmap, (i / 2.0f) - ((f * fMin) / 2.0f), (i2 / 2.0f) - ((f2 * fMin) / 2.0f), paint);
        canvas.save();
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    public static Bitmap t(Bitmap bitmap, int i, int i2, int i3) {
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
        bitmap.recycle();
        return bitmapCreateBitmap;
    }
}
