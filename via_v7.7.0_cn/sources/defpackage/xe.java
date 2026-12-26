package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.FrameLayout;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xe extends FrameLayout implements af {
    public final ve c;

    public xe(Context context) {
        super(context);
        this.c = Build.VERSION.SDK_INT >= 31 ? new ve(this, new Consumer() { // from class: we
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                super/*android.widget.FrameLayout*/.draw((Canvas) obj);
            }
        }) : null;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        ve veVar = this.c;
        if (veVar != null) {
            veVar.f(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // defpackage.af
    public ve getBlurBackdrop() {
        return this.c;
    }
}
