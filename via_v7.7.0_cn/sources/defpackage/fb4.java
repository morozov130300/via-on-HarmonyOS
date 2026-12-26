package defpackage;

import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class fb4 extends dn4 {
    public final int d;

    public fb4(byte[] bArr) {
        c82.a(bArr.length == 25);
        this.d = Arrays.hashCode(bArr);
    }

    public static byte[] Y(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public abstract byte[] Z();

    @Override // defpackage.kn4
    public final int b() {
        return this.d;
    }

    @Override // defpackage.kn4
    public final ff1 c() {
        return ew1.Z(Z());
    }

    public final boolean equals(Object obj) {
        ff1 ff1VarC;
        if (obj != null && (obj instanceof kn4)) {
            try {
                kn4 kn4Var = (kn4) obj;
                if (kn4Var.b() == this.d && (ff1VarC = kn4Var.c()) != null) {
                    return Arrays.equals(Z(), (byte[]) ew1.Y(ff1VarC));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d;
    }
}
