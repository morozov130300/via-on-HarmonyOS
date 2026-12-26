package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tuyafeng.scanner.camera.CameraSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class fw extends ViewGroup {
    public static final String K = "fw";
    public Rect A;
    public Rect B;
    public v23 C;
    public double D;
    public u82 E;
    public boolean F;
    public final SurfaceHolder.Callback G;
    public final Handler.Callback H;
    public ai2 I;
    public final f J;
    public ew c;
    public WindowManager e;
    public Handler m;
    public boolean n;
    public SurfaceView o;
    public TextureView p;
    public boolean q;
    public bi2 r;
    public int s;
    public List t;
    public tj0 u;
    public CameraSettings v;
    public v23 w;
    public v23 x;
    public Rect y;
    public v23 z;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == tb2.i) {
                fw.this.u((v23) message.obj);
                return true;
            }
            if (i != tb2.c) {
                if (i != tb2.b) {
                    return false;
                }
                fw.this.J.d();
                return false;
            }
            Exception exc = (Exception) message.obj;
            if (!fw.this.r()) {
                return false;
            }
            fw.this.t();
            fw.this.J.b(exc);
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements ai2 {

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                fw.this.x();
            }
        }

        public d() {
        }

        @Override // defpackage.ai2
        public void a(int i) {
            fw.this.m.postDelayed(new a(), 250L);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements f {
        public e() {
        }

        @Override // fw.f
        public void a() {
            Iterator it = fw.this.t.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a();
            }
        }

        @Override // fw.f
        public void b(Exception exc) {
            Iterator it = fw.this.t.iterator();
            while (it.hasNext()) {
                ((f) it.next()).b(exc);
            }
        }

        @Override // fw.f
        public void c() {
            Iterator it = fw.this.t.iterator();
            while (it.hasNext()) {
                ((f) it.next()).c();
            }
        }

        @Override // fw.f
        public void d() {
            Iterator it = fw.this.t.iterator();
            while (it.hasNext()) {
                ((f) it.next()).d();
            }
        }

        @Override // fw.f
        public void e() {
            Iterator it = fw.this.t.iterator();
            while (it.hasNext()) {
                ((f) it.next()).e();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface f {
        void a();

        void b(Exception exc);

        void c();

        void d();

        void e();
    }

    public fw(Context context) {
        super(context);
        this.n = false;
        this.q = false;
        this.s = -1;
        this.t = new ArrayList();
        this.v = new CameraSettings();
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = 0.1d;
        this.E = null;
        this.F = false;
        this.G = new b();
        this.H = new c();
        this.I = new d();
        this.J = new e();
        p(context, null, 0, 0);
    }

    private int getDisplayRotation() {
        return this.e.getDefaultDisplay().getRotation();
    }

    public final void A() {
        Rect rect;
        v23 v23Var = this.z;
        if (v23Var == null || this.x == null || (rect = this.y) == null) {
            return;
        }
        if (this.o != null && v23Var.equals(new v23(rect.width(), this.y.height()))) {
            z(new rw(this.o.getHolder()));
            return;
        }
        TextureView textureView = this.p;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.x != null) {
            this.p.setTransform(l(new v23(this.p.getWidth(), this.p.getHeight()), this.x));
        }
        z(new rw(this.p.getSurfaceTexture()));
    }

    public final TextureView.SurfaceTextureListener B() {
        return new a();
    }

    public ew getCameraInstance() {
        return this.c;
    }

    public CameraSettings getCameraSettings() {
        return this.v;
    }

    public Rect getFramingRect() {
        return this.A;
    }

    public v23 getFramingRectSize() {
        return this.C;
    }

    public double getMarginFraction() {
        return this.D;
    }

    public Rect getPreviewFramingRect() {
        return this.B;
    }

    public u82 getPreviewScalingStrategy() {
        u82 u82Var = this.E;
        if (u82Var != null) {
            return u82Var;
        }
        return this.p != null ? new ax() : new u31();
    }

    public v23 getPreviewSize() {
        return this.x;
    }

    public void i(f fVar) {
        this.t.add(fVar);
    }

    public final void j() {
        v23 v23Var;
        tj0 tj0Var;
        v23 v23Var2 = this.w;
        if (v23Var2 == null || (v23Var = this.x) == null || (tj0Var = this.u) == null) {
            this.B = null;
            this.A = null;
            this.y = null;
            xu.a("containerSize or previewSize is not set yet");
            return;
        }
        int i = v23Var.c;
        int i2 = v23Var.e;
        int i3 = v23Var2.c;
        int i4 = v23Var2.e;
        Rect rectD = tj0Var.d(v23Var);
        if (rectD.width() <= 0 || rectD.height() <= 0) {
            return;
        }
        this.y = rectD;
        this.A = k(new Rect(0, 0, i3, i4), this.y);
        Rect rect = new Rect(this.A);
        Rect rect2 = this.y;
        rect.offset(-rect2.left, -rect2.top);
        Rect rect3 = new Rect((rect.left * i) / this.y.width(), (rect.top * i2) / this.y.height(), (rect.right * i) / this.y.width(), (rect.bottom * i2) / this.y.height());
        this.B = rect3;
        if (rect3.width() > 0 && this.B.height() > 0) {
            this.J.a();
            return;
        }
        this.B = null;
        this.A = null;
        Log.w(K, "Preview frame is too small");
    }

    public Rect k(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.C != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.C.c) / 2), Math.max(0, (rect3.height() - this.C.e) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(((double) rect3.width()) * this.D, ((double) rect3.height()) * this.D);
        rect3.inset(iMin, iMin);
        if (rect3.height() > rect3.width()) {
            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
        }
        return rect3;
    }

    public Matrix l(v23 v23Var, v23 v23Var2) {
        float f2;
        float f3 = v23Var.c / v23Var.e;
        float f4 = v23Var2.c / v23Var2.e;
        float f5 = 1.0f;
        if (f3 < f4) {
            f5 = f4 / f3;
            f2 = 1.0f;
        } else {
            f2 = f3 / f4;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f5, f2);
        int i = v23Var.c;
        int i2 = v23Var.e;
        matrix.postTranslate((i - (i * f5)) / 2.0f, (i2 - (i2 * f2)) / 2.0f);
        return matrix;
    }

    public final void m(v23 v23Var) {
        this.w = v23Var;
        ew ewVar = this.c;
        if (ewVar == null || ewVar.l() != null) {
            return;
        }
        tj0 tj0Var = new tj0(getDisplayRotation(), v23Var);
        this.u = tj0Var;
        tj0Var.e(getPreviewScalingStrategy());
        this.c.r(this.u);
        this.c.k();
        boolean z = this.F;
        if (z) {
            this.c.u(z);
        }
    }

    public ew n() {
        ew ewVar = new ew(getContext());
        ewVar.q(this.v);
        return ewVar;
    }

    public final void o() {
        if (this.c != null) {
            Log.w(K, "initCamera called twice");
            return;
        }
        ew ewVarN = n();
        this.c = ewVarN;
        ewVarN.s(this.m);
        this.c.o();
        this.s = getDisplayRotation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        y();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m(new v23(i3 - i, i4 - i2));
        SurfaceView surfaceView = this.o;
        if (surfaceView == null) {
            TextureView textureView = this.p;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.y;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.F);
        return bundle;
    }

    public final void p(Context context, AttributeSet attributeSet, int i, int i2) {
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        q(attributeSet);
        this.e = (WindowManager) context.getSystemService("window");
        this.m = new Handler(this.H);
        this.r = new bi2();
    }

    public void q(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, jc2.a);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(jc2.c, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(jc2.b, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.C = new v23(dimension, dimension2);
        }
        this.n = typedArrayObtainStyledAttributes.getBoolean(jc2.e, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(jc2.d, -1);
        if (integer == 1) {
            this.E = new ax();
        } else if (integer == 2) {
            this.E = new u31();
        } else if (integer == 3) {
            this.E = new v31();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean r() {
        return this.c != null;
    }

    public boolean s() {
        return this.q;
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.v = cameraSettings;
    }

    public void setFramingRectSize(v23 v23Var) {
        this.C = v23Var;
    }

    public void setMarginFraction(double d2) {
        if (d2 < 0.5d) {
            this.D = d2;
        } else {
            py1.a("The margin fraction must be less than 0.5");
        }
    }

    public void setPreviewScalingStrategy(u82 u82Var) {
        this.E = u82Var;
    }

    public void setTorch(boolean z) {
        this.F = z;
        ew ewVar = this.c;
        if (ewVar != null) {
            ewVar.u(z);
        }
    }

    public void setUseTextureView(boolean z) {
        this.n = z;
    }

    public void t() {
        TextureView textureView;
        SurfaceView surfaceView;
        gl3.a();
        Log.d(K, "pause()");
        this.s = -1;
        ew ewVar = this.c;
        if (ewVar != null) {
            ewVar.j();
            this.c = null;
            this.q = false;
        } else {
            this.m.sendEmptyMessage(tb2.b);
        }
        if (this.z == null && (surfaceView = this.o) != null) {
            surfaceView.getHolder().removeCallback(this.G);
        }
        if (this.z == null && (textureView = this.p) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.w = null;
        this.x = null;
        this.B = null;
        this.r.f();
        this.J.c();
    }

    public final void u(v23 v23Var) {
        this.x = v23Var;
        if (this.w != null) {
            j();
            requestLayout();
            A();
        }
    }

    public void w() {
        gl3.a();
        Log.d(K, "resume()");
        o();
        if (this.z != null) {
            A();
        } else {
            SurfaceView surfaceView = this.o;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.G);
            } else {
                TextureView textureView = this.p;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        B().onSurfaceTextureAvailable(this.p.getSurfaceTexture(), this.p.getWidth(), this.p.getHeight());
                    } else {
                        this.p.setSurfaceTextureListener(B());
                    }
                }
            }
        }
        requestLayout();
        this.r.e(getContext(), this.I);
    }

    public final void x() {
        if (!r() || getDisplayRotation() == this.s) {
            return;
        }
        t();
        w();
    }

    public final void y() {
        if (this.n) {
            TextureView textureView = new TextureView(getContext());
            this.p = textureView;
            textureView.setSurfaceTextureListener(B());
            addView(this.p);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.o = surfaceView;
        surfaceView.getHolder().addCallback(this.G);
        addView(this.o);
    }

    public final void z(rw rwVar) {
        if (this.q || this.c == null) {
            return;
        }
        Log.i(K, "Starting preview");
        this.c.t(rwVar);
        this.c.v();
        this.q = true;
        v();
        this.J.e();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            fw.this.z = new v23(i, i2);
            fw.this.A();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements SurfaceHolder.Callback {
        public b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (surfaceHolder == null) {
                Log.e(fw.K, "*** WARNING *** surfaceChanged() gave us a null surface!");
                return;
            }
            fw.this.z = new v23(i2, i3);
            fw.this.A();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            fw.this.z = null;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }
    }

    public void v() {
    }

    public fw(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = false;
        this.q = false;
        this.s = -1;
        this.t = new ArrayList();
        this.v = new CameraSettings();
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = 0.1d;
        this.E = null;
        this.F = false;
        this.G = new b();
        this.H = new c();
        this.I = new d();
        this.J = new e();
        p(context, attributeSet, 0, 0);
    }
}
