package defpackage;

import com.tuyafeng.wormhole.WebDavException;
import com.tuyafeng.wormhole.WebDavFailure;
import java.util.List;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class zn3 {
    public static final Regex a = new Regex("%25([0-9a-fA-F]{2})");
    public static final List b = lz.k("EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", "yyyy-MM-dd'T'HH:mm:ssZ", "yyyy-MM-dd'T'HH:mm:ss.SSSZ", "EEE MMM dd HH:mm:ss zzz yyyy", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMMM d HH:mm:ss yyyy");

    public static final boolean a(int i, String str, long j, long j2) {
        return i == 200 && str == null && 1 <= j2 && j2 < j;
    }

    public static final WebDavFailure b(WebDavException webDavException) {
        webDavException.getClass();
        int httpStatus = webDavException.getHttpStatus();
        if (httpStatus == 401) {
            return WebDavFailure.UNAUTHORIZED;
        }
        if (httpStatus == 407) {
            return WebDavFailure.PROXY_AUTH;
        }
        if (httpStatus == 413) {
            return WebDavFailure.TOO_LARGE;
        }
        if (httpStatus == 423) {
            return WebDavFailure.LOCKED;
        }
        if (httpStatus == 429) {
            return WebDavFailure.RATE_LIMITED;
        }
        if (httpStatus == 503) {
            return WebDavFailure.UNAVAILABLE;
        }
        if (httpStatus == 507) {
            return WebDavFailure.NO_SPACE;
        }
        switch (httpStatus) {
            case 403:
                return WebDavFailure.FORBIDDEN;
            case 404:
                return WebDavFailure.NOT_FOUND;
            case 405:
                return WebDavFailure.METHOD_NOT_ALLOWED;
            default:
                WebDavFailure kind = webDavException.getKind();
                if (kind == null) {
                    return (webDavException.getHttpStatus() == 0 && webDavException.getMethod() == null) ? WebDavFailure.SYNC : WebDavFailure.REQUEST;
                }
                return kind;
        }
    }

    public static final String c(String str, String str2, boolean z) throws WebDavException {
        str.getClass();
        str2.getClass();
        String strP0 = w53.P0(str2, '/');
        for (String strA : w53.x0(strP0, new char[]{'/'}, false, 0, 6, null)) {
            if (z) {
                strA = s53.A(strA, "%2e", ".", true);
            }
            if (ai1.a(strA, ".") || ai1.a(strA, "..")) {
                throw new WebDavException("Invalid WebDAV resource path", 0, 2, null);
            }
        }
        String strB = me1.b(strP0, "-._~!$&'()*+,;=:@/");
        if (z && w53.K(strP0, '%', false, 2, null)) {
            strB = a.replace(strB, "%$1");
        }
        return ro3.h(str, strB);
    }

    public static /* synthetic */ String d(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return c(str, str2, z);
    }

    public static final List e() {
        return b;
    }

    public static final boolean f(WebDavException webDavException) {
        webDavException.getClass();
        return b(webDavException).getFatal();
    }
}
