package defpackage;

import com.burgstaller.okhttp.digest.fromhttpclient.BasicNameValuePair;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ec {
    public static final ec a = new ec();
    public static final ec b = new ec();
    public static final char[] c = {';', ','};

    public static boolean c(char c2, char[] cArr) {
        if (cArr != null) {
            for (char c3 : cArr) {
                if (c2 == c3) {
                    return true;
                }
            }
        }
        return false;
    }

    public gb1 a(String str, String str2, yt1[] yt1VarArr) {
        return new cc(str, str2, yt1VarArr);
    }

    public yt1 b(String str, String str2) {
        return new BasicNameValuePair(str, str2);
    }

    public gb1[] d(hx hxVar, q22 q22Var) {
        r6.a(hxVar, "Char array buffer");
        r6.a(q22Var, "Parser cursor");
        ArrayList arrayList = new ArrayList();
        while (!q22Var.a()) {
            gb1 gb1VarE = e(hxVar, q22Var);
            if (gb1VarE.getName().length() != 0 || gb1VarE.getValue() != null) {
                arrayList.add(gb1VarE);
            }
        }
        return (gb1[]) arrayList.toArray(new gb1[arrayList.size()]);
    }

    public gb1 e(hx hxVar, q22 q22Var) {
        r6.a(hxVar, "Char array buffer");
        r6.a(q22Var, "Parser cursor");
        yt1 yt1VarF = f(hxVar, q22Var);
        return a(yt1VarF.getName(), yt1VarF.getValue(), (q22Var.a() || hxVar.b(q22Var.b() + (-1)) == ',') ? null : h(hxVar, q22Var));
    }

    public yt1 f(hx hxVar, q22 q22Var) {
        return g(hxVar, q22Var, c);
    }

    public yt1 g(hx hxVar, q22 q22Var, char[] cArr) {
        boolean z;
        boolean z2;
        String strE;
        char cB;
        r6.a(hxVar, "Char array buffer");
        r6.a(q22Var, "Parser cursor");
        int iB = q22Var.b();
        int iB2 = q22Var.b();
        int iC = q22Var.c();
        while (true) {
            z = true;
            if (iB >= iC || (cB = hxVar.b(iB)) == '=') {
                z2 = false;
                break;
            }
            if (c(cB, cArr)) {
                z2 = true;
                break;
            }
            iB++;
        }
        if (iB == iC) {
            strE = hxVar.e(iB2, iC);
            z2 = true;
        } else {
            strE = hxVar.e(iB2, iB);
            iB++;
        }
        if (z2) {
            q22Var.d(iB);
            return b(strE, null);
        }
        int i = iB;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (i >= iC) {
                z = z2;
                break;
            }
            char cB2 = hxVar.b(i);
            if (cB2 == '\"' && !z3) {
                z4 = !z4;
            }
            if (!z4 && !z3 && c(cB2, cArr)) {
                break;
            }
            z3 = !z3 && z4 && cB2 == '\\';
            i++;
        }
        while (iB < i && wa1.a(hxVar.b(iB))) {
            iB++;
        }
        int i2 = i;
        while (i2 > iB && wa1.a(hxVar.b(i2 - 1))) {
            i2--;
        }
        if (i2 - iB >= 2 && hxVar.b(iB) == '\"' && hxVar.b(i2 - 1) == '\"') {
            iB++;
            i2--;
        }
        String strD = hxVar.d(iB, i2);
        if (z) {
            i++;
        }
        q22Var.d(i);
        return b(strE, strD);
    }

    public yt1[] h(hx hxVar, q22 q22Var) {
        r6.a(hxVar, "Char array buffer");
        r6.a(q22Var, "Parser cursor");
        int iB = q22Var.b();
        int iC = q22Var.c();
        while (iB < iC && wa1.a(hxVar.b(iB))) {
            iB++;
        }
        q22Var.d(iB);
        if (q22Var.a()) {
            return new yt1[0];
        }
        ArrayList arrayList = new ArrayList();
        while (!q22Var.a()) {
            arrayList.add(f(hxVar, q22Var));
            if (hxVar.b(q22Var.b() - 1) == ',') {
                break;
            }
        }
        return (yt1[]) arrayList.toArray(new yt1[arrayList.size()]);
    }
}
