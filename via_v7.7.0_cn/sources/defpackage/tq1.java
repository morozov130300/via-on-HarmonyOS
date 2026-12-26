package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tq1 implements sq1.a {
    public final Context a;
    public final List b = new ArrayList(3);
    public TextView.BufferType c = TextView.BufferType.SPANNABLE;
    public boolean d = true;

    public tq1(Context context) {
        this.a = context;
    }

    public static List b(List list) {
        return new jg2(list).e();
    }

    @Override // sq1.a
    public sq1.a a(wq1 wq1Var) {
        this.b.add(wq1Var);
        return this;
    }

    @Override // sq1.a
    public sq1 build() {
        if (this.b.isEmpty()) {
            xu.a("No plugins were added to this builder. Use #usePlugin method to add them");
            return null;
        }
        List<wq1> listB = b(this.b);
        p22.b bVar = new p22.b();
        zq1.a aVarI = zq1.i(this.a);
        uq1.b bVar2 = new uq1.b();
        cr1.a aVar = new cr1.a();
        yq1.a aVar2 = new yq1.a();
        for (wq1 wq1Var : listB) {
            wq1Var.g(bVar);
            wq1Var.a(aVarI);
            wq1Var.b(bVar2);
            wq1Var.i(aVar);
            wq1Var.h(aVar2);
        }
        uq1 uq1VarH = bVar2.h(aVarI.z(), aVar2.build());
        return new vq1(this.c, null, bVar.f(), br1.b(aVar, uq1VarH), uq1VarH, Collections.unmodifiableList(listB), this.d);
    }
}
