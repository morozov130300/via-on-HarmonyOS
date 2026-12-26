package defpackage;

import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.internal.measurement.h;
import com.google.android.gms.internal.measurement.i;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class w34 extends ne4 implements rg4 {
    public /* synthetic */ w34(h34 h34Var) {
        super(i.zza);
    }

    public final int s() {
        return ((i) this.e).E();
    }

    public final h t(int i) {
        return ((i) this.e).G(i);
    }

    public final w34 u() {
        q();
        ((i) this.e).zzj = g0.s();
        return this;
    }

    public final w34 v(int i, t34 t34Var) {
        q();
        i.S((i) this.e, i, (h) t34Var.o());
        return this;
    }

    public final String w() {
        return ((i) this.e).N();
    }

    public final List x() {
        return Collections.unmodifiableList(((i) this.e).O());
    }

    public final List y() {
        return Collections.unmodifiableList(((i) this.e).P());
    }
}
