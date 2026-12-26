package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.FrameLayout;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kf extends FrameLayout implements hf {
    public final bf c;

    public kf(Context context) {
        super(context);
        this.c = Build.VERSION.SDK_INT >= 31 ? new bf(this, true, new Consumer() { // from class: jf
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                super/*android.widget.FrameLayout*/.dispatchDraw((Canvas) obj);
            }
        }) : null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        bf bfVar = this.c;
        if (bfVar != null) {
            bfVar.b(canvas);
        } else {
            super.dispatchDraw(canvas);
        }
    }

    @Override // defpackage.hf
    public bf getBlurSource() {
        return this.c;
    }
}
