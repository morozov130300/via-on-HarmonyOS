package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ma {
    public static void a(Context context) {
        File[] fileArrListFiles;
        String strK = t11.k(context);
        if (strK == null || strK.isEmpty()) {
            return;
        }
        File file = new File(strK);
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if (file2.isFile() && ("background.jpg".equals(name) || (name.startsWith("background-") && (name.endsWith(".jpeg") || name.endsWith(".jpg"))))) {
                    file2.delete();
                }
            }
        }
    }

    public static String b(Context context) {
        return new File(t11.k(context), "background.jpg").getAbsolutePath();
    }

    public static String[] c(Context context, String str) {
        String[] strArr = new String[0];
        if (str == null || str.isEmpty()) {
            he3.i("Can not process with null or empty path", new Object[0]);
            return strArr;
        }
        File file = new File(str);
        if (!file.exists() || file.isDirectory()) {
            he3.i("Can not process with invalid file: %s", str);
            return strArr;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int iMax = Math.max(sn3.o(context), sn3.m(context));
        options.inSampleSize = xc.a(options.outWidth, options.outHeight, iMax, iMax);
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        if (bitmapDecodeFile == null) {
            he3.i("Can not process with null bitmap", new Object[0]);
            return strArr;
        }
        a(context);
        String strB = b(context);
        if (d(bitmapDecodeFile, strB)) {
            strArr = new String[]{strB};
        } else {
            he3.i("Can not save bitmap to %s", strB);
        }
        bitmapDecodeFile.recycle();
        return strArr;
    }

    public static boolean d(Bitmap bitmap, String str) {
        File file;
        File parentFile;
        if (bitmap != null && str != null && !str.isEmpty() && (parentFile = (file = new File(str)).getParentFile()) != null && ((parentFile.exists() || parentFile.mkdirs()) && (!file.exists() || file.delete()))) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 92, fileOutputStream);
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
}
