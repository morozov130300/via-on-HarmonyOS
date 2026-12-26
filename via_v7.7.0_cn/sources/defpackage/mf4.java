package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.b;
import com.google.android.gms.internal.measurement.c;
import com.google.android.gms.internal.measurement.d;
import com.google.android.gms.internal.measurement.e;
import com.google.android.gms.internal.measurement.f;
import com.google.android.gms.internal.measurement.m;
import com.google.android.gms.internal.measurement.n;
import com.google.android.gms.internal.measurement.o;
import com.google.android.gms.internal.measurement.q;
import com.google.android.gms.internal.measurement.s;
import com.google.android.gms.internal.measurement.t;
import com.google.android.gms.internal.measurement.v;
import com.google.android.gms.internal.measurement.w;
import com.google.android.gms.internal.measurement.x;
import com.google.android.gms.measurement.internal.zzas;
import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzq;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mf4 extends he4 {
    public mf4(if4 if4Var) {
        super(if4Var);
    }

    public static pg4 E(pg4 pg4Var, byte[] bArr) {
        wd4 wd4VarA = wd4.a();
        return wd4VarA != null ? pg4Var.b(bArr, wd4VarA) : pg4Var.e(bArr);
    }

    public static List J(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static boolean N(List list, int i) {
        if (i < list.size() * 64) {
            return ((1 << (i % 64)) & ((Long) list.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    public static boolean P(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static final void m(t44 t44Var, String str, Object obj) {
        List listH = t44Var.H();
        int i = 0;
        while (true) {
            if (i >= listH.size()) {
                i = -1;
                break;
            } else if (str.equals(((q) listH.get(i)).J())) {
                break;
            } else {
                i++;
            }
        }
        y44 y44VarH = q.H();
        y44VarH.B(str);
        if (obj instanceof Long) {
            y44VarH.A(((Long) obj).longValue());
        }
        if (i >= 0) {
            t44Var.B(i, y44VarH);
        } else {
            t44Var.w(y44VarH);
        }
    }

    public static final boolean n(zzau zzauVar, zzq zzqVar) {
        c82.h(zzauVar);
        c82.h(zzqVar);
        return (TextUtils.isEmpty(zzqVar.e) && TextUtils.isEmpty(zzqVar.A)) ? false : true;
    }

    public static final q o(o oVar, String str) {
        for (q qVar : oVar.L()) {
            if (qVar.J().equals(str)) {
                return qVar;
            }
        }
        return null;
    }

    public static final Object p(o oVar, String str) {
        q qVarO = o(oVar, str);
        if (qVarO == null) {
            return null;
        }
        if (qVarO.a0()) {
            return qVarO.K();
        }
        if (qVarO.Y()) {
            return Long.valueOf(qVarO.G());
        }
        if (qVarO.W()) {
            return Double.valueOf(qVarO.D());
        }
        if (qVarO.F() <= 0) {
            return null;
        }
        List<q> listL = qVarO.L();
        ArrayList arrayList = new ArrayList();
        for (q qVar : listL) {
            if (qVar != null) {
                Bundle bundle = new Bundle();
                for (q qVar2 : qVar.L()) {
                    if (qVar2.a0()) {
                        bundle.putString(qVar2.J(), qVar2.K());
                    } else if (qVar2.Y()) {
                        bundle.putLong(qVar2.J(), qVar2.G());
                    } else if (qVar2.W()) {
                        bundle.putDouble(qVar2.J(), qVar2.D());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static final void s(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static final String t(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static final void u(StringBuilder sb, int i, String str, v vVar) {
        if (vVar == null) {
            return;
        }
        s(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (vVar.E() != 0) {
            s(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : vVar.L()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (vVar.G() != 0) {
            s(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : vVar.N()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (vVar.D() != 0) {
            s(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (n nVar : vVar.K()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(nVar.K() ? Integer.valueOf(nVar.D()) : null);
                sb.append(":");
                sb.append(nVar.J() ? Long.valueOf(nVar.E()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (vVar.F() != 0) {
            s(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (w wVar : vVar.M()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(wVar.L() ? Integer.valueOf(wVar.E()) : null);
                sb.append(": [");
                Iterator it = wVar.I().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        s(sb, 3);
        sb.append("}\n");
    }

    public static final void v(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        s(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static final void w(StringBuilder sb, int i, String str, d dVar) {
        String str2;
        if (dVar == null) {
            return;
        }
        s(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (dVar.J()) {
            int iO = dVar.O();
            if (iO == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iO == 2) {
                str2 = "LESS_THAN";
            } else if (iO != 3) {
                str2 = iO != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            v(sb, i, "comparison_type", str2);
        }
        if (dVar.L()) {
            v(sb, i, "match_as_float", Boolean.valueOf(dVar.I()));
        }
        if (dVar.K()) {
            v(sb, i, "comparison_value", dVar.F());
        }
        if (dVar.N()) {
            v(sb, i, "min_comparison_value", dVar.H());
        }
        if (dVar.M()) {
            v(sb, i, "max_comparison_value", dVar.G());
        }
        s(sb, i);
        sb.append("}\n");
    }

    public static int x(o54 o54Var, String str) {
        for (int i = 0; i < o54Var.o0(); i++) {
            if (str.equals(o54Var.i0(i).I())) {
                return i;
            }
        }
        return -1;
    }

    public final Bundle A(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(A((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public final Parcelable B(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            this.a.d().r().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final zzau C(gs3 gs3Var) {
        Object obj;
        Bundle bundleA = A(gs3Var.e(), true);
        String string = (!bundleA.containsKey("_o") || (obj = bundleA.get("_o")) == null) ? "app" : obj.toString();
        String strB = k74.b(gs3Var.d());
        if (strB == null) {
            strB = gs3Var.d();
        }
        return new zzau(strB, new zzas(bundleA), string, gs3Var.a());
    }

    public final o D(wt3 wt3Var) {
        t44 t44VarH = o.H();
        t44VarH.D(wt3Var.e);
        au3 au3Var = new au3(wt3Var.f);
        while (au3Var.hasNext()) {
            String next = au3Var.next();
            y44 y44VarH = q.H();
            y44VarH.B(next);
            Object objN = wt3Var.f.n(next);
            c82.h(objN);
            L(y44VarH, objN);
            t44VarH.w(y44VarH);
        }
        return (o) t44VarH.o();
    }

    public final String F(s sVar) {
        if (sVar == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (t tVar : sVar.G()) {
            if (tVar != null) {
                s(sb, 1);
                sb.append("bundle {\n");
                if (tVar.s1()) {
                    v(sb, 1, "protocol_version", Integer.valueOf(tVar.C1()));
                }
                cl4.b();
                if (this.a.z().B(tVar.W1(), a24.q0) && tVar.v1()) {
                    v(sb, 1, "session_stitching_token", tVar.O());
                }
                v(sb, 1, "platform", tVar.M());
                if (tVar.o1()) {
                    v(sb, 1, "gmp_version", Long.valueOf(tVar.K1()));
                }
                if (tVar.A1()) {
                    v(sb, 1, "uploading_gmp_version", Long.valueOf(tVar.Q1()));
                }
                if (tVar.m1()) {
                    v(sb, 1, "dynamite_version", Long.valueOf(tVar.I1()));
                }
                if (tVar.j1()) {
                    v(sb, 1, "config_version", Long.valueOf(tVar.G1()));
                }
                v(sb, 1, "gmp_app_id", tVar.J());
                v(sb, 1, "admob_app_id", tVar.V1());
                v(sb, 1, "app_id", tVar.W1());
                v(sb, 1, "app_version", tVar.E());
                if (tVar.h1()) {
                    v(sb, 1, "app_version_major", Integer.valueOf(tVar.d0()));
                }
                v(sb, 1, "firebase_instance_id", tVar.I());
                if (tVar.l1()) {
                    v(sb, 1, "dev_cert_hash", Long.valueOf(tVar.H1()));
                }
                v(sb, 1, "app_store", tVar.D());
                if (tVar.z1()) {
                    v(sb, 1, "upload_timestamp_millis", Long.valueOf(tVar.P1()));
                }
                if (tVar.w1()) {
                    v(sb, 1, "start_timestamp_millis", Long.valueOf(tVar.N1()));
                }
                if (tVar.n1()) {
                    v(sb, 1, "end_timestamp_millis", Long.valueOf(tVar.J1()));
                }
                if (tVar.r1()) {
                    v(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(tVar.M1()));
                }
                if (tVar.q1()) {
                    v(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(tVar.L1()));
                }
                v(sb, 1, "app_instance_id", tVar.X1());
                v(sb, 1, "resettable_device_id", tVar.N());
                v(sb, 1, "ds_id", tVar.H());
                if (tVar.p1()) {
                    v(sb, 1, "limited_ad_tracking", Boolean.valueOf(tVar.C0()));
                }
                v(sb, 1, "os_version", tVar.L());
                v(sb, 1, "device_model", tVar.G());
                v(sb, 1, "user_default_language", tVar.P());
                if (tVar.y1()) {
                    v(sb, 1, "time_zone_offset_minutes", Integer.valueOf(tVar.E1()));
                }
                if (tVar.i1()) {
                    v(sb, 1, "bundle_sequential_index", Integer.valueOf(tVar.e1()));
                }
                if (tVar.u1()) {
                    v(sb, 1, "service_upload", Boolean.valueOf(tVar.D0()));
                }
                v(sb, 1, "health_monitor", tVar.K());
                if (tVar.t1()) {
                    v(sb, 1, "retry_counter", Integer.valueOf(tVar.D1()));
                }
                if (tVar.k1()) {
                    v(sb, 1, "consent_signals", tVar.F());
                }
                dk4.b();
                if (this.a.z().B(null, a24.G0) && tVar.x1()) {
                    v(sb, 1, "target_os_version", Long.valueOf(tVar.O1()));
                }
                List<x> listS = tVar.S();
                if (listS != null) {
                    for (x xVar : listS) {
                        if (xVar != null) {
                            s(sb, 2);
                            sb.append("user_property {\n");
                            v(sb, 2, "set_timestamp_millis", xVar.U() ? Long.valueOf(xVar.F()) : null);
                            v(sb, 2, "name", this.a.D().f(xVar.I()));
                            v(sb, 2, "string_value", xVar.J());
                            v(sb, 2, "int_value", xVar.T() ? Long.valueOf(xVar.E()) : null);
                            v(sb, 2, "double_value", xVar.S() ? Double.valueOf(xVar.D()) : null);
                            s(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<m> listQ = tVar.Q();
                if (listQ != null) {
                    for (m mVar : listQ) {
                        if (mVar != null) {
                            s(sb, 2);
                            sb.append("audience_membership {\n");
                            if (mVar.N()) {
                                v(sb, 2, "audience_id", Integer.valueOf(mVar.D()));
                            }
                            if (mVar.O()) {
                                v(sb, 2, "new_audience", Boolean.valueOf(mVar.M()));
                            }
                            u(sb, 2, "current_data", mVar.G());
                            if (mVar.P()) {
                                u(sb, 2, "previous_data", mVar.H());
                            }
                            s(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<o> listR = tVar.R();
                if (listR != null) {
                    for (o oVar : listR) {
                        if (oVar != null) {
                            s(sb, 2);
                            sb.append("event {\n");
                            v(sb, 2, "name", this.a.D().d(oVar.K()));
                            if (oVar.W()) {
                                v(sb, 2, "timestamp_millis", Long.valueOf(oVar.G()));
                            }
                            if (oVar.V()) {
                                v(sb, 2, "previous_timestamp_millis", Long.valueOf(oVar.F()));
                            }
                            if (oVar.U()) {
                                v(sb, 2, "count", Integer.valueOf(oVar.D()));
                            }
                            if (oVar.E() != 0) {
                                q(sb, 2, oVar.L());
                            }
                            s(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                s(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    public final String G(b bVar) {
        if (bVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (bVar.R()) {
            v(sb, 0, "filter_id", Integer.valueOf(bVar.E()));
        }
        v(sb, 0, "event_name", this.a.D().d(bVar.J()));
        String strT = t(bVar.N(), bVar.O(), bVar.P());
        if (!strT.isEmpty()) {
            v(sb, 0, "filter_type", strT);
        }
        if (bVar.Q()) {
            w(sb, 1, "event_count_filter", bVar.I());
        }
        if (bVar.D() > 0) {
            sb.append("  filters {\n");
            Iterator it = bVar.K().iterator();
            while (it.hasNext()) {
                r(sb, 2, (c) it.next());
            }
        }
        s(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    public final String H(e eVar) {
        if (eVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (eVar.M()) {
            v(sb, 0, "filter_id", Integer.valueOf(eVar.D()));
        }
        v(sb, 0, "property_name", this.a.D().f(eVar.H()));
        String strT = t(eVar.J(), eVar.K(), eVar.L());
        if (!strT.isEmpty()) {
            v(sb, 0, "filter_type", strT);
        }
        r(sb, 1, eVar.E());
        sb.append("}\n");
        return sb.toString();
    }

    public final List I(List list, List list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.a.d().w().b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.a.d().w().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    public final Map K(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(K((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj2 = arrayList2.get(i);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(K((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(K((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public final void L(y44 y44Var, Object obj) {
        c82.h(obj);
        y44Var.y();
        y44Var.w();
        y44Var.v();
        y44Var.x();
        if (obj instanceof String) {
            y44Var.C((String) obj);
            return;
        }
        if (obj instanceof Long) {
            y44Var.A(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            y44Var.z(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.a.d().r().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                y44 y44VarH = q.H();
                for (String str : bundle.keySet()) {
                    y44 y44VarH2 = q.H();
                    y44VarH2.B(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        y44VarH2.A(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        y44VarH2.C((String) obj2);
                    } else if (obj2 instanceof Double) {
                        y44VarH2.z(((Double) obj2).doubleValue());
                    }
                    y44VarH.u(y44VarH2);
                }
                if (y44VarH.s() > 0) {
                    arrayList.add((q) y44VarH.o());
                }
            }
        }
        y44Var.t(arrayList);
    }

    public final void M(c64 c64Var, Object obj) {
        c82.h(obj);
        c64Var.u();
        c64Var.t();
        c64Var.s();
        if (obj instanceof String) {
            c64Var.z((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c64Var.w(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            c64Var.v(((Double) obj).doubleValue());
        } else {
            this.a.d().r().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    public final boolean O(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(this.a.a().a() - j) > j2;
    }

    public final byte[] Q(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            this.a.d().r().b("Failed to gzip content", e);
            throw e;
        }
    }

    @Override // defpackage.he4
    public final boolean l() {
        return false;
    }

    public final void q(StringBuilder sb, int i, List list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            if (qVar != null) {
                s(sb, i2);
                sb.append("param {\n");
                v(sb, i2, "name", qVar.Z() ? this.a.D().e(qVar.J()) : null);
                v(sb, i2, "string_value", qVar.a0() ? qVar.K() : null);
                v(sb, i2, "int_value", qVar.Y() ? Long.valueOf(qVar.G()) : null);
                v(sb, i2, "double_value", qVar.W() ? Double.valueOf(qVar.D()) : null);
                if (qVar.F() > 0) {
                    q(sb, i2, qVar.L());
                }
                s(sb, i2);
                sb.append("}\n");
            }
        }
    }

    public final void r(StringBuilder sb, int i, c cVar) {
        String str;
        if (cVar == null) {
            return;
        }
        s(sb, i);
        sb.append("filter {\n");
        if (cVar.K()) {
            v(sb, i, "complement", Boolean.valueOf(cVar.J()));
        }
        if (cVar.M()) {
            v(sb, i, "param_name", this.a.D().e(cVar.H()));
        }
        if (cVar.N()) {
            int i2 = i + 1;
            f fVarG = cVar.G();
            if (fVarG != null) {
                s(sb, i2);
                sb.append("string_filter {\n");
                if (fVarG.L()) {
                    switch (fVarG.M()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    v(sb, i2, "match_type", str);
                }
                if (fVarG.K()) {
                    v(sb, i2, "expression", fVarG.G());
                }
                if (fVarG.J()) {
                    v(sb, i2, "case_sensitive", Boolean.valueOf(fVarG.I()));
                }
                if (fVarG.D() > 0) {
                    s(sb, i + 2);
                    sb.append("expression_list {\n");
                    for (String str2 : fVarG.H()) {
                        s(sb, i + 3);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                s(sb, i2);
                sb.append("}\n");
            }
        }
        if (cVar.L()) {
            w(sb, i + 1, "number_filter", cVar.F());
        }
        s(sb, i);
        sb.append("}\n");
    }

    public final long y(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return z(str.getBytes(Charset.forName("UTF-8")));
    }

    public final long z(byte[] bArr) {
        c82.h(bArr);
        this.a.N().h();
        MessageDigest messageDigestT = sf4.t();
        if (messageDigestT != null) {
            return sf4.s0(messageDigestT.digest(bArr));
        }
        this.a.d().r().a("Failed to get MD5");
        return 0L;
    }
}
