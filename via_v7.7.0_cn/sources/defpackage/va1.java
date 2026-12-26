package defpackage;

import android.util.Base64;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class va1 {
    public static String a(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        df1.a(gZIPOutputStream);
        return new String(Base64.encode(byteArrayOutputStream.toByteArray(), 0), j20.a).trim();
    }

    public static String b(String str) throws Throwable {
        GZIPInputStream gZIPInputStream;
        BufferedReader bufferedReader;
        Throwable th;
        Reader inputStreamReader;
        if (str == null || str.isEmpty()) {
            qy1.a("Compressed string is empty");
            return null;
        }
        try {
            gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(Base64.decode(str, 0)));
            try {
                inputStreamReader = new InputStreamReader(gZIPInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                String strTrim = sb.toString().trim();
                                df1.a(gZIPInputStream);
                                df1.a(inputStreamReader);
                                df1.a(bufferedReader);
                                return strTrim;
                            }
                            sb.append(line);
                            sb.append("\n");
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        df1.a(gZIPInputStream);
                        df1.a(inputStreamReader);
                        df1.a(bufferedReader);
                        throw th;
                    }
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
                th = th;
                inputStreamReader = bufferedReader;
                df1.a(gZIPInputStream);
                df1.a(inputStreamReader);
                df1.a(bufferedReader);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            gZIPInputStream = null;
            bufferedReader = null;
        }
    }
}
