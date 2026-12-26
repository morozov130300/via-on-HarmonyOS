package defpackage;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class z71 {
    public final tc a;
    public final CurrentParsingState b = new CurrentParsingState();
    public final StringBuilder c = new StringBuilder();

    public z71(tc tcVar) {
        this.a = tcVar;
    }

    public static int g(tc tcVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (tcVar.k(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    public String a(StringBuilder sb, int i) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            rd0 rd0VarC = c(i, str);
            String strA = n01.a(rd0VarC.b());
            if (strA != null) {
                sb.append(strA);
            }
            String strValueOf = rd0VarC.d() ? String.valueOf(rd0VarC.c()) : null;
            if (i == rd0VarC.a()) {
                return sb.toString();
            }
            i = rd0VarC.a();
            str = strValueOf;
        }
    }

    public final qd0 b(int i) {
        char c;
        int iF = f(i, 5);
        if (iF == 15) {
            return new qd0(i + 5, '$');
        }
        if (iF >= 5 && iF < 15) {
            return new qd0(i + 5, (char) (iF + 43));
        }
        int iF2 = f(i, 6);
        if (iF2 >= 32 && iF2 < 58) {
            return new qd0(i + 6, (char) (iF2 + 33));
        }
        switch (iF2) {
            case 58:
                c = '*';
                break;
            case 59:
                c = ',';
                break;
            case 60:
                c = '-';
                break;
            case 61:
                c = '.';
                break;
            case 62:
                c = '/';
                break;
            default:
                xe4.a("Decoding invalid alphanumeric value: ", iF2);
                return null;
        }
        return new qd0(i + 6, c);
    }

    public rd0 c(int i, String str) throws FormatException {
        this.c.setLength(0);
        if (str != null) {
            this.c.append(str);
        }
        this.b.h(i);
        rd0 rd0VarO = o();
        return (rd0VarO == null || !rd0VarO.d()) ? new rd0(this.b.a(), this.c.toString()) : new rd0(this.b.a(), this.c.toString(), rd0VarO.c());
    }

    public final qd0 d(int i) throws FormatException {
        int iF = f(i, 5);
        if (iF == 15) {
            return new qd0(i + 5, '$');
        }
        char c = '+';
        if (iF >= 5 && iF < 15) {
            return new qd0(i + 5, (char) (iF + 43));
        }
        int iF2 = f(i, 7);
        if (iF2 >= 64 && iF2 < 90) {
            return new qd0(i + 7, (char) (iF2 + 1));
        }
        if (iF2 >= 90 && iF2 < 116) {
            return new qd0(i + 7, (char) (iF2 + 7));
        }
        switch (f(i, 8)) {
            case 232:
                c = '!';
                break;
            case 233:
                c = '\"';
                break;
            case 234:
                c = '%';
                break;
            case 235:
                c = '&';
                break;
            case 236:
                c = '\'';
                break;
            case 237:
                c = '(';
                break;
            case 238:
                c = ')';
                break;
            case 239:
                c = '*';
                break;
            case 240:
                break;
            case 241:
                c = ',';
                break;
            case 242:
                c = '-';
                break;
            case 243:
                c = '.';
                break;
            case 244:
                c = '/';
                break;
            case 245:
                c = ':';
                break;
            case 246:
                c = ';';
                break;
            case 247:
                c = '<';
                break;
            case 248:
                c = '=';
                break;
            case 249:
                c = '>';
                break;
            case 250:
                c = '?';
                break;
            case 251:
                c = '_';
                break;
            case 252:
                c = ' ';
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        return new qd0(i + 8, c);
    }

    public final sd0 e(int i) {
        int i2 = i + 7;
        if (i2 <= this.a.n()) {
            int iF = f(i, 7) - 8;
            return new sd0(i2, iF / 11, iF % 11);
        }
        int iF2 = f(i, 4);
        tc tcVar = this.a;
        return iF2 == 0 ? new sd0(tcVar.n(), 10, 10) : new sd0(tcVar.n(), iF2 - 1, 10);
    }

    public int f(int i, int i2) {
        return g(this.a, i, i2);
    }

    public final boolean h(int i) {
        int i2 = i + 3;
        if (i2 > this.a.n()) {
            return false;
        }
        while (i < i2) {
            if (this.a.k(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    public final boolean i(int i) {
        int i2;
        if (i + 1 > this.a.n()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.a.n(); i3++) {
            tc tcVar = this.a;
            if (i3 == 2) {
                if (!tcVar.k(i + 2)) {
                    return false;
                }
            } else if (tcVar.k(i2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(int i) {
        int i2;
        if (i + 1 > this.a.n()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.a.n(); i3++) {
            if (this.a.k(i2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(int i) {
        int iF;
        if (i + 5 > this.a.n()) {
            return false;
        }
        int iF2 = f(i, 5);
        if (iF2 < 5 || iF2 >= 16) {
            return i + 6 <= this.a.n() && (iF = f(i, 6)) >= 16 && iF < 63;
        }
        return true;
    }

    public final boolean l(int i) {
        int iF;
        if (i + 5 > this.a.n()) {
            return false;
        }
        int iF2 = f(i, 5);
        if (iF2 >= 5 && iF2 < 16) {
            return true;
        }
        if (i + 7 > this.a.n()) {
            return false;
        }
        int iF3 = f(i, 7);
        if (iF3 < 64 || iF3 >= 116) {
            return i + 8 <= this.a.n() && (iF = f(i, 8)) >= 232 && iF < 253;
        }
        return true;
    }

    public final boolean m(int i) {
        if (i + 7 > this.a.n()) {
            return i + 4 <= this.a.n();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            tc tcVar = this.a;
            if (i2 >= i3) {
                return tcVar.k(i3);
            }
            if (tcVar.k(i2)) {
                return true;
            }
            i2++;
        }
    }

    public final qd n() {
        while (true) {
            boolean zK = k(this.b.a());
            CurrentParsingState currentParsingState = this.b;
            if (!zK) {
                boolean zH = h(currentParsingState.a());
                CurrentParsingState currentParsingState2 = this.b;
                if (zH) {
                    currentParsingState2.b(3);
                    this.b.g();
                } else if (i(currentParsingState2.a())) {
                    int iA = this.b.a() + 5;
                    int iN = this.a.n();
                    CurrentParsingState currentParsingState3 = this.b;
                    if (iA < iN) {
                        currentParsingState3.b(5);
                    } else {
                        currentParsingState3.h(this.a.n());
                    }
                    this.b.f();
                }
                return new qd();
            }
            qd0 qd0VarB = b(currentParsingState.a());
            this.b.h(qd0VarB.a());
            if (qd0VarB.c()) {
                return new qd(new rd0(this.b.a(), this.c.toString()), true);
            }
            this.c.append(qd0VarB.b());
        }
    }

    public final rd0 o() throws FormatException {
        qd qdVarQ;
        boolean zB;
        do {
            int iA = this.b.a();
            if (this.b.c()) {
                qdVarQ = n();
                zB = qdVarQ.b();
            } else if (this.b.d()) {
                qdVarQ = p();
                zB = qdVarQ.b();
            } else {
                qdVarQ = q();
                zB = qdVarQ.b();
            }
            if (iA == this.b.a() && !zB) {
                break;
            }
        } while (!zB);
        return qdVarQ.a();
    }

    public final qd p() throws FormatException {
        while (true) {
            boolean zL = l(this.b.a());
            CurrentParsingState currentParsingState = this.b;
            if (!zL) {
                boolean zH = h(currentParsingState.a());
                CurrentParsingState currentParsingState2 = this.b;
                if (zH) {
                    currentParsingState2.b(3);
                    this.b.g();
                } else if (i(currentParsingState2.a())) {
                    int iA = this.b.a() + 5;
                    int iN = this.a.n();
                    CurrentParsingState currentParsingState3 = this.b;
                    if (iA < iN) {
                        currentParsingState3.b(5);
                    } else {
                        currentParsingState3.h(this.a.n());
                    }
                    this.b.e();
                }
                return new qd();
            }
            qd0 qd0VarD = d(currentParsingState.a());
            this.b.h(qd0VarD.a());
            if (qd0VarD.c()) {
                return new qd(new rd0(this.b.a(), this.c.toString()), true);
            }
            this.c.append(qd0VarD.b());
        }
    }

    public final qd q() {
        while (true) {
            boolean zM = m(this.b.a());
            CurrentParsingState currentParsingState = this.b;
            if (!zM) {
                if (j(currentParsingState.a())) {
                    this.b.e();
                    this.b.b(4);
                }
                return new qd();
            }
            sd0 sd0VarE = e(currentParsingState.a());
            this.b.h(sd0VarE.a());
            if (sd0VarE.d()) {
                boolean zE = sd0VarE.e();
                CurrentParsingState currentParsingState2 = this.b;
                return new qd(zE ? new rd0(currentParsingState2.a(), this.c.toString()) : new rd0(currentParsingState2.a(), this.c.toString(), sd0VarE.c()), true);
            }
            this.c.append(sd0VarE.b());
            if (sd0VarE.e()) {
                return new qd(new rd0(this.b.a(), this.c.toString()), true);
            }
            this.c.append(sd0VarE.c());
        }
    }
}
