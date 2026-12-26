package defpackage;

import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class cw0 {
    public static final cw0 a = new cw0();
    public static final Regex b = new Regex("&(amp|lt|gt|quot|apos|#[0-9]+|#x[0-9a-fA-F]+);");

    public static CharSequence a(gr1 gr1Var) {
        gr1Var.getClass();
        String str = (String) gr1Var.a().get(1);
        int iHashCode = str.hashCode();
        if (iHashCode != 3309) {
            if (iHashCode != 3464) {
                if (iHashCode != 96708) {
                    if (iHashCode != 3000915) {
                        if (iHashCode == 3482377 && str.equals("quot")) {
                            return "\"";
                        }
                    } else if (str.equals("apos")) {
                        return "'";
                    }
                } else if (str.equals("amp")) {
                    return "&";
                }
            } else if (str.equals("lt")) {
                return "<";
            }
        } else if (str.equals("gt")) {
            return ">";
        }
        Integer numL = s53.G(str, "#x", false, 2, null) ? r53.l(str.substring(2), 16) : r53.k(str.substring(1));
        if (numL == null) {
            return gr1Var.getValue();
        }
        int iIntValue = numL.intValue();
        if (iIntValue >= 0 && iIntValue < 65536) {
            return String.valueOf((char) iIntValue);
        }
        if (65536 > iIntValue || iIntValue >= 1114112) {
            return gr1Var.getValue();
        }
        StringBuilder sb = new StringBuilder();
        sb.append((char) (((iIntValue - 65536) >> 10) + 55296));
        sb.append((char) ((iIntValue & 1023) + 56320));
        return sb.toString();
    }

    public final String b(String str) {
        str.getClass();
        return b.replace(str, new y61() { // from class: bw0
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return cw0.a((gr1) obj);
            }
        });
    }

    public final String c(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(Math.max(16, str.length()));
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("&quot;");
            } else if (cCharAt == '<') {
                sb.append("&lt;");
            } else if (cCharAt == '>') {
                sb.append("&gt;");
            } else if (cCharAt == '&') {
                sb.append("&amp;");
            } else if (cCharAt != '\'') {
                sb.append(cCharAt);
            } else {
                sb.append("&#039;");
            }
        }
        return sb.toString();
    }

    public final String d(String str) {
        return ha2.a.e(str);
    }

    public final String e(String str) {
        return w62.d(str);
    }

    public final String f(String str) {
        return w62.e(str);
    }
}
