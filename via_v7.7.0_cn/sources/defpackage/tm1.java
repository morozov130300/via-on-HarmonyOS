package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tm1 extends RecyclerView.t {
    public boolean a = false;
    public int b = 1;
    public a c = null;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a();
    }

    public static /* synthetic */ void c(tm1 tm1Var, WeakReference weakReference) {
        int i;
        tm1Var.getClass();
        if (((RecyclerView) weakReference.get()) == null || (i = tm1Var.b) == 0 || i == 2 || tm1Var.c == null) {
            return;
        }
        tm1Var.e(0);
        tm1Var.c.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i) {
        int i2;
        super.a(recyclerView, i);
        this.a = i != 0;
        if (this.c == null || (i2 = this.b) == 0 || i2 == 2 || recyclerView.canScrollVertically(1) || i != 0) {
            return;
        }
        e(0);
        this.c.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        super.b(recyclerView, i, i2);
        if (this.a || i2 == 0 || this.c == null || (i3 = this.b) == 0 || i3 == 2 || recyclerView.canScrollVertically(1)) {
            return;
        }
        final WeakReference weakReference = new WeakReference(recyclerView);
        recyclerView.post(new Runnable() { // from class: sm1
            @Override // java.lang.Runnable
            public final void run() {
                tm1.c(this.c, weakReference);
            }
        });
    }

    public void d(a aVar) {
        this.c = aVar;
    }

    public void e(int i) {
        this.b = i;
    }
}
