package defpackage;

import android.content.Context;
import com.tuyafeng.wormhole.WebDavException;
import com.tuyafeng.wormhole.WebDavFailure;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class co3 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WebDavFailure.values().length];
            a = iArr;
            try {
                iArr[WebDavFailure.UNAUTHORIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WebDavFailure.FORBIDDEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WebDavFailure.NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WebDavFailure.METHOD_NOT_ALLOWED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WebDavFailure.PROXY_AUTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WebDavFailure.TOO_LARGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WebDavFailure.LOCKED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WebDavFailure.RATE_LIMITED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WebDavFailure.UNAVAILABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WebDavFailure.NO_SPACE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WebDavFailure.CERTIFICATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WebDavFailure.TLS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WebDavFailure.UNKNOWN_HOST.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WebDavFailure.CONNECTION.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WebDavFailure.NO_ROUTE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WebDavFailure.TIMEOUT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WebDavFailure.SOCKET.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[WebDavFailure.EOF.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[WebDavFailure.REQUEST.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    public static String a(WebDavException webDavException, int i) {
        String exceptionTypes;
        if (webDavException.getHttpStatus() != 0) {
            exceptionTypes = "HTTP " + webDavException.getHttpStatus();
            if (i == dc2.Ag && webDavException.getReason() != null) {
                exceptionTypes = exceptionTypes + " " + webDavException.getReason();
            }
        } else {
            exceptionTypes = webDavException.getExceptionTypes();
            String message = webDavException.getMessage();
            if (exceptionTypes == null) {
                exceptionTypes = message;
            } else if (webDavException.getKind() == null && !message.isEmpty()) {
                exceptionTypes = exceptionTypes + ": " + message;
            }
        }
        String method = webDavException.getMethod();
        if (method == null) {
            return exceptionTypes;
        }
        if (exceptionTypes.isEmpty()) {
            return method;
        }
        return method + ", " + exceptionTypes;
    }

    public static String b(Context context, WebDavException webDavException) {
        int iC = c(webDavException);
        String string = context.getString(iC);
        String strA = a(webDavException, iC);
        return strA.isEmpty() ? string : context.getString(dc2.Gg, string, strA);
    }

    public static int c(WebDavException webDavException) {
        switch (a.a[zn3.b(webDavException).ordinal()]) {
            case 1:
                return dc2.mg;
            case 2:
                return dc2.ng;
            case 3:
                return dc2.og;
            case 4:
                return dc2.pg;
            case 5:
                return dc2.qg;
            case 6:
                return dc2.rg;
            case 7:
                return dc2.sg;
            case 8:
                return dc2.tg;
            case 9:
                return dc2.ug;
            case 10:
                return dc2.vg;
            case 11:
                return dc2.wg;
            case 12:
                return dc2.Fg;
            case 13:
                return dc2.zg;
            case 14:
                return dc2.xg;
            case 15:
                return dc2.Bg;
            case 16:
                return dc2.Eg;
            case 17:
                return dc2.Cg;
            case 18:
                return dc2.yg;
            case 19:
                return dc2.Ag;
            default:
                return dc2.Dg;
        }
    }
}
