package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import com.tuyafeng.wormhole.UserAgentPreset;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class o82 implements r82 {
    public final s82 a;
    public final h82 b;
    public vr2 c;
    public so3 d;
    public m5 e;
    public ok1 f;
    public f12 g;
    public boolean h;
    public String i;
    public String j;
    public int m;
    public int k = 0;
    public String l = "g" + this.k;
    public int n = -1;
    public boolean o = false;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends iz2 {
        public a(int i) {
            super(i);
        }

        @Override // defpackage.p82
        public void a() {
            GeolocationPermissions.getInstance().clearAll();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends iz2 {
        public b(int i) {
            super(i);
        }

        @Override // defpackage.p82
        public void a() {
            String strO = o82.this.o();
            if ("about:blank".equals(strO) || "about:bookmarks".equals(strO) || "about:links".equals(strO)) {
                o82.this.p1("about:home");
            }
        }
    }

    public o82(s82 s82Var, h82 h82Var) {
        this.a = s82Var;
        this.b = h82Var;
        vr2.c.f(V2());
        l3();
        c3();
        d3(G0());
        e3();
    }

    public static /* synthetic */ int R2(p82 p82Var, p82 p82Var2) {
        return p82Var.b() - p82Var2.b();
    }

    @Override // defpackage.r82
    public boolean A() {
        return u().f();
    }

    @Override // defpackage.r82
    public void A0(String str) {
        j3("dlmanager", str);
    }

    @Override // defpackage.r82
    public void A1(String str) {
        j3("videoplayer", str);
    }

    @Override // defpackage.r82
    public void A2(int[] iArr) {
        j3("hiddenmenus", iArr == null ? null : f53.h(',', iArr));
    }

    @Override // defpackage.r82
    public int B() {
        return W2("adblockedtimes", 0);
    }

    @Override // defpackage.r82
    public int B0() {
        int iW2 = W2("textsize", 100);
        if (iW2 > 5) {
            return iW2;
        }
        int i = new int[]{130, 115, 100, 85, 70}[S2(iW2, 5, 1, 3) - 1];
        E(i);
        return i;
    }

    @Override // defpackage.r82
    public String B1() {
        String str = this.j;
        if (str != null) {
            if (str.isEmpty()) {
                return null;
            }
            return this.j;
        }
        String strC = tk3.c(h0(), H(Q1()), Q1(), f2().l(), Q(), a2());
        this.j = strC;
        if (strC == null) {
            strC = "";
            this.j = "";
        }
        if (strC.isEmpty()) {
            return null;
        }
        return this.j;
    }

    @Override // defpackage.r82
    public int B2() {
        return W2("agreement2", 0);
    }

    @Override // defpackage.r82
    public int C() {
        return W2("changelogcode", 0);
    }

    @Override // defpackage.r82
    public void C0(int i) {
        h3("keytab", i);
    }

    @Override // defpackage.r82
    public int C1() {
        return W2("search2", hs2.a());
    }

    @Override // defpackage.r82
    public void C2(int i) {
        h3("adblockedtimes", B() + i);
    }

    @Override // defpackage.r82
    public void D(int i) {
        h3("uachoice", i);
        this.j = null;
    }

    @Override // defpackage.r82
    public void D0(String str) {
        j3("aibackend", str);
    }

    @Override // defpackage.r82
    public Typeface D1() {
        f12 f12VarA = this.g;
        if (f12VarA == null) {
            String strV0 = V0();
            f12VarA = f53.f(strV0) ? f12.a() : f12.f(sg1.g().f(strV0));
            this.g = f12VarA;
        }
        return (Typeface) f12VarA.c();
    }

    @Override // defpackage.r82
    public String D2() {
        return Z2("dlmanager", null);
    }

    @Override // defpackage.r82
    public void E(int i) {
        if (i <= 5) {
            i = new int[]{130, 115, 100, 85, 70}[S2(i, 5, 1, 3) - 1];
        }
        h3("textsize", i);
    }

    @Override // defpackage.r82
    public void E0(int i) {
        h3("cleardata2", i);
    }

    @Override // defpackage.r82
    public boolean E1() {
        return u().l();
    }

    @Override // defpackage.r82
    public ka E2() {
        return new ka(W2("bginfo", 0));
    }

    @Override // defpackage.r82
    public /* synthetic */ String F() {
        return q82.a(this);
    }

    @Override // defpackage.r82
    public void F0(int i) {
        h3("gesturetoolbarright", i);
    }

    @Override // defpackage.r82
    public void F1(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iArr.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(iArr[i]);
        }
        j3("disabledaddons", sb.toString());
    }

    @Override // defpackage.r82
    public void F2(int i) {
        h3("cleardataonexit2", i);
    }

    @Override // defpackage.r82
    public void G(yp1 yp1Var) {
        h3("logoinfo2", yp1Var.a());
    }

    @Override // defpackage.r82
    public String G0() {
        return Z2("language", null);
    }

    @Override // defpackage.r82
    public int G1() {
        return W2("monkey_version", 0);
    }

    @Override // defpackage.r82
    public void G2(int[] iArr) {
        j3("displayedmenus", iArr == null ? null : f53.h(',', iArr));
    }

    @Override // defpackage.r82
    public String H(String str) {
        return Z2("uastring", str);
    }

    @Override // defpackage.r82
    public void H0(boolean z) {
        u().N(z);
        N1(u());
    }

    @Override // defpackage.r82
    public void H1(int i) {
        h3("keyback", i);
    }

    @Override // defpackage.r82
    public void H2(ur2 ur2Var) {
        h3("searchinfo", ur2Var.b());
    }

    @Override // defpackage.r82
    public void I(String str) {
        j3("skin", str);
    }

    @Override // defpackage.r82
    public void I0(int i) {
        h3("data_version", i);
    }

    @Override // defpackage.r82
    public int I1() {
        return W2("logochioce", 0);
    }

    @Override // defpackage.r82
    public void I2(int i) {
        h3("fabmiddleaction", i);
    }

    @Override // defpackage.r82
    public void J(boolean z) {
        u().M(z);
        N1(u());
    }

    @Override // defpackage.r82
    public boolean J0() {
        return b3().g();
    }

    @Override // defpackage.r82
    public void J1(ka kaVar) {
        h3("bginfo", kaVar.a());
    }

    @Override // defpackage.r82
    public String J2() {
        return this.c.c();
    }

    @Override // defpackage.r82
    public String K() {
        return Z2("searchurl", "https://www.google.com/search?q=");
    }

    @Override // defpackage.r82
    public void K0(String str) {
        j3("searchtoolbardisabled", str);
    }

    @Override // defpackage.r82
    public void K1(boolean z) {
        u().y(z);
        N1(u());
    }

    @Override // defpackage.r82
    public int K2() {
        return W2("bookmarksviewmode", 0);
    }

    @Override // defpackage.r82
    public float L() {
        return Math.max(0.25f, Math.min(5.0f, W2("readaloudspeed", 100) / 100.0f));
    }

    @Override // defpackage.r82
    public void L0(int i) {
        h3("screenOrientation", i);
    }

    @Override // defpackage.r82
    public String L1() {
        return Z2("skin", "");
    }

    @Override // defpackage.r82
    public boolean L2() {
        return T2("nightcss", b3().h());
    }

    @Override // defpackage.r82
    public String M(Context context) {
        String strV = v();
        return q01.o(strV) ? q01.m(context, Uri.parse(strV)) : t11.p(v());
    }

    @Override // defpackage.r82
    public String M0() {
        return this.l;
    }

    @Override // defpackage.r82
    public void M1(int[] iArr) {
        j3("hiddenctxmenus", iArr == null ? null : f53.h(',', iArr));
    }

    @Override // defpackage.r82
    public boolean M2(String str) {
        boolean zA = this.a.a("psk", str);
        if (zA) {
            this.b.putString("psk", str);
        }
        return zA;
    }

    @Override // defpackage.r82
    public void N(boolean z) {
        g3("nightcss", z);
    }

    @Override // defpackage.r82
    public /* synthetic */ String N0() {
        return q82.b(this);
    }

    @Override // defpackage.r82
    public void N1(m5 m5Var) {
        this.e = m5Var;
        h3("appflag", m5Var.a());
    }

    @Override // defpackage.r82
    public int N2() {
        return W2("hwshorcut", 0);
    }

    @Override // defpackage.r82
    public int O() {
        return W2("fab", 80);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r82
    public void O0(boolean z, boolean z2) {
        int i;
        if (z == z2) {
            char c = z2 ? (char) 3 : (char) 2;
            this.m = c == true ? 1 : 0;
            i = c;
        } else {
            this.m = z ? 1 : 0;
            i = z;
        }
        h3("nightmode2", i);
    }

    @Override // defpackage.r82
    public int O1() {
        return W2("searchsuggestion", 31);
    }

    @Override // defpackage.r82
    public ur2 O2() {
        return new ur2(W2("searchinfo", 2490468));
    }

    @Override // defpackage.r82
    public void P(boolean z) {
        this.o = z;
    }

    @Override // defpackage.r82
    public String P0() {
        return Z2("aimodel", null);
    }

    @Override // defpackage.r82
    public void P1(int i) {
        h3("monkey_version", i);
    }

    @Override // defpackage.r82
    public void P2(int i) {
        h3("readertextsize", i);
    }

    @Override // defpackage.r82
    public int Q() {
        return W2("duachoice", 0);
    }

    @Override // defpackage.r82
    public void Q0(iz0 iz0Var) {
        h3("favinfo", iz0Var.a());
    }

    @Override // defpackage.r82
    public String Q1() {
        return this.i;
    }

    @Override // defpackage.r82
    public iz0 Q2() {
        return new iz0(W2("favinfo", 1638448));
    }

    @Override // defpackage.r82
    public int R() {
        return W2("cleardata2", 7);
    }

    @Override // defpackage.r82
    public int R0() {
        return W2("bookmarksorder", 0);
    }

    @Override // defpackage.r82
    public int R1() {
        return W2("readertextsize", 17);
    }

    @Override // defpackage.r82
    public int S() {
        int i = this.n;
        if (i >= 0) {
            return i;
        }
        int iF = hs2.f(C1(), (m6.f() || "zh-CN".equals(ro1.g())) ? 2 : 1);
        this.n = iF;
        return iF;
    }

    @Override // defpackage.r82
    public void S0(boolean z) {
        u().A(z);
        N1(u());
    }

    @Override // defpackage.r82
    public void S1(String str) {
        j3("csstheme", str == null ? null : yv0.b(str.trim()));
    }

    public final int S2(int i, int i2, int i3, int i4) {
        return (i < i3 || i > i2) ? i4 : i;
    }

    @Override // defpackage.r82
    public u90 T() {
        return new u90(W2("custominfo", 0));
    }

    @Override // defpackage.r82
    public void T0(int i) {
        h3("nightfilter", i);
    }

    @Override // defpackage.r82
    public synchronized void T1(so3 so3Var) {
        this.d = so3Var;
        h3("webflag", so3Var.a());
        this.j = null;
    }

    public final boolean T2(String str, boolean z) {
        if (this.b.contains(str)) {
            return this.b.getBoolean(str, z);
        }
        boolean z2 = this.a.getBoolean(str, z);
        this.b.putBoolean(str, z2);
        return z2;
    }

    @Override // defpackage.r82
    public void U() {
        i3("lastcleantime", System.currentTimeMillis());
    }

    @Override // defpackage.r82
    public String U0() {
        return this.c.e(f2().l());
    }

    @Override // defpackage.r82
    public int U1() {
        return W2("readerthemecolor", 0);
    }

    public final String U2(String str) {
        String str2 = Environment.DIRECTORY_DOWNLOADS;
        if (str != null && !str2.equals(str)) {
            if (str.startsWith("content://")) {
                return str;
            }
            String strM = t11.m(str);
            if (strM != null && !strM.isEmpty()) {
                char cCharAt = strM.charAt(0);
                char c = File.separatorChar;
                if (cCharAt == c) {
                    strM = strM.substring(1);
                }
                if (strM.startsWith(str2) || strM.length() <= str2.length() || strM.charAt(str2.length()) == c) {
                    return strM;
                }
                return str2 + c + strM;
            }
        }
        return str2;
    }

    @Override // defpackage.r82
    public boolean V() {
        return L2() && b3().h();
    }

    @Override // defpackage.r82
    public String V0() {
        return Z2("uifont", "");
    }

    @Override // defpackage.r82
    public int V1() {
        return W2("keyforward", 3);
    }

    public final int V2() {
        int iW2 = W2("cloudtag", 0);
        if (iW2 >= 1 && iW2 <= 10000) {
            return iW2;
        }
        int iNextInt = new Random().nextInt(10000) + 1;
        h3("cloudtag", iNextInt);
        return iNextInt;
    }

    @Override // defpackage.r82
    public String W() {
        String strZ2 = Z2("taghome", null);
        if (strZ2 == null) {
            return null;
        }
        return yv0.a(strZ2);
    }

    @Override // defpackage.r82
    public void W0(u90 u90Var) {
        h3("custominfo", u90Var.b());
    }

    @Override // defpackage.r82
    public void W1(int i) {
        h3("fabupaction", i);
    }

    public final int W2(String str, int i) {
        if (this.b.contains(str)) {
            return this.b.getInt(str, i);
        }
        int i2 = this.a.getInt(str, i);
        this.b.putInt(str, i2);
        return i2;
    }

    @Override // defpackage.r82
    public void X(int i) {
        if (i >= 0) {
            i = -1;
        }
        h3("urlbarcolor", i);
    }

    @Override // defpackage.r82
    public void X0() {
        f3(C1());
    }

    @Override // defpackage.r82
    public void X1(String str) {
        j3("searchtoolbarorder", str);
    }

    public final long X2(String str, long j) {
        if (this.b.contains(str)) {
            return this.b.getLong(str, j);
        }
        long j2 = this.a.getLong(str, j);
        this.b.putLong(str, j2);
        return j2;
    }

    @Override // defpackage.r82
    public int Y() {
        int iW2 = W2("urlbarcolor", -1);
        if (iW2 < 0) {
            return iW2;
        }
        X(-1);
        return -1;
    }

    @Override // defpackage.r82
    public int Y0() {
        return W2("fabrightaction", 13);
    }

    @Override // defpackage.r82
    public void Y1(String str) {
        if (str == null) {
            str = "";
        }
        j3("uastring", str.replaceAll("[\t\r\n]", " "));
        this.j = null;
    }

    public int Y2() {
        return W2("version", 0);
    }

    @Override // defpackage.r82
    public String Z() {
        String strZ2 = Z2("csstheme", null);
        if (strZ2 == null) {
            return null;
        }
        return yv0.a(strZ2);
    }

    @Override // defpackage.r82
    public void Z0(int i) {
        h3("hwshorcut", i);
    }

    @Override // defpackage.r82
    public int Z1() {
        return W2("gesturetoolbarleft", 10);
    }

    public final String Z2(String str, String str2) {
        if (this.b.contains(str)) {
            return this.b.getString(str, str2);
        }
        String string = this.a.getString(str, str2);
        this.b.putString(str, string);
        return string;
    }

    @Override // defpackage.r82
    public boolean a() {
        return this.o;
    }

    @Override // defpackage.r82
    public String a0() {
        String strZ2 = Z2("iv", "");
        if (!strZ2.isEmpty()) {
            return strZ2;
        }
        String strSubstring = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
        j3("iv", strSubstring);
        return strSubstring;
    }

    @Override // defpackage.r82
    public String a1() {
        return Z2("searchshortcuts", "");
    }

    @Override // defpackage.r82
    public String a2() {
        return Z2("duastring", null);
    }

    public int a3() {
        return W2("datachecker2", 0);
    }

    @Override // defpackage.r82
    public void b(int i) {
        h3("ignoredsslwarning", i);
    }

    @Override // defpackage.r82
    public void b0(int i) {
        h3("gesturetoolbarleft", i);
    }

    @Override // defpackage.r82
    public int b1() {
        return W2("urlbox", 0);
    }

    @Override // defpackage.r82
    public int b2() {
        return W2("fabupaction", 23);
    }

    public final rp3 b3() {
        return sg1.o();
    }

    @Override // defpackage.r82
    public void c(boolean z) {
        u().D(z);
        N1(u());
    }

    @Override // defpackage.r82
    public int c0() {
        return W2("disabledvideogestures", 0);
    }

    @Override // defpackage.r82
    public boolean c1(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        for (String str : i82.a()) {
            if (!jSONObject.isNull(str)) {
                g3(str, jSONObject.optBoolean(str));
            }
        }
        for (String str2 : i82.d()) {
            if (!jSONObject.isNull(str2)) {
                j3(str2, jSONObject.optString(str2));
            }
        }
        for (String str3 : i82.b()) {
            if (!jSONObject.isNull(str3)) {
                h3(str3, jSONObject.optInt(str3));
            }
        }
        for (String str4 : i82.c()) {
            if (!jSONObject.isNull(str4)) {
                i3(str4, jSONObject.optLong(str4));
            }
        }
        this.b.a();
        this.j = null;
        synchronized (this) {
            this.d = null;
        }
        this.e = null;
        X0();
        l3();
        return true;
    }

    @Override // defpackage.r82
    public long c2(String str) {
        return X2("updated_" + str, 0L);
    }

    public final void c3() {
        xh3.e().d(a3());
        he3.a("set flags to updating flags, flags: 0b%s", Integer.toBinaryString(a3()));
    }

    @Override // defpackage.r82
    public String d() {
        String strZ2 = Z2("bghome", null);
        if (strZ2 == null) {
            return null;
        }
        return yv0.a(strZ2);
    }

    @Override // defpackage.r82
    public int d0() {
        return W2("keytab", 5);
    }

    @Override // defpackage.r82
    public void d1(String str) {
        j3("searchshortcuts", str);
    }

    @Override // defpackage.r82
    public void d2(String str) {
        j3("readercustomcss", yv0.b(str));
    }

    public final void d3(String str) {
        this.h = (str == null || str.isEmpty()) ? false : true;
    }

    @Override // defpackage.r82
    public boolean e() {
        int i = this.m;
        return i == 1 || i == 3;
    }

    @Override // defpackage.r82
    public int e0() {
        return W2("screenOrientation", 1);
    }

    @Override // defpackage.r82
    public int e1() {
        return W2("gesturetoolbarright", 11);
    }

    @Override // defpackage.r82
    public void e2(int i) {
        h3("keyhome", i);
    }

    public final void e3() {
        this.m = W2("nightmode2", 2);
    }

    @Override // defpackage.r82
    public void f(String str) {
        j3("aimodel", str);
    }

    @Override // defpackage.r82
    public void f0(boolean z) {
        u().z(z);
        N1(u());
    }

    @Override // defpackage.r82
    public void f1(int i) {
        h3("bookmarksorder", i);
    }

    @Override // defpackage.r82
    public synchronized so3 f2() {
        so3 so3Var = this.d;
        if (so3Var != null) {
            return so3Var;
        }
        try {
            so3 so3Var2 = new so3(W2("webflag", 96495257));
            this.d = so3Var2;
            return so3Var2;
        } catch (Exception e) {
            he3.j(e);
            int iX2 = (int) X2("webflag", 96495257L);
            h3("webflag", iX2);
            so3 so3Var3 = new so3(iX2);
            this.d = so3Var3;
            return so3Var3;
        }
    }

    public final void f3(int i) {
        this.c = hs2.c(i, K());
        this.n = -1;
    }

    @Override // defpackage.r82
    public void g(int i) {
        h3("searchsuggestion", i);
    }

    @Override // defpackage.r82
    public int g0() {
        return W2("keyback", 2);
    }

    @Override // defpackage.r82
    public void g1(String str) {
        j3("searchurl", str);
    }

    @Override // defpackage.r82
    public int g2() {
        int iW2 = W2("nightfilter", b3().h() ? 0 : 77);
        int i = iW2 >= 0 ? iW2 : 0;
        if (i > 255) {
            return 255;
        }
        return i;
    }

    public final void g3(String str, boolean z) {
        this.b.putBoolean(str, z);
        this.a.putBoolean(str, z);
    }

    @Override // defpackage.r82
    public boolean h() {
        return this.h;
    }

    @Override // defpackage.r82
    public int h0() {
        return W2("uachoice", UserAgentPreset.DEFAULT.getPresetId());
    }

    @Override // defpackage.r82
    public void h1(int i) {
        h3("readerthemecolor", i);
    }

    @Override // defpackage.r82
    public void h2(int i) {
        h3("fab", i);
    }

    public final void h3(String str, int i) {
        this.b.putInt(str, i);
        this.a.putInt(str, i);
    }

    @Override // defpackage.r82
    public void i(int i) {
        h3("bookmarksviewmode", i);
    }

    @Override // defpackage.r82
    public boolean i0(boolean z) {
        int i = this.m;
        if (i != 0 && i != 1) {
            if (z != (i == 3)) {
                int i2 = z ? 3 : 2;
                this.m = i2;
                h3("nightmode2", i2);
                xh3.e().j(true);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.r82
    public int[] i1() {
        String strZ2 = Z2("disabledaddons", "");
        int i = 0;
        if (strZ2 == null || strZ2.isEmpty()) {
            return new int[0];
        }
        List<String> listO = f53.o(strZ2, ',');
        int[] iArr = new int[listO.size()];
        for (String str : listO) {
            if (TextUtils.isDigitsOnly(str)) {
                iArr[i] = Integer.parseInt(str);
                i++;
            }
        }
        return Arrays.copyOf(iArr, i);
    }

    @Override // defpackage.r82
    public void i2(boolean z) {
        u().x(z);
        N1(u());
    }

    public final void i3(String str, long j) {
        this.b.putLong(str, j);
        this.a.putLong(str, j);
    }

    @Override // defpackage.r82
    public void j(int i) {
        h3("appui2", i);
    }

    @Override // defpackage.r82
    public String j0() {
        return Z2("aibackend", null);
    }

    @Override // defpackage.r82
    public void j1(int i) {
        h3("agreement2", i);
    }

    @Override // defpackage.r82
    public void j2(int i) {
        h3("datachecker2", i);
        he3.a("flush updating flags to: 0b%s", Integer.toBinaryString(i));
    }

    public final void j3(String str, String str2) {
        this.b.putString(str, str2);
        this.a.putString(str, str2);
    }

    @Override // defpackage.r82
    public void k(int i) {
        h3("logochioce", i);
    }

    @Override // defpackage.r82
    public int k0() {
        return W2("videoorientation", 0);
    }

    @Override // defpackage.r82
    public int k1() {
        return W2("data_version", 0);
    }

    @Override // defpackage.r82
    public int k2() {
        return W2("fullscreenmode", 0);
    }

    public void k3(int i) {
        h3("version", i);
    }

    @Override // defpackage.r82
    public int l() {
        return W2("cleardataonexit2", 0);
    }

    @Override // defpackage.r82
    public void l0(String str, long j) {
        i3("updated_" + str, j);
    }

    @Override // defpackage.r82
    public int l1() {
        return W2("restoreclosedtabs", 0);
    }

    @Override // defpackage.r82
    public String l2() {
        return Z2("psk", null);
    }

    public final void l3() {
        int iY2 = Y2();
        he3.a("check preferences, current version: %d", Integer.valueOf(iY2));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new mb0(this.a, this));
        arrayList.add(new li0(this));
        arrayList.add(new fd1());
        arrayList.add(new wj3(this.a, this));
        arrayList.add(new jp3(this.a, this));
        arrayList.add(new gs2(this.a, this));
        arrayList.add(new h02(this));
        arrayList.add(new n5(this.a, this));
        arrayList.add(new fp3(this));
        arrayList.add(new ft2(this));
        arrayList.add(new c8(this));
        arrayList.add(new a(12));
        arrayList.add(new b(15));
        Collections.sort(arrayList, new Comparator() { // from class: n82
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return o82.R2((p82) obj, (p82) obj2);
            }
        });
        int size = arrayList.size();
        int iB = iY2;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p82 p82Var = (p82) obj;
            if (iY2 < p82Var.b()) {
                iB = p82Var.b();
                if (iY2 != 0) {
                    p82Var.a();
                    he3.a("update preferences version to %d", Integer.valueOf(iB));
                }
            }
        }
        if (iB > iY2) {
            k3(iB);
        }
    }

    @Override // defpackage.r82
    public void m(int i) {
        h3("videoorientation", i);
    }

    @Override // defpackage.r82
    public yp1 m0() {
        return new yp1(W2("logoinfo2", 193766400));
    }

    @Override // defpackage.r82
    public void m1(int i) {
        h3("fabrightaction", i);
    }

    @Override // defpackage.r82
    public void m2(int i) {
        h3("fabdownaction", i);
    }

    @Override // defpackage.r82
    public void n(ok1 ok1Var) {
        this.f = ok1Var;
        h3("labflag", ok1Var.a());
    }

    @Override // defpackage.r82
    public void n0(int i) {
        h3("fableftaction", i);
    }

    @Override // defpackage.r82
    public int n1() {
        return W2("fabmiddleaction", 4);
    }

    @Override // defpackage.r82
    public void n2(int i) {
        h3("fullscreenmode", i);
    }

    @Override // defpackage.r82
    public String o() {
        return Z2("home", "about:home");
    }

    @Override // defpackage.r82
    public int[] o0() {
        String strZ2 = Z2("displayedmenus", null);
        if (strZ2 != null) {
            return strZ2.isEmpty() ? new int[0] : f53.p(strZ2, ',');
        }
        int[] iArr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 25, 34, 33, 39, 30, 28, 23, 29, 31, 35};
        if (gx.d()) {
            iArr[28] = 41;
        }
        return iArr;
    }

    @Override // defpackage.r82
    public int o1() {
        return W2("keymenu", 1);
    }

    @Override // defpackage.r82
    public boolean o2() {
        return u().g();
    }

    @Override // defpackage.r82
    public void p(String str) {
        this.g = null;
        j3("uifont", f53.m(str));
    }

    @Override // defpackage.r82
    public void p0(float f) {
        h3("readaloudspeed", (int) (Math.max(0.25f, Math.min(5.0f, f)) * 100.0f));
    }

    @Override // defpackage.r82
    public void p1(String str) {
        j3("home", str);
    }

    @Override // defpackage.r82
    public void p2() {
        this.k++;
        this.l = "g" + this.k;
    }

    @Override // defpackage.r82
    public void q(String str) {
        j3("downloaddir", U2(str));
    }

    @Override // defpackage.r82
    public int q0() {
        return W2("fableftaction", 12);
    }

    @Override // defpackage.r82
    public String q1() {
        String strZ2 = Z2("pst", "");
        if (!strZ2.isEmpty()) {
            return strZ2;
        }
        String strReplace = UUID.randomUUID().toString().replace("-", "");
        j3("pst", strReplace);
        return strReplace;
    }

    @Override // defpackage.r82
    public boolean q2() {
        return u().v();
    }

    @Override // defpackage.r82
    public void r(int i) {
        f3(i);
        h3("search2", i);
    }

    @Override // defpackage.r82
    public JSONObject r0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : i82.a()) {
            if (this.a.contains(str)) {
                jSONObject.put(str, this.a.getBoolean(str, false));
            }
        }
        for (String str2 : i82.d()) {
            if (this.a.contains(str2)) {
                jSONObject.put(str2, this.a.getString(str2, ""));
            }
        }
        for (String str3 : i82.b()) {
            if (this.a.contains(str3)) {
                jSONObject.put(str3, this.a.getInt(str3, 0));
            }
        }
        for (String str4 : i82.c()) {
            if (this.a.contains(str4)) {
                jSONObject.put(str4, this.a.getLong(str4, 0L));
            }
        }
        return jSONObject;
    }

    @Override // defpackage.r82
    public void r1(String str) {
        j3("language", str);
        d3(str);
    }

    @Override // defpackage.r82
    public int r2() {
        return W2("fabdownaction", 1);
    }

    @Override // defpackage.r82
    public ok1 s() {
        ok1 ok1Var = this.f;
        if (ok1Var != null) {
            return ok1Var;
        }
        ok1 ok1Var2 = new ok1(W2("labflag", 0));
        this.f = ok1Var2;
        return ok1Var2;
    }

    @Override // defpackage.r82
    public String s0() {
        return Z2("videoplayer", null);
    }

    @Override // defpackage.r82
    public String s1() {
        String strZ2 = Z2("sk", "");
        if (!strZ2.isEmpty()) {
            return strZ2;
        }
        String strReplace = UUID.randomUUID().toString().replace("-", "");
        j3("sk", strReplace);
        return strReplace;
    }

    @Override // defpackage.r82
    public boolean s2() {
        return u().i();
    }

    @Override // defpackage.r82
    public void t(int i) {
        h3("keyforward", i);
    }

    @Override // defpackage.r82
    public int t0() {
        return W2("appui2", -1);
    }

    @Override // defpackage.r82
    public boolean t1() {
        return L2() && !b3().h();
    }

    @Override // defpackage.r82
    public long t2() {
        return X2("savedata", 0L);
    }

    @Override // defpackage.r82
    public m5 u() {
        m5 m5Var = this.e;
        if (m5Var != null) {
            return m5Var;
        }
        m5 m5Var2 = new m5(W2("appflag", m5.b));
        this.e = m5Var2;
        return m5Var2;
    }

    @Override // defpackage.r82
    public String u0() {
        return yv0.a(Z2("readercustomcss", null));
    }

    @Override // defpackage.r82
    public long u1() {
        return X2("lastcleantime", System.currentTimeMillis());
    }

    @Override // defpackage.r82
    public void u2(String str) {
        this.i = tk3.i(str);
        this.j = null;
    }

    @Override // defpackage.r82
    public String v() {
        String strZ2 = Z2("downloaddir", Environment.DIRECTORY_DOWNLOADS);
        String strU2 = U2(strZ2);
        if (!strU2.equals(strZ2)) {
            j3("downloaddir", strU2);
        }
        return strU2;
    }

    @Override // defpackage.r82
    public void v0(String str) {
        j3("taghome", str == null ? null : yv0.b(str.trim()));
    }

    @Override // defpackage.r82
    public int[] v1() {
        String strZ2 = Z2("hiddenctxmenus", null);
        if (strZ2 == null) {
            return gx.f() ? new int[]{6, 29} : new int[]{6, 29, 39};
        }
        return strZ2.isEmpty() ? new int[0] : f53.p(strZ2, ',');
    }

    @Override // defpackage.r82
    public void v2(int i) {
        h3("disabledvideogestures", i);
    }

    @Override // defpackage.r82
    public long w(String str) {
        return X2("updater_" + str, 0L);
    }

    @Override // defpackage.r82
    public void w0(int i) {
        h3("restoreclosedtabs", i);
    }

    @Override // defpackage.r82
    public boolean w1() {
        return u().u();
    }

    @Override // defpackage.r82
    public void w2(int i) {
        h3("duachoice", i);
        this.j = null;
    }

    @Override // defpackage.r82
    public String x() {
        return Z2("searchtoolbardisabled", gx.d() ? "-1,-10" : null);
    }

    @Override // defpackage.r82
    public void x0(int i) {
        h3("keymenu", i);
    }

    @Override // defpackage.r82
    public void x1(String str) {
        j3("bghome", str == null ? null : yv0.b(str.trim()));
    }

    @Override // defpackage.r82
    public void x2(int i) {
        i3("savedata", t2() + ((long) i));
    }

    @Override // defpackage.r82
    public void y(String str, long j) {
        i3("updater_" + str, j);
    }

    @Override // defpackage.r82
    public void y0(int i) {
        h3("urlbox", i);
    }

    @Override // defpackage.r82
    public String y1() {
        return Z2("searchtoolbarorder", "");
    }

    @Override // defpackage.r82
    public int[] y2() {
        String strZ2 = Z2("hiddenmenus", null);
        return (strZ2 == null || strZ2.isEmpty()) ? new int[0] : f53.p(strZ2, ',');
    }

    @Override // defpackage.r82
    public int z() {
        return W2("keyhome", 4);
    }

    @Override // defpackage.r82
    public boolean z0() {
        return u().h();
    }

    @Override // defpackage.r82
    public void z1(int i) {
        h3("changelogcode", i);
    }

    @Override // defpackage.r82
    public int z2() {
        return W2("ignoredsslwarning", 0);
    }
}
