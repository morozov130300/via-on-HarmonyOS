package defpackage;

import android.util.Base64;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ih2 {
    public final String a;
    public final String b;

    public ih2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static ih2 e(String str) {
        int length;
        int iLastIndexOf = str == null ? -1 : str.lastIndexOf(35);
        if (iLastIndexOf >= 0 && str.contains("://")) {
            String[] strArr = {"md5", "sha256"};
            for (int i = 0; i < 2; i++) {
                String str2 = strArr[i];
                int iIndexOf = str.indexOf(str2, iLastIndexOf + 1);
                if (iIndexOf >= 0 && (length = iIndexOf + str2.length()) < str.length() && (str.charAt(length) == '=' || str.charAt(length) == '-')) {
                    int i2 = length + 1;
                    int i3 = i2;
                    while (i3 < str.length() && str.charAt(i3) != ',' && str.charAt(i3) != ';') {
                        i3++;
                    }
                    return new ih2(str2.equals("md5") ? "MD5" : "SHA-256", str.substring(i2, i3));
                }
            }
        }
        return null;
    }

    public boolean a(File file) {
        MessageDigest messageDigestD = d();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        fileInputStream.close();
                        return c(messageDigestD.digest());
                    }
                    messageDigestD.update(bArr, 0, i);
                    return false;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    public boolean b(byte[] bArr) {
        return c(d().digest(bArr));
    }

    public final boolean c(byte[] bArr) {
        if (this.b.length() != bArr.length * 2) {
            try {
                return MessageDigest.isEqual(bArr, Base64.decode(this.b, 0));
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            if (Character.digit(this.b.charAt(i3), 16) != i2 / 16 || Character.digit(this.b.charAt(i3 + 1), 16) != i2 % 16) {
                return false;
            }
        }
        return true;
    }

    public final MessageDigest d() {
        try {
            return MessageDigest.getInstance(this.a);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
