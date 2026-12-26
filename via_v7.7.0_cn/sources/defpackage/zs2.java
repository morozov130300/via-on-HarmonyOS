package defpackage;

import com.tuyafeng.wormhole.HttpTextEncoding;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zs2 {
    public static final zs2 a = new zs2();
    public static final Regex b = new Regex("<suggestion data=\"([^\"]*)\"/>");
    public static final Regex c = new Regex("[,\\{]\\s*\"?s\"?\\s*:\\s*(\\[(?:\"(?:[^\"\\\\]++|\\\\.)*\"|[^\"\\[\\]]++)*\\])\\s*\\}\\s*\\)\\s*;?\\s*$");

    public static boolean a(String str) {
        str.getClass();
        return str.length() > 0;
    }

    public static String b(gr1 gr1Var) {
        gr1Var.getClass();
        return cw0.a.b((String) gr1Var.a().get(1));
    }

    public final List c(int i, String str, String str2, int i2) {
        String strB;
        str2.getClass();
        if (str == null || str.length() == 0 || i2 <= 0) {
            return lz.h();
        }
        String strE = e(i, str, str2);
        if (strE == null) {
            return lz.h();
        }
        qe1 qe1VarA = ue1.a(new oe1(strE, null, "Mozilla/5.0", 3000, null, null, i == 2 ? HttpTextEncoding.GB2312 : HttpTextEncoding.UTF8, 50, null)).a();
        if (qe1VarA != null) {
            if (qe1VarA.a() != 200) {
                qe1VarA = null;
            }
            if (qe1VarA != null && (strB = qe1VarA.b()) != null) {
                return d(i, strB, i2);
            }
        }
        return lz.h();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    /* JADX WARN: Code duplicated, block: B:90:0x014b  */
    public final List d(int i, String str, int i2) {
        List listA;
        String str2;
        List list;
        String strC;
        String strC2;
        String strC3;
        String strC4;
        String strC5;
        String strC6;
        str.getClass();
        if (i == 1) {
            return pv2.A(pv2.y(pv2.p(pv2.w(Regex.findAll$default(b, str, 0, 2, null), new y61() { // from class: xs2
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return zs2.b((gr1) obj);
                }
            }), new y61() { // from class: ys2
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(zs2.a((String) obj));
                }
            }), i2));
        }
        if (i == 2) {
            if (!s53.G(w53.O0(str).toString(), "suggestion({", false, 2, null)) {
                return lz.h();
            }
            gr1 gr1VarFind$default = Regex.find$default(c, str, 0, 2, null);
            if (gr1VarFind$default == null || (listA = gr1VarFind$default.a()) == null || (str2 = (String) listA.get(1)) == null) {
                return lz.h();
            }
            Map mapE = ua.e("{\"s\":" + str2 + '}');
            Object obj = mapE != null ? mapE.get("s") : null;
            if (obj instanceof List) {
                list = (List) obj;
            } else {
                list = null;
            }
        } else if (i == 3) {
            int iV = w53.V(str, '{', 0, false, 6, null);
            int iC0 = w53.c0(str, '}', 0, false, 6, null);
            if (iV < 0 || iC0 < iV) {
                return lz.h();
            }
            Map mapE2 = ua.e(str.substring(iV, iC0 + 1));
            Object obj2 = mapE2 != null ? mapE2.get("AS") : null;
            Map map = obj2 instanceof Map ? (Map) obj2 : null;
            Object obj3 = map != null ? map.get("Results") : null;
            List list2 = obj3 instanceof List ? (List) obj3 : null;
            Object objJ = list2 != null ? tz.J(list2) : null;
            Map map2 = objJ instanceof Map ? (Map) objJ : null;
            Object obj4 = map2 != null ? map2.get("Suggests") : null;
            if (obj4 instanceof List) {
                list = (List) obj4;
            } else {
                list = null;
            }
        } else if (i == 4) {
            Map mapE3 = ua.e(str);
            Object obj5 = mapE3 != null ? mapE3.get("result") : null;
            if (obj5 instanceof List) {
                list = (List) obj5;
            } else {
                list = null;
            }
        } else {
            list = null;
        }
        if (list == null) {
            return lz.h();
        }
        List listY = tz.Y(list, i2);
        ArrayList arrayList = new ArrayList();
        for (Object obj6 : listY) {
            if (i == 2) {
                String str3 = obj6 instanceof String ? (String) obj6 : null;
                if (str3 == null || (strC = s53.C(str3, "&amp;", "&", false, 4, null)) == null || (strC2 = s53.C(strC, "&lt;", "<", false, 4, null)) == null || (strC3 = s53.C(strC2, "&gt;", ">", false, 4, null)) == null || (strC4 = s53.C(strC3, "&quot;", "\"", false, 4, null)) == null || (strC5 = s53.C(strC4, "&apos;", "'", false, 4, null)) == null) {
                    strC6 = null;
                } else {
                    strC6 = s53.C(strC5, "&#39;", "'", false, 4, null);
                }
            } else if (i != 3) {
                Map map3 = obj6 instanceof Map ? (Map) obj6 : null;
                Object obj7 = map3 != null ? map3.get("word") : null;
                if (obj7 instanceof String) {
                    strC6 = (String) obj7;
                } else {
                    strC6 = null;
                }
            } else {
                Map map4 = obj6 instanceof Map ? (Map) obj6 : null;
                Object obj8 = map4 != null ? map4.get("Txt") : null;
                if (obj8 instanceof String) {
                    strC6 = (String) obj8;
                } else {
                    strC6 = null;
                }
            }
            if (strC6 == null || strC6.length() <= 0) {
                strC6 = null;
            }
            if (strC6 != null) {
                arrayList.add(strC6);
            }
        }
        return arrayList;
    }

    public final String e(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        String strA = me1.a(str);
        if (i == 1) {
            String strB = s53.B(w53.K0(str2, '@', null, 2, null), '_', '-', false, 4, null);
            String strK0 = w53.K0(strB, '-', null, 2, null);
            if (ai1.a(strK0, "zh") && (s53.u(strB, "-TW", false, 2, null) || s53.u(strB, "-HK", false, 2, null))) {
                strK0 = "zh-hant";
            }
            return "https://clients1.google.com/complete/search?hl=" + me1.a(strK0) + "&output=toolbar&q=" + strA;
        }
        if (i == 2) {
            return "https://suggestion.baidu.com/su?wd=" + strA + "&cb=suggestion";
        }
        if (i == 3) {
            return "https://api.bing.com/qsonhs.aspx?type=cb&cb=s&q=" + strA;
        }
        if (i != 4) {
            return null;
        }
        return "https://sug.so.360.cn/suggest?encodein=utf-8&encodeout=utf-8&format=json&word=" + strA;
    }
}
