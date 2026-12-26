package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p20 {
    public final Set a = new CopyOnWriteArraySet();
    public volatile Context b;

    public final void a(az1 az1Var) {
        az1Var.getClass();
        Context context = this.b;
        if (context != null) {
            az1Var.a(context);
        }
        this.a.add(az1Var);
    }

    public final void b() {
        this.b = null;
    }

    public final void c(Context context) {
        context.getClass();
        this.b = context;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((az1) it.next()).a(context);
        }
    }
}
