package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b52 {
    public static final b52 a = new b52();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final int a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final boolean h;
        public final boolean i;
        public final boolean j;

        public a(List list) {
            list.getClass();
            this.a = list.size();
            boolean zContains = list.contains("login_uri");
            this.b = zContains;
            int iIndexOf = list.indexOf(zContains ? "login_uri" : "url");
            this.c = iIndexOf;
            int iIndexOf2 = list.indexOf(zContains ? "login_username" : "username");
            this.d = iIndexOf2;
            int iIndexOf3 = list.indexOf(zContains ? "login_password" : "password");
            this.e = iIndexOf3;
            Integer numValueOf = Integer.valueOf(list.indexOf("note"));
            numValueOf = numValueOf.intValue() < 0 ? null : numValueOf;
            this.f = numValueOf != null ? numValueOf.intValue() : list.indexOf("notes");
            this.g = zContains ? list.indexOf("type") : -1;
            boolean zA = ai1.a(tz.P(list, ",", null, null, 0, null, null, 62, null), "name,url,username,password,note");
            this.h = zA;
            this.i = iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf3 >= 0;
            this.j = zA || zContains || list.contains("title") || list.contains("name") || list.contains("httprealm");
        }

        public final boolean a(int i) {
            if (i != this.a) {
                return this.h && i >= 4;
            }
            return true;
        }

        public final c52 b(List list) {
            String string;
            String strF;
            list.getClass();
            int i = this.g;
            if ((i >= 0 && !ai1.a(list.get(i), "login")) || ((CharSequence) list.get(this.e)).length() == 0) {
                return null;
            }
            boolean z = this.b;
            int i2 = this.c;
            if (z) {
                Iterator it = w53.x0((CharSequence) list.get(i2), new char[]{','}, false, 0, 6, null).iterator();
                do {
                    if (!it.hasNext()) {
                        string = null;
                        break;
                    }
                    string = w53.M0((String) it.next()).toString();
                    if (!sj3.a.u(string)) {
                        string = null;
                    }
                } while (string == null);
                if (string == null) {
                    return null;
                }
            } else {
                string = (String) list.get(i2);
            }
            String str = string;
            if (this.h && !w53.K((CharSequence) list.get(0), '/', false, 2, null)) {
                strF = (String) list.get(0);
            } else if (this.h) {
                strF = sj3.a.f(str.length() == 0 ? (String) list.get(0) : str);
            } else {
                sj3 sj3Var = sj3.a;
                if (!sj3Var.u(str)) {
                    return null;
                }
                strF = sj3Var.f(str);
            }
            String str2 = strF;
            if (str2.length() == 0) {
                return null;
            }
            return new c52(str2, str, (String) list.get(this.d), (String) list.get(this.e), (String) tz.K(list, this.f));
        }

        public final boolean c() {
            return this.j;
        }

        public final boolean d() {
            return this.i;
        }
    }

    public static CharSequence a(String str) {
        str.getClass();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ',' || cCharAt == '\"' || cCharAt == '\r' || cCharAt == '\n') {
                return "\"" + s53.C(str, "\"", "\"\"", false, 4, null) + '\"';
            }
        }
        return str;
    }

    public final String b(String str, String str2, String str3, String str4, String str5) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str2 == null || !w53.L(str2, str, false, 2, null)) {
            str2 = "https://" + str + '/';
        }
        return c(str, str2, str3, str4, str5);
    }

    public final String c(String str, String str2, String str3, String str4, String str5) {
        if (str == null || str.length() == 0 || str4 == null || str4.length() == 0) {
            return null;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        if (str5 == null) {
            str5 = "";
        }
        return tz.P(lz.k(str, str2, str3, str4, str5), ",", null, null, 0, null, new y61() { // from class: a52
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return b52.a((String) obj);
            }
        }, 30, null);
    }

    public final List d(w61 w61Var) throws IOException {
        w61Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int iIntValue = ((Number) w61Var.invoke()).intValue();
        if (iIntValue == 65279) {
            iIntValue = ((Number) w61Var.invoke()).intValue();
        }
        a aVar = null;
        while (true) {
            if (iIntValue == 34) {
                iIntValue = ((Number) w61Var.invoke()).intValue();
                while (iIntValue >= 0) {
                    if (iIntValue != 34 || (iIntValue = ((Number) w61Var.invoke()).intValue()) == 34) {
                        sb.append((char) iIntValue);
                        iIntValue = ((Number) w61Var.invoke()).intValue();
                    }
                }
                return null;
            }
            while (iIntValue >= 0 && iIntValue != 44 && iIntValue != 13 && iIntValue != 10) {
                if (iIntValue == 34) {
                    return null;
                }
                sb.append((char) iIntValue);
                iIntValue = ((Number) w61Var.invoke()).intValue();
            }
            arrayList2.add(sb.toString());
            o53.j(sb);
            if (iIntValue == 44) {
                iIntValue = ((Number) w61Var.invoke()).intValue();
            } else {
                if (iIntValue >= 0 && iIntValue != 13 && iIntValue != 10) {
                    return null;
                }
                if (aVar == null) {
                    ArrayList arrayList3 = new ArrayList(mz.o(arrayList2, 10));
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        String str = (String) obj;
                        ix ixVar = ix.a;
                        StringBuilder sb2 = new StringBuilder();
                        for (int i2 = 0; i2 < str.length(); i2++) {
                            char cCharAt = str.charAt(i2);
                            if (!ixVar.e(cCharAt)) {
                                sb2.append(cCharAt);
                            }
                        }
                        String lowerCase = sb2.toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        arrayList3.add(lowerCase);
                    }
                    a aVar2 = new a(arrayList3);
                    if (!aVar2.d()) {
                        return null;
                    }
                    aVar = aVar2;
                } else if (arrayList2.size() > 1 || ((CharSequence) arrayList2.get(0)).length() > 0) {
                    if (aVar.a(arrayList2.size())) {
                        c52 c52VarB = aVar.b(arrayList2);
                        if (c52VarB != null) {
                            arrayList.add(c52VarB);
                        }
                    } else if (!aVar.c()) {
                        return null;
                    }
                }
                arrayList2.clear();
                if (iIntValue < 0) {
                    return arrayList;
                }
                if (iIntValue != 13 || (iIntValue = ((Number) w61Var.invoke()).intValue()) == 10) {
                    iIntValue = ((Number) w61Var.invoke()).intValue();
                }
            }
        }
    }
}
