package defpackage;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xa2 implements t01 {
    public static final Charset d = Charset.forName("UTF-8");
    public final File a;
    public final int b;
    public wa2 c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements wa2.d {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ int[] b;

        public a(byte[] bArr, int[] iArr) {
            this.a = bArr;
            this.b = iArr;
        }

        @Override // wa2.d
        public void a(InputStream inputStream, int i) throws IOException {
            try {
                inputStream.read(this.a, this.b[0], i);
                int[] iArr = this.b;
                iArr[0] = iArr[0] + i;
            } finally {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final byte[] a;
        public final int b;

        public b(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }
    }

    public xa2(File file, int i) {
        this.a = file;
        this.b = i;
    }

    @Override // defpackage.t01
    public void a() {
        CommonUtils.e(this.c, "There was a problem closing the Crashlytics log file.");
        this.c = null;
    }

    @Override // defpackage.t01
    public String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, d);
        }
        return null;
    }

    @Override // defpackage.t01
    public byte[] c() {
        b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        int i = bVarG.b;
        byte[] bArr = new byte[i];
        System.arraycopy(bVarG.a, 0, bArr, 0, i);
        return bArr;
    }

    @Override // defpackage.t01
    public void d() {
        a();
        this.a.delete();
    }

    @Override // defpackage.t01
    public void e(long j, String str) {
        h();
        f(j, str);
    }

    public final void f(long j, String str) {
        if (this.c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i = this.b / 4;
            if (str.length() > i) {
                str = "...".concat(str.substring(str.length() - i));
            }
            this.c.f(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(d));
            while (!this.c.m() && this.c.x() > this.b) {
                this.c.t();
            }
        } catch (IOException e) {
            np1.f().e("There was a problem writing to the Crashlytics log.", e);
        }
    }

    public final b g() {
        if (!this.a.exists()) {
            return null;
        }
        h();
        wa2 wa2Var = this.c;
        if (wa2Var == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[wa2Var.x()];
        try {
            this.c.k(new a(bArr, iArr));
        } catch (IOException e) {
            np1.f().e("A problem occurred while reading the Crashlytics log file.", e);
        }
        return new b(bArr, iArr[0]);
    }

    public final void h() {
        if (this.c == null) {
            try {
                this.c = new wa2(this.a);
            } catch (IOException e) {
                np1.f().e("Could not open log file: " + this.a, e);
            }
        }
    }
}
