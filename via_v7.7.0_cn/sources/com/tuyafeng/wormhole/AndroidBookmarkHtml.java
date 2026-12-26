package com.tuyafeng.wormhole;

import defpackage.a63;
import defpackage.ai1;
import defpackage.cw0;
import defpackage.ki;
import defpackage.kx;
import defpackage.li;
import defpackage.o53;
import defpackage.qy1;
import defpackage.r53;
import defpackage.s53;
import defpackage.t6;
import defpackage.vi;
import defpackage.vy;
import defpackage.w53;
import defpackage.w62;
import defpackage.xe0;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidBookmarkHtml {
    public static final AndroidBookmarkHtml a = new AndroidBookmarkHtml();

    /* JADX WARN: Code duplicated, block: B:103:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:127:0x0267  */
    /* JADX WARN: Code duplicated, block: B:133:0x0277  */
    /* JADX WARN: Code duplicated, block: B:144:0x029d  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:159:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:16:0x007f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final List a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader;
        String str;
        CharSequence charSequenceSubSequence;
        String str2;
        String string;
        String str3;
        long jB;
        String str4;
        Long lM;
        Long lM2;
        String strB;
        int iB;
        Character chX0;
        inputStream.getClass();
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, kx.b), 8192);
        vi viVar = vi.a;
        ArrayList arrayList = new ArrayList();
        t6 t6Var = new t6();
        String str5 = "";
        boolean z = false;
        int i = 2;
        xe0 xe0Var = null;
        t6Var.addLast(new vi.a(str5, 0 == true ? 1 : 0, i, xe0Var));
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = "";
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = "";
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int i2 = bufferedReader2.read();
        String str6 = "";
        String str7 = null;
        int i3 = 0;
        int i4 = 0;
        long j = 0;
        long jLongValue = 0;
        while (true) {
            if (i2 < 0) {
                if (str6.length() != 0 || i3 != 0) {
                    break;
                }
                break;
            }
            if (i2 != 60) {
                if (str6.length() > 0) {
                    sb.append((char) i2);
                }
                i2 = bufferedReader2.read();
            } else {
                i2 = bufferedReader2.read();
                if (i2 >= 0) {
                    char c = (char) i2;
                    if (Character.isLetter(c) || w53.K("/!?", c, z, i, null)) {
                        o53.j(sb2);
                        boolean z2 = false;
                        char c2 = 0;
                        while (true) {
                            if (i2 < 0) {
                                bufferedReader = bufferedReader2;
                                str = str5;
                                break;
                            }
                            char c3 = (char) i2;
                            if (z2) {
                                if (c3 == '>') {
                                    bufferedReader = bufferedReader2;
                                    str = str5;
                                    if (w53.P(sb2, "--", false, 2, null)) {
                                        break;
                                    }
                                } else {
                                    bufferedReader = bufferedReader2;
                                    str = str5;
                                }
                                if (c3 == '<' && c2 != 0) {
                                    while (true) {
                                        chX0 = a63.X0(sb2);
                                        if (chX0 == null || !kotlin.text.a.d(chX0.charValue())) {
                                            break;
                                        }
                                        sb2.deleteCharAt(w53.Q(sb2)).getClass();
                                    }
                                }
                                sb2.append(c3);
                                if (sb2.length() == 3 && ai1.a(sb2.toString(), "!--")) {
                                    z2 = true;
                                }
                                i2 = bufferedReader.read();
                                bufferedReader2 = bufferedReader;
                                str5 = str;
                            } else {
                                bufferedReader = bufferedReader2;
                                str = str5;
                                if (c2 != 0) {
                                    if (c3 == c2) {
                                        sb2.append(c3);
                                        i2 = bufferedReader.read();
                                        if (i2 < 0 || i2 == 62 || kotlin.text.a.d((char) i2)) {
                                            c2 = 0;
                                        }
                                    }
                                    bufferedReader2 = bufferedReader;
                                    str5 = str;
                                } else {
                                    if (c3 == '>') {
                                        break;
                                    }
                                    if (c3 == '\"' || c3 == '\'') {
                                        c2 = c3;
                                    }
                                }
                                if (c3 == '<') {
                                    while (true) {
                                        chX0 = a63.X0(sb2);
                                        if (chX0 == null) {
                                            break;
                                        }
                                        break;
                                        break;
                                        sb2.deleteCharAt(w53.Q(sb2)).getClass();
                                    }
                                }
                                sb2.append(c3);
                                if (sb2.length() == 3) {
                                    z2 = true;
                                }
                                i2 = bufferedReader.read();
                                bufferedReader2 = bufferedReader;
                                str5 = str;
                            }
                        }
                        if (i2 >= 0) {
                            i2 = bufferedReader.read();
                            int length = sb2.length();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= length) {
                                    charSequenceSubSequence = sb2.subSequence(0, sb2.length());
                                    break;
                                }
                                if (kotlin.text.a.d(sb2.charAt(i5))) {
                                    charSequenceSubSequence = sb2.subSequence(0, i5);
                                    break;
                                }
                                i5++;
                            }
                            String lowerCase = charSequenceSubSequence.toString().toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            int iHashCode = lowerCase.hashCode();
                            if (iHashCode != 97) {
                                if (iHashCode != 1554) {
                                    if (iHashCode != 3208) {
                                        if (iHashCode != 3275) {
                                            if (iHashCode != 48375) {
                                                if (iHashCode == 48442) {
                                                    if (lowerCase.equals("/h3")) {
                                                        if (str6.length() <= 0 && ai1.a(lowerCase.substring(1), str6)) {
                                                            boolean zA = ai1.a(str6, "h3");
                                                            String strF = w62.f();
                                                            vi.a aVar = (vi.a) t6Var.last();
                                                            String strA = aVar.a();
                                                            String strF2 = viVar.f(sb.toString());
                                                            String str8 = zA ? null : str7;
                                                            if (zA) {
                                                                i4++;
                                                                iB = i4;
                                                            } else {
                                                                aVar.c(aVar.b() + 1);
                                                                iB = aVar.b();
                                                            }
                                                            li liVar = new li(strF, strA, strF2, str8, iB, j, jLongValue);
                                                            liVar.j((String) ref$ObjectRef.element);
                                                            liVar.k((String) ref$ObjectRef2.element);
                                                            arrayList.add(liVar);
                                                            if (zA) {
                                                                t6Var.addLast(new vi.a(strF, 0, 2, xe0Var));
                                                            }
                                                            bufferedReader2 = bufferedReader;
                                                            str5 = str;
                                                            str6 = str5;
                                                        }
                                                    }
                                                }
                                            } else if (lowerCase.equals("/dl")) {
                                                if (i3 > 0) {
                                                    i3--;
                                                }
                                                if (t6Var.size() > 1) {
                                                    t6Var.removeLast();
                                                }
                                            }
                                        } else if (lowerCase.equals("h3")) {
                                            Map mapE = viVar.e(sb2, lowerCase.length());
                                            str2 = (String) mapE.get("href");
                                            if (str2 != null || (strB = cw0.a.b(str2)) == null) {
                                                string = null;
                                            } else {
                                                string = w53.M0(strB).toString();
                                            }
                                            if (ai1.a(lowerCase, "a") || viVar.g(string)) {
                                                str6 = lowerCase;
                                            } else {
                                                str6 = str;
                                            }
                                            o53.j(sb);
                                            str3 = (String) mapE.get("add_date");
                                            if (str3 != null || (lM2 = r53.m(str3)) == null) {
                                                jB = w62.b() / 1000;
                                            } else {
                                                if (lM2.longValue() == 0) {
                                                    lM2 = null;
                                                }
                                                if (lM2 != null) {
                                                    jB = lM2.longValue();
                                                } else {
                                                    jB = w62.b() / 1000;
                                                }
                                            }
                                            j = jB;
                                            str4 = (String) mapE.get("last_modified");
                                            if (str4 != null || (lM = r53.m(str4)) == null) {
                                                jLongValue = j;
                                            } else {
                                                if (lM.longValue() <= 0) {
                                                    lM = null;
                                                }
                                                if (lM != null) {
                                                    jLongValue = lM.longValue();
                                                } else {
                                                    jLongValue = j;
                                                }
                                            }
                                            str7 = string;
                                        }
                                    } else if (lowerCase.equals("dl")) {
                                        i3++;
                                    }
                                } else if (lowerCase.equals("/a")) {
                                    if (str6.length() <= 0) {
                                    }
                                }
                            } else if (lowerCase.equals("a")) {
                                Map mapE2 = viVar.e(sb2, lowerCase.length());
                                str2 = (String) mapE2.get("href");
                                if (str2 != null) {
                                    string = null;
                                } else {
                                    string = null;
                                }
                                if (ai1.a(lowerCase, "a")) {
                                    str6 = lowerCase;
                                } else {
                                    str6 = lowerCase;
                                }
                                o53.j(sb);
                                str3 = (String) mapE2.get("add_date");
                                if (str3 != null) {
                                    jB = w62.b() / 1000;
                                } else {
                                    jB = w62.b() / 1000;
                                }
                                j = jB;
                                str4 = (String) mapE2.get("last_modified");
                                if (str4 != null) {
                                    jLongValue = j;
                                } else {
                                    jLongValue = j;
                                }
                                str7 = string;
                            }
                        }
                    } else {
                        bufferedReader = bufferedReader2;
                        str = str5;
                        if (str6.length() > 0) {
                            sb.append('<');
                        }
                    }
                    bufferedReader2 = bufferedReader;
                    str5 = str;
                } else {
                    bufferedReader = bufferedReader2;
                    str = str5;
                    if (str6.length() > 0) {
                        sb.append('<');
                    }
                    bufferedReader2 = bufferedReader;
                    str5 = str;
                }
                z = false;
                i = 2;
            }
            arrayList = null;
            break;
        }
        if (arrayList != null) {
            return arrayList;
        }
        qy1.a("Incomplete bookmark HTML");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x022c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0232  */
    /* JADX WARN: Code duplicated, block: B:127:0x023f  */
    /* JADX WARN: Code duplicated, block: B:129:0x025e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0261  */
    /* JADX WARN: Code duplicated, block: B:133:0x0289  */
    /* JADX WARN: Code duplicated, block: B:134:0x0295  */
    /* JADX WARN: Code duplicated, block: B:144:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:159:0x0309  */
    /* JADX WARN: Code duplicated, block: B:174:0x0344  */
    /* JADX WARN: Code duplicated, block: B:185:0x0369  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [ki] */
    /* JADX WARN: Type inference failed for: r6v26, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v31, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    public final ki b(InputStream inputStream) throws IOException {
        ?? r8;
        BufferedReader bufferedReader;
        String str;
        String str2;
        CharSequence charSequenceSubSequence;
        Map mapE;
        String str3;
        ArrayList arrayList;
        String string;
        String str4;
        String str5;
        String str6;
        String str7;
        Long lM;
        Long lM2;
        String strB;
        boolean zA;
        String strF;
        String str8;
        boolean z;
        Character chX0;
        inputStream.getClass();
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, kx.b), 8192);
        ?? kiVar = new ki();
        vi viVar = vi.a;
        ArrayList arrayList2 = new ArrayList();
        t6 t6Var = new t6();
        String str9 = "";
        int i = 2;
        String str10 = null;
        t6Var.addLast(new vi.a(str9, 0, i, 0 == true ? 1 : 0));
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = "";
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = "";
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int i2 = bufferedReader2.read();
        String str11 = "";
        String str12 = null;
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        long jLongValue = 0;
        long jLongValue2 = 0;
        while (true) {
            if (i2 < 0) {
                r8 = (str11.length() == 0 && i3 == 0 && z2) ? arrayList2 : null;
                break;
            }
            if (i2 != 60) {
                if (str11.length() > 0) {
                    sb.append((char) i2);
                }
                i2 = bufferedReader2.read();
            } else {
                i2 = bufferedReader2.read();
                if (i2 >= 0) {
                    char c = (char) i2;
                    bufferedReader = bufferedReader2;
                    if (Character.isLetter(c)) {
                        str = str9;
                    } else {
                        str = str9;
                        if (!w53.K("/!?", c, false, i, str10)) {
                        }
                    }
                    o53.j(sb2);
                    boolean z4 = false;
                    char c2 = 0;
                    while (i2 >= 0) {
                        char c3 = (char) i2;
                        if (z4) {
                            if (c3 == '>') {
                                z = z4;
                                if (w53.P(sb2, "--", false, 2, str10)) {
                                    break;
                                }
                            } else {
                                z = z4;
                            }
                            if (c3 == '<' && c2 != 0) {
                                while (true) {
                                    chX0 = a63.X0(sb2);
                                    if (chX0 == null || !kotlin.text.a.d(chX0.charValue())) {
                                        break;
                                    }
                                    sb2.deleteCharAt(w53.Q(sb2)).getClass();
                                }
                            }
                            sb2.append(c3);
                            if (sb2.length() == 3 || !ai1.a(sb2.toString(), "!--")) {
                                z4 = z;
                            } else {
                                z4 = true;
                            }
                            i2 = bufferedReader.read();
                        } else {
                            z = z4;
                            if (c2 == 0) {
                                if (c3 == '>') {
                                    break;
                                }
                                if (c3 == '\"' || c3 == '\'') {
                                    c2 = c3;
                                }
                            } else if (c3 == c2) {
                                sb2.append(c3);
                                i2 = bufferedReader.read();
                                if (i2 < 0 || i2 == 62 || kotlin.text.a.d((char) i2)) {
                                    c2 = 0;
                                }
                                z4 = z;
                            }
                            if (c3 == '<') {
                                while (true) {
                                    chX0 = a63.X0(sb2);
                                    if (chX0 == null) {
                                        break;
                                    }
                                    break;
                                    break;
                                    sb2.deleteCharAt(w53.Q(sb2)).getClass();
                                }
                            }
                            sb2.append(c3);
                            if (sb2.length() == 3) {
                                z4 = z;
                            } else {
                                z4 = z;
                            }
                            i2 = bufferedReader.read();
                        }
                    }
                    if (i2 >= 0) {
                        i2 = bufferedReader.read();
                        int length = sb2.length();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                charSequenceSubSequence = sb2.subSequence(0, sb2.length());
                                break;
                            }
                            if (kotlin.text.a.d(sb2.charAt(i4))) {
                                charSequenceSubSequence = sb2.subSequence(0, i4);
                                break;
                            }
                            i4++;
                        }
                        String lowerCase = charSequenceSubSequence.toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (s53.v(sb2.toString(), "!DOCTYPE NETSCAPE-Bookmark-file-1", true)) {
                            z3 = true;
                        }
                        if (w53.B0(sb2, "!--- highestId :", false, 2, str10)) {
                            Long lM3 = r53.m(w53.M0(w53.K0(w53.F0(sb2.toString(), ':', str10, 2, str10), ':', str10, 2, str10)).toString());
                            if (lM3 != null) {
                                kiVar.d(lM3.longValue());
                            }
                        }
                        int iHashCode = lowerCase.hashCode();
                        if (iHashCode == 97) {
                            str2 = str11;
                            if (lowerCase.equals("a")) {
                                mapE = viVar.e(sb2, lowerCase.length());
                                str3 = (String) mapE.get("href");
                                arrayList = arrayList2;
                                if (str3 != null) {
                                    string = null;
                                } else {
                                    string = null;
                                }
                                if (str2.length() > 0) {
                                    str4 = (String) mapE.get("id");
                                    if (str4 == null) {
                                        str4 = str;
                                    }
                                    cw0 cw0Var = cw0.a;
                                    ref$ObjectRef.element = cw0Var.b(str4);
                                    str5 = (String) mapE.get("tags");
                                    if (str5 == null) {
                                        str5 = str;
                                    }
                                    ref$ObjectRef2.element = cw0Var.b(str5);
                                    if (ai1.a(lowerCase, "a")) {
                                        lowerCase = str;
                                    }
                                    o53.j(sb);
                                    str6 = (String) mapE.get("add_date");
                                    if (str6 != null) {
                                        jLongValue = 0;
                                    } else {
                                        jLongValue = 0;
                                    }
                                    str7 = (String) mapE.get("last_modified");
                                    if (str7 != null) {
                                        jLongValue2 = 0;
                                    } else {
                                        jLongValue2 = 0;
                                    }
                                    str12 = string;
                                    str9 = str;
                                    i = 2;
                                    str10 = null;
                                    arrayList2 = arrayList;
                                    str11 = lowerCase;
                                    bufferedReader2 = bufferedReader;
                                }
                                r8 = 0;
                                break;
                            }
                            str11 = str2;
                            bufferedReader2 = bufferedReader;
                            str9 = str;
                            i = 2;
                            str10 = null;
                        } else if (iHashCode != 1554) {
                            if (iHashCode != 3208) {
                                if (iHashCode != 3275) {
                                    if (iHashCode == 48375) {
                                        if (lowerCase.equals("/dl")) {
                                            if (t6Var.size() != i3 || i3 <= 0) {
                                                r8 = 0;
                                                break;
                                            }
                                            i3--;
                                            if (t6Var.size() > 1) {
                                                t6Var.removeLast();
                                            }
                                        }
                                    } else {
                                        if (iHashCode == 48442) {
                                            if (lowerCase.equals("/h3")) {
                                                if (str11.length() > 0) {
                                                    str2 = str11;
                                                    if (ai1.a(lowerCase.substring(1), str2)) {
                                                        zA = ai1.a(str2, "h3");
                                                        strF = w62.f();
                                                        vi.a aVar = (vi.a) t6Var.last();
                                                        String strA = aVar.a();
                                                        String strF2 = viVar.f(sb.toString());
                                                        if (zA) {
                                                            str8 = null;
                                                        } else {
                                                            str8 = str12;
                                                        }
                                                        aVar.c(aVar.b() + 1);
                                                        li liVar = new li(strF, strA, strF2, str8, aVar.b(), jLongValue, jLongValue2);
                                                        liVar.j((String) ref$ObjectRef.element);
                                                        liVar.k((String) ref$ObjectRef2.element);
                                                        arrayList2.add(liVar);
                                                        if (zA) {
                                                            t6Var.addLast(new vi.a(strF, 0, 2, null));
                                                        }
                                                        bufferedReader2 = bufferedReader;
                                                        str11 = str;
                                                        str9 = str11;
                                                    }
                                                }
                                            }
                                        }
                                        i = 2;
                                        str10 = null;
                                    }
                                    bufferedReader2 = bufferedReader;
                                    str9 = str;
                                    i = 2;
                                    str10 = null;
                                } else if (lowerCase.equals("h3")) {
                                    str2 = str11;
                                    mapE = viVar.e(sb2, lowerCase.length());
                                    str3 = (String) mapE.get("href");
                                    arrayList = arrayList2;
                                    if (str3 != null || (strB = cw0.a.b(str3)) == null) {
                                        string = null;
                                    } else {
                                        string = w53.M0(strB).toString();
                                    }
                                    if (str2.length() > 0 || i3 == 0 || (ai1.a(lowerCase, "a") && !viVar.g(string))) {
                                        r8 = 0;
                                        break;
                                    }
                                    str4 = (String) mapE.get("id");
                                    if (str4 == null) {
                                        str4 = str;
                                    }
                                    cw0 cw0Var2 = cw0.a;
                                    ref$ObjectRef.element = cw0Var2.b(str4);
                                    str5 = (String) mapE.get("tags");
                                    if (str5 == null) {
                                        str5 = str;
                                    }
                                    ref$ObjectRef2.element = cw0Var2.b(str5);
                                    if (ai1.a(lowerCase, "a") && !viVar.g(string)) {
                                        lowerCase = str;
                                    }
                                    o53.j(sb);
                                    str6 = (String) mapE.get("add_date");
                                    if (str6 != null || (lM2 = r53.m(str6)) == null) {
                                        jLongValue = 0;
                                    } else {
                                        if (lM2.longValue() == 0) {
                                            lM2 = null;
                                        }
                                        if (lM2 != null) {
                                            jLongValue = lM2.longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                    }
                                    str7 = (String) mapE.get("last_modified");
                                    if (str7 != null || (lM = r53.m(str7)) == null) {
                                        jLongValue2 = 0;
                                    } else {
                                        if (lM.longValue() <= 0) {
                                            lM = null;
                                        }
                                        if (lM != null) {
                                            jLongValue2 = lM.longValue();
                                        } else {
                                            jLongValue2 = 0;
                                        }
                                    }
                                    str12 = string;
                                    str9 = str;
                                    i = 2;
                                    str10 = null;
                                    arrayList2 = arrayList;
                                    str11 = lowerCase;
                                    bufferedReader2 = bufferedReader;
                                }
                                str2 = str11;
                            } else if (!lowerCase.equals("dl")) {
                                str2 = str11;
                            } else {
                                if (!z3 || ((i3 == 0 && z2) || t6Var.size() != i3 + 1)) {
                                    r8 = 0;
                                    break;
                                }
                                i3++;
                                bufferedReader2 = bufferedReader;
                                str9 = str;
                                i = 2;
                                str10 = null;
                                z2 = true;
                            }
                            str11 = str2;
                            bufferedReader2 = bufferedReader;
                            str9 = str;
                            i = 2;
                            str10 = null;
                        } else {
                            if (lowerCase.equals("/a")) {
                                if (str11.length() > 0) {
                                    str2 = str11;
                                    if (ai1.a(lowerCase.substring(1), str2)) {
                                        zA = ai1.a(str2, "h3");
                                        strF = w62.f();
                                        vi.a aVar2 = (vi.a) t6Var.last();
                                        String strA2 = aVar2.a();
                                        String strF3 = viVar.f(sb.toString());
                                        if (zA) {
                                            str8 = null;
                                        } else {
                                            str8 = str12;
                                        }
                                        aVar2.c(aVar2.b() + 1);
                                        li liVar2 = new li(strF, strA2, strF3, str8, aVar2.b(), jLongValue, jLongValue2);
                                        liVar2.j((String) ref$ObjectRef.element);
                                        liVar2.k((String) ref$ObjectRef2.element);
                                        arrayList2.add(liVar2);
                                        if (zA) {
                                            t6Var.addLast(new vi.a(strF, 0, 2, null));
                                        }
                                        bufferedReader2 = bufferedReader;
                                        str11 = str;
                                        str9 = str11;
                                    }
                                } else {
                                    str2 = str11;
                                }
                                str11 = str2;
                                bufferedReader2 = bufferedReader;
                                str9 = str;
                            } else {
                                str2 = str11;
                                str11 = str2;
                                bufferedReader2 = bufferedReader;
                                str9 = str;
                            }
                            i = 2;
                            str10 = null;
                        }
                    }
                    r8 = str10;
                    break;
                }
                bufferedReader = bufferedReader2;
                str = str9;
                str2 = str11;
                ArrayList arrayList3 = arrayList2;
                if (str2.length() > 0) {
                    sb.append('<');
                }
                arrayList2 = arrayList3;
                str11 = str2;
                bufferedReader2 = bufferedReader;
                str9 = str;
                i = 2;
                str10 = null;
            }
        }
        if (r8 != 0) {
            kiVar.c(r8);
            return kiVar;
        }
        qy1.a("Invalid bookmark document");
        return null;
    }

    public final int c(OutputStream outputStream, List list) throws IllegalAccessException, IOException, InvocationTargetException {
        outputStream.getClass();
        list.getClass();
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, kx.b), 8192);
        try {
            int i = vi.i(vi.a, list, null, new AndroidBookmarkHtml$write$1$1(bufferedWriter), 2, null);
            vy.a(bufferedWriter, null);
            return i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vy.a(bufferedWriter, th);
                throw th2;
            }
        }
    }

    public final int d(OutputStream outputStream, ki kiVar) throws IllegalAccessException, IOException, InvocationTargetException {
        outputStream.getClass();
        kiVar.getClass();
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, kx.b), 8192);
        try {
            int iH = vi.a.h(kiVar.a(), Long.valueOf(kiVar.b()), new AndroidBookmarkHtml$writeDocument$1$1(bufferedWriter));
            vy.a(bufferedWriter, null);
            return iH;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vy.a(bufferedWriter, th);
                throw th2;
            }
        }
    }
}
