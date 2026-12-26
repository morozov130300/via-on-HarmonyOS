package mark.via.data.backup2;

import android.content.Context;
import defpackage.ae;
import defpackage.cj;
import defpackage.dc1;
import defpackage.df1;
import defpackage.di2;
import defpackage.dw0;
import defpackage.ez0;
import defpackage.f00;
import defpackage.he3;
import defpackage.if3;
import defpackage.l42;
import defpackage.lf;
import defpackage.lk;
import defpackage.nr3;
import defpackage.nw2;
import defpackage.o03;
import defpackage.or3;
import defpackage.r82;
import defpackage.ra;
import defpackage.t11;
import defpackage.tl2;
import defpackage.u22;
import defpackage.xa;
import defpackage.xm1;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ZipBackupManager {
    public final Context a;
    public final String b;
    public final r82 c;
    public final lk d;
    public final ae e;
    public final tl2 f;
    public final o03 g;
    public final cj h;
    public final l42 i;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum RestoreResult {
        SUCCESS,
        ENCRYPTED_DATA_SKIPPED,
        FAILED
    }

    public ZipBackupManager(Context context, r82 r82Var, lk lkVar, ae aeVar, tl2 tl2Var, o03 o03Var, cj cjVar, l42 l42Var) {
        this.a = context;
        this.b = t11.i(context, "backup");
        this.c = r82Var;
        this.d = lkVar;
        this.e = aeVar;
        this.f = tl2Var;
        this.g = o03Var;
        this.h = cjVar;
        this.i = l42Var;
    }

    public boolean a(File file, int i, String str) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    boolean zB = b(fileOutputStream2, i, str);
                    df1.a(fileOutputStream2);
                    return zB;
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    he3.j(e);
                    df1.a(fileOutputStream);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    df1.a(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public boolean b(OutputStream outputStream, int i, String str) throws Throwable {
        File fileA;
        int i2;
        if (i == 0) {
            return false;
        }
        or3 or3Var = null;
        strReplace = null;
        String strReplace = null;
        or3Var = null;
        try {
            try {
                File fileC = c(UUID.randomUUID().toString());
                ArrayList arrayList = new ArrayList();
                or3 or3Var2 = new or3(outputStream);
                try {
                    try {
                        or3Var2.d();
                        if ((i & 2) == 2) {
                            arrayList.add(new lf(this.h));
                        }
                        if ((i & 4) == 4) {
                            arrayList.add(new ez0(this.d, if3.m(this.a)));
                        }
                        if ((i & 8) == 8) {
                            arrayList.add(new dc1(this.d));
                        }
                        if ((i & 1) == 1) {
                            arrayList.add(new nw2(this.a, this.c, this.d, this.e, this.f, this.g));
                        }
                        if (str != null && (i2 = i & 32) != 0) {
                            strReplace = UUID.randomUUID().toString().replace("-", "");
                            byte[] bArrK = dw0.k(str, strReplace);
                            if (i2 == 32 && bArrK != null) {
                                arrayList.add(new u22(this.i, bArrK));
                            }
                        }
                        if ((i & 15) == 15) {
                            arrayList.add(new f00(this.c, this.d, this.g, this.e, this.f, this.h));
                        }
                        if (arrayList.isEmpty()) {
                            df1.a(or3Var2);
                            return true;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        xm1 xm1Var = new xm1(fileC);
                        if (strReplace != null && (fileA = xm1Var.a("info.enc")) != null && f(strReplace, fileA)) {
                            arrayList2.add(new ra(fileA));
                        }
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            arrayList2.addAll(((xa) obj).a(xm1Var));
                        }
                        if (arrayList2.isEmpty()) {
                            df1.a(or3Var2);
                            return true;
                        }
                        int size2 = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            int i5 = i4 + 1;
                            ra raVar = (ra) arrayList2.get(i4);
                            try {
                                or3Var2.a(raVar.a(), raVar.b());
                            } catch (Exception e) {
                                he3.j(e);
                            }
                            i4 = i5;
                        }
                        df1.a(or3Var2);
                        return true;
                    } catch (Throwable th) {
                        th = th;
                        or3Var = or3Var2;
                        df1.a(or3Var);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    or3Var = or3Var2;
                    he3.j(e);
                    df1.a(or3Var);
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final File c(String str) throws IOException {
        String str2 = this.b;
        if (str2 == null || str2.isEmpty()) {
            di2.a("tempDirectory == null || tempDirectory.isEmpty()");
            return null;
        }
        File file = new File(this.b, str);
        if (file.isFile() && !file.delete()) {
            throw new IOException("Cannot delete file " + file.getAbsolutePath());
        }
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        throw new IOException("Cannot make directories for " + file.getAbsolutePath());
    }

    public final String d(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = {90, 60, 127, -89};
                    byte[] bArr2 = new byte[128];
                    int i = 0;
                    while (true) {
                        int i2 = fileInputStream.read(bArr2);
                        if (i2 == -1) {
                            String string = byteArrayOutputStream.toString("UTF-8");
                            byteArrayOutputStream.close();
                            fileInputStream.close();
                            return string;
                        }
                        for (int i3 = 0; i3 < i2; i3++) {
                            bArr2[i3] = (byte) (bArr2[i3] ^ bArr[i % 4]);
                            i++;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i2);
                        try {
                            fileInputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                fileInputStream.close();
                throw th4;
            }
        } catch (IOException e) {
            he3.j(e);
            return null;
        }
    }

    public RestoreResult e(InputStream inputStream, String str) throws Throwable {
        IOException iOException;
        Throwable th;
        nr3 nr3Var = null;
        try {
            try {
                File fileC = c(UUID.randomUUID().toString());
                nr3 nr3Var2 = new nr3(inputStream);
                try {
                    nr3Var2.a(fileC);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new lf(this.h));
                    arrayList.add(new ez0(this.d, if3.m(this.a)));
                    arrayList.add(new dc1(this.d));
                    arrayList.add(new nw2(this.a, this.c, this.d, this.e, this.f, this.g));
                    xm1 xm1Var = new xm1(fileC);
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((xa) obj).b(xm1Var, 0);
                    }
                    File fileA = xm1Var.a("pass.enc");
                    if (str != null && fileA != null && fileA.exists()) {
                        byte[] bArrK = dw0.k(str, d(xm1Var.a("info.enc")));
                        if (bArrK == null) {
                            RestoreResult restoreResult = RestoreResult.FAILED;
                            df1.a(nr3Var2);
                            return restoreResult;
                        }
                        if (!new u22(this.i, bArrK).c(xm1Var)) {
                            RestoreResult restoreResult2 = RestoreResult.ENCRYPTED_DATA_SKIPPED;
                            df1.a(nr3Var2);
                            return restoreResult2;
                        }
                    }
                    RestoreResult restoreResult3 = RestoreResult.SUCCESS;
                    df1.a(nr3Var2);
                    return restoreResult3;
                } catch (IOException e) {
                    iOException = e;
                    nr3Var = nr3Var2;
                    he3.j(iOException);
                    df1.a(nr3Var);
                    return RestoreResult.FAILED;
                } catch (Throwable th2) {
                    th = th2;
                    nr3Var = nr3Var2;
                    df1.a(nr3Var);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e2) {
            iOException = e2;
        }
    }

    public final boolean f(String str, File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = {90, 60, 127, -89};
                byte[] bytes = str.getBytes("UTF-8");
                for (int i = 0; i < bytes.length; i++) {
                    bytes[i] = (byte) (bytes[i] ^ bArr[i % 4]);
                }
                fileOutputStream.write(bytes);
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
        } catch (IOException e) {
            he3.j(e);
            return false;
        }
    }
}
