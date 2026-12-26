package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ve implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final View c;
    public final Consumer e;
    public ArrayList m;
    public Rect[] n;
    public final Rect o = new Rect();
    public final RenderNode p;
    public final int[] q;
    public final int r;
    public Consumer s;
    public WindowManager t;
    public boolean u;
    public final Consumer v;
    public boolean w;
    public boolean x;

    public ve(final View view, Consumer consumer) {
        RenderNode renderNodeA = ie.a("Panel backdrop");
        this.p = renderNodeA;
        this.q = new int[2];
        this.x = true;
        this.c = view;
        this.e = consumer;
        this.v = new Consumer() { // from class: ue
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ve.a(this.a, view, (Boolean) obj);
            }
        };
        view.setWillNotDraw(false);
        view.addOnAttachStateChangeListener(this);
        this.r = (int) Math.ceil(33.33333206176758d);
        renderNodeA.setUseCompositingLayer(true, null);
        renderNodeA.setRenderEffect(RenderEffect.createBlurEffect(16.666666f, 16.666666f, Shader.TileMode.CLAMP));
    }

    public static /* synthetic */ void a(ve veVar, View view, Boolean bool) {
        veVar.getClass();
        veVar.u = bool.booleanValue();
        view.invalidate();
    }

    public static int e(int i) {
        return (i + 2) / 3;
    }

    public final void b(ViewGroup viewGroup, int i) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                c(childAt);
                if (viewGroup.getId() != 16908290 || childAt.getId() == FragmentUtils.a || !this.m.isEmpty()) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(View view) {
        if (view instanceof af) {
            return;
        }
        if (view instanceof hf) {
            bf blurSource = ((hf) view).getBlurSource();
            if (blurSource != null) {
                this.m.add(blurSource);
                return;
            }
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getId() == FragmentUtils.a) {
                b(viewGroup, viewGroup.getChildCount());
                return;
            }
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                c(viewGroup.getChildAt(childCount));
            }
        }
    }

    public final void d() {
        this.m = new ArrayList();
        View view = this.c;
        while (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(view);
            if (viewGroup.getId() == FragmentUtils.a || viewGroup.getId() == 16908290) {
                if (!this.m.isEmpty()) {
                    break;
                }
                b(viewGroup, iIndexOfChild);
                break;
            } else {
                for (int i = iIndexOfChild - 1; i >= 0; i--) {
                    c(viewGroup.getChildAt(i));
                }
                view = viewGroup;
            }
        }
        Collections.reverse(this.m);
        this.n = new Rect[this.m.size()];
        int i2 = 0;
        while (true) {
            Rect[] rectArr = this.n;
            if (i2 >= rectArr.length) {
                return;
            }
            rectArr[i2] = new Rect();
            i2++;
        }
    }

    public void f(Canvas canvas) {
        int iSave = canvas.save();
        if (this.c.getBackground() instanceof v20) {
            v20 v20Var = (v20) this.c.getBackground();
            v20Var.setBounds(0, 0, this.c.getWidth(), this.c.getHeight());
            v20Var.b(canvas);
        }
        if (this.w && canvas.isHardwareAccelerated()) {
            int iE = e(this.c.getWidth()) + (this.r * 2);
            int iE2 = e(this.c.getHeight());
            int i = this.r;
            if (this.p.setPosition(-i, -i, iE - i, (iE2 + (i * 2)) - i) || !this.p.hasDisplayList()) {
                RecordingCanvas recordingCanvasBeginRecording = this.p.beginRecording();
                try {
                    int i2 = this.r;
                    recordingCanvasBeginRecording.translate(i2, i2);
                    recordingCanvasBeginRecording.scale(0.33333334f, 0.33333334f);
                    for (int i3 = 0; i3 < this.m.size(); i3++) {
                        Rect rect = this.n[i3];
                        if (!rect.isEmpty()) {
                            int iSave2 = recordingCanvasBeginRecording.save();
                            recordingCanvasBeginRecording.translate(rect.left, rect.top);
                            recordingCanvasBeginRecording.drawRenderNode(((bf) this.m.get(i3)).d);
                            recordingCanvasBeginRecording.restoreToCount(iSave2);
                        }
                    }
                    this.p.endRecording();
                } catch (Throwable th) {
                    this.p.endRecording();
                    throw th;
                }
            }
            int iSave3 = canvas.save();
            canvas.clipRect(0, 0, this.c.getWidth(), this.c.getHeight());
            canvas.scale(3.0f, 3.0f);
            canvas.drawRenderNode(this.p);
            canvas.restoreToCount(iSave3);
        }
        this.e.accept(canvas);
        canvas.restoreToCount(iSave);
    }

    public void g(Consumer consumer) {
        this.s = consumer;
        consumer.accept(Boolean.valueOf(this.w));
    }

    public final void h(boolean z) {
        if (this.w == z) {
            return;
        }
        this.w = z;
        Consumer consumer = this.s;
        if (consumer != null) {
            consumer.accept(Boolean.valueOf(z));
        }
        if (!z) {
            for (int i = 0; i < this.m.size(); i++) {
                if (!this.n[i].isEmpty()) {
                    ((bf) this.m.get(i)).d();
                    this.n[i].setEmpty();
                }
            }
            this.p.discardDisplayList();
        }
        this.c.invalidate();
    }

    public void i(boolean z) {
        this.x = z;
        this.c.invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean z = false;
        z = false;
        boolean z2 = this.x && this.u && this.c.isShown() && this.c.getWindowVisibility() == 0 && this.c.getWidth() > 0 && this.c.getHeight() > 0;
        if (z2 && this.m == null) {
            d();
            if (this.m.isEmpty()) {
                this.c.getViewTreeObserver().removeOnPreDrawListener(this);
            }
        }
        if (z2 && !this.m.isEmpty()) {
            this.c.getLocationInWindow(this.q);
            int i = this.r * 3;
            int iE = (e(this.c.getWidth()) * 3) + i;
            int iE2 = (e(this.c.getHeight()) * 3) + i;
            boolean z3 = false;
            boolean z4 = false;
            for (int i2 = 0; i2 < this.m.size(); i2++) {
                bf bfVar = (bf) this.m.get(i2);
                bfVar.c(this.q, this.o);
                if (this.o.isEmpty()) {
                    this.o.setEmpty();
                } else {
                    int i3 = -i;
                    if (!this.o.intersects(i3, i3, iE, iE2)) {
                        this.o.setEmpty();
                    }
                }
                z4 |= !this.o.isEmpty();
                Rect rect = this.n[i2];
                if (rect.isEmpty() == this.o.isEmpty()) {
                    int i4 = rect.left;
                    Rect rect2 = this.o;
                    if (i4 != rect2.left || rect.top != rect2.top) {
                    }
                } else if (this.o.isEmpty()) {
                    bfVar.d();
                } else {
                    bfVar.a();
                }
                rect.set(this.o);
                z3 = true;
            }
            if (z3) {
                this.p.discardDisplayList();
                this.c.invalidate();
            }
            z = z4;
        }
        h(z);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        if (view.isHardwareAccelerated()) {
            WindowManager windowManager = (WindowManager) view.getContext().getSystemService(WindowManager.class);
            this.t = windowManager;
            this.u = windowManager.isCrossWindowBlurEnabled();
            this.t.addCrossWindowBlurEnabledListener(this.v);
            this.c.getViewTreeObserver().addOnPreDrawListener(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        WindowManager windowManager = this.t;
        if (windowManager == null) {
            return;
        }
        windowManager.removeCrossWindowBlurEnabledListener(this.v);
        this.t = null;
        this.u = false;
        this.c.getViewTreeObserver().removeOnPreDrawListener(this);
        h(false);
        this.m = null;
        this.n = null;
    }
}
