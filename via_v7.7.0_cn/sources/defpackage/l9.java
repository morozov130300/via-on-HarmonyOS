package defpackage;

import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class l9 extends ip1 {
    public final long a;
    public final long b;
    public final ClientInfo c;
    public final Integer d;
    public final String e;
    public final List f;
    public final QosTier g;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends ip1.a {
        public Long a;
        public Long b;
        public ClientInfo c;
        public Integer d;
        public String e;
        public List f;
        public QosTier g;

        @Override // ip1.a
        public ip1 a() {
            String strConcat = this.a == null ? " requestTimeMs" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" requestUptimeMs");
            }
            if (strConcat.isEmpty()) {
                return new l9(this.a.longValue(), this.b.longValue(), this.c, this.d, this.e, this.f, this.g);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // ip1.a
        public ip1.a b(ClientInfo clientInfo) {
            this.c = clientInfo;
            return this;
        }

        @Override // ip1.a
        public ip1.a c(List list) {
            this.f = list;
            return this;
        }

        @Override // ip1.a
        public ip1.a d(Integer num) {
            this.d = num;
            return this;
        }

        @Override // ip1.a
        public ip1.a e(String str) {
            this.e = str;
            return this;
        }

        @Override // ip1.a
        public ip1.a f(QosTier qosTier) {
            this.g = qosTier;
            return this;
        }

        @Override // ip1.a
        public ip1.a g(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // ip1.a
        public ip1.a h(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    public l9(long j, long j2, ClientInfo clientInfo, Integer num, String str, List list, QosTier qosTier) {
        this.a = j;
        this.b = j2;
        this.c = clientInfo;
        this.d = num;
        this.e = str;
        this.f = list;
        this.g = qosTier;
    }

    @Override // defpackage.ip1
    public ClientInfo b() {
        return this.c;
    }

    @Override // defpackage.ip1
    public List c() {
        return this.f;
    }

    @Override // defpackage.ip1
    public Integer d() {
        return this.d;
    }

    @Override // defpackage.ip1
    public String e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List list;
        QosTier qosTier;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ip1) {
            ip1 ip1Var = (ip1) obj;
            if (this.a == ip1Var.g() && this.b == ip1Var.h() && ((clientInfo = this.c) != null ? clientInfo.equals(ip1Var.b()) : ip1Var.b() == null) && ((num = this.d) != null ? num.equals(ip1Var.d()) : ip1Var.d() == null) && ((str = this.e) != null ? str.equals(ip1Var.e()) : ip1Var.e() == null) && ((list = this.f) != null ? list.equals(ip1Var.c()) : ip1Var.c() == null) && ((qosTier = this.g) != null ? qosTier.equals(ip1Var.f()) : ip1Var.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ip1
    public QosTier f() {
        return this.g;
    }

    @Override // defpackage.ip1
    public long g() {
        return this.a;
    }

    @Override // defpackage.ip1
    public long h() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        ClientInfo clientInfo = this.c;
        int iHashCode = (i ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }
}
