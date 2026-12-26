package defpackage;

import android.util.Base64;
import android.webkit.MimeTypeMap;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jg0 implements tl2 {
    public final wl2 a;
    public final Map b = Collections.synchronizedMap(new LinkedHashMap());
    public final String c = UUID.randomUUID().toString();
    public final cr2 d = new cr2();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(tq2 tq2Var, tq2 tq2Var2) {
            if (tq2Var.j() != tq2Var2.j()) {
                return tq2Var2.j() ? 1 : -1;
            }
            if (tq2Var.a() == tq2Var2.a()) {
                return 0;
            }
            return tq2Var.a() < tq2Var2.a() ? 1 : -1;
        }
    }

    public jg0(wl2 wl2Var) {
        this.a = wl2Var;
    }

    @Override // defpackage.tl2
    public String A(int i) {
        br2 br2VarF = f(i);
        if (br2VarF == null) {
            return null;
        }
        return br2VarF.h();
    }

    @Override // defpackage.tl2
    public boolean B(String str) {
        if (str != null && !str.isEmpty()) {
            for (br2 br2Var : Q()) {
                if (!br2Var.j() && br2Var.v(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.tl2
    public synchronized void C(il2 il2Var, int i, l73 l73Var) {
        this.b.put(Integer.valueOf(il2Var.b()), br2.m(il2Var.a(), i, l73Var));
        this.d.d(String.valueOf(il2Var.b()));
    }

    @Override // defpackage.tl2
    public List D(String str, int i, boolean z) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (br2 br2Var : Q()) {
            if (br2Var.k() && (z || br2Var.j())) {
                if ((br2Var.g() & i) != 0 && br2Var.v(str)) {
                    he3.a("run script: " + br2Var.d() + ":" + br2Var.h() + ", run at: " + i + ", for: " + str.substring(0, Math.min(str.length(), 50)), new Object[0]);
                    arrayList.add(br2Var);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // defpackage.tl2
    public String E(String str, String str2) {
        String strO = O(str, str2);
        byte[] bArrL = L(strO);
        String mimeTypeFromExtension = null;
        if (bArrL == null) {
            return null;
        }
        if (bArrL.length == 0) {
            return "";
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(strO);
        if (fileExtensionFromUrl != null && !fileExtensionFromUrl.isEmpty()) {
            mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = "application/octet-stream";
        }
        return "data:" + mimeTypeFromExtension + ";base64," + Base64.encodeToString(bArrL, 2);
    }

    @Override // defpackage.tl2
    public String F(String str, String str2) {
        byte[] bArrL = L(O(str, str2));
        if (bArrL == null) {
            return null;
        }
        if (bArrL.length == 0) {
            return "";
        }
        try {
            return new String(bArrL, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // defpackage.tl2
    public List G(String str) {
        ArrayList arrayList = new ArrayList();
        for (br2 br2Var : Q()) {
            if (str == null || str.isEmpty() || br2Var.v(str)) {
                tq2 tq2VarJ = j(br2Var.d());
                if (tq2VarJ != null) {
                    arrayList.add(tq2VarJ);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() == 1) {
            return arrayList;
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    @Override // defpackage.tl2
    public synchronized String H(br2 br2Var) {
        try {
            if (f(br2Var.d()) == br2Var && br2Var.k()) {
                String strValueOf = String.valueOf(br2Var.d());
                String strB = this.d.b(strValueOf);
                if (strB != null) {
                    return strB;
                }
                String strI = br2Var.j() ? br2Var.i() : e(br2Var.d());
                if (strI != null && !strI.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    boolean z = true;
                    if (br2Var.e() != null) {
                        for (String str : br2Var.e()) {
                            String strM = M(str);
                            if (strM == null || strM.isEmpty()) {
                                z = false;
                            }
                            if (strM == null) {
                                strM = "";
                            }
                            arrayList.add(strM);
                        }
                    }
                    String strA = dl3.a.a(br2Var.h(), this.c, br2Var.c(), br2Var.b(), arrayList, strI);
                    if (z) {
                        this.d.c(strValueOf, strA);
                    }
                    return strA;
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.tl2
    public boolean I() {
        return i(Q());
    }

    @Override // defpackage.tl2
    public boolean J(String str) {
        br2 br2VarN = N(str);
        if (br2VarN == null) {
            return true;
        }
        return i(Collections.singletonList(br2VarN));
    }

    public final boolean K(String str) {
        if (str == null || str.isEmpty() || !"http".equals(str.substring(0, Math.min(4, str.length())).toLowerCase(Locale.ROOT))) {
            return true;
        }
        boolean zY = this.a.Y(str);
        synchronized (this) {
            try {
                for (br2 br2Var : Q()) {
                    if (br2Var.e() != null && Arrays.asList(br2Var.e()).contains(str)) {
                        this.d.d(String.valueOf(br2Var.d()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zY;
    }

    public final byte[] L(String str) {
        byte[] bArrN = this.a.n(str);
        ih2 ih2VarE = ih2.e(str);
        return (bArrN == null || ih2VarE == null || ih2VarE.b(bArrN)) ? bArrN : new byte[0];
    }

    public final String M(String str) {
        ih2 ih2VarE = ih2.e(str);
        wl2 wl2Var = this.a;
        if (ih2VarE == null) {
            return wl2Var.w(str);
        }
        byte[] bArrN = wl2Var.n(str);
        if (bArrN == null) {
            return null;
        }
        return ih2VarE.b(bArrN) ? new String(bArrN, StandardCharsets.UTF_8) : "";
    }

    public br2 N(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        synchronized (this.b) {
            try {
                for (br2 br2Var : this.b.values()) {
                    if (str.equals(br2Var.h())) {
                        return br2Var;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String O(String str, String str2) {
        br2 br2VarN;
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || (br2VarN = N(str)) == null) {
            return null;
        }
        return (String) br2VarN.f().get(str2);
    }

    public synchronized void P() {
        List<br2> listX = this.a.x();
        synchronized (this.b) {
            try {
                this.b.clear();
                for (br2 br2Var : listX) {
                    this.b.put(Integer.valueOf(br2Var.d()), br2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d.a();
    }

    public final List Q() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList(this.b.values());
        }
        return arrayList;
    }

    @Override // defpackage.tl2
    public void a(String str, String str2) {
        this.a.a(str, str2);
    }

    @Override // defpackage.tl2
    public synchronized int b(il2 il2Var) {
        int iB;
        iB = this.a.b(il2Var);
        if (iB > 0) {
            this.d.d(String.valueOf(iB));
            il2Var.g(iB);
            this.b.put(Integer.valueOf(il2Var.b()), br2.l(il2Var.a()));
        }
        return iB;
    }

    public final Set c(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            br2 br2Var = (br2) it.next();
            if (br2Var.e() != null) {
                Collections.addAll(linkedHashSet, br2Var.e());
            }
            linkedHashSet.addAll(br2Var.f().values());
        }
        return linkedHashSet;
    }

    @Override // defpackage.tl2
    public void d(String str, String str2, String str3) {
        this.a.d(str, str2, str3);
    }

    @Override // defpackage.tl2
    public String e(int i) {
        if (i < 0) {
            return null;
        }
        return this.a.e(i);
    }

    @Override // defpackage.tl2
    public br2 f(int i) {
        return (br2) this.b.get(Integer.valueOf(i));
    }

    @Override // defpackage.tl2
    public tq2 g(String str, String str2) {
        return this.a.g(str, str2);
    }

    @Override // defpackage.tl2
    public String getValue(String str, String str2) {
        return this.a.getValue(str, str2);
    }

    @Override // defpackage.tl2
    public String[] h(String str) {
        return this.a.h(str);
    }

    public final boolean i(List list) {
        Iterator it = c(list).iterator();
        boolean z = true;
        while (it.hasNext()) {
            if (!K((String) it.next())) {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.tl2
    public tq2 j(int i) {
        return this.a.j(i);
    }

    @Override // defpackage.tl2
    public synchronized boolean k(int i, il2 il2Var) {
        if (!this.a.k(i, il2Var)) {
            return false;
        }
        this.d.d(String.valueOf(i));
        il2Var.g(i);
        this.b.put(Integer.valueOf(il2Var.b()), br2.l(il2Var.a()));
        return true;
    }

    @Override // defpackage.tl2
    public synchronized boolean l(int i, boolean z) {
        if (!this.a.l(i, z)) {
            return false;
        }
        br2 br2VarF = f(i);
        if (br2VarF != null) {
            br2VarF.o(z);
        }
        return true;
    }

    @Override // defpackage.tl2
    public ir2 m(int i) {
        return this.a.m(i);
    }

    @Override // defpackage.tl2
    public String n() {
        return this.c;
    }

    @Override // defpackage.tl2
    public ir2 o(int i) {
        return this.a.o(i);
    }

    @Override // defpackage.tl2
    public List p() {
        return this.a.p();
    }

    @Override // defpackage.tl2
    public synchronized boolean q(int i, ir2 ir2Var) {
        if (!this.a.q(i, ir2Var)) {
            return false;
        }
        br2 br2VarF = this.a.f(i);
        Map map = this.b;
        if (br2VarF == null) {
            map.remove(Integer.valueOf(i));
            return false;
        }
        map.put(Integer.valueOf(i), br2VarF);
        return true;
    }

    @Override // defpackage.tl2
    public tq2 r(String str) {
        return this.a.r(str);
    }

    @Override // defpackage.tl2
    public synchronized boolean s(int i) {
        if (!this.a.s(i)) {
            return false;
        }
        String strA = A(i);
        this.b.remove(Integer.valueOf(i));
        this.d.d(String.valueOf(i));
        this.a.u(strA);
        return true;
    }

    @Override // defpackage.tl2
    public boolean t(int i) {
        br2 br2VarF = f(i);
        return br2VarF != null && br2VarF.k();
    }

    @Override // defpackage.tl2
    public boolean u() {
        return this.a.t(c(Q()));
    }

    @Override // defpackage.tl2
    public synchronized boolean v(int i, boolean z) {
        br2 br2VarF = f(i);
        if (br2VarF == null) {
            return false;
        }
        br2VarF.o(z);
        return true;
    }

    @Override // defpackage.tl2
    public boolean w(int i) {
        br2 br2VarF = f(i);
        return br2VarF != null && br2VarF.a() == 0;
    }

    @Override // defpackage.tl2
    public boolean x(String str) {
        return K(str);
    }

    @Override // defpackage.tl2
    public String y(String str) {
        return this.a.v(str);
    }

    @Override // defpackage.tl2
    public boolean z(String str, int i) {
        br2 br2VarN = N(str);
        return (br2VarN == null || (br2VarN.c() & i) == 0) ? false : true;
    }
}
