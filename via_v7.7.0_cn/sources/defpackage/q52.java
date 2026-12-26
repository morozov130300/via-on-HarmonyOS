package defpackage;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class q52 {
    public static /* synthetic */ void c(Runnable runnable, Runnable runnable2, Boolean bool) {
        if (bool.booleanValue()) {
            if (runnable != null) {
                runnable.run();
            }
        } else if (runnable2 != null) {
            runnable2.run();
        }
    }

    public static x1 d(final Fragment fragment, final int i, Runnable runnable) {
        return e(fragment, runnable, new Runnable() { // from class: n52
            @Override // java.lang.Runnable
            public final void run() {
                q52.f(fragment.F(), i);
            }
        });
    }

    public static x1 e(Fragment fragment, final Runnable runnable, final Runnable runnable2) {
        return fragment.t2(new v1(), new o1() { // from class: p52
            @Override // defpackage.o1
            public final void a(Object obj) {
                q52.c(runnable, runnable2, (Boolean) obj);
            }
        });
    }

    public static void f(final Context context, int i) {
        ab2.t(context, context.getString(dc2.g1, context.getString(i)), mb2.r2, dc2.Mc, new View.OnClickListener() { // from class: o52
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                rh1.j(context, rh1.d());
            }
        });
    }
}
