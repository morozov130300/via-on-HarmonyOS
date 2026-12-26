package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.Window;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class gf {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ Window c;
        public final /* synthetic */ Consumer e;

        public a(Window window, Consumer consumer) {
            this.c = window;
            this.e = consumer;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.c.getWindowManager().addCrossWindowBlurEnabledListener(this.e);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.c.getWindowManager().removeCrossWindowBlurEnabledListener(this.e);
        }
    }

    public static /* synthetic */ void a(View view, Drawable drawable, Window window, int i, Boolean bool) {
        boolean z = bool.booleanValue() && view.isHardwareAccelerated();
        drawable.setAlpha(z ? xd3.h() : 255);
        if (!z) {
            i = 0;
        }
        window.setBackgroundBlurRadius(i);
    }

    public static void b(Window window) {
        if (window == null) {
            return;
        }
        Drawable drawableG = xd3.g(window.getContext());
        window.setBackgroundDrawable(drawableG);
        if (Build.VERSION.SDK_INT >= 31) {
            c(window, drawableG);
        }
    }

    public static void c(final Window window, final Drawable drawable) {
        final View decorView = window.getDecorView();
        final int i = ej0.l() ? 200 : 50;
        decorView.addOnAttachStateChangeListener(new a(window, new Consumer() { // from class: df
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                gf.a(decorView, drawable, window, i, (Boolean) obj);
            }
        }));
    }
}
