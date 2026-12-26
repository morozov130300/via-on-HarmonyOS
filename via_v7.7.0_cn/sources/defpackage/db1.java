package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import okio.ByteString;
import okio.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class db1 extends w41 {
    public final MessageDigest e;
    public final Mac m;

    public db1(w33 w33Var, String str) {
        super(w33Var);
        try {
            this.e = MessageDigest.getInstance(str);
            this.m = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public static db1 d(w33 w33Var) {
        return new db1(w33Var, "SHA-256");
    }

    @Override // defpackage.w41, defpackage.w33
    public long V(a aVar, long j) {
        long jV = super.V(aVar, j);
        if (jV != -1) {
            long j2 = aVar.e;
            long j3 = j2 - jV;
            st2 st2Var = aVar.c;
            while (j2 > j3) {
                st2Var = st2Var.g;
                j2 -= (long) (st2Var.c - st2Var.b);
            }
            while (j2 < aVar.e) {
                int i = (int) ((((long) st2Var.b) + j3) - j2);
                MessageDigest messageDigest = this.e;
                if (messageDigest != null) {
                    messageDigest.update(st2Var.a, i, st2Var.c - i);
                } else {
                    this.m.update(st2Var.a, i, st2Var.c - i);
                }
                j3 = ((long) (st2Var.c - st2Var.b)) + j2;
                st2Var = st2Var.f;
                j2 = j3;
            }
        }
        return jV;
    }

    public final ByteString b() {
        MessageDigest messageDigest = this.e;
        return ByteString.of(messageDigest != null ? messageDigest.digest() : this.m.doFinal());
    }
}
