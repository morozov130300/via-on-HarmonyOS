package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rs3 implements Iterable, xt3, pt3 {
    public final SortedMap c;
    public final Map e;

    public rs3(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                B(i, (xt3) list.get(i));
            }
        }
    }

    public final void A(int i) {
        int iIntValue = ((Integer) this.c.lastKey()).intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        this.c.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            SortedMap sortedMap = this.c;
            int i2 = i - 1;
            Integer numValueOf = Integer.valueOf(i2);
            if (sortedMap.containsKey(numValueOf) || i2 < 0) {
                return;
            }
            this.c.put(numValueOf, xt3.d);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) this.c.lastKey()).intValue()) {
                return;
            }
            SortedMap sortedMap2 = this.c;
            Integer numValueOf2 = Integer.valueOf(i);
            xt3 xt3Var = (xt3) sortedMap2.get(numValueOf2);
            if (xt3Var != null) {
                this.c.put(Integer.valueOf(i - 1), xt3Var);
                this.c.remove(numValueOf2);
            }
        }
    }

    public final void B(int i, xt3 xt3Var) {
        if (i > 32468) {
            xu.a("Array too large");
            return;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i);
        }
        SortedMap sortedMap = this.c;
        if (xt3Var == null) {
            sortedMap.remove(Integer.valueOf(i));
        } else {
            sortedMap.put(Integer.valueOf(i), xt3Var);
        }
    }

    public final boolean C(int i) {
        if (i >= 0 && i <= ((Integer) this.c.lastKey()).intValue()) {
            return this.c.containsKey(Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i);
    }

    @Override // defpackage.xt3
    public final xt3 c() {
        rs3 rs3Var = new rs3();
        for (Map.Entry entry : this.c.entrySet()) {
            boolean z = entry.getValue() instanceof pt3;
            SortedMap sortedMap = rs3Var.c;
            if (z) {
                sortedMap.put((Integer) entry.getKey(), (xt3) entry.getValue());
            } else {
                sortedMap.put((Integer) entry.getKey(), ((xt3) entry.getValue()).c());
            }
        }
        return rs3Var;
    }

    @Override // defpackage.xt3
    public final Double e() {
        if (this.c.size() == 1) {
            return u(0).e();
        }
        return this.c.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rs3)) {
            return false;
        }
        rs3 rs3Var = (rs3) obj;
        if (t() != rs3Var.t()) {
            return false;
        }
        if (this.c.isEmpty()) {
            return rs3Var.c.isEmpty();
        }
        for (int iIntValue = ((Integer) this.c.firstKey()).intValue(); iIntValue <= ((Integer) this.c.lastKey()).intValue(); iIntValue++) {
            if (!u(iIntValue).equals(rs3Var.u(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.xt3
    public final String f() {
        return v(",");
    }

    @Override // defpackage.xt3
    public final Boolean g() {
        return Boolean.TRUE;
    }

    @Override // defpackage.xt3
    public final Iterator h() {
        return new ks3(this, this.c.keySet().iterator(), this.e.keySet().iterator());
    }

    public final int hashCode() {
        return this.c.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ns3(this);
    }

    @Override // defpackage.pt3
    public final boolean k(String str) {
        return "length".equals(str) || this.e.containsKey(str);
    }

    @Override // defpackage.xt3
    public final xt3 n(String str, f54 f54Var, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? hv3.a(str, this, f54Var, list) : kt3.a(this, new eu3(str), f54Var, list);
    }

    @Override // defpackage.pt3
    public final xt3 o(String str) {
        xt3 xt3Var;
        if ("length".equals(str)) {
            return new dt3(Double.valueOf(t()));
        }
        return (!k(str) || (xt3Var = (xt3) this.e.get(str)) == null) ? xt3.d : xt3Var;
    }

    @Override // defpackage.pt3
    public final void p(String str, xt3 xt3Var) {
        Map map = this.e;
        if (xt3Var == null) {
            map.remove(str);
        } else {
            map.put(str, xt3Var);
        }
    }

    public final int s() {
        return this.c.size();
    }

    public final int t() {
        if (this.c.isEmpty()) {
            return 0;
        }
        return ((Integer) this.c.lastKey()).intValue() + 1;
    }

    public final String toString() {
        return v(",");
    }

    public final xt3 u(int i) {
        xt3 xt3Var;
        if (i < t()) {
            return (!C(i) || (xt3Var = (xt3) this.c.get(Integer.valueOf(i))) == null) ? xt3.d : xt3Var;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final String v(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.c.isEmpty()) {
            int i = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i >= t()) {
                    break;
                }
                xt3 xt3VarU = u(i);
                sb.append(str2);
                if (!(xt3VarU instanceof fu3) && !(xt3VarU instanceof tt3)) {
                    sb.append(xt3VarU.f());
                }
                i++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    public final Iterator w() {
        return this.c.keySet().iterator();
    }

    public final List x() {
        ArrayList arrayList = new ArrayList(t());
        for (int i = 0; i < t(); i++) {
            arrayList.add(u(i));
        }
        return arrayList;
    }

    public final void y() {
        this.c.clear();
    }

    public final void z(int i, xt3 xt3Var) {
        if (i < 0) {
            wu.a("Invalid value index: ", i);
            return;
        }
        if (i >= t()) {
            B(i, xt3Var);
            return;
        }
        for (int iIntValue = ((Integer) this.c.lastKey()).intValue(); iIntValue >= i; iIntValue--) {
            SortedMap sortedMap = this.c;
            Integer numValueOf = Integer.valueOf(iIntValue);
            xt3 xt3Var2 = (xt3) sortedMap.get(numValueOf);
            if (xt3Var2 != null) {
                B(iIntValue + 1, xt3Var2);
                this.c.remove(numValueOf);
            }
        }
        B(i, xt3Var);
    }

    public rs3() {
        this.c = new TreeMap();
        this.e = new TreeMap();
    }
}
