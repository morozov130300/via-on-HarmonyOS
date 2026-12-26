package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xi0 {
    public static final xi0 a = new xi0();

    public final String A(String str, String str2) {
        int iW;
        if (str2 == null || str2.length() == 0 || str == null || str.length() == 0 || (iW = w53.W(str, str2, 0, false, 6, null)) <= 0) {
            return null;
        }
        int length = str2.length();
        int i = iW - 1;
        char cCharAt = str.charAt(i);
        if (cCharAt == '&') {
            int length2 = str.length();
            int i2 = iW + length;
            if (length2 < i2 + 1 || str.charAt(i2) == '&') {
                return str.substring(0, i).concat(str.substring(i2));
            }
        } else if (cCharAt == '?') {
            int i3 = length + iW;
            if (str.length() > i3 && str.charAt(i3) == '&') {
                return str.substring(0, iW).concat(str.substring(i3 + 1));
            }
            if (str.length() == i3) {
                return str.substring(0, iW);
            }
        }
        return null;
    }

    public final String B(char c, int i) {
        if (i <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(c);
        }
        return sb.toString();
    }

    public final long a(String str) {
        int length = str.length();
        long jV = 0;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            jV += (long) (((double) w53.V("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ", str.charAt(i), 0, false, 6, null)) * Math.pow(62.0d, str.length() - i2));
            i = i2;
        }
        return jV;
    }

    public final String b(long j) {
        if (j == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while (j > 0) {
            int i = (int) (j % 62);
            j /= 62;
            sb.insert(0, "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(i));
        }
        return sb.toString();
    }

    public final String c(String str) {
        int i;
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        while (true) {
            if (length > 0) {
                int i2 = length - 7;
                arrayList.add(0, str.substring(Math.max(0, i2), length));
                length = i2;
            } else {
                try {
                    break;
                } catch (NumberFormatException unused) {
                }
            }
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            obj.getClass();
            String strB = b(Long.parseLong((String) obj));
            if (i > 0 && strB.length() < 4) {
                sb.append(B('0', 4 - strB.length()));
            }
            sb.append(strB);
        }
        return sb.toString();
    }

    public final String d(String str) {
        int i;
        if (str == null || str.length() == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        while (true) {
            if (length <= 0) {
                break;
            }
            int i2 = length - 4;
            arrayList.add(0, str.substring(Math.max(0, i2), length));
            length = i2;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            obj.getClass();
            String strValueOf = String.valueOf(a((String) obj));
            if (i > 0 && strValueOf.length() < 7) {
                sb.append(B('0', 7 - strValueOf.length()));
            }
            sb.append(strValueOf);
        }
        return sb.toString();
    }

    public final String e(String str) {
        String strH;
        int iW = w53.W(str, "://hanyu.baidu.com/hanyu-page/", 0, false, 6, null);
        if (iW <= 0 || (strH = sj3.a.h(str, "wd=", false)) == null) {
            return null;
        }
        int i = iW + 30;
        if (!s53.F(str, "term/detail", i, false, 4, null)) {
            if (s53.F(str, "zici/s", i, false, 4, null)) {
                return "https://hanyu.baidu.com/zici/s?wd=".concat(strH);
            }
            return null;
        }
        return "https://hanyu.baidu.com/s?wd=" + strH + "&device=pc";
    }

    public final String f(String str) {
        String strH;
        int iW = w53.W(str, "://hanyu.baidu.com/", 0, false, 6, null);
        if (iW <= 0) {
            return null;
        }
        int i = iW + 19;
        if (s53.F(str, "hanyu-page/", i, false, 4, null) || (strH = sj3.a.h(str, "wd=", false)) == null) {
            return null;
        }
        if (s53.F(str, "s", i, false, 4, null)) {
            return "https://hanyu.baidu.com/hanyu-page/term/detail?wd=".concat(strH);
        }
        if (s53.F(str, "zici/s", i, false, 4, null)) {
            return "https://hanyu.baidu.com/hanyu-page/zici/s?wd=".concat(strH);
        }
        return null;
    }

    public final String g(String str) {
        int iW = w53.W(str, "://pan.baidu.com/wap/home", 0, false, 6, null);
        if (iW <= 0) {
            return null;
        }
        int iW2 = w53.W(str, "/dir/", iW + 25, false, 4, null);
        if (iW2 <= 0) {
            return "https://pan.baidu.com/disk/main#/index?category=all";
        }
        int i = iW2 + 5;
        Integer numValueOf = Integer.valueOf(w53.V(str, '?', i, false, 4, null));
        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
        return "https://pan.baidu.com/disk/main#/index?category=all&path=".concat(str.substring(i, num != null ? num.intValue() : str.length()));
    }

    public final String h(String str) {
        int iW = w53.W(str, "://pan.baidu.com/disk/main", 0, false, 6, null);
        if (iW <= 0) {
            return null;
        }
        int iW2 = w53.W(str, "&path=", iW + 26, false, 4, null);
        if (iW2 <= 0) {
            return "https://pan.baidu.com/wap/home#/";
        }
        int i = iW2 + 6;
        Integer numValueOf = Integer.valueOf(w53.V(str, '&', i, false, 4, null));
        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
        return "https://pan.baidu.com/wap/home#/dir/".concat(str.substring(i, num != null ? num.intValue() : str.length()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String i(String str) {
        int iW = w53.W(str, ".baidu.com/sf/vsearch?pd=", 0, false, 6, null);
        if (iW <= 0) {
            int iW2 = w53.W(str, "://m.baidu.com", 0, false, 6, null);
            if (iW2 <= 0) {
                return null;
            }
            String strSubstring = str.substring(iW2 + 14);
            if (!w53.L(strSubstring, "ie=", false, 2, null)) {
                strSubstring = s53.C(strSubstring, "/s?", "/s?ie=utf-8&", false, 4, null);
            }
            return str.substring(0, iW2) + "://www.baidu.com" + strSubstring;
        }
        int i = iW + 25;
        int iV = w53.V(str, '&', i, false, 4, null);
        if (iV < 0) {
            return null;
        }
        String strSubstring2 = str.substring(i, iV);
        int iW3 = w53.W(str, "&word=", iV, false, 4, null);
        if (iW3 < 0) {
            return null;
        }
        int i2 = iW3 + 6;
        int iV2 = w53.V(str, '&', i2, false, 4, null);
        if (iV2 < 0) {
            iV2 = str.length();
        }
        String strSubstring3 = str.substring(i2, iV2);
        switch (strSubstring2.hashCode()) {
            case 110356687:
                if (strSubstring2.equals("tieba")) {
                    return "https://tieba.baidu.com/f?ie=utf-8&kw=".concat(strSubstring3);
                }
                return null;
            case 113017034:
                if (strSubstring2.equals("wenku")) {
                    return "https://wenku.baidu.com/search?word=".concat(strSubstring3);
                }
                return null;
            case 316406165:
                if (strSubstring2.equals("image_content")) {
                    return "https://image.baidu.com/search/index?tn=baiduimage&ie=utf-8&word=".concat(strSubstring3);
                }
                return null;
            case 1388066867:
                if (strSubstring2.equals("wenda_tab")) {
                    return "https://zhidao.baidu.com/search?ie=utf-8&word=".concat(strSubstring3);
                }
                return null;
            default:
                return null;
        }
    }

    public final String j(String str) {
        int iW = w53.W(str, "://www.ccopyright.com.cn/mobile/", 0, false, 6, null);
        if (iW <= 0) {
            return null;
        }
        return str.substring(0, iW) + "://www.ccopyright.com.cn/" + str.substring(iW + 32);
    }

    public final String k(String str) {
        int iW = w53.W(str, "://www.ccopyright.com.cn/", 0, false, 6, null);
        if (iW <= 0) {
            return null;
        }
        int length = str.length();
        int i = iW + 25;
        int i2 = iW + 32;
        if (length >= i2 && ai1.a("mobile/", str.substring(i, i2))) {
            return null;
        }
        return str.substring(0, i) + "mobile/" + str.substring(i);
    }

    public final String l(String str, boolean z) {
        String[] strArr = {"://m.so.com", "://m.news.so.com", "://m.video.360kan.com", "://m.image.so.com", "://m.163.com", "://m.thepaper.cn", "://m.hao123.com", "://m.sohu.com/a/", "://m.huanqiu.com", "://m.guancha.cn", "://m.xs8.cn", "://m.autohome.com.cn", "://m.douban.com/movie/", "://m.douban.com/book/", "://m.douban.com/music/", "://m.douban.com/game/", "://m.douban.com/people/", "://m.hao123.com", "://m.guoxuedashi.net", "://h5.cloud.189.cn/main.html#/cloud/file/", "://new.m.taobao.com/detail.htm?", "://h5.m.taobao.com/awp/core/detail.htm?", "://main.m.taobao.com/security-h5-detail/home?", "://main.m.taobao.com/search/index.html?", "://main.m.taobao.com", "://item.m.jd.com/product/", "://pro.m.jd.com", "://m.jd.com", "://m.qidian.com", "://gf2-bbs.sunborngame.com/m/", "://m.cngwzj.com/", "://m.twitch.tv/", "://m.rumanhua.com/", "://m.zhtj.youth.cn/zhtj/", "://m.guancha.cn/", "://m.cctv.com/"};
        String[] strArr2 = {"://www.so.com", "://news.so.com", "://video.360kan.com", "://image.so.com", "://www.163.com", "://www.thepaper.cn", "://www.hao123.com", "://www.sohu.com/a/", "://www.huanqiu.com", "://www.guancha.cn", "://www.xs8.cn", "://www.autohome.com.cn", "://movie.douban.com/", "://book.douban.com/", "://music.douban.com/", "://game.douban.com/", "://www.douban.com/people/", "://www.hao123.com", "://www.guoxuedashi.net", "://cloud.189.cn/web/main/file/folder/", "://item.taobao.com/item.htm?", "://item.taobao.com/item.htm?", "://item.taobao.com/item.htm?", "://s.taobao.com/search?", "://www.taobao.com", "://item.jd.com/", "://pro.jd.com", "://www.jd.com", "://www.qidian.com", "://gf2-bbs.sunborngame.com/", "://www.cngwzj.com/", "://www.twitch.tv/", "://www.rumanhua.com/", "://zhtj.youth.cn/zhtj/", "://www.guancha.cn/", "://www.cctv.com/"};
        for (int i = 0; i < 36; i++) {
            String str2 = z ? strArr[i] : strArr2[i];
            int iW = w53.W(str, str2, 0, false, 6, null);
            if (iW > 0) {
                return str.substring(0, iW) + (z ? strArr2[i] : strArr[i]) + str.substring(iW + str2.length());
            }
        }
        return null;
    }

    public final String m(String str, boolean z) {
        return z ? n(str) : s(str);
    }

    public final String n(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String strI = i(str);
        if (strI == null) {
            strI = g(str);
        }
        if (strI == null) {
            strI = x(str);
        }
        if (strI == null) {
            strI = v(str);
        }
        if (strI == null) {
            strI = o(str);
        }
        if (strI == null) {
            strI = q(str);
        }
        if (strI == null) {
            strI = j(str);
        }
        if (strI == null) {
            strI = e(str);
        }
        if (strI == null) {
            strI = t(str);
        }
        return strI == null ? l(str, true) : strI;
    }

    public final String o(String str) {
        int iW = w53.W(str, "://m.hupu.com/bbs/", 0, false, 6, null);
        if (iW <= 0) {
            int iW2 = w53.W(str, "://m.hupu.com/", 0, false, 6, null);
            if (iW2 <= 0) {
                return null;
            }
            int i = iW2 + 14;
            if (i == str.length()) {
                return str.substring(0, iW2).concat("://www.hupu.com/");
            }
            String strSubstring = str.substring(i);
            String[] strArr = {"nba", "cba", "soccer", "gg"};
            for (int i2 = 0; i2 < 4; i2++) {
                String str2 = strArr[i2];
                if (ai1.a(str2, strSubstring)) {
                    return str.substring(0, iW2) + "://" + str2 + ".hupu.com/";
                }
            }
            return null;
        }
        int i3 = iW + 18;
        int iW3 = w53.W(str, ".html", i3, false, 4, null);
        if (iW3 > 0) {
            return str.substring(0, iW) + "://bbs.hupu.com/" + str.substring(i3);
        }
        if (iW3 < 0) {
            iW3 = w53.V(str, '?', i3, false, 4, null);
        }
        if (iW3 < 0) {
            if (w53.V(str, '/', i3, false, 4, null) > 0) {
                return str;
            }
            iW3 = str.length();
        }
        return str.substring(0, iW) + "://bbs.hupu.com/" + str.substring(i3, iW3) + ".html" + str.substring(iW3);
    }

    public final String p(String str) {
        int iW;
        String str2;
        int iW2 = w53.W(str, "://bbs.hupu.com/", 0, false, 6, null);
        if (iW2 > 0) {
            return str.substring(0, iW2) + "://m.hupu.com/bbs/" + str.substring(iW2 + 16);
        }
        int iW3 = w53.W(str, ".hupu.com/", 0, false, 6, null);
        if (iW3 <= 0 || iW3 + 10 != str.length() || (iW = w53.W(str, "://", 0, false, 6, null)) <= 0) {
            return null;
        }
        int i = iW + 3;
        String strSubstring = str.substring(i, iW3);
        String[] strArr = {"nba", "cba", "soccer", "gg"};
        if (ai1.a("www", strSubstring)) {
            return str.substring(0, i).concat("m.hupu.com/");
        }
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                str2 = null;
                break;
            }
            str2 = strArr[i2];
            if (ai1.a(str2, strSubstring)) {
                break;
            }
            i2++;
        }
        if (str2 != null) {
            return str.substring(0, i) + "m.hupu.com/" + str2;
        }
        return null;
    }

    public final String q(String str) {
        int i;
        int iW;
        int iW2 = w53.W(str, "://m.ithome.com/html/", 0, false, 6, null);
        if (iW2 > 0 && (iW = w53.W(str, ".htm", (i = iW2 + 21), false, 4, null)) > 0 && (iW - iW2) - 21 == 6) {
            return str.substring(0, iW2) + "://www.ithome.com/0/" + str.substring(i, iW2 + 24) + '/' + str.substring(iW - 3);
        }
        int iW3 = w53.W(str, "://m.ithome.com/", 0, false, 6, null);
        if (iW3 <= 0) {
            return null;
        }
        int i2 = iW3 + 16;
        if (i2 == str.length() || (i2 < str.length() && str.charAt(i2) == '#')) {
            return str.substring(0, iW3).concat("://www.ithome.com/");
        }
        return null;
    }

    public final String r(String str) {
        int i;
        int iW;
        int iW2 = w53.W(str, "://www.ithome.com/0/", 0, false, 6, null);
        if (iW2 > 0 && (iW = w53.W(str, ".htm", (i = iW2 + 20), false, 4, null)) > 0 && (iW - iW2) - 20 == 7) {
            return str.substring(0, iW2) + "://m.ithome.com/html/" + str.substring(i, iW2 + 23) + str.substring(iW - 3);
        }
        int iW3 = w53.W(str, "://www.ithome.com/", 0, false, 6, null);
        if (iW3 <= 0) {
            return null;
        }
        int i2 = iW3 + 18;
        if (i2 == str.length() || (i2 < str.length() && str.charAt(i2) == '#')) {
            return str.substring(0, iW3).concat("://m.ithome.com/");
        }
        return null;
    }

    public final String s(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String strH = h(str);
        if (strH == null) {
            strH = y(str);
        }
        if (strH == null) {
            strH = w(str);
        }
        if (strH == null) {
            strH = p(str);
        }
        if (strH == null) {
            strH = r(str);
        }
        if (strH == null) {
            strH = k(str);
        }
        if (strH == null) {
            strH = z(str);
        }
        if (strH == null) {
            strH = f(str);
        }
        if (strH == null) {
            strH = u(str);
        }
        return strH == null ? l(str, false) : strH;
    }

    public final String t(String str) {
        if (w53.W(str, "://wap.mail.qq.com/", 0, false, 6, null) <= 0) {
            return null;
        }
        return "https://mail.qq.com/";
    }

    public final String u(String str) {
        if (w53.W(str, "://mail.qq.com/", 0, false, 6, null) <= 0) {
            return null;
        }
        return "https://wap.mail.qq.com/";
    }

    public final String v(String str) {
        if (w53.W(str, "://so.toutiao.com/search?", 0, false, 6, null) <= 0 || w53.L(str, "dvpf=pc", false, 2, null)) {
            return null;
        }
        return str + "&dvpf=pc";
    }

    public final String w(String str) {
        if (w53.W(str, "://so.toutiao.com/search?", 0, false, 6, null) > 0) {
            return A(str, "dvpf=pc");
        }
        return null;
    }

    public final String x(String str) {
        int iW = w53.W(str, "://card.weibo.com/article/m/show/id/", 0, false, 6, null);
        if (iW > 0) {
            int i = iW + 36;
            int iV = w53.V(str, '?', i, false, 4, null);
            if (iV < 0) {
                iV = str.length();
            }
            return "https://weibo.com/ttarticle/p/show?id=".concat(str.substring(i, iV));
        }
        int iW2 = w53.W(str, "://m.weibo.cn/detail/", 0, false, 6, null);
        if (iW2 <= 0) {
            int iW3 = w53.W(str, "://m.weibo.cn", 0, false, 6, null);
            if (iW3 <= 0) {
                return null;
            }
            return str.substring(0, iW3) + "://weibo.com" + str.substring(iW3 + 13);
        }
        int i2 = iW2 + 21;
        int iV2 = w53.V(str, '?', i2, false, 4, null);
        if (iV2 == -1) {
            iV2 = w53.V(str, '/', i2, false, 4, null);
        }
        if (iV2 == -1) {
            iV2 = str.length();
        }
        return "https://weibo.com/0/" + c(str.substring(i2, iV2)) + str.substring(iV2);
    }

    public final String y(String str) {
        int i;
        int iV;
        int iW = w53.W(str, "://weibo.com/ttarticle/p/show?id=", 0, false, 6, null);
        if (iW > 0) {
            int i2 = iW + 33;
            int iV2 = w53.V(str, '&', i2, false, 4, null);
            if (iV2 < 0) {
                iV2 = str.length();
            }
            return "https://card.weibo.com/article/m/show/id/".concat(str.substring(i2, iV2));
        }
        if (w53.W(str, "://weibo.com/newlogin?", 0, false, 6, null) > 0) {
            return "https://m.weibo.cn/";
        }
        int iW2 = w53.W(str, "://weibo.com", 0, false, 6, null);
        if (iW2 <= 0) {
            return null;
        }
        int i3 = iW2 + 1;
        if (str.length() <= i3 || str.charAt(i3) != '/' || (iV = w53.V(str, '/', (i = iW2 + 13), false, 4, null)) <= 0 || !ix.a.h(str.substring(i, iV), 4, null)) {
            return str.substring(0, iW2) + "://m.weibo.cn" + str.substring(iW2 + 12);
        }
        int i4 = iV + 1;
        int iV3 = w53.V(str, '?', i4, false, 4, null);
        if (iV3 == -1) {
            iV3 = w53.V(str, '/', i4, false, 4, null);
        }
        if (iV3 == -1) {
            iV3 = str.length();
        }
        return "https://m.weibo.cn/detail/" + d(str.substring(i4, iV3)) + str.substring(iV3);
    }

    public final String z(String str) {
        int iW = w53.W(str, "://www.youtube.com/", 0, false, 6, null);
        if (iW <= 0) {
            return null;
        }
        return A(str.substring(0, iW) + "://m.youtube.com/" + str.substring(iW + 19), "app=desktop");
    }
}
