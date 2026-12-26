package defpackage;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class lr1 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final String a;
        public int b;
        public boolean c;

        public a(String str) {
            this.a = str;
        }

        public double b() {
            double dL = l();
            while (true) {
                if (k('+')) {
                    this.c = true;
                    dL += l();
                } else {
                    if (!k('-')) {
                        return dL;
                    }
                    this.c = true;
                    dL -= l();
                }
            }
        }

        public String c() {
            h();
            int i = this.b;
            while (this.b < this.a.length() && Character.isLetter(this.a.charAt(this.b))) {
                this.b++;
            }
            return this.a.substring(i, this.b);
        }

        public double d() {
            h();
            int i = this.b;
            boolean z = false;
            while (this.b < this.a.length()) {
                char cCharAt = this.a.charAt(this.b);
                if (Character.isDigit(cCharAt)) {
                    this.b++;
                } else {
                    if (cCharAt != '.' || z) {
                        break;
                    }
                    this.b++;
                    z = true;
                }
            }
            return Double.parseDouble(this.a.substring(i, this.b));
        }

        public double e() {
            double dB = b();
            h();
            if (this.b == this.a.length()) {
                return dB;
            }
            throw new IllegalArgumentException();
        }

        public double f() {
            double dG = g();
            if (k('^')) {
                this.c = true;
                dG = Math.pow(dG, m());
            }
            while (k('%')) {
                this.c = true;
                dG /= 100.0d;
            }
            return dG;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:33:0x0088  */
        public double g() {
            h();
            if (k('(')) {
                double dB = b();
                if (k(')')) {
                    return dB;
                }
                throw new IllegalArgumentException();
            }
            if (this.b < this.a.length() && (Character.isDigit(this.a.charAt(this.b)) || this.a.charAt(this.b) == '.')) {
                return d();
            }
            String strC = c();
            if ("pi".equals(strC)) {
                return 3.141592653589793d;
            }
            if ("e".equals(strC)) {
                return 2.718281828459045d;
            }
            if (strC.isEmpty() || !k('(')) {
                throw new IllegalArgumentException();
            }
            double dB2 = b();
            if (!k(')')) {
                throw new IllegalArgumentException();
            }
            byte b = 1;
            this.c = true;
            switch (strC.hashCode()) {
                case 3458:
                    if (!strC.equals("ln")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case 96370:
                    if (!strC.equals("abs")) {
                        b = -1;
                    }
                    break;
                case 98695:
                    if (!strC.equals("cos")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 107332:
                    if (!strC.equals("log")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case 113880:
                    if (!strC.equals("sin")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case 114593:
                    if (!strC.equals("tan")) {
                        b = -1;
                    } else {
                        b = 5;
                    }
                    break;
                case 3538208:
                    if (!strC.equals("sqrt")) {
                        b = -1;
                    } else {
                        b = 6;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    if (dB2 > 0.0d) {
                        return Math.log(dB2);
                    }
                    throw new ArithmeticException();
                case 1:
                    return Math.abs(dB2);
                case 2:
                    return Math.cos(dB2);
                case 3:
                    if (dB2 > 0.0d) {
                        return Math.log10(dB2);
                    }
                    throw new ArithmeticException();
                case 4:
                    return Math.sin(dB2);
                case 5:
                    return Math.tan(dB2);
                case 6:
                    if (dB2 >= 0.0d) {
                        return Math.sqrt(dB2);
                    }
                    throw new ArithmeticException();
                default:
                    throw new IllegalArgumentException();
            }
        }

        public void h() {
            while (this.b < this.a.length() && Character.isWhitespace(this.a.charAt(this.b))) {
                this.b++;
            }
        }

        public boolean i() {
            h();
            if (this.b >= this.a.length()) {
                return false;
            }
            char cCharAt = this.a.charAt(this.b);
            return cCharAt == '.' || Character.isDigit(cCharAt);
        }

        public boolean j() {
            h();
            if (this.b >= this.a.length()) {
                return false;
            }
            char cCharAt = this.a.charAt(this.b);
            return cCharAt == '(' || cCharAt == '.' || Character.isDigit(cCharAt) || Character.isLetter(cCharAt);
        }

        public boolean k(char c) {
            h();
            if (this.b >= this.a.length() || this.a.charAt(this.b) != c) {
                return false;
            }
            this.b++;
            return true;
        }

        public double l() {
            double dM;
            double dM2 = m();
            while (true) {
                if (k('*') || k((char) 215)) {
                    this.c = true;
                    dM = m();
                    dM2 *= dM;
                } else if (k('/') || k((char) 247)) {
                    this.c = true;
                    double dM3 = m();
                    if (dM3 == 0.0d) {
                        throw new ArithmeticException();
                    }
                    dM2 /= dM3;
                } else {
                    if (!j()) {
                        return dM2;
                    }
                    if (i()) {
                        throw new IllegalArgumentException();
                    }
                    this.c = true;
                    dM = m();
                    dM2 *= dM;
                }
            }
        }

        public double m() {
            if (k('+')) {
                return m();
            }
            if (!k('-')) {
                return f();
            }
            this.c = true;
            return -m();
        }
    }

    public static String a(String str) {
        if (str != null && !str.trim().isEmpty() && str.length() <= 256) {
            try {
                a aVar = new a(str.toLowerCase(Locale.ROOT));
                double dE = aVar.e();
                if (aVar.c && kr1.a(dE)) {
                    BigDecimal bigDecimalA = ct3.a(new BigDecimal(dE, new MathContext(14, RoundingMode.HALF_UP)));
                    return bigDecimalA.compareTo(BigDecimal.ZERO) == 0 ? "0" : bigDecimalA.toPlainString();
                }
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }
}
