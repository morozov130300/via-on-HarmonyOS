package defpackage;

import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class q03 {
    public static g03 a(g03 g03Var, g03 g03Var2) {
        if (g03Var == null || !g03Var.s()) {
            return g03Var2;
        }
        if (g03Var2 == null || !g03Var2.s()) {
            return g03Var;
        }
        xt1 xt1Var = new xt1();
        xt1Var.P(true);
        if (g03Var.j() == -1000) {
            xt1Var.a0(g03Var2.j());
            xt1Var.N(g03Var2.c(null));
        } else {
            xt1Var.a0(g03Var.j());
            xt1Var.N(g03Var.c(null));
        }
        xt1Var.S(g03Var.e());
        xt1Var.Q(g03Var.d());
        if (!xt1Var.A() && g03Var2.A()) {
            xt1Var.V(g03Var2.z(false));
        }
        if (!xt1Var.y() && g03Var2.y()) {
            xt1Var.U(g03Var2.x(false));
        }
        if (!xt1Var.q() && g03Var2.q()) {
            xt1Var.O(g03Var2.p(false));
        }
        if (!xt1Var.m() && g03Var2.m()) {
            xt1Var.J(g03Var2.l(false));
        }
        if (xt1Var.b() == 0 && g03Var2.b() != 0) {
            xt1Var.L(g03Var2.b());
        }
        if (g03Var.i(0) != 0) {
            xt1Var.Z(g03Var.i(0));
            return xt1Var;
        }
        xt1Var.Z(g03Var2.i(0));
        return xt1Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0027  */
    /* JADX WARN: Code duplicated, block: B:24:0x002b  */
    /* JADX WARN: Code duplicated, block: B:25:0x002d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0032  */
    /* JADX WARN: Code duplicated, block: B:29:0x0034  */
    /* JADX WARN: Code duplicated, block: B:33:0x003c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0041  */
    /* JADX WARN: Code duplicated, block: B:36:0x0043  */
    /* JADX WARN: Code duplicated, block: B:40:0x0049  */
    /* JADX WARN: Code duplicated, block: B:44:0x0051  */
    /* JADX WARN: Code duplicated, block: B:46:0x0057  */
    /* JADX WARN: Code duplicated, block: B:47:0x005a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0060  */
    /* JADX WARN: Code duplicated, block: B:55:0x0068  */
    /* JADX WARN: Code duplicated, block: B:57:0x006e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0071  */
    /* JADX WARN: Code duplicated, block: B:62:0x0077  */
    /* JADX WARN: Code duplicated, block: B:66:0x007f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0082  */
    /* JADX WARN: Code duplicated, block: B:69:0x0087  */
    /* JADX WARN: Code duplicated, block: B:71:0x008b  */
    /* JADX WARN: Code duplicated, block: B:72:0x008e  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x003c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0051, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x0068, please report this as an issue */
    public static void b(int i, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        if (iArr == null || iArr.length < 2 || i == 0 || (i2 = i >> 2) == 0) {
            return;
        }
        if ((i & 3) != 0) {
            i3 = (i & 2) != 0 ? 1 : 0;
            i4 = (i & 1) != 0 ? 1 : 0;
            if ((i2 & 3) != 0) {
                if ((i2 & 2) != 0) {
                    i13 = 2;
                } else {
                    i13 = 0;
                }
                i3 |= i13;
                if ((i2 & 1) != 0) {
                    i14 = 2;
                } else {
                    i14 = 0;
                }
                i4 |= i14;
            }
            i5 = i >> 4;
            if ((i5 & 3) != 0) {
                if ((i5 & 2) != 0) {
                    i12 = 4;
                } else {
                    i12 = 0;
                }
                i3 |= i12;
                i4 |= (i5 & 1) != 0 ? 0 : 4;
            }
            i6 = i >> 6;
            if ((i6 & 3) != 0) {
                if ((i6 & 2) != 0) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
                i3 |= i11;
                i4 |= (i6 & 1) == 0 ? 0 : 8;
            }
            i7 = i >> 8;
            if ((i7 & 3) != 0) {
                if ((i7 & 2) != 0) {
                    i10 = 16;
                } else {
                    i10 = 0;
                }
                i3 |= i10;
                i4 |= (i7 & 1) == 0 ? 0 : 16;
            }
            i8 = i >> 12;
            if ((i8 & 3) != 0) {
                if (i8 == 3) {
                    i3 |= 128;
                    i4 |= 128;
                } else {
                    i3 |= 64;
                    if (i8 == 2) {
                        i9 = 64;
                    } else {
                        i9 = 0;
                    }
                    i4 |= i9;
                }
            }
            iArr[0] = i3;
            iArr[1] = i4;
        }
        i3 = 0;
        if ((i2 & 3) != 0) {
            if ((i2 & 2) != 0) {
                i13 = 2;
            } else {
                i13 = 0;
            }
            i3 |= i13;
            if ((i2 & 1) != 0) {
                i14 = 2;
            } else {
                i14 = 0;
            }
            i4 |= i14;
        }
        i5 = i >> 4;
        if ((i5 & 3) != 0) {
            if ((i5 & 2) != 0) {
                i12 = 4;
            } else {
                i12 = 0;
            }
            i3 |= i12;
            i4 |= (i5 & 1) != 0 ? 0 : 4;
        }
        i6 = i >> 6;
        if ((i6 & 3) != 0) {
            if ((i6 & 2) != 0) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            i3 |= i11;
            i4 |= (i6 & 1) == 0 ? 0 : 8;
        }
        i7 = i >> 8;
        if ((i7 & 3) != 0) {
            if ((i7 & 2) != 0) {
                i10 = 16;
            } else {
                i10 = 0;
            }
            i3 |= i10;
            i4 |= (i7 & 1) == 0 ? 0 : 16;
        }
        i8 = i >> 12;
        if ((i8 & 3) != 0) {
            if (i8 == 3) {
                i3 |= 128;
                i4 |= 128;
            } else {
                i3 |= 64;
                if (i8 == 2) {
                    i9 = 64;
                } else {
                    i9 = 0;
                }
                i4 |= i9;
            }
        }
        iArr[0] = i3;
        iArr[1] = i4;
    }

    public static xt1 c(g03 g03Var) {
        xt1 xt1Var = new xt1();
        xt1Var.N(g03Var.c(null));
        xt1Var.a0(g03Var.j());
        xt1Var.Q(g03Var.d());
        xt1Var.S(g03Var.e());
        xt1Var.Z(g03Var.i(0));
        return xt1Var;
    }

    public static String d(String str) {
        return yv0.g(str);
    }

    public static String e(String str) {
        String strD = d(str);
        return (strD == null || strD.isEmpty() || strD.equals(str)) ? str : String.format(Locale.ROOT, "%s (%s)", str, strD);
    }

    public static String f(String str) {
        return cw0.a.d(str);
    }

    public static g03 g(JSONObject jSONObject) {
        if (!jSONObject.has("flag")) {
            return null;
        }
        xt1 xt1Var = new xt1();
        m22 m22VarC = wj3.c(jSONObject.optInt("uac"), jSONObject.optString("ua"));
        xt1Var.a0(((Integer) m22VarC.a).intValue());
        if (tk3.g(((Integer) m22VarC.a).intValue())) {
            xt1Var.N((String) m22VarC.b);
        }
        int[] iArr = new int[2];
        b(jSONObject.optInt("flag", 0), iArr);
        xt1Var.Q(iArr[0]);
        xt1Var.S(iArr[1]);
        return xt1Var;
    }

    public static g03 h(JSONObject jSONObject) {
        if (!jSONObject.has("uastring") && !jSONObject.has("uachoice")) {
            return null;
        }
        xt1 xt1Var = new xt1();
        xt1Var.a0(jSONObject.optInt("uachoice", -1000));
        xt1Var.N(jSONObject.optString("uastring", ""));
        int[] iArr = new int[2];
        b(jSONObject.optInt("flag", 0), iArr);
        xt1Var.Q(iArr[0]);
        xt1Var.S(iArr[1]);
        return xt1Var;
    }

    public static g03 i(JSONObject jSONObject) {
        if (!jSONObject.has("flags")) {
            return null;
        }
        xt1 xt1Var = new xt1();
        xt1Var.a0(jSONObject.optInt("uachoice", -1000));
        xt1Var.N(jSONObject.optString("uastring", ""));
        xt1Var.Q(jSONObject.optInt("enabled", 0));
        xt1Var.Z(jSONObject.optInt("textsize", 0));
        xt1Var.S(jSONObject.optInt("flags", 0));
        return xt1Var;
    }

    public static g03 j(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return null;
        }
        g03 g03VarI = i(jSONObject);
        if (g03VarI != null) {
            return g03VarI;
        }
        g03 g03VarH = h(jSONObject);
        return g03VarH != null ? g03VarH : g(jSONObject);
    }

    public static g03 k(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return j(new JSONObject(str));
            } catch (JSONException e) {
                he3.j(e);
            }
        }
        return null;
    }

    public static JSONObject l(g03 g03Var) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strC = g03Var.c(null);
            if (strC != null && !strC.isEmpty()) {
                jSONObject.put("uastring", strC);
            }
            if (g03Var.j() != -1000) {
                jSONObject.put("uachoice", g03Var.j());
            }
            if (g03Var.d() != 0) {
                jSONObject.put("enabled", g03Var.d());
            }
            if (g03Var.i(0) != 0) {
                jSONObject.put("textsize", g03Var.i(0));
            }
            jSONObject.put("flags", g03Var.e());
            return jSONObject;
        } catch (JSONException e) {
            he3.j(e);
            return jSONObject;
        }
    }

    public static String m(g03 g03Var) {
        return l(g03Var).toString();
    }
}
