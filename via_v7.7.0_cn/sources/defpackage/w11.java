package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class w11 extends v11 {
    public static byte[] a(File file) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrD = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrD, i3, i2);
                if (i4 < 0) {
                    break;
                }
                i2 -= i4;
                i3 += i4;
            }
            if (i2 > 0) {
                bArrD = Arrays.copyOf(bArrD, i3);
            } else {
                int i5 = fileInputStream.read();
                if (i5 != -1) {
                    dy0 dy0Var = new dy0(8193);
                    dy0Var.write(i5);
                    rv.b(fileInputStream, dy0Var, 0, 2, null);
                    int size = dy0Var.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    bArrD = b7.d(dy0Var.a(), Arrays.copyOf(bArrD, size), i, 0, dy0Var.size());
                }
            }
            vy.a(fileInputStream, null);
            return bArrD;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vy.a(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static final String b(File file, Charset charset) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strC = ad3.c(inputStreamReader);
            vy.a(inputStreamReader, null);
            return strC;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vy.a(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ String c(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = kx.b;
        }
        return b(file, charset);
    }
}
