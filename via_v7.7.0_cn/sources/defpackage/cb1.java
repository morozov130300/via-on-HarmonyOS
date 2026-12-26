package defpackage;

import com.tuyafeng.blocker.utils.FilterUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cb1 implements bh2 {
    public final Map a = new HashMap();
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public final Map d = new HashMap();
    public final Set e = new HashSet();
    public Set f = null;

    public static String f(String str, int i) {
        int length = str.length();
        int i2 = length - 1;
        if (i2 - i < 3 || str.charAt(i2) != '^' || str.charAt(i) == '.' || str.charAt(length - 2) == '.') {
            return null;
        }
        int i3 = -1;
        for (int i4 = i; i4 < i2; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '.') {
                if (i3 == i4 - 1) {
                    return null;
                }
                i3 = i4;
            } else if ((cCharAt < 'A' || cCharAt > 'Z') && ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < '0' || cCharAt > '9') && cCharAt != '-'))) {
                return null;
            }
        }
        if (i3 < 0) {
            return null;
        }
        return str.substring(i, i2);
    }

    public static boolean j(Map map, ah2 ah2Var, String str, eh2 eh2Var, int i) {
        char cCharAt;
        if (str == null || str.length() < 5) {
            return false;
        }
        int iIndexOf = str.indexOf("://");
        int i2 = -1;
        boolean z = false;
        int i3 = 0;
        for (int i4 = iIndexOf < 0 ? 0 : iIndexOf + 3; i4 < str.length() && (cCharAt = str.charAt(i4)) != '$'; i4++) {
            if (cCharAt == '@' || cCharAt == '|' || cCharAt == '*' || cCharAt == '^') {
                i3 = 0;
            } else {
                i3++;
                if (i3 < 5) {
                    continue;
                } else {
                    int i5 = i4 - 4;
                    eh2Var.a(str, i5);
                    ah2 ah2Var2 = (ah2) map.get(eh2Var);
                    if (ah2Var2 == null) {
                        if (i == 0) {
                            map.put(new eh2(eh2Var), ah2Var);
                            return true;
                        }
                        if (i == 1 && i2 < 0) {
                            i2 = i5;
                        }
                    } else if (i != 0 && ah2Var2.equals(ah2Var)) {
                        if (i == 2) {
                            map.remove(eh2Var);
                        }
                        return true;
                    }
                    z = true;
                }
            }
        }
        if (i2 >= 0) {
            eh2Var.a(str, i2);
            map.put(new eh2(eh2Var), ah2Var);
        }
        return z;
    }

    @Override // defpackage.bh2
    public void a(ah2 ah2Var) {
        String strG = g(ah2Var);
        if (strG != null) {
            this.e.add(strG);
            return;
        }
        Set set = this.f;
        if (set != null) {
            set.add(ah2Var);
        } else {
            i(ah2Var, new eh2(), 1);
        }
    }

    @Override // defpackage.bh2
    public ah2 b(String str, int i, String str2) {
        ah2 ah2Var;
        String strJ = FilterUtils.j(str);
        if (strJ == null || this.e.isEmpty()) {
            ah2Var = null;
            break;
        }
        String strSubstring = strJ;
        while (true) {
            if (this.e.contains(strSubstring)) {
                ah2Var = new ah2("|" + strSubstring + '^');
                break;
            }
            int iIndexOf = strSubstring.indexOf(46);
            if (iIndexOf < 0) {
                ah2Var = null;
                break;
            }
            strSubstring = strSubstring.substring(iIndexOf + 1);
        }
        if (ah2Var != null && this.b.isEmpty() && this.d.isEmpty()) {
            return ah2Var;
        }
        String strJ2 = FilterUtils.j(str2);
        boolean zR = FilterUtils.r(strJ, strJ2);
        int iIndexOf2 = str.indexOf("://");
        int i2 = -1;
        int i3 = iIndexOf2 < 0 ? -1 : iIndexOf2 + 2;
        int length = str.length() - 5;
        eh2 eh2Var = new eh2();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i3++;
            if (i3 > length || i5 >= 32) {
                break;
            }
            eh2Var.a(str, i3);
            ah2 ah2Var2 = (ah2) this.b.get(eh2Var);
            if (ah2Var2 != null && ah2Var2.h(str, strJ2, i, zR)) {
                return ah2Var2;
            }
            if (ah2Var == null && (ah2Var = (ah2) this.a.get(eh2Var)) != null) {
                i5++;
                if (!ah2Var.h(str, strJ2, i, zR)) {
                    ah2Var = null;
                } else if (this.b.isEmpty()) {
                    break;
                }
            }
        }
        if (strJ2 != null && (!this.d.isEmpty() || !this.c.isEmpty())) {
            int length2 = strJ2.length() - 5;
            while (true) {
                i2++;
                if (i2 > length2 || i4 >= 32) {
                    break;
                }
                eh2Var.a(strJ2, i2);
                ah2 ah2Var3 = (ah2) this.d.get(eh2Var);
                if (ah2Var3 != null && ah2Var3.h(str, strJ2, i, zR)) {
                    return ah2Var3;
                }
                if (ah2Var == null && (ah2Var = (ah2) this.c.get(eh2Var)) != null) {
                    i4++;
                    if (!ah2Var.h(str, strJ2, i, zR)) {
                        ah2Var = null;
                    } else if (this.d.isEmpty()) {
                        break;
                    }
                }
            }
        }
        return ah2Var;
    }

    @Override // defpackage.bh2
    public void c(ah2 ah2Var) {
        String strG = g(ah2Var);
        if (strG != null) {
            this.e.remove(strG);
            return;
        }
        Set set = this.f;
        if (set != null) {
            set.remove(ah2Var);
        } else {
            i(ah2Var, new eh2(), 2);
        }
    }

    public void d() {
        if (this.f != null) {
            return;
        }
        this.f = new LinkedHashSet();
        if (!this.b.isEmpty()) {
            this.f.addAll(this.b.values());
            this.b.clear();
        }
        if (!this.a.isEmpty()) {
            this.f.addAll(this.a.values());
            this.a.clear();
        }
        if (!this.d.isEmpty()) {
            this.f.addAll(this.d.values());
            this.d.clear();
        }
        if (this.c.isEmpty()) {
            return;
        }
        this.f.addAll(this.c.values());
        this.c.clear();
    }

    public void e() {
        Set set = this.f;
        if (set == null || set.isEmpty()) {
            this.f = null;
            return;
        }
        eh2 eh2Var = new eh2();
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            i((ah2) it.next(), eh2Var, 0);
        }
        this.f.clear();
        this.f = null;
    }

    public final String g(ah2 ah2Var) {
        String strB = ah2Var.b();
        if (ah2Var.d() == 0 && ah2Var.c() == null && strB != null && strB.startsWith("|")) {
            return f(strB, 1);
        }
        return null;
    }

    public boolean h(String str) {
        String strF;
        if (!str.startsWith("||") || (strF = f(str, 2)) == null) {
            return false;
        }
        this.e.add(strF);
        return true;
    }

    public final void i(ah2 ah2Var, eh2 eh2Var, int i) {
        String[] strArrC;
        if (j(ah2Var.g() ? this.b : this.a, ah2Var, ah2Var.b(), eh2Var, i) || (strArrC = ah2Var.c()) == null) {
            return;
        }
        Map map = ah2Var.g() ? this.d : this.c;
        if (i == 0) {
            i = 1;
        }
        for (String str : strArrC) {
            j(map, strArrC.length == 1 ? ah2Var : new ah2(ah2Var.b(), new String[]{str}, ah2Var.d()), str, eh2Var, i);
        }
    }
}
