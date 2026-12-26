package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.a0;
import com.google.android.gms.internal.measurement.g;
import com.google.android.gms.internal.measurement.i;
import com.google.android.gms.internal.measurement.k;
import com.google.android.gms.internal.measurement.z;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzll;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v44 extends he4 implements ws3 {
    public final Map d;
    public final Map e;
    public final Map f;
    public final Map g;
    public final Map h;
    public final Map i;
    public final bq1 j;
    public final kl4 k;
    public final Map l;
    public final Map m;
    public final Map n;

    public v44(if4 if4Var) {
        super(if4Var);
        this.d = new w6();
        this.e = new w6();
        this.f = new w6();
        this.g = new w6();
        this.h = new w6();
        this.l = new w6();
        this.m = new w6();
        this.n = new w6();
        this.i = new w6();
        this.j = new r44(this, 20);
        this.k = new s44(this);
    }

    public static final Map q(i iVar) {
        w6 w6Var = new w6();
        if (iVar != null) {
            for (k kVar : iVar.R()) {
                w6Var.put(kVar.E(), kVar.F());
            }
        }
        return w6Var;
    }

    public static /* bridge */ /* synthetic */ kx3 s(v44 v44Var, String str) throws Throwable {
        v44Var.i();
        c82.d(str);
        if (!v44Var.C(str)) {
            return null;
        }
        if (!v44Var.h.containsKey(str) || v44Var.h.get(str) == null) {
            v44Var.o(str);
        } else {
            v44Var.p(str, (i) v44Var.h.get(str));
        }
        return (kx3) v44Var.j.i().get(str);
    }

    public final void A(String str) {
        h();
        this.h.remove(str);
    }

    public final boolean B(String str) {
        h();
        i iVarT = t(str);
        if (iVarT == null) {
            return false;
        }
        return iVarT.U();
    }

    public final boolean C(String str) {
        i iVar;
        return (TextUtils.isEmpty(str) || (iVar = (i) this.h.get(str)) == null || iVar.D() == 0) ? false : true;
    }

    public final boolean D(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_internal"));
    }

    public final boolean E(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean F(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if (D(str) && sf4.Y(str2)) {
            return true;
        }
        if (G(str) && sf4.Z(str2)) {
            return true;
        }
        Map map = (Map) this.f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean G(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_public"));
    }

    public final boolean H(String str, byte[] bArr, String str2, String str3) throws Throwable {
        i();
        h();
        c82.d(str);
        w34 w34Var = (w34) m(str, bArr).m();
        n(str, w34Var);
        p(str, (i) w34Var.o());
        this.h.put(str, (i) w34Var.o());
        this.l.put(str, w34Var.w());
        this.m.put(str, str2);
        this.n.put(str, str3);
        this.d.put(str, q((i) w34Var.o()));
        this.b.V().n(str, new ArrayList(w34Var.x()));
        try {
            w34Var.u();
            bArr = ((i) w34Var.o()).j();
        } catch (RuntimeException e) {
            this.a.d().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", w24.z(str), e);
        }
        mt3 mt3VarV = this.b.V();
        c82.d(str);
        mt3VarV.h();
        mt3VarV.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (mt3VarV.P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                mt3VarV.a.d().r().b("Failed to update remote config (got 0). appId", w24.z(str));
            }
        } catch (SQLiteException e2) {
            mt3VarV.a.d().r().c("Error storing remote config. appId", w24.z(str), e2);
        }
        this.h.put(str, (i) w34Var.o());
        return true;
    }

    public final boolean I(String str) throws Throwable {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("app_instance_id");
    }

    public final boolean J(String str) throws Throwable {
        h();
        o(str);
        if (this.e.get(str) != null) {
            return ((Set) this.e.get(str)).contains("device_model") || ((Set) this.e.get(str)).contains("device_info");
        }
        return false;
    }

    public final boolean K(String str) throws Throwable {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("enhanced_user_id");
    }

    public final boolean L(String str) throws Throwable {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("google_signals");
    }

    public final boolean M(String str) throws Throwable {
        h();
        o(str);
        if (this.e.get(str) != null) {
            return ((Set) this.e.get(str)).contains("os_version") || ((Set) this.e.get(str)).contains("device_info");
        }
        return false;
    }

    public final boolean N(String str) throws Throwable {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("user_id");
    }

    @Override // defpackage.ws3
    public final String e(String str, String str2) throws Throwable {
        h();
        o(str);
        Map map = (Map) this.d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // defpackage.he4
    public final boolean l() {
        return false;
    }

    public final i m(String str, byte[] bArr) {
        if (bArr == null) {
            return i.J();
        }
        try {
            i iVar = (i) ((w34) mf4.E(i.H(), bArr)).o();
            this.a.d().v().c("Parsed config. version, gmp_app_id", iVar.W() ? Long.valueOf(iVar.F()) : null, iVar.V() ? iVar.K() : null);
            return iVar;
        } catch (zzll e) {
            this.a.d().w().c("Unable to merge remote config. appId", w24.z(str), e);
            return i.J();
        } catch (RuntimeException e2) {
            this.a.d().w().c("Unable to merge remote config. appId", w24.z(str), e2);
            return i.J();
        }
    }

    public final void n(String str, w34 w34Var) {
        HashSet hashSet = new HashSet();
        w6 w6Var = new w6();
        w6 w6Var2 = new w6();
        w6 w6Var3 = new w6();
        Iterator it = w34Var.y().iterator();
        while (it.hasNext()) {
            hashSet.add(((g) it.next()).E());
        }
        for (int i = 0; i < w34Var.s(); i++) {
            t34 t34Var = (t34) w34Var.t(i).m();
            if (t34Var.u().isEmpty()) {
                this.a.d().w().a("EventConfig contained null event name");
            } else {
                String strU = t34Var.u();
                String strB = k74.b(t34Var.u());
                if (!TextUtils.isEmpty(strB)) {
                    t34Var.t(strB);
                    w34Var.v(i, t34Var);
                }
                if (t34Var.x() && t34Var.v()) {
                    w6Var.put(strU, Boolean.TRUE);
                }
                if (t34Var.y() && t34Var.w()) {
                    w6Var2.put(t34Var.u(), Boolean.TRUE);
                }
                if (t34Var.z()) {
                    if (t34Var.s() < 2 || t34Var.s() > 65535) {
                        this.a.d().w().c("Invalid sampling rate. Event name, sample rate", t34Var.u(), Integer.valueOf(t34Var.s()));
                    } else {
                        w6Var3.put(t34Var.u(), Integer.valueOf(t34Var.s()));
                    }
                }
            }
        }
        this.e.put(str, hashSet);
        this.f.put(str, w6Var);
        this.g.put(str, w6Var2);
        this.i.put(str, w6Var3);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:36:0x011e  */
    /* JADX WARN: Code duplicated, block: B:43:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0083: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:132), block:B:22:0x0083 */
    public final void o(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        Cursor cursor;
        et3 et3Var;
        i();
        h();
        c82.d(str);
        if (this.h.get(str) == null) {
            mt3 mt3VarV = this.b.V();
            c82.d(str);
            mt3VarV.h();
            mt3VarV.i();
            Cursor cursor2 = null;
            try {
                try {
                    cursorQuery = mt3VarV.P().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = cursorQuery.getString(2);
                            if (cursorQuery.moveToNext()) {
                                mt3VarV.a.d().r().b("Got multiple records for app config, expected one. appId", w24.z(str));
                            }
                            if (blob != null) {
                                et3Var = new et3(blob, string, string2);
                                cursorQuery.close();
                            }
                            if (et3Var != null) {
                                w34 w34Var = (w34) m(str, et3Var.a).m();
                                n(str, w34Var);
                                this.d.put(str, q((i) w34Var.o()));
                                this.h.put(str, (i) w34Var.o());
                                p(str, (i) w34Var.o());
                                this.l.put(str, w34Var.w());
                                this.m.put(str, et3Var.b);
                                this.n.put(str, et3Var.c);
                                return;
                            }
                            this.d.put(str, null);
                            this.f.put(str, null);
                            this.e.put(str, null);
                            this.g.put(str, null);
                            this.h.put(str, null);
                            this.l.put(str, null);
                            this.m.put(str, null);
                            this.n.put(str, null);
                            this.i.put(str, null);
                        }
                    } catch (SQLiteException e) {
                        e = e;
                        mt3VarV.a.d().r().c("Error querying remote config. appId", w24.z(str), e);
                        if (cursorQuery != null) {
                        }
                        et3Var = null;
                        if (et3Var != null) {
                            w34 w34Var2 = (w34) m(str, et3Var.a).m();
                            n(str, w34Var2);
                            this.d.put(str, q((i) w34Var2.o()));
                            this.h.put(str, (i) w34Var2.o());
                            p(str, (i) w34Var2.o());
                            this.l.put(str, w34Var2.w());
                            this.m.put(str, et3Var.b);
                            this.n.put(str, et3Var.c);
                            return;
                        }
                        this.d.put(str, null);
                        this.f.put(str, null);
                        this.e.put(str, null);
                        this.g.put(str, null);
                        this.h.put(str, null);
                        this.l.put(str, null);
                        this.m.put(str, null);
                        this.n.put(str, null);
                        this.i.put(str, null);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        throw th;
                    }
                    cursor2.close();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
            cursorQuery.close();
            et3Var = null;
            if (et3Var != null) {
                w34 w34Var3 = (w34) m(str, et3Var.a).m();
                n(str, w34Var3);
                this.d.put(str, q((i) w34Var3.o()));
                this.h.put(str, (i) w34Var3.o());
                p(str, (i) w34Var3.o());
                this.l.put(str, w34Var3.w());
                this.m.put(str, et3Var.b);
                this.n.put(str, et3Var.c);
                return;
            }
            this.d.put(str, null);
            this.f.put(str, null);
            this.e.put(str, null);
            this.g.put(str, null);
            this.h.put(str, null);
            this.l.put(str, null);
            this.m.put(str, null);
            this.n.put(str, null);
            this.i.put(str, null);
        }
    }

    public final void p(final String str, i iVar) {
        if (iVar.D() == 0) {
            this.j.f(str);
            return;
        }
        this.a.d().v().b("EES programs found", Integer.valueOf(iVar.D()));
        a0 a0Var = (a0) iVar.Q().get(0);
        try {
            kx3 kx3Var = new kx3();
            kx3Var.d("internal.remoteConfig", new Callable() { // from class: m44
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new dh4("internal.remoteConfig", new u44(this.c, str));
                }
            });
            kx3Var.d("internal.appMetadata", new Callable() { // from class: o44
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final v44 v44Var = this.c;
                    final String str2 = str;
                    return new om4("internal.appMetadata", new Callable() { // from class: l44
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            v44 v44Var2 = v44Var;
                            String str3 = str2;
                            d74 d74VarR = v44Var2.b.V().R(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            v44Var2.a.z().q();
                            map.put("gmp_version", 79000L);
                            if (d74VarR != null) {
                                String strO0 = d74VarR.o0();
                                if (strO0 != null) {
                                    map.put("app_version", strO0);
                                }
                                map.put("app_version_int", Long.valueOf(d74VarR.R()));
                                map.put("dynamite_version", Long.valueOf(d74VarR.a0()));
                            }
                            return map;
                        }
                    });
                }
            });
            kx3Var.d("internal.logger", new Callable() { // from class: p44
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new jm4(this.c.k);
                }
            });
            kx3Var.c(a0Var);
            this.j.e(str, kx3Var);
            this.a.d().v().c("EES program loaded for appId, activities", str, Integer.valueOf(a0Var.D().D()));
            Iterator it = a0Var.D().G().iterator();
            while (it.hasNext()) {
                this.a.d().v().b("EES program activity", ((z) it.next()).E());
            }
        } catch (zzd unused) {
            this.a.d().r().b("Failed to load EES program. appId", str);
        }
    }

    public final int r(String str, String str2) throws Throwable {
        Integer num;
        h();
        o(str);
        Map map = (Map) this.i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final i t(String str) {
        i();
        h();
        c82.d(str);
        o(str);
        return (i) this.h.get(str);
    }

    public final String u(String str) {
        h();
        return (String) this.n.get(str);
    }

    public final String v(String str) {
        h();
        return (String) this.m.get(str);
    }

    public final String w(String str) throws Throwable {
        h();
        o(str);
        return (String) this.l.get(str);
    }

    public final Set y(String str) {
        h();
        o(str);
        return (Set) this.e.get(str);
    }

    public final void z(String str) {
        h();
        this.m.put(str, null);
    }
}
