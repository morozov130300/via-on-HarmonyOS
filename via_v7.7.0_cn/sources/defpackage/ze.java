package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ze extends LinearLayout implements af {
    public final ve c;

    public ze(Context context) {
        super(context);
        this.c = Build.VERSION.SDK_INT >= 31 ? new ve(this, new Consumer() { // from class: ye
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                super/*android.widget.LinearLayout*/.draw((Canvas) obj);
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

    public ze(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = Build.VERSION.SDK_INT >= 31 ? new ve(this, new Consumer() { // from class: ye
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                super/*android.widget.LinearLayout*/.draw((Canvas) obj);
            }
        }) : null;
    }
}
