package defpackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class c11 {
    public final String a;

    public c11(String str) {
        if (str == null || str.isEmpty()) {
            py1.a("path == null || path.isEmpty()");
            throw null;
        }
        this.a = str;
    }

    public final File a(String str) {
        return new File(this.a, yv0.f(str));
    }

    public String b(String str, String str2) {
        String strC;
        return (str == null || str.isEmpty() || (strC = c(a(str))) == null) ? str2 : strC;
    }

    public final String c(File file) throws Throwable {
        BufferedReader bufferedReader = null;
        if (file == null || !file.isFile()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append("\n");
                    } catch (Exception e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        he3.b(e);
                        df1.a(bufferedReader);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        df1.a(bufferedReader);
                        throw th;
                    }
                }
                df1.a(bufferedReader2);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        return sb.toString();
    }

    public void d(String str, String str2) throws Throwable {
        if (str == null || str.isEmpty()) {
            return;
        }
        e(a(str), str2);
    }

    public final void e(File file, String str) throws Throwable {
        File parentFile;
        if (file == null || (parentFile = file.getParentFile()) == null) {
            return;
        }
        if (parentFile.isFile() && !parentFile.delete()) {
            return;
        }
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            return;
        }
        OutputStreamWriter outputStreamWriter = null;
        try {
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(file), j20.a);
                try {
                    outputStreamWriter2.write(str);
                    df1.a(outputStreamWriter2);
                } catch (Exception e) {
                    e = e;
                    outputStreamWriter = outputStreamWriter2;
                    he3.b(e);
                    df1.a(outputStreamWriter);
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    df1.a(outputStreamWriter);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
