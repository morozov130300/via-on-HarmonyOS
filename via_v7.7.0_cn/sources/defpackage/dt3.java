package defpackage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class dt3 implements xt3 {
    public final Double c;

    public dt3(Double d) {
        if (d == null) {
            this.c = Double.valueOf(Double.NaN);
        } else {
            this.c = d;
        }
    }

    @Override // defpackage.xt3
    public final xt3 c() {
        return new dt3(this.c);
    }

    @Override // defpackage.xt3
    public final Double e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dt3) {
            return this.c.equals(((dt3) obj).c);
        }
        return false;
    }

    @Override // defpackage.xt3
    public final String f() {
        if (Double.isNaN(this.c.doubleValue())) {
            return "NaN";
        }
        boolean zIsInfinite = Double.isInfinite(this.c.doubleValue());
        Double d = this.c;
        if (zIsInfinite) {
            return d.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalA = ct3.a(BigDecimal.valueOf(d.doubleValue()));
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimalA.scale() > 0 ? bigDecimalA.precision() : bigDecimalA.scale()) - 1);
        String str = decimalFormat.format(bigDecimalA);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i >= 0 || i <= -7) && (i < 0 || i >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimalA.toPlainString();
    }

    @Override // defpackage.xt3
    public final Boolean g() {
        boolean z = false;
        if (!Double.isNaN(this.c.doubleValue()) && this.c.doubleValue() != 0.0d) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.xt3
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.xt3
    public final xt3 n(String str, f54 f54Var, List list) {
        if ("toString".equals(str)) {
            return new eu3(f());
        }
        bv.a("%s.%s is not a function.", new Object[]{f(), str});
        return null;
    }

    public final String toString() {
        return f();
    }
}
