package com.tuyafeng.wormhole;

import com.tuyafeng.wormhole.ScriptRules;
import defpackage.a63;
import defpackage.ai1;
import defpackage.mz;
import defpackage.tz;
import defpackage.vy1;
import defpackage.w53;
import defpackage.xe0;
import defpackage.y61;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ScriptRules {
    public static final Companion e = new Companion(null);
    public final List a;
    public final List b;
    public final List c;
    public final List d;

    public ScriptRules(List list, List list2) {
        list.getClass();
        list2.getClass();
        List listB0 = tz.b0(list);
        this.a = listB0;
        this.b = tz.b0(list2);
        Companion companion = e;
        ArrayList arrayList = new ArrayList(mz.o(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(companion.g((String) it.next()));
        }
        this.c = arrayList;
        List list3 = this.b;
        Companion companion2 = e;
        ArrayList arrayList2 = new ArrayList(mz.o(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(companion2.g((String) it2.next()));
        }
        this.d = arrayList2;
    }

    public final List a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[LOOP:0: B:27:0x005b->B:36:?, LOOP_END, SYNTHETIC] */
    public final boolean c(String str) {
        List list;
        Iterator it;
        if (str != null && str.length() != 0 && !this.c.isEmpty()) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            List list2 = this.d;
            if (vy1.a(list2) && list2.isEmpty()) {
                list = this.c;
                if (vy1.a(list)) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (((Boolean) ((y61) it.next()).invoke(lowerCase)).booleanValue()) {
                            return true;
                        }
                    }
                } else {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (((Boolean) ((y61) it.next()).invoke(lowerCase)).booleanValue()) {
                            return true;
                        }
                    }
                }
            } else {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((Boolean) ((y61) it2.next()).invoke(lowerCase)).booleanValue()) {
                    }
                }
                list = this.c;
                if (vy1.a(list) || !list.isEmpty()) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (((Boolean) ((y61) it.next()).invoke(lowerCase)).booleanValue()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class Companion {
        public /* synthetic */ Companion(xe0 xe0Var) {
            this();
        }

        public static boolean a(String str, String str2, String str3) {
            str3.getClass();
            Companion companion = ScriptRules.e;
            return companion.i(str, str3) || companion.i(str2, str3);
        }

        public static boolean b(String str, String str2) {
            str2.getClass();
            return ScriptRules.e.i(str, str2);
        }

        public static boolean c(String str, String str2) {
            str2.getClass();
            return ai1.a(str2, str);
        }

        public static boolean d(String str) {
            str.getClass();
            return false;
        }

        public static boolean e(String str) {
            str.getClass();
            return true;
        }

        public final y61 g(String str) {
            final String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase.length() == 0) {
                return new y61() { // from class: dr2
                    @Override // defpackage.y61
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ScriptRules.Companion.e((String) obj));
                    }
                };
            }
            if (lowerCase.length() >= 2 && a63.U0(lowerCase) == '/' && a63.W0(lowerCase) == '/') {
                StringBuilder sb = new StringBuilder(lowerCase.charAt(1) != '^' ? ".*" : "");
                sb.append(lowerCase.substring(1, lowerCase.length() - 1));
                sb.append(lowerCase.charAt(lowerCase.length() - 2) != '$' ? ".*" : "");
                try {
                    return new ScriptRules$Companion$compile$2(new Regex(sb.toString()));
                } catch (IllegalArgumentException unused) {
                    return new y61() { // from class: er2
                        @Override // defpackage.y61
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ScriptRules.Companion.d((String) obj));
                        }
                    };
                }
            }
            if (!w53.K(lowerCase, '*', false, 2, null)) {
                return new y61() { // from class: fr2
                    @Override // defpackage.y61
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ScriptRules.Companion.c(lowerCase, (String) obj));
                    }
                };
            }
            int iW = w53.W(lowerCase, "://*.", 0, false, 6, null);
            if (1 > iW || iW >= 10) {
                return new y61() { // from class: gr2
                    @Override // defpackage.y61
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ScriptRules.Companion.b(lowerCase, (String) obj));
                    }
                };
            }
            final String string = w53.q0(lowerCase, iW + 3, iW + 5).toString();
            return new y61() { // from class: hr2
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ScriptRules.Companion.a(lowerCase, string, (String) obj));
                }
            };
        }

        public final ScriptRules h(List list, List list2, List list3, List list4) {
            list.getClass();
            list2.getClass();
            list3.getClass();
            list4.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!list3.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            List listU = tz.U(list4, arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!listU.contains((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            return new ScriptRules(tz.U(list3, arrayList2), listU);
        }

        public final boolean i(String str, String str2) {
            str2.getClass();
            if (str == null) {
                return false;
            }
            int i = 0;
            int i2 = 0;
            int i3 = -1;
            int i4 = -1;
            while (i < str2.length()) {
                if (i2 < str.length() && str.charAt(i2) == str2.charAt(i)) {
                    i++;
                    i2++;
                } else if (i2 < str.length() && str.charAt(i2) == '*') {
                    i3 = i2;
                    i2++;
                    i4 = i;
                } else {
                    if (i3 == -1) {
                        return false;
                    }
                    i2 = i3 + 1;
                    i4++;
                    i = i4;
                }
            }
            while (i2 < str.length() && str.charAt(i2) == '*') {
                i2++;
            }
            return i2 == str.length();
        }

        public Companion() {
        }
    }
}
