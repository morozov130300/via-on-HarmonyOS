package defpackage;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class y3 implements u11 {
    public final String a;
    public Writer b;

    public y3(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.u11
    public jw0 a(String str) {
        if (str == null || str.length() == 0) {
            return jw0.c.a();
        }
        Writer bufferedWriter = this.b;
        if (bufferedWriter == null) {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(this.a), true)));
            this.b = bufferedWriter;
        }
        if (bufferedWriter != null) {
            try {
                bufferedWriter.write(str);
            } catch (IOException e) {
                return new jw0(1001, "File write error: " + e.getMessage());
            }
        }
        return jw0.c.a();
    }

    @Override // defpackage.u11
    public jw0 b(String str) {
        close();
        this.b = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(this.a), false)));
        return a(str);
    }

    @Override // defpackage.u11
    public void close() {
        Writer writer = this.b;
        if (writer == null) {
            return;
        }
        if (writer != null) {
            try {
                writer.flush();
            } catch (IOException unused) {
            }
        }
        try {
            Writer writer2 = this.b;
            if (writer2 != null) {
                writer2.close();
            }
            this.b = null;
        } catch (IOException unused2) {
        }
    }
}
