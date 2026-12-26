package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class zq2 {
    public static void a(tl2 tl2Var, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            il2 il2Var = (il2) it.next();
            tq2 tq2VarG = tl2Var.g(il2Var.d(), il2Var.c().b());
            if (tq2VarG == null) {
                tl2Var.b(il2Var);
            } else {
                tl2Var.k(tq2VarG.e(), il2Var);
            }
        }
    }

    public static List b(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            il2 il2VarD = d((v2) it.next());
            if (il2VarD != null) {
                arrayList.add(il2VarD);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static String c(v2 v2Var) {
        Scanner scanner;
        if (v2Var == null || v2Var.k()) {
            return null;
        }
        StringBuilder sb = new StringBuilder("// ==UserScript==\n");
        String strE = v2Var.e();
        if (e(strE)) {
            strE = v2Var.d();
        }
        if (e(strE)) {
            strE = "Untitled Script - " + (Math.max(v2Var.c(), v2Var.f()) + 10000);
        }
        sb.append("// @name         ");
        sb.append(strE);
        sb.append("\n// @namespace    https://viayoo.com/\n// @version      0.1\n");
        if (v2Var.f() > 0) {
            sb.append("// @homepageURL  https://app.viayoo.com/addons/");
            sb.append(v2Var.f());
            sb.append("\n");
        }
        if (!e(v2Var.a())) {
            sb.append("// @author       ");
            sb.append(v2Var.a());
            sb.append("\n");
        }
        sb.append("// @run-at       document-end\n");
        for (String str : v2Var.g()) {
            if (str != null && !str.isEmpty()) {
                sb.append("// @match        ");
                if (str.charAt(0) != '*') {
                    sb.append('*');
                }
                sb.append(str);
                if (str.charAt(str.length() - 1) != '*') {
                    sb.append('*');
                }
                sb.append("\n");
            }
        }
        sb.append("// @grant        none\n// ==/UserScript==\n");
        try {
            scanner = new Scanner(new String(Base64.decode(v2Var.b(), 0), "UTF-8"));
        } catch (Exception e) {
            e.printStackTrace();
            scanner = null;
        }
        if (scanner == null) {
            return null;
        }
        while (true) {
            boolean z = false;
            while (scanner.hasNextLine()) {
                String strTrim = scanner.nextLine().trim();
                if (strTrim.startsWith("// ==UserScript==")) {
                    z = true;
                } else if (!strTrim.startsWith("// ==/UserScript==")) {
                    if (!z) {
                        sb.append(strTrim);
                        sb.append("\n");
                    }
                }
            }
            return sb.toString();
        }
    }

    public static il2 d(v2 v2Var) {
        String strC;
        il2 il2VarE;
        if (v2Var == null || v2Var.k() || (strC = c(v2Var)) == null || strC.isEmpty() || (il2VarE = il2.e(strC, null)) == null) {
            return null;
        }
        il2VarE.f(!v2Var.i());
        return il2VarE;
    }

    public static boolean e(String str) {
        return str == null || str.isEmpty();
    }

    public static void f(lk lkVar, tl2 tl2Var) {
        List listB;
        if (lkVar == null || tl2Var == null || (listB = b(lkVar.r())) == null) {
            return;
        }
        a(tl2Var, listB);
        lkVar.b();
    }
}
