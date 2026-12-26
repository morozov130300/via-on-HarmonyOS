package defpackage;

import com.tuyafeng.wormhole.AndroidBookmarkHtml;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class mi {
    public static m22 a(List list) {
        long j;
        long jA;
        if (list == null || list.isEmpty()) {
            List list2 = Collections.EMPTY_LIST;
            return m22.a(list2, list2);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        map.put("", "");
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - ((long) list.size());
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            xc1 xc1Var = (xc1) it.next();
            if (!c(xc1Var.g())) {
                wi wiVar = new wi();
                wiVar.j(UUID.randomUUID().toString());
                wiVar.l(xc1Var.e());
                wiVar.n(xc1Var.g());
                wiVar.k(xc1Var.d());
                if (xc1Var.a() == 0) {
                    jA = jCurrentTimeMillis + 1;
                    j = jA;
                } else {
                    j = jCurrentTimeMillis;
                    jA = xc1Var.a();
                }
                wiVar.h(jA);
                wiVar.m(xc1Var.f() == 0 ? wiVar.a() : xc1Var.f());
                String str = (String) map.get(xc1Var.b() == null ? "" : xc1Var.b());
                if (str == null) {
                    String strB = xc1Var.b();
                    int i3 = 0;
                    while (i3 < strB.length()) {
                        int iIndexOf = strB.indexOf(47, i3);
                        while (iIndexOf > 0 && strB.charAt(iIndexOf - 1) == '\\') {
                            iIndexOf = strB.indexOf(47, iIndexOf + 1);
                        }
                        if (iIndexOf == -1) {
                            iIndexOf = strB.length();
                        }
                        String strSubstring = strB.substring(i, iIndexOf);
                        if (map.containsKey(strSubstring)) {
                            i3 = iIndexOf + 1;
                        } else {
                            String strSubstring2 = strB.substring(i, Math.max(i, i3 - 1));
                            String strReplace = strB.substring(i3, iIndexOf).replace("\\/", "/");
                            String strB2 = (String) map.get(strSubstring2);
                            if (strB2 == null) {
                                strB2 = ni.r().b();
                            }
                            ni niVarJ = ni.j(UUID.randomUUID().toString(), strReplace, strB2);
                            i2++;
                            niVarJ.n(i2);
                            map.put(strSubstring, niVarJ.b());
                            arrayList.add(niVarJ);
                            i3 = iIndexOf + 1;
                            i = 0;
                        }
                    }
                    str = (String) map.get(strB);
                }
                if (str == null) {
                    str = "";
                }
                wiVar.i(str);
                arrayList2.add(wiVar);
                jCurrentTimeMillis = j;
                i = 0;
            }
        }
        return m22.a(arrayList, arrayList2);
    }

    public static m22 b(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            li liVar = (li) it.next();
            if (liVar.i() == null) {
                arrayList.add(new ni(liVar.b(), liVar.g(), liVar.d(), liVar.c(), liVar.a(), liVar.h()));
            } else {
                arrayList2.add(new wi(liVar.b(), liVar.i(), liVar.g(), liVar.d(), liVar.c(), liVar.a(), liVar.h()));
            }
        }
        return m22.a(arrayList, arrayList2);
    }

    public static boolean c(String str) {
        return !vi.a.g(str);
    }

    public static void d(m22 m22Var, List list, ni niVar) {
        String str;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ni niVar2 = (ni) it.next();
            if (niVar.b().equals(niVar2.d()) && niVar2.e() != null) {
                map.put(niVar2.e(), niVar2.b());
            }
        }
        if (map.isEmpty()) {
            return;
        }
        HashMap map2 = new HashMap();
        for (ni niVar3 : (List) m22Var.a) {
            if (niVar.b().equals(niVar3.d()) && niVar3.e() != null && (str = (String) map.get(niVar3.e())) != null) {
                map2.put(niVar3.b(), str);
            }
        }
        if (map2.isEmpty()) {
            return;
        }
        for (wi wiVar : (List) m22Var.b) {
            String str2 = (String) map2.get(wiVar.b());
            if (str2 != null) {
                wiVar.i(str2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (ni niVar4 : (List) m22Var.a) {
            String str3 = (String) map2.get(niVar4.b());
            String str4 = (String) map2.get(niVar4.d());
            if (str3 != null || str4 != null) {
                if (str3 != null) {
                    niVar4.m(str3);
                }
                if (str4 != null) {
                    niVar4.o(str4);
                }
                arrayList.add(niVar4);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d(m22Var, list, (ni) obj);
        }
    }

    public static m22 e(InputStream inputStream) {
        if (inputStream != null) {
            return b(AndroidBookmarkHtml.a.a(inputStream));
        }
        List list = Collections.EMPTY_LIST;
        return m22.a(list, list);
    }

    public static List f(m22 m22Var) {
        ArrayList arrayList = new ArrayList(((List) m22Var.a).size() + ((List) m22Var.b).size());
        Iterator it = ((List) m22Var.a).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ni niVar = (ni) it.next();
            arrayList.add(new li(niVar.b(), niVar.d(), niVar.e() != null ? niVar.e() : "", null, niVar.c(), niVar.a(), niVar.f()));
        }
        for (wi wiVar : (List) m22Var.b) {
            arrayList.add(new li(wiVar.c(), wiVar.b(), wiVar.e() == null ? "" : wiVar.e(), wiVar.g(), wiVar.d(), wiVar.a(), wiVar.f()));
        }
        return arrayList;
    }

    public static int g(OutputStream outputStream, m22 m22Var) {
        if (outputStream == null || m22Var == null) {
            return -1;
        }
        return AndroidBookmarkHtml.a.c(outputStream, f(m22Var));
    }
}
