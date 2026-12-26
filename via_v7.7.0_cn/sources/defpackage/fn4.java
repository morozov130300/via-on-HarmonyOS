package defpackage;

import com.google.android.gms.internal.measurement.d;
import com.google.android.gms.internal.measurement.f;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class fn4 {
    public final String a;
    public final int b;
    public Boolean c;
    public Boolean d;
    public Long e;
    public Long f;

    public fn4(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static Boolean d(String str, int i, boolean z, String str2, List list, String str3, w24 w24Var) {
        if (i == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && i != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (w24Var != null) {
                        w24Var.w().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    public static Boolean e(BigDecimal bigDecimal, d dVar, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        c82.h(dVar);
        if (dVar.J()) {
            if (dVar.O() != 1) {
                if (dVar.O() == 5) {
                    if (!dVar.N() || !dVar.M()) {
                        return null;
                    }
                } else if (!dVar.K()) {
                    return null;
                }
                int iO = dVar.O();
                if (dVar.O() == 5) {
                    if (mf4.P(dVar.H()) && mf4.P(dVar.G())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(dVar.H());
                            bigDecimal4 = new BigDecimal(dVar.G());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!mf4.P(dVar.F())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(dVar.F());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iO == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i = iO - 1;
                if (i == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i != 3) {
                    if (i == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    public static Boolean f(String str, f fVar, w24 w24Var) {
        List list;
        c82.h(fVar);
        if (str == null || !fVar.L() || fVar.M() == 1) {
            return null;
        }
        if (fVar.M() == 7) {
            if (fVar.D() == 0) {
                return null;
            }
        } else if (!fVar.K()) {
            return null;
        }
        int iM = fVar.M();
        boolean zI = fVar.I();
        String strG = (zI || iM == 2 || iM == 7) ? fVar.G() : fVar.G().toUpperCase(Locale.ENGLISH);
        if (fVar.D() == 0) {
            list = null;
        } else {
            List listH = fVar.H();
            if (!zI) {
                ArrayList arrayList = new ArrayList(listH.size());
                Iterator it = listH.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listH = Collections.unmodifiableList(arrayList);
            }
            list = listH;
        }
        return d(str, iM, zI, strG, list, iM == 2 ? strG : null, w24Var);
    }

    public static Boolean g(double d, d dVar) {
        try {
            return e(new BigDecimal(d), dVar, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean h(long j, d dVar) {
        try {
            return e(new BigDecimal(j), dVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean i(String str, d dVar) {
        if (!mf4.P(str)) {
            return null;
        }
        try {
            return e(new BigDecimal(str), dVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean j(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    public abstract int a();

    public abstract boolean b();

    public abstract boolean c();
}
