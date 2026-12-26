package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class tn3 extends View {
    public static final int[] x = {0, 64, 128, 192, 255, 192, 128, 64};
    public final Paint c;
    public Bitmap e;
    public int m;
    public final int n;
    public final int o;
    public final int p;
    public boolean q;
    public int r;
    public List s;
    public List t;
    public fw u;
    public Rect v;
    public v23 w;

    public tn3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, jc2.f);
        this.m = typedArrayObtainStyledAttributes.getColor(jc2.k, resources.getColor(jb2.d));
        this.n = typedArrayObtainStyledAttributes.getColor(jc2.h, resources.getColor(jb2.b));
        this.o = typedArrayObtainStyledAttributes.getColor(jc2.i, resources.getColor(jb2.c));
        this.p = typedArrayObtainStyledAttributes.getColor(jc2.g, resources.getColor(jb2.a));
        this.q = typedArrayObtainStyledAttributes.getBoolean(jc2.j, true);
        typedArrayObtainStyledAttributes.recycle();
        this.r = 0;
        this.s = new ArrayList(20);
        this.t = new ArrayList(20);
    }

    public void a(th2 th2Var) {
        if (this.s.size() < 20) {
            this.s.add(th2Var);
        }
    }

    public void b() {
        fw fwVar = this.u;
        if (fwVar == null) {
            return;
        }
        Rect framingRect = fwVar.getFramingRect();
        v23 previewSize = this.u.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.v = framingRect;
        this.w = previewSize;
    }

    public void setCameraPreview(fw fwVar) {
        this.u = fwVar;
        fwVar.i(new a());
    }

    public void setLaserVisibility(boolean z) {
        this.q = z;
    }

    public void setMaskColor(int i) {
        this.m = i;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements fw.f {
        public a() {
        }

        @Override // fw.f
        public void a() {
            tn3.this.b();
            tn3.this.invalidate();
        }

        @Override // fw.f
        public void b(Exception exc) {
        }

        @Override // fw.f
        public void c() {
        }

        @Override // fw.f
        public void d() {
        }

        @Override // fw.f
        public void e() {
        }
    }
}
