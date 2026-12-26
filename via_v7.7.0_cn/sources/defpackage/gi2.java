package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gi2 {
    public final w2 a;
    public final fi2 b;
    public final aw c;
    public final sw0 d;
    public List e;
    public int f;
    public List g;
    public final List h;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final List a;
        public int b = 0;

        public a(List list) {
            this.a = list;
        }

        public List a() {
            return new ArrayList(this.a);
        }

        public boolean b() {
            return this.b < this.a.size();
        }

        public ei2 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List list = this.a;
            int i = this.b;
            this.b = i + 1;
            return (ei2) list.get(i);
        }
    }

    public gi2(w2 w2Var, fi2 fi2Var, aw awVar, sw0 sw0Var) {
        List list = Collections.EMPTY_LIST;
        this.e = list;
        this.g = list;
        this.h = new ArrayList();
        this.a = w2Var;
        this.b = fi2Var;
        this.c = awVar;
        this.d = sw0Var;
        h(w2Var.l(), w2Var.g());
    }

    public static String b(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    public void a(ei2 ei2Var, IOException iOException) {
        if (ei2Var.b().type() != Proxy.Type.DIRECT && this.a.i() != null) {
            this.a.i().connectFailed(this.a.l().E(), ei2Var.b().address(), iOException);
        }
        this.b.b(ei2Var);
    }

    public boolean c() {
        return d() || !this.h.isEmpty();
    }

    public final boolean d() {
        return this.f < this.e.size();
    }

    public a e() throws SocketException, UnknownHostException {
        if (!c()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (d()) {
            Proxy proxyF = f();
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                ei2 ei2Var = new ei2(this.a, proxyF, (InetSocketAddress) this.g.get(i));
                if (this.b.c(ei2Var)) {
                    this.h.add(ei2Var);
                } else {
                    arrayList.add(ei2Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.h);
            this.h.clear();
        }
        return new a(arrayList);
    }

    public final Proxy f() throws SocketException, UnknownHostException {
        if (d()) {
            List list = this.e;
            int i = this.f;
            this.f = i + 1;
            Proxy proxy = (Proxy) list.get(i);
            g(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.a.l().l() + "; exhausted proxy configurations: " + this.e);
    }

    public final void g(Proxy proxy) throws SocketException, UnknownHostException {
        String strL;
        int iY;
        this.g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strL = this.a.l().l();
            iY = this.a.l().y();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                av.a("Proxy.address() is not an InetSocketAddress: ", socketAddressAddress.getClass());
                return;
            } else {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                strL = b(inetSocketAddress);
                iY = inetSocketAddress.getPort();
            }
        }
        if (iY < 1 || iY > 65535) {
            throw new SocketException("No route to " + strL + ":" + iY + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.g.add(InetSocketAddress.createUnresolved(strL, iY));
            return;
        }
        this.d.j(this.c, strL);
        List listA = this.a.c().a(strL);
        if (listA.isEmpty()) {
            throw new UnknownHostException(this.a.c() + " returned no addresses for " + strL);
        }
        this.d.i(this.c, strL, listA);
        int size = listA.size();
        for (int i = 0; i < size; i++) {
            this.g.add(new InetSocketAddress((InetAddress) listA.get(i), iY));
        }
    }

    public final void h(te1 te1Var, Proxy proxy) {
        if (proxy != null) {
            this.e = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.a.i().select(te1Var.E());
            this.e = (listSelect == null || listSelect.isEmpty()) ? fl3.u(Proxy.NO_PROXY) : fl3.t(listSelect);
        }
        this.f = 0;
    }
}
