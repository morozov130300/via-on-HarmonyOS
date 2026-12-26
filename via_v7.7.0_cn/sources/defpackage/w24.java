package defpackage;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class w24 extends v64 {
    public char c;
    public long d;
    public String e;
    public final t24 f;
    public final t24 g;
    public final t24 h;
    public final t24 i;
    public final t24 j;
    public final t24 k;
    public final t24 l;
    public final t24 m;
    public final t24 n;

    public w24(p54 p54Var) {
        super(p54Var);
        this.c = (char) 0;
        this.d = -1L;
        this.f = new t24(this, 6, false, false);
        this.g = new t24(this, 6, true, false);
        this.h = new t24(this, 6, false, true);
        this.i = new t24(this, 5, false, false);
        this.j = new t24(this, 5, true, false);
        this.k = new t24(this, 5, false, true);
        this.l = new t24(this, 4, false, false);
        this.m = new t24(this, 3, false, false);
        this.n = new t24(this, 2, false, false);
    }

    public static String A(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String strB = B(z, obj);
        String strB2 = B(z, obj2);
        String strB3 = B(z, obj3);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strB)) {
            sb.append(str2);
            sb.append(strB);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strB2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strB2);
        }
        if (!TextUtils.isEmpty(strB3)) {
            sb.append(str3);
            sb.append(strB3);
        }
        return sb.toString();
    }

    public static String B(boolean z, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return obj.toString();
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            String str = cCharAt == '-' ? "-" : "";
            return str + jRound + "..." + str + jRound2;
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof u24) {
                return ((u24) obj).a;
            }
            return z ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strC = C(p54.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && C(className).equals(strC)) {
                sb.append(": ");
                sb.append(stackTraceElement);
                break;
            }
        }
        return sb.toString();
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            return str.substring(0, iLastIndexOf);
        }
        ij4.b();
        return ((Boolean) a24.A0.a(null)).booleanValue() ? "" : str;
    }

    public static Object z(String str) {
        if (str == null) {
            return null;
        }
        return new u24(str);
    }

    public final String D() {
        String str;
        synchronized (this) {
            try {
                String strW = this.e;
                if (strW == null) {
                    String strQ = this.a.Q();
                    p54 p54Var = this.a;
                    if (strQ != null) {
                        strW = p54Var.Q();
                        this.e = strW;
                    } else {
                        strW = p54Var.z().w();
                        this.e = strW;
                    }
                }
                c82.h(strW);
                str = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public final void G(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(D(), i)) {
            Log.println(i, D(), A(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        c82.h(str);
        k54 k54VarG = this.a.G();
        if (k54VarG == null) {
            Log.println(6, D(), "Scheduler not set. Not logging error/warn");
        } else if (k54VarG.n()) {
            k54VarG.z(new r24(this, i >= 9 ? 8 : i, str, obj, obj2, obj3));
        } else {
            Log.println(6, D(), "Scheduler not initialized. Not logging error/warn");
        }
    }

    @Override // defpackage.v64
    public final boolean j() {
        return false;
    }

    public final t24 q() {
        return this.m;
    }

    public final t24 r() {
        return this.f;
    }

    public final t24 s() {
        return this.h;
    }

    public final t24 t() {
        return this.g;
    }

    public final t24 u() {
        return this.l;
    }

    public final t24 v() {
        return this.n;
    }

    public final t24 w() {
        return this.i;
    }

    public final t24 x() {
        return this.k;
    }

    public final t24 y() {
        return this.j;
    }
}
