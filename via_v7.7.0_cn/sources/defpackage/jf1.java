package defpackage;

import com.leon.channel.common.verify.ApkSignatureSchemeV2Verifier;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class jf1 {
    public static Map a(File file) {
        if (file != null && file.exists() && file.isFile()) {
            try {
                return sl3.a(sl3.b(file));
            } catch (ApkSignatureSchemeV2Verifier.SignatureNotFoundException unused) {
                System.out.println("APK : " + file.getAbsolutePath() + " not have apk signature block");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static ByteBuffer b(File file, int i) {
        if (file != null && file.exists() && file.isFile()) {
            Map mapA = a(file);
            System.out.println("getByteBufferValueById , destApk " + file.getAbsolutePath() + " IdValueMap = " + mapA);
            if (mapA != null) {
                return (ByteBuffer) mapA.get(Integer.valueOf(i));
            }
        }
        return null;
    }

    public static byte[] c(File file, int i) {
        if (file != null && file.exists() && file.isFile()) {
            ByteBuffer byteBufferB = b(file, i);
            System.out.println("getByteValueById , id = " + i + " , value = " + byteBufferB);
            if (byteBufferB != null) {
                return Arrays.copyOfRange(byteBufferB.array(), byteBufferB.arrayOffset() + byteBufferB.position(), byteBufferB.arrayOffset() + byteBufferB.limit());
            }
        }
        return null;
    }

    public static String d(File file, int i) {
        byte[] bArrC;
        if (file != null && file.exists() && file.isFile() && (bArrC = c(file, i)) != null) {
            try {
                if (bArrC.length > 0) {
                    return new String(bArrC, "UTF-8");
                }
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
