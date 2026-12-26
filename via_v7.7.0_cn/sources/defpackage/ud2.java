package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ud2 {
    public static final ud2 a = new ud2();
    public static final List b = lz.k("”", "」", "。", "，", "；", "？", "！", ". ", ", ", "; ", "? ", "! ", "} ", " ", ".");

    public final List a(List list) {
        List listE;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strC = a.c(s53.C((String) it.next(), "\u200b", "", false, 4, null));
            strC.getClass();
            int length = strC.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = ai1.b(strC.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            String string = strC.subSequence(i, length + 1).toString();
            if (string.length() == 0) {
                listE = lz.h();
            } else {
                listE = string.length() < 256 ? kz.e(string) : a.b(string);
            }
            qz.s(arrayList, listE);
        }
        return arrayList;
    }

    public final List b(String str) {
        Object obj;
        String str2;
        int i;
        if (str == null || str.length() == 0) {
            return lz.h();
        }
        Iterator it = b.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (w53.L(str, (String) next, false, 2, null)) {
                obj = next;
                break;
            }
        }
        String str3 = (String) obj;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < str.length()) {
            int iMin = Math.min(i2 + 256, str.length());
            if (str3 != null) {
                str2 = str;
                int iW = w53.W(str2, str3, i2, false, 4, null);
                i = i2;
                while (iW >= 0 && iW - i < 64) {
                    iW = w53.W(str2, str3, str3.length() + iW, false, 4, null);
                }
                if (iW >= 0 && iW - i < 256) {
                    iMin = str3.length() + iW;
                }
            } else {
                str2 = str;
                i = i2;
            }
            if (iMin < str2.length() && Character.isHighSurrogate(str2.charAt(iMin - 1)) && Character.isLowSurrogate(str2.charAt(iMin))) {
                iMin--;
            }
            i2 = iMin;
            String strSubstring = str2.substring(i, i2);
            int length = strSubstring.length() - 1;
            int i3 = 0;
            boolean z = false;
            while (i3 <= length) {
                boolean z2 = ai1.b(strSubstring.charAt(!z ? i3 : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i3++;
                } else {
                    z = true;
                }
            }
            String string = strSubstring.subSequence(i3, length + 1).toString();
            if (string.length() > 0) {
                arrayList.add(string);
            }
            str = str2;
        }
        return arrayList;
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            int i2 = cCharAt - 12032;
            if (i2 >= 0 && i2 < "一丨丶丿乙亅二亠人儿入八冂冖冫几凵刀力勹匕匚匸十卜卩厂厶又口口土士夂夊夕大女子宀寸小尢尸屮山巛工己巾干幺广廴廾弋弓彐彡彳心戈户手支攴文斗斤方无日曰月木欠止歹殳毋比毛氏气水火爪父爻爿片牙牛犬玄玉瓜瓦甘生用田疋疒癶白皮皿目矛矢石示禸禾穴立竹米糸缶网羊羽老而耒耳聿肉臣自至臼舌舛舟艮色艸虍虫血行衣襾見角言谷豆豕豸貝赤走足身車辛辰辵邑酉采里金長門阜隶隹雨青非面革韋韭音頁風飛食首香馬骨高髟鬥鬯鬲鬼魚鳥鹵鹿麥麻黃黍黑黹黽鼎鼓鼠鼻齊齒龍龜龠".length()) {
                cCharAt = "一丨丶丿乙亅二亠人儿入八冂冖冫几凵刀力勹匕匚匸十卜卩厂厶又口口土士夂夊夕大女子宀寸小尢尸屮山巛工己巾干幺广廴廾弋弓彐彡彳心戈户手支攴文斗斤方无日曰月木欠止歹殳毋比毛氏气水火爪父爻爿片牙牛犬玄玉瓜瓦甘生用田疋疒癶白皮皿目矛矢石示禸禾穴立竹米糸缶网羊羽老而耒耳聿肉臣自至臼舌舛舟艮色艸虍虫血行衣襾見角言谷豆豕豸貝赤走足身車辛辰辵邑酉采里金長門阜隶隹雨青非面革韋韭音頁風飛食首香馬骨高髟鬥鬯鬲鬼魚鳥鹵鹿麥麻黃黍黑黹黽鼎鼓鼠鼻齊齒龍龜龠".charAt(i2);
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        return tz.P(arrayList, "", null, null, 0, null, null, 62, null);
    }
}
