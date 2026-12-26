package defpackage;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class cx {
    public static final cx c = new a().a();
    public final Set a;
    public final bx b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final List a = new ArrayList();

        public cx a() {
            return new cx(new LinkedHashSet(this.a), null);
        }
    }

    public cx(Set set, bx bxVar) {
        this.a = set;
        this.b = bxVar;
    }

    public static String c(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            py1.a("Certificate pinning requires X509 certificates");
            return null;
        }
        return "sha256/" + d((X509Certificate) certificate).base64();
    }

    public static ByteString d(X509Certificate x509Certificate) {
        return ByteString.of(x509Certificate.getPublicKey().getEncoded()).sha256();
    }

    public void a(String str, List list) {
        List listB = b(str);
        if (listB.isEmpty()) {
            return;
        }
        bx bxVar = this.b;
        if (bxVar != null) {
            list = bxVar.a(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (listB.size() > 0) {
                su1.a(listB.get(0));
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i2);
            sb.append("\n    ");
            sb.append(c(x509Certificate));
            sb.append(": ");
            sb.append(x509Certificate.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        int size3 = listB.size();
        for (int i3 = 0; i3 < size3; i3++) {
            su1.a(listB.get(i3));
            sb.append("\n    null");
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public List b(String str) {
        List list = Collections.EMPTY_LIST;
        Iterator it = this.a.iterator();
        if (!it.hasNext()) {
            return list;
        }
        su1.a(it.next());
        throw null;
    }

    public cx e(bx bxVar) {
        return fl3.q(this.b, bxVar) ? this : new cx(this.a, bxVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cx)) {
            return false;
        }
        cx cxVar = (cx) obj;
        return fl3.q(this.b, cxVar.b) && this.a.equals(cxVar.a);
    }

    public int hashCode() {
        bx bxVar = this.b;
        return ((bxVar != null ? bxVar.hashCode() : 0) * 31) + this.a.hashCode();
    }
}
