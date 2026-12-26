package com.tuyafeng.wormhole;

import com.tuyafeng.wormhole.WebDavException;
import defpackage.lv2;
import defpackage.pv2;
import defpackage.ro3;
import defpackage.tc0;
import defpackage.xe0;
import defpackage.y61;
import java.io.EOFException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class WebDavException extends IOException {
    private final String exceptionTypes;
    private final int httpStatus;
    private final WebDavFailure kind;
    private final String method;
    private final String reason;
    private final int status;

    public WebDavException(String str, int i, String str2, int i2, String str3, IOException iOException) {
        WebDavFailure webDavFailure;
        super(str);
        this.status = i;
        this.method = str2;
        this.httpStatus = i2;
        this.reason = str3;
        if (iOException instanceof SSLPeerUnverifiedException) {
            webDavFailure = WebDavFailure.CERTIFICATE;
        } else if (iOException instanceof SSLException) {
            Iterator it = pv2.y(lv2.h(((SSLException) iOException).getCause(), new y61() { // from class: do3
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return WebDavException.a((Throwable) obj);
                }
            }), 8).iterator();
            while (true) {
                if (!it.hasNext()) {
                    webDavFailure = WebDavFailure.TLS;
                    break;
                } else if (((Throwable) it.next()) instanceof CertificateException) {
                    webDavFailure = WebDavFailure.CERTIFICATE;
                    break;
                }
            }
        } else if (iOException instanceof UnknownHostException) {
            webDavFailure = WebDavFailure.UNKNOWN_HOST;
        } else if (iOException instanceof ConnectException) {
            webDavFailure = WebDavFailure.CONNECTION;
        } else if (iOException instanceof NoRouteToHostException) {
            webDavFailure = WebDavFailure.NO_ROUTE;
        } else if (iOException instanceof SocketTimeoutException) {
            webDavFailure = WebDavFailure.TIMEOUT;
        } else if (iOException instanceof SocketException) {
            webDavFailure = WebDavFailure.SOCKET;
        } else {
            webDavFailure = iOException instanceof EOFException ? WebDavFailure.EOF : null;
        }
        this.kind = webDavFailure;
        String strV = pv2.v(pv2.m(pv2.p(pv2.w(pv2.y(lv2.h(iOException, new y61() { // from class: eo3
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return WebDavException.c((Throwable) obj);
            }
        }), 4), new y61() { // from class: fo3
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return WebDavException.b((Throwable) obj);
            }
        }), new y61() { // from class: go3
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WebDavException.d((String) obj));
            }
        })), " → ", null, null, 0, null, null, 62, null);
        this.exceptionTypes = strV.length() != 0 ? strV : null;
    }

    public static Throwable a(Throwable th) {
        th.getClass();
        return th.getCause();
    }

    public static String b(Throwable th) {
        th.getClass();
        return th.getClass().getSimpleName();
    }

    public static Throwable c(Throwable th) {
        th.getClass();
        return th.getCause();
    }

    public static boolean d(String str) {
        str.getClass();
        return str.length() > 0;
    }

    public final String getExceptionTypes() {
        return this.exceptionTypes;
    }

    public final int getHttpStatus() {
        return this.httpStatus;
    }

    public final WebDavFailure getKind() {
        return this.kind;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getReason() {
        return this.reason;
    }

    public final int getStatus() {
        return this.status;
    }

    public /* synthetic */ WebDavException(String str, int i, String str2, int i2, String str3, IOException iOException, int i3, xe0 xe0Var) {
        this(str, i, str2, (i3 & 8) != 0 ? i : i2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : iOException);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebDavException(String str, int i) {
        this(str, i, null, 0, null, null, 56, null);
        str.getClass();
    }

    public /* synthetic */ WebDavException(String str, int i, int i2, xe0 xe0Var) {
        this(str, (i2 & 2) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebDavException(tc0 tc0Var, int i) {
        this("WebDAV HTTP " + tc0Var.f(), i, tc0Var.d(), tc0Var.f(), tc0Var.e(), null, 32, null);
        tc0Var.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebDavException(String str, IOException iOException) {
        this(ro3.o(iOException.getMessage()), 0, str, 0, null, iOException, 24, null);
        str.getClass();
        iOException.getClass();
    }
}
