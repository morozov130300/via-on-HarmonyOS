package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;
import okhttp3.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class d20 {
    public final List a;
    public int b = 0;
    public boolean c;
    public boolean d;

    public d20(List list) {
        this.a = list;
    }

    public a a(SSLSocket sSLSocket) throws UnknownServiceException {
        a aVar;
        int i = this.b;
        int size = this.a.size();
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = (a) this.a.get(i);
            if (aVar.c(sSLSocket)) {
                this.b = i + 1;
                break;
            }
            i++;
        }
        if (aVar != null) {
            this.c = c(sSLSocket);
            th1.a.c(aVar, sSLSocket, this.d);
            return aVar;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.d);
        sb.append(", modes=");
        sb.append(this.a);
        String string = Arrays.toString(sSLSocket.getEnabledProtocols());
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    public boolean b(IOException iOException) {
        this.d = true;
        if (!this.c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((z && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z || (iOException instanceof SSLProtocolException) || (iOException instanceof SSLException);
    }

    public final boolean c(SSLSocket sSLSocket) {
        for (int i = this.b; i < this.a.size(); i++) {
            if (((a) this.a.get(i)).c(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
