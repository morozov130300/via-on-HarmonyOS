package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class w3 {
    public static final lj a(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new v3(new File(str2), new File(str), new File(str + ".upload"), new File(str + ".lock"));
    }

    public static final String b(String str) {
        String strD;
        str.getClass();
        if (w53.K(str, '%', false, 2, null)) {
            strD = w62.d(str);
            if (strD == null) {
                strD = "";
            }
        } else {
            strD = str;
        }
        if (!w53.K(strD, ':', false, 2, null)) {
            try {
                return new te1.a().u("http").h(str).b().l();
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        String strS0 = w53.s0(strD, "[", "]");
        for (int i = 0; i < strS0.length(); i++) {
            if (!w53.K("0123456789abcdefABCDEF:.", strS0.charAt(i), false, 2, null)) {
                return null;
            }
        }
        if (w53.K(strS0, '.', false, 2, null)) {
            List<String> listX0 = w53.x0(w53.I0(strS0, ':', null, 2, null), new char[]{'.'}, false, 0, 6, null);
            if (!vy1.a(listX0) || !listX0.isEmpty()) {
                for (String str2 : listX0) {
                    if (str2.length() > 1 && str2.charAt(0) == '0') {
                        return null;
                    }
                }
            }
        }
        try {
            byte[] address = InetAddress.getByName(strS0).getAddress();
            address.getClass();
            return sj.b(address);
        } catch (UnknownHostException unused2) {
            return null;
        }
    }

    public static final String c(String str) {
        str.getClass();
        File file = new File(str);
        if (file.exists()) {
            return s53.r(w11.a(file), 0, 0, true, 3, null);
        }
        return null;
    }

    public static final String d(String str) throws IllegalAccessException, IOException, InvocationTargetException {
        str.getClass();
        db1 db1VarD = db1.d(ry1.i(new File(str)));
        ev evVarC = ry1.c(db1VarD);
        try {
            evVarC.J(ry1.a());
            vy.a(evVarC, null);
            String strHex = db1VarD.b().hex();
            strHex.getClass();
            return strHex;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vy.a(evVarC, th);
                throw th2;
            }
        }
    }

    public static final String e(byte[] bArr) {
        bArr.getClass();
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        bArrDigest.getClass();
        return zb1.i(bArrDigest, null, 1, null);
    }

    public static final void f(String str, String str2) {
        str.getClass();
        str2.getClass();
        File file = new File(str);
        File fileCreateTempFile = File.createTempFile("sync-state", ".tmp", file.getParentFile());
        try {
            fileCreateTempFile.getClass();
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                byte[] bytes = str2.getBytes(kx.b);
                bytes.getClass();
                fileOutputStream.write(bytes);
                fileOutputStream.getFD().sync();
                uh3 uh3Var = uh3.a;
                vy.a(fileOutputStream, null);
                if (!fileCreateTempFile.renameTo(file)) {
                    throw new IOException("Cannot commit sync file");
                }
                fileCreateTempFile.delete();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vy.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            fileCreateTempFile.delete();
            throw th3;
        }
    }
}
