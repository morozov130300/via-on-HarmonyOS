package defpackage;

import com.google.android.gms.internal.measurement.o;
import com.google.android.gms.internal.measurement.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class cf4 {
    public t a;
    public List b;
    public List c;
    public long d;
    public final /* synthetic */ if4 e;

    public /* synthetic */ cf4(if4 if4Var, bf4 bf4Var) {
        this.e = if4Var;
    }

    public static final long b(o oVar) {
        return ((oVar.G() / 1000) / 60) / 60;
    }

    public final boolean a(long j, o oVar) {
        c82.h(oVar);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (!this.c.isEmpty() && b((o) this.c.get(0)) != b(oVar)) {
            return false;
        }
        long jC = this.d + ((long) oVar.c());
        this.e.U();
        if (jC >= Math.max(0, ((Integer) a24.k.a(null)).intValue())) {
            return false;
        }
        this.d = jC;
        this.c.add(oVar);
        this.b.add(Long.valueOf(j));
        int size = this.c.size();
        this.e.U();
        return size < Math.max(1, ((Integer) a24.l.a(null)).intValue());
    }
}
