package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class uf0 implements ky1 {
    public final ly1 a;
    public List b;

    public uf0(ly1 ly1Var) {
        this.a = ly1Var;
    }

    public static /* synthetic */ int d(jy1 jy1Var, jy1 jy1Var2) {
        if (jy1Var.b() == jy1Var2.b()) {
            return 0;
        }
        return jy1Var.b() > jy1Var2.b() ? -1 : 1;
    }

    @Override // defpackage.ky1
    public boolean a(jy1 jy1Var) {
        if (!this.a.a(jy1Var)) {
            return false;
        }
        List list = this.b;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (jy1Var.f() != null && jy1Var.f().equals(((jy1) this.b.get(size)).f())) {
                    this.b.remove(size);
                    break;
                }
            }
        }
        return true;
    }

    @Override // defpackage.ky1
    public List b(boolean z) {
        List list;
        if (z && (list = this.b) != null) {
            return list;
        }
        List list2 = this.b;
        if (list2 == null) {
            this.b = new ArrayList();
        } else {
            list2.clear();
        }
        this.b.addAll(this.a.b());
        e();
        return this.b;
    }

    @Override // defpackage.ky1
    public List c(String str) {
        ArrayList arrayList = new ArrayList();
        String lowerCase = str == null ? "" : str.toLowerCase(Locale.ROOT);
        if (this.b == null) {
            b(false);
        }
        List<jy1> list = this.b;
        if (list != null) {
            for (jy1 jy1Var : list) {
                String strD = jy1Var.d();
                if (strD != null && strD.toLowerCase(Locale.ROOT).contains(lowerCase)) {
                    arrayList.add(jy1Var);
                }
            }
        }
        return arrayList;
    }

    public final void e() {
        List list = this.b;
        if (list == null || list.size() <= 1) {
            return;
        }
        Collections.sort(this.b, new Comparator() { // from class: tf0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return uf0.d((jy1) obj, (jy1) obj2);
            }
        });
    }
}
