package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class eg0 implements vg2 {
    public final List a = new ArrayList();
    public List b = null;

    @Override // defpackage.vg2
    public void a(String str, Map map) {
        if (!this.a.isEmpty()) {
            e();
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((qg2) it.next()).a(str, map);
            }
            return;
        }
        List arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b = arrayList;
        }
        arrayList.add(m22.a(str, map));
    }

    @Override // defpackage.vg2
    public void b(String str, String str2, Throwable th) {
        if (this.a.isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((qg2) it.next()).b(str, str2, th);
        }
    }

    @Override // defpackage.vg2
    public List c() {
        return Collections.unmodifiableList(this.a);
    }

    @Override // defpackage.vg2
    public void d(qg2 qg2Var) {
        if (qg2Var == null) {
            return;
        }
        this.a.add(qg2Var);
    }

    public final void e() {
        if (this.b == null || this.a.isEmpty()) {
            return;
        }
        for (m22 m22Var : this.b) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((qg2) it.next()).a((String) m22Var.a, (Map) m22Var.b);
            }
        }
        this.b.clear();
        this.b = null;
    }
}
