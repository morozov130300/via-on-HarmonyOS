package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ug3 {
    public vg3 a;
    public s43 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public vg3 a;
        public ug3 b;

        public b() {
            vg3 vg3Var = new vg3();
            this.a = vg3Var;
            this.b = new ug3(vg3Var);
        }

        public b a(String str) {
            this.b.c(str);
            return this;
        }

        public ug3 b() {
            this.b.e();
            return this.b;
        }
    }

    public ug3(vg3 vg3Var) {
        this.a = vg3Var;
        this.b = new s43();
    }

    public static b d() {
        return new b();
    }

    public final void c(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        s43 s43VarC = this.b;
        for (char c : str.toCharArray()) {
            Character chValueOf = Character.valueOf(c);
            if (this.a.b()) {
                chValueOf = Character.valueOf(Character.toLowerCase(c));
            }
            s43VarC = s43VarC.c(chValueOf);
        }
        if (this.a.b()) {
            str = str.toLowerCase();
        }
        s43VarC.a(str);
    }

    public final void e() {
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque();
        for (s43 s43Var : this.b.f()) {
            s43Var.k(this.b);
            linkedBlockingDeque.add(s43Var);
        }
        while (!linkedBlockingDeque.isEmpty()) {
            s43 s43Var2 = (s43) linkedBlockingDeque.remove();
            for (Character ch : s43Var2.g()) {
                s43 s43VarH = s43Var2.h(ch);
                linkedBlockingDeque.add(s43VarH);
                s43 s43VarE = s43Var2.e();
                while (s43VarE.h(ch) == null) {
                    s43VarE = s43VarE.e();
                }
                s43 s43VarH2 = s43VarE.h(ch);
                s43VarH.k(s43VarH2);
                s43VarH.b(s43VarH2.d());
            }
        }
    }

    public final s43 f(s43 s43Var, Character ch) {
        s43 s43VarH = s43Var.h(ch);
        while (s43VarH == null) {
            s43Var = s43Var.e();
            s43VarH = s43Var.h(ch);
        }
        return s43VarH;
    }

    public final boolean g(CharSequence charSequence, jv0 jv0Var) {
        return (jv0Var.b() != 0 && Character.isAlphabetic(charSequence.charAt(jv0Var.b() - 1))) || (jv0Var.c() + 1 != charSequence.length() && Character.isAlphabetic(charSequence.charAt(jv0Var.c() + 1)));
    }

    public Collection h(CharSequence charSequence) {
        gf0 gf0Var = new gf0();
        i(charSequence, gf0Var);
        List listB = gf0Var.b();
        if (this.a.c()) {
            j(charSequence, listB);
        }
        if (this.a.d()) {
            k(charSequence, listB);
        }
        if (!this.a.a()) {
            new wh1(listB).b(listB);
        }
        return listB;
    }

    public void i(CharSequence charSequence, kv0 kv0Var) {
        s43 s43VarF = this.b;
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            Character chValueOf = Character.valueOf(cCharAt);
            if (this.a.b()) {
                chValueOf = Character.valueOf(Character.toLowerCase(cCharAt));
            }
            s43VarF = f(s43VarF, chValueOf);
            if (l(i, s43VarF, kv0Var) && this.a.e()) {
                return;
            }
        }
    }

    public final void j(CharSequence charSequence, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jv0 jv0Var = (jv0) it.next();
            if (g(charSequence, jv0Var)) {
                arrayList.add(jv0Var);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            list.remove((jv0) obj);
        }
    }

    public final void k(CharSequence charSequence, List list) {
        long length = charSequence.length();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jv0 jv0Var = (jv0) it.next();
            if ((jv0Var.b() != 0 && !Character.isWhitespace(charSequence.charAt(jv0Var.b() - 1))) || (jv0Var.c() + 1 != length && !Character.isWhitespace(charSequence.charAt(jv0Var.c() + 1)))) {
                arrayList.add(jv0Var);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            list.remove((jv0) obj);
        }
    }

    public final boolean l(int i, s43 s43Var, kv0 kv0Var) {
        Collection<String> collectionD = s43Var.d();
        boolean z = false;
        if (collectionD != null && !collectionD.isEmpty()) {
            for (String str : collectionD) {
                kv0Var.a(new jv0((i - str.length()) + 1, i, str));
                z = true;
            }
        }
        return z;
    }
}
