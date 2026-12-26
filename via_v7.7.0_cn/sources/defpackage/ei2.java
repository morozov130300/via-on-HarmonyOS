package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ei2 {
    public final w2 a;
    public final Proxy b;
    public final InetSocketAddress c;

    public ei2(w2 w2Var, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (w2Var == null) {
            di2.a("address == null");
            throw null;
        }
        if (proxy == null) {
            di2.a("proxy == null");
            throw null;
        }
        if (inetSocketAddress == null) {
            di2.a("inetSocketAddress == null");
            throw null;
        }
        this.a = w2Var;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public w2 a() {
        return this.a;
    }

    public Proxy b() {
        return this.b;
    }

    public boolean c() {
        return this.a.i != null && this.b.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ei2)) {
            return false;
        }
        ei2 ei2Var = (ei2) obj;
        return ei2Var.a.equals(this.a) && ei2Var.b.equals(this.b) && ei2Var.c.equals(this.c);
    }

    public int hashCode() {
        return ((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "Route{" + this.c + "}";
    }
}
