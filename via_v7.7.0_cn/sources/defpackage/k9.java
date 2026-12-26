package defpackage;

import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class k9 extends fp1 {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final NetworkConnectionInfo g;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends fp1.a {
        public Long a;
        public Integer b;
        public Long c;
        public byte[] d;
        public String e;
        public Long f;
        public NetworkConnectionInfo g;

        @Override // fp1.a
        public fp1 a() {
            String strConcat = this.a == null ? " eventTimeMs" : "";
            if (this.c == null) {
                strConcat = strConcat.concat(" eventUptimeMs");
            }
            if (this.f == null) {
                strConcat = strConcat.concat(" timezoneOffsetSeconds");
            }
            if (strConcat.isEmpty()) {
                return new k9(this.a.longValue(), this.b, this.c.longValue(), this.d, this.e, this.f.longValue(), this.g);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // fp1.a
        public fp1.a b(Integer num) {
            this.b = num;
            return this;
        }

        @Override // fp1.a
        public fp1.a c(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // fp1.a
        public fp1.a d(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // fp1.a
        public fp1.a e(NetworkConnectionInfo networkConnectionInfo) {
            this.g = networkConnectionInfo;
            return this;
        }

        @Override // fp1.a
        public fp1.a f(byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @Override // fp1.a
        public fp1.a g(String str) {
            this.e = str;
            return this;
        }

        @Override // fp1.a
        public fp1.a h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }
    }

    public k9(long j, Integer num, long j2, byte[] bArr, String str, long j3, NetworkConnectionInfo networkConnectionInfo) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = networkConnectionInfo;
    }

    @Override // defpackage.fp1
    public Integer b() {
        return this.b;
    }

    @Override // defpackage.fp1
    public long c() {
        return this.a;
    }

    @Override // defpackage.fp1
    public long d() {
        return this.c;
    }

    @Override // defpackage.fp1
    public NetworkConnectionInfo e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        NetworkConnectionInfo networkConnectionInfo;
        if (obj == this) {
            return true;
        }
        if (obj instanceof fp1) {
            fp1 fp1Var = (fp1) obj;
            if (this.a == fp1Var.c() && ((num = this.b) != null ? num.equals(fp1Var.b()) : fp1Var.b() == null) && this.c == fp1Var.d()) {
                if (Arrays.equals(this.d, fp1Var instanceof k9 ? ((k9) fp1Var).d : fp1Var.f()) && ((str = this.e) != null ? str.equals(fp1Var.g()) : fp1Var.g() == null) && this.f == fp1Var.h() && ((networkConnectionInfo = this.g) != null ? networkConnectionInfo.equals(fp1Var.e()) : fp1Var.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.fp1
    public byte[] f() {
        return this.d;
    }

    @Override // defpackage.fp1
    public String g() {
        return this.e;
    }

    @Override // defpackage.fp1
    public long h() {
        return this.f;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j2 = this.c;
        int iHashCode2 = (((((i ^ iHashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f;
        int i2 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.g;
        return i2 ^ (networkConnectionInfo != null ? networkConnectionInfo.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }
}
