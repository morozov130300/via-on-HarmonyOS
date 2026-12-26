package defpackage;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nr3 implements Closeable {
    public final InputStream c;

    public nr3(InputStream inputStream) {
        this.c = inputStream;
    }

    public void a(File file) throws Throwable {
        b(this.c, file);
    }

    public final void b(InputStream inputStream, File file) throws Throwable {
        ZipInputStream zipInputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            zipInputStream = new ZipInputStream(inputStream);
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(zipInputStream);
                try {
                    String absolutePath = file.getAbsolutePath();
                    while (true) {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry == null) {
                            df1.a(bufferedInputStream2);
                            df1.a(zipInputStream);
                            return;
                        }
                        File file2 = new File(file, nextEntry.getName());
                        if (file2.getCanonicalPath().startsWith(absolutePath)) {
                            if (nextEntry.isDirectory()) {
                                file2.mkdirs();
                            } else {
                                if (file2.getParentFile() != null) {
                                    file2.getParentFile().mkdirs();
                                }
                                file2.createNewFile();
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int i = bufferedInputStream2.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        bufferedOutputStream.write(bArr, 0, i);
                                    }
                                }
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                fileOutputStream.close();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    df1.a(bufferedInputStream);
                    df1.a(zipInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            zipInputStream = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.close();
    }
}
