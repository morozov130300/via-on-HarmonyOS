package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.view.View;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bf {
    public final View a;
    public final Consumer c;
    public final boolean e;
    public int f;
    public final int[] b = new int[2];
    public final RenderNode d = ie.a("Backdrop source");

    public bf(View view, boolean z, Consumer consumer) {
        this.a = view;
        this.c = consumer;
        this.e = z;
    }

    public void a() {
        int i = this.f + 1;
        this.f = i;
        if (i == 1) {
            this.d.setUseCompositingLayer(this.e, null);
            this.a.invalidate();
        }
    }

    public void b(Canvas canvas) {
        if (this.f == 0 || !canvas.isHardwareAccelerated()) {
            this.c.accept(canvas);
            return;
        }
        this.d.setPosition(0, 0, this.a.getWidth(), this.a.getHeight());
        try {
            this.c.accept(this.d.beginRecording());
            this.d.endRecording();
            canvas.drawRenderNode(this.d);
        } catch (Throwable th) {
            this.d.endRecording();
            throw th;
        }
    }

    public void c(int[] iArr, Rect rect) {
        if (!this.a.isShown()) {
            rect.setEmpty();
            return;
        }
        this.a.getLocationInWindow(this.b);
        int[] iArr2 = this.b;
        int i = iArr2[0] - iArr[0];
        int i2 = iArr2[1] - iArr[1];
        rect.set(i, i2, this.a.getWidth() + i, this.a.getHeight() + i2);
    }

    public void d() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            this.d.setUseCompositingLayer(false, null);
            this.d.discardDisplayList();
            this.a.invalidate();
        }
    }
}
