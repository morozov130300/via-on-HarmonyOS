package mark.via.common.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import defpackage.di2;
import defpackage.do0;
import defpackage.h43;
import defpackage.i43;
import defpackage.pj0;
import defpackage.py1;
import defpackage.wy0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class PdfViewer extends View implements wy0.c {
    public static final ExecutorService h0 = Executors.newFixedThreadPool(3);
    public float A;
    public final PointF B;
    public final PointF C;
    public float D;
    public float E;
    public final PointF F;
    public final PointF G;
    public boolean H;
    public float I;
    public float J;
    public int K;
    public final OverScroller L;
    public h43 M;
    public int N;
    public boolean O;
    public boolean P;
    public int Q;
    public int R;
    public Future S;
    public Future T;
    public Future U;
    public int V;
    public final LruCache W;
    public final pj0 a0;
    public e b0;
    public PdfRenderer c;
    public final wy0 c0;
    public int[] d0;
    public String e;
    public final float e0;
    public float f0;
    public float g0;
    public long m;
    public final List n;
    public final List o;
    public final List p;
    public float q;
    public float r;
    public final GestureDetector s;
    public final f t;
    public final Paint u;
    public final Paint v;
    public final float w;
    public final float x;
    public final float y;
    public final float z;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends LruCache {
        public a(int i) {
            super(i);
        }

        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, Bitmap bitmap) {
            if (bitmap == null || bitmap.isRecycled()) {
                return 0;
            }
            return Math.max(1, bitmap.getByteCount() / 1024);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements Runnable {
        public final WeakReference c;

        public b(PdfViewer pdfViewer) {
            this.c = new WeakReference(pdfViewer);
        }

        @Override // java.lang.Runnable
        public void run() {
            PdfRenderer pdfRenderer;
            PageRect pageRect;
            RectF rectFB;
            PdfViewer pdfViewer = (PdfViewer) this.c.get();
            if (pdfViewer == null || (pdfRenderer = pdfViewer.c) == null) {
                return;
            }
            List list = pdfViewer.n;
            int i = pdfViewer.R;
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            int[] displayedPageRange = pdfViewer.getDisplayedPageRange();
            for (int i2 = displayedPageRange[0]; i2 <= displayedPageRange[1]; i2++) {
                if (i2 >= 0 && i2 < list.size() && (rectFB = (pageRect = (PageRect) list.get(i2)).b()) != null && rectFB.width() > 0.0f && rectFB.height() > 0.0f) {
                    float fMax = pdfViewer.A;
                    int iMax = Math.max(1, Math.round(rectFB.width() * fMax));
                    int iMax2 = Math.max(1, Math.round(rectFB.height() * fMax));
                    long j = ((long) iMax) * ((long) iMax2);
                    if (j > 8000000) {
                        fMax = Math.max(1.0f, fMax * ((float) Math.sqrt(8000000.0d / j)));
                        iMax = Math.max(1, Math.round(rectFB.width() * fMax));
                        iMax2 = Math.max(1, Math.round(rectFB.height() * fMax));
                    }
                    try {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
                        Matrix matrix = new Matrix();
                        float fC = pageRect.c() * fMax;
                        matrix.postScale(fC, fC);
                        PdfRenderer.Page pageOpenPage = pdfRenderer.openPage(i2);
                        pageOpenPage.render(bitmapCreateBitmap, null, matrix, 1);
                        pageOpenPage.close();
                        arrayList.add(new DrawingPage(pageRect, bitmapCreateBitmap, i2, PdfViewer.M(rectFB, bitmapCreateBitmap)));
                    } catch (Throwable unused) {
                    }
                }
            }
            Message message = new Message();
            message.what = 3;
            message.getData().putInt("index", i);
            message.getData().putParcelableArrayList("list", arrayList);
            pdfViewer.t.sendMessage(message);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c implements Runnable {
        public final WeakReference c;

        public c(PdfViewer pdfViewer) {
            this.c = new WeakReference(pdfViewer);
        }

        @Override // java.lang.Runnable
        public void run() {
            PdfViewer pdfViewer = (PdfViewer) this.c.get();
            if (pdfViewer == null) {
                return;
            }
            PdfRenderer pdfRenderer = pdfViewer.c;
            if (pdfRenderer == null) {
                di2.a("pdfRenderer is null!");
                return;
            }
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            float f = pdfViewer.x;
            float paddingLeft = pdfViewer.getPaddingLeft() + pdfViewer.w;
            float measuredWidth = (pdfViewer.getMeasuredWidth() - pdfViewer.getPaddingRight()) - pdfViewer.w;
            int pageCount = pdfRenderer.getPageCount();
            for (int i = 0; i < pageCount; i++) {
                PdfRenderer.Page pageOpenPage = pdfRenderer.openPage(i);
                float width = (measuredWidth - paddingLeft) / pageOpenPage.getWidth();
                float height = pageOpenPage.getHeight() * width;
                if (i != 0) {
                    f += pdfViewer.z;
                }
                RectF rectF = new RectF(paddingLeft, f, measuredWidth, height + f);
                f = rectF.bottom;
                arrayList.add(new PageRect(width, rectF));
                pageOpenPage.close();
            }
            Message message = new Message();
            message.what = 1;
            message.getData().putParcelableArrayList("list", arrayList);
            pdfViewer.t.sendMessage(message);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class d extends GestureDetector.SimpleOnGestureListener {
        public final WeakReference a;

        public d(PdfViewer pdfViewer) {
            this.a = new WeakReference(pdfViewer);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            PdfViewer pdfViewer = (PdfViewer) this.a.get();
            boolean z = false;
            if (pdfViewer == null) {
                return false;
            }
            if (motionEvent == null || motionEvent2 == null || ((Math.abs(motionEvent.getX() - motionEvent2.getX()) < 100.0f && Math.abs(motionEvent.getY() - motionEvent2.getY()) < 100.0f) || (Math.abs(f) < pdfViewer.K && Math.abs(f2) < pdfViewer.K))) {
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }
            float minTranslateY = pdfViewer.getMinTranslateY();
            boolean z2 = pdfViewer.B.y >= 0.0f && f2 > 0.0f;
            if (pdfViewer.B.y <= minTranslateY && f2 < 0.0f) {
                z = true;
            }
            if (!z2 && !z) {
                pdfViewer.t0(f, f2);
                return true;
            }
            pdfViewer.P = true;
            pdfViewer.N = z2 ? 1 : 2;
            pdfViewer.setPivotY(z2 ? 0.0f : pdfViewer.getHeight());
            pdfViewer.e(f2);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            PdfViewer pdfViewer = (PdfViewer) this.a.get();
            if (pdfViewer == null) {
                return false;
            }
            float f3 = pdfViewer.B.y - f2;
            float fB0 = pdfViewer.b0(f3);
            float f4 = f3 - fB0;
            boolean z = Math.abs(f2) >= Math.abs(f) && f4 != 0.0f && fB0 == pdfViewer.B.y;
            if (z) {
                pdfViewer.f0(f4);
            } else {
                pdfViewer.p0();
            }
            if (z) {
                f = 0.0f;
            }
            float fA0 = pdfViewer.a0(pdfViewer.B.x - f);
            if (fA0 == pdfViewer.B.x && fB0 == pdfViewer.B.y) {
                return z;
            }
            pdfViewer.z0(fA0, fB0, true);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            PdfViewer pdfViewer = (PdfViewer) this.a.get();
            if (pdfViewer == null) {
                return true;
            }
            pdfViewer.performClick();
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface e {
        void a(int i, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class f extends Handler {
        public final WeakReference a;

        public f(PdfViewer pdfViewer) {
            this.a = new WeakReference(pdfViewer);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            PdfViewer pdfViewer = (PdfViewer) this.a.get();
            if (pdfViewer == null) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                ArrayList parcelableArrayList = message.getData().getParcelableArrayList("list");
                if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                    return;
                }
                pdfViewer.r = ((PageRect) parcelableArrayList.get(parcelableArrayList.size() - 1)).b().bottom + pdfViewer.y;
                pdfViewer.q = pdfViewer.getWidth();
                pdfViewer.n.addAll(parcelableArrayList);
                pdfViewer.awakenScrollBars();
                pdfViewer.invalidate();
                pdfViewer.v0();
                if (pdfViewer.b0 != null) {
                    pdfViewer.b0.a(pdfViewer.R, parcelableArrayList.size());
                    return;
                }
                return;
            }
            if (i == 2) {
                int i2 = message.getData().getInt("index");
                ArrayList parcelableArrayList2 = message.getData().getParcelableArrayList("list");
                if (pdfViewer.R != i2 || parcelableArrayList2 == null || parcelableArrayList2.isEmpty()) {
                    return;
                }
                pdfViewer.o.clear();
                pdfViewer.o.addAll(parcelableArrayList2);
                pdfViewer.invalidate();
                pdfViewer.w0();
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                pdfViewer.requestLayout();
                pdfViewer.s0((String) message.obj);
                return;
            }
            int i3 = message.getData().getInt("index");
            ArrayList parcelableArrayList3 = message.getData().getParcelableArrayList("list");
            if (pdfViewer.R != i3 || parcelableArrayList3 == null || parcelableArrayList3.isEmpty()) {
                return;
            }
            pdfViewer.p.clear();
            pdfViewer.p.addAll(parcelableArrayList3);
            pdfViewer.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class g implements Runnable {
        public final WeakReference c;

        public g(PdfViewer pdfViewer) {
            this.c = new WeakReference(pdfViewer);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            PdfViewer pdfViewer = (PdfViewer) this.c.get();
            if (pdfViewer == null) {
                return;
            }
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            PdfRenderer pdfRenderer = pdfViewer.c;
            if (pdfRenderer == null) {
                return;
            }
            List list = pdfViewer.n;
            int i2 = pdfViewer.R;
            int iMax = Math.max(0, i2 - pdfViewer.V);
            int i3 = 1;
            int iMin = Math.min(pdfViewer.V + i2, list.size() - 1);
            while (iMax <= iMin) {
                PageRect pageRect = (PageRect) list.get(iMax);
                RectF rectFB = pageRect.b();
                Bitmap bitmapC0 = pdfViewer.c0(iMax, pageRect);
                if (bitmapC0 == null) {
                    PdfRenderer.Page pageOpenPage = pdfRenderer.openPage(iMax);
                    int iMax2 = Math.max(i3, Math.round(rectFB.width() / pageRect.c()));
                    int iMax3 = Math.max(i3, Math.round(rectFB.height() / pageRect.c()));
                    long j = ((long) iMax2) * ((long) iMax3);
                    if (j > 6000000) {
                        float fSqrt = (float) Math.sqrt(6000000.0d / j);
                        i = 1;
                        iMax2 = Math.max(1, Math.round(iMax2 * fSqrt));
                        iMax3 = Math.max(1, Math.round(iMax3 * fSqrt));
                    } else {
                        i = 1;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax2, iMax3, Bitmap.Config.ARGB_8888);
                    pageOpenPage.render(bitmapCreateBitmap, null, null, i);
                    pageOpenPage.close();
                    pdfViewer.m0(iMax, pageRect, bitmapCreateBitmap);
                    bitmapC0 = bitmapCreateBitmap;
                }
                arrayList.add(new DrawingPage(pageRect, bitmapC0, iMax, PdfViewer.M(rectFB, bitmapC0)));
                iMax++;
                i3 = 1;
            }
            Message message = new Message();
            message.what = 2;
            message.getData().putInt("index", i2);
            message.getData().putParcelableArrayList("list", arrayList);
            pdfViewer.t.sendMessage(message);
        }
    }

    public PdfViewer(Context context) {
        super(context);
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = new GestureDetector(getContext(), new d(this));
        this.t = new f(this);
        this.u = new Paint();
        this.v = new Paint();
        this.w = S(8);
        this.x = S(8);
        this.y = S(8);
        this.z = S(8);
        this.A = 1.0f;
        this.B = new PointF();
        this.C = new PointF();
        this.D = this.A;
        this.E = 0.0f;
        this.F = new PointF();
        this.G = new PointF();
        this.H = true;
        this.I = 10.0f;
        this.J = 0.5f;
        this.K = 0;
        this.L = new OverScroller(getContext());
        this.M = null;
        this.N = 0;
        this.O = false;
        this.P = false;
        this.Q = 0;
        this.R = 0;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = 2;
        this.W = Q();
        this.a0 = getDiskLruCache();
        this.b0 = null;
        this.c0 = new wy0.b(this).a();
        this.d0 = new int[]{-1, -1};
        this.e0 = S(24);
        g0();
    }

    public static float M(RectF rectF, Bitmap bitmap) {
        if (rectF == null || bitmap == null || bitmap.getWidth() <= 0) {
            return 1.0f;
        }
        return rectF.width() / bitmap.getWidth();
    }

    private pj0 getDiskLruCache() {
        try {
            File externalCacheDir = getContext().getExternalCacheDir();
            if (externalCacheDir == null) {
                externalCacheDir = getContext().getCacheDir();
            }
            File file = new File(externalCacheDir, "pdf_viewer");
            if (file.exists() && file.isFile() && !file.delete()) {
                return null;
            }
            if (file.exists() || file.mkdirs()) {
                return pj0.t(file, 1, 1, 20971520L);
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] getDisplayedPageRange() {
        int[] iArr = {-1, -1};
        if (!this.n.isEmpty()) {
            float f2 = this.A;
            PointF pointF = this.B;
            float fAbs = Math.abs(f2 == 0.0f ? pointF.y : pointF.y / f2);
            float measuredHeight = (this.A == 0.0f ? getMeasuredHeight() : getMeasuredHeight() / this.A) + fAbs;
            int size = this.n.size();
            int i = 0;
            while (i < size && ((PageRect) this.n.get(i)).b().bottom <= fAbs) {
                i++;
            }
            iArr[0] = i;
            int i2 = size - 1;
            while (i2 >= 0 && ((PageRect) this.n.get(i2)).b().top >= measuredHeight) {
                i2--;
            }
            iArr[1] = i2;
            if (i2 < iArr[0]) {
                iArr[0] = i2;
            }
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getMinTranslateY() {
        return Math.min(getHeight() - (this.A * this.r), 0.0f);
    }

    private int getVerticalScrollExtentCompat() {
        return Math.max(0, getHeight());
    }

    private int getVerticalScrollOffsetCompat() {
        return Math.min(Math.max(0, Math.round(-this.B.y)), Math.max(0, Math.round(this.r * this.A) - getHeight()));
    }

    private int getVerticalScrollRangeCompat() {
        int verticalScrollExtentCompat = getVerticalScrollExtentCompat();
        float f2 = this.r;
        return f2 <= 0.0f ? verticalScrollExtentCompat : Math.max(verticalScrollExtentCompat, Math.round(f2 * this.A));
    }

    public final void N() {
        int[] displayedPageRange = getDisplayedPageRange();
        int i = 0;
        int i2 = displayedPageRange[0];
        if (i2 < 0) {
            return;
        }
        if (i2 == displayedPageRange[1]) {
            if (this.R != i2) {
                this.R = i2;
                j0();
                return;
            }
            return;
        }
        float f2 = this.A;
        PointF pointF = this.B;
        float fAbs = Math.abs(f2 == 0.0f ? pointF.y : pointF.y / f2);
        float measuredHeight = (this.A == 0.0f ? getMeasuredHeight() : getMeasuredHeight() / this.A) + fAbs;
        int i3 = this.R;
        for (int i4 = displayedPageRange[0]; i4 <= displayedPageRange[1]; i4++) {
            RectF rectF = ((PageRect) this.n.get(i4)).e;
            int iMin = (int) (Math.min(rectF.bottom, measuredHeight) - Math.max(rectF.top, fAbs));
            if (iMin > i) {
                i3 = i4;
                i = iMin;
            }
        }
        if (i3 != this.R) {
            this.R = i3;
            j0();
            v0();
        }
        x0();
    }

    public final void O() {
        if (this.p.isEmpty()) {
            return;
        }
        Future future = this.T;
        if (future != null && !future.isDone()) {
            this.T.cancel(true);
        }
        this.p.clear();
        invalidate();
    }

    public final void P() {
        PdfRenderer pdfRenderer = this.c;
        if (pdfRenderer == null) {
            return;
        }
        pdfRenderer.close();
        this.c = null;
    }

    public final LruCache Q() {
        return new a(Math.max(8192, ((int) (Runtime.getRuntime().maxMemory() / 1024)) / 8));
    }

    public final float R(float f2, float f3, float f4, float f5) {
        float f6 = f2 - f3;
        double d2 = f4 - f5;
        return (float) Math.sqrt(((double) (f6 * f6)) + (d2 * d2));
    }

    public final int S(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    public final void T(Canvas canvas) {
        if (this.n.isEmpty()) {
            return;
        }
        float f2 = this.B.y + (this.r * this.A);
        if (f2 >= getHeight()) {
            return;
        }
        canvas.drawRect(0.0f, Math.max(0.0f, f2), getWidth(), getHeight(), this.v);
    }

    public final void U(Canvas canvas) {
        if (this.n.isEmpty()) {
            return;
        }
        RectF rectFB = ((PageRect) this.n.get(0)).b();
        List list = this.n;
        RectF rectFB2 = ((PageRect) list.get(list.size() - 1)).b();
        canvas.drawRect(getPaddingLeft(), 0.0f, getWidth() - getPaddingRight(), rectFB.top, this.v);
        canvas.drawRect(getPaddingLeft(), rectFB2.bottom, getWidth() - getPaddingRight(), rectFB2.bottom + this.y, this.v);
        canvas.drawRect(getPaddingLeft(), rectFB.top, getPaddingLeft() + this.w, rectFB2.bottom, this.v);
        canvas.drawRect((getWidth() - getPaddingRight()) - this.w, rectFB.top, getWidth() - getPaddingRight(), rectFB2.bottom, this.v);
    }

    public final void V(Canvas canvas) {
        if (this.n.isEmpty()) {
            return;
        }
        float f2 = this.B.x;
        if (f2 <= 0.0f) {
            return;
        }
        int iCeil = (int) Math.ceil(f2);
        canvas.drawRect(getPaddingLeft(), 0.0f, iCeil, getMeasuredHeight(), this.v);
        canvas.drawRect((getWidth() - getPaddingRight()) - iCeil, 0.0f, getWidth() - getPaddingRight(), getHeight(), this.v);
    }

    public final void W(Canvas canvas) {
        for (DrawingPage drawingPage : this.o) {
            if (drawingPage.c != null && drawingPage.c.e != null && drawingPage.e() != null) {
                Iterator it = this.p.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        RectF rectF = drawingPage.c.e;
                        float f2 = drawingPage.n <= 0.0f ? 1.0f : drawingPage.n;
                        canvas.save();
                        canvas.translate(rectF.left, rectF.top);
                        canvas.scale(f2, f2);
                        canvas.drawBitmap(drawingPage.e(), 0.0f, 0.0f, this.u);
                        canvas.restore();
                        break;
                    }
                    DrawingPage drawingPage2 = (DrawingPage) it.next();
                    if (drawingPage2.c != null && drawingPage2.c.e != null && drawingPage2.e != null && drawingPage2.m == drawingPage.m) {
                        break;
                    }
                }
            }
        }
    }

    public final void X(Canvas canvas) {
        Canvas canvas2;
        int size = this.n.size();
        int i = 0;
        while (i < size) {
            RectF rectF = ((PageRect) this.n.get(i)).e;
            canvas.drawRect(rectF, this.u);
            if (i < size - 1) {
                canvas2 = canvas;
                canvas2.drawRect(getPaddingLeft(), rectF.bottom, getMeasuredWidth() - getPaddingRight(), rectF.bottom + this.z, this.v);
            } else {
                canvas2 = canvas;
            }
            i++;
            canvas = canvas2;
        }
    }

    public final void Y(Canvas canvas) {
        for (DrawingPage drawingPage : this.p) {
            if (drawingPage.c != null && drawingPage.c.e != null && drawingPage.e != null) {
                RectF rectF = drawingPage.c.e;
                float f2 = drawingPage.n <= 0.0f ? 1.0f : drawingPage.n;
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                canvas.scale(f2, f2);
                canvas.drawBitmap(drawingPage.e(), 0.0f, 0.0f, this.u);
                canvas.restore();
            }
        }
    }

    public final String Z(int i, PageRect pageRect) {
        int iRound = 0;
        int iRound2 = (pageRect == null || pageRect.b() == null) ? 0 : Math.round(pageRect.b().width());
        if (pageRect != null && pageRect.b() != null) {
            iRound = Math.round(pageRect.b().height());
        }
        try {
            return i0(this.e + "_" + this.m + "_" + i + "_" + iRound2 + "_" + iRound);
        } catch (Exception e2) {
            e2.printStackTrace();
            return this.e.hashCode() + "_" + this.m + "_" + i + "_" + iRound2 + "_" + iRound;
        }
    }

    @Override // wy0.c
    public int a() {
        return getVerticalScrollRangeCompat();
    }

    public final float a0(float f2) {
        float f3 = this.q * this.A;
        float width = getWidth();
        if (this.A < 1.0f) {
            return Math.max((width - f3) / 2.0f, 0.0f);
        }
        if (f2 > 0.0f) {
            return 0.0f;
        }
        return Math.max(f2, Math.min(width - f3, 0.0f));
    }

    @Override // android.view.View
    public boolean awakenScrollBars() {
        return this.c0.c();
    }

    @Override // wy0.c
    public void b(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
    }

    public final float b0(float f2) {
        if (f2 > 0.0f) {
            return 0.0f;
        }
        return Math.max(f2, getMinTranslateY());
    }

    @Override // wy0.c
    public int c() {
        return getVerticalScrollExtentCompat();
    }

    public final Bitmap c0(int i, PageRect pageRect) {
        String strZ = Z(i, pageRect);
        Bitmap bitmapD0 = d0(strZ);
        return bitmapD0 == null ? e0(strZ) : bitmapD0;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        boolean z = false;
        if (!this.L.computeScrollOffset()) {
            if (this.O) {
                this.O = false;
                this.P = false;
                v0();
                return;
            }
            return;
        }
        float f2 = this.B.y;
        float fA0 = a0(this.L.getCurrX());
        float fB0 = b0(this.L.getCurrY());
        z0(fA0, fB0, true);
        float minTranslateY = getMinTranslateY();
        boolean z2 = f2 < 0.0f && fB0 >= 0.0f;
        if (f2 > minTranslateY && fB0 <= minTranslateY) {
            z = true;
        }
        if (this.O && !this.P && (z2 || z)) {
            this.P = true;
            this.N = z2 ? 1 : 2;
            setPivotY(z2 ? 0.0f : getHeight());
            float currVelocity = this.L.getCurrVelocity();
            if (!z2) {
                currVelocity = -currVelocity;
            }
            e(currVelocity);
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return getVerticalScrollExtentCompat();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return getVerticalScrollOffsetCompat();
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        return getVerticalScrollRangeCompat();
    }

    @Override // wy0.c
    public int d() {
        return getVerticalScrollOffsetCompat();
    }

    public final Bitmap d0(String str) {
        return (Bitmap) this.W.get(str);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.A < 1.0f) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.Q == 2 || this.B.x != 0.0f) {
            getParent().requestDisallowInterceptTouchEvent(true);
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f0 = motionEvent.getX();
            this.g0 = motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2) {
            float x = motionEvent.getX() - this.f0;
            float y = motionEvent.getY() - this.g0;
            if (Math.abs(x) > 10.0f && Math.abs(x) > Math.abs(y) && this.B.x == 0.0f) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(float f2) {
        if (f2 == 0.0f || getHeight() == 0) {
            return;
        }
        h43 h43Var = this.M;
        if (h43Var != null) {
            h43Var.b();
        }
        float fMin = Math.min(0.05f, (Math.abs(f2) / 20000.0f) * 0.25f);
        if (fMin <= 0.0f) {
            return;
        }
        setScaleY(fMin + 1.0f);
        p0();
    }

    public final Bitmap e0(String str) {
        pj0 pj0Var = this.a0;
        Bitmap bitmapDecodeFileDescriptor = null;
        if (pj0Var == null) {
            return null;
        }
        try {
            pj0.e eVarR = pj0Var.r(str);
            if (eVarR == null) {
                return null;
            }
            bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(((FileInputStream) eVarR.a(0)).getFD(), null, new BitmapFactory.Options());
            if (bitmapDecodeFileDescriptor == null) {
                return bitmapDecodeFileDescriptor;
            }
            o0(str, bitmapDecodeFileDescriptor);
            return bitmapDecodeFileDescriptor;
        } catch (Exception e2) {
            e2.printStackTrace();
            return bitmapDecodeFileDescriptor;
        }
    }

    public final void f0(float f2) {
        if (getHeight() == 0 || f2 == 0.0f) {
            return;
        }
        int i = f2 > 0.0f ? 1 : 2;
        if (this.N != i) {
            this.N = i;
            setPivotY(i == 1 ? 0.0f : getHeight());
        }
        h43 h43Var = this.M;
        if (h43Var != null) {
            h43Var.b();
        }
        float scaleY = getScaleY();
        float fAbs = (Math.abs(f2) / getHeight()) * 0.15f * Math.max(0.0f, Math.min(1.0f, (1.05f - scaleY) / 0.05f));
        if (fAbs == 0.0f) {
            return;
        }
        setScaleY(Math.min(1.05f, Math.max(1.0f, scaleY + fAbs)));
    }

    public final void g0() {
        this.u.setColor(-1);
        this.u.setAntiAlias(true);
        this.u.setFilterBitmap(true);
        this.u.setDither(true);
        this.v.setColor(-10066330);
        this.v.setAntiAlias(true);
        this.K = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
    }

    @Override // wy0.c
    public wy0 getFastScrollDelegate() {
        return this.c0;
    }

    public boolean h0() {
        return this.A > 1.0f;
    }

    public final String i0(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            di2.a("The value to md5 can not be null");
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(str.getBytes("UTF-8"));
        return new BigInteger(1, messageDigest.digest()).toString(16);
    }

    public final void j0() {
        e eVar = this.b0;
        if (eVar != null) {
            eVar.a(this.R, this.n.size());
        }
    }

    public final boolean k0(MotionEvent motionEvent) {
        if (!this.H) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            v0();
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 5) {
                return false;
            }
            this.E = R(motionEvent.getX(0), motionEvent.getX(1), motionEvent.getY(0), motionEvent.getY(1));
            this.D = this.A;
            this.C.set((motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f, (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f);
            this.F.set(this.B);
            return this.H;
        }
        if (motionEvent.getPointerCount() < 2) {
            return false;
        }
        this.A = Math.min(Math.max(this.J, (R(motionEvent.getX(0), motionEvent.getX(1), motionEvent.getY(0), motionEvent.getY(1)) / this.E) * this.D), this.I);
        float x = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
        float y = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        PointF pointF = this.C;
        float f2 = pointF.x;
        PointF pointF2 = this.F;
        float f3 = f2 - pointF2.x;
        float f4 = pointF.y - pointF2.y;
        float f5 = this.A;
        float f6 = this.D;
        y0(a0(x - (f3 * (f5 / f6))), b0(y - (f4 * (f5 / f6))), this.G);
        PointF pointF3 = this.G;
        z0(pointF3.x, pointF3.y, true);
        return true;
    }

    public final void l0(Canvas canvas) {
        PointF pointF = this.B;
        canvas.translate(pointF.x, pointF.y);
        float f2 = this.A;
        canvas.scale(f2, f2);
    }

    public final void m0(int i, PageRect pageRect, Bitmap bitmap) {
        String strZ = Z(i, pageRect);
        o0(strZ, bitmap);
        n0(strZ, bitmap);
    }

    public final void n0(String str, Bitmap bitmap) {
        pj0 pj0Var = this.a0;
        if (pj0Var == null) {
            return;
        }
        try {
            pj0.c cVarP = pj0Var.p(str);
            if (cVarP == null) {
                return;
            }
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, cVarP.f(0));
            cVarP.e();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void o0(String str, Bitmap bitmap) {
        this.W.put(str, bitmap);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c0.i();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.c0.j();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.n.isEmpty()) {
            this.c0.e(canvas);
            return;
        }
        canvas.save();
        l0(canvas);
        X(canvas);
        W(canvas);
        Y(canvas);
        U(canvas);
        canvas.restore();
        T(canvas);
        V(canvas);
        this.c0.e(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i), getSuggestedMinimumWidth()), Math.max(View.MeasureSpec.getSize(i2), getSuggestedMinimumHeight()));
        if (this.U == null) {
            this.U = h0.submit(new c(this));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zK0;
        if (this.c0.n(motionEvent)) {
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Q = 1;
            u0();
            this.d0 = getDisplayedPageRange();
            this.s.onTouchEvent(motionEvent);
            zK0 = true;
        } else if (actionMasked == 1) {
            int i = this.Q;
            if (i == 1) {
                if (!this.s.onTouchEvent(motionEvent)) {
                    p0();
                    v0();
                }
                zK0 = true;
            } else {
                zK0 = i == 2 ? k0(motionEvent) : false;
            }
            this.Q = 0;
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                p0();
                this.Q = 0;
            } else if (actionMasked == 5) {
                this.Q = 2;
                u0();
                zK0 = k0(motionEvent);
            }
            zK0 = false;
        } else {
            int i2 = this.Q;
            if (i2 == 1) {
                zK0 = this.s.onTouchEvent(motionEvent);
            } else if (i2 == 2) {
                O();
                zK0 = k0(motionEvent);
            } else {
                zK0 = false;
            }
        }
        return zK0 || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        wy0 wy0Var = this.c0;
        if (wy0Var != null) {
            wy0Var.p(view, i);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.c0.q(i);
    }

    public final void p0() {
        if (getScaleY() == 1.0f) {
            this.N = 0;
            return;
        }
        h43 h43Var = this.M;
        if (h43Var == null || !h43Var.f()) {
            h43 h43Var2 = this.M;
            if (h43Var2 != null) {
                h43Var2.b();
            }
            h43 h43VarO = new h43(this, do0.q).o(new i43().e(1.0f).d(0.75f).f(200.0f));
            this.M = h43VarO;
            h43VarO.j();
            this.N = 0;
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public final void q0() {
        u0();
        h43 h43Var = this.M;
        if (h43Var != null) {
            h43Var.b();
        }
        setScaleY(1.0f);
        this.N = 0;
        this.n.clear();
        this.o.clear();
        this.p.clear();
        this.q = 0.0f;
        this.r = 0.0f;
        this.A = 1.0f;
        this.B.set(0.0f, 0.0f);
        this.R = 0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    public void r0(Uri uri) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        try {
            if ("file".equals(uri.getScheme())) {
                String path = uri.getPath();
                if (path != null) {
                    parcelFileDescriptorOpenFileDescriptor = ParcelFileDescriptor.open(new File(path), 268435456);
                } else {
                    parcelFileDescriptorOpenFileDescriptor = null;
                }
            } else if ("content".equals(uri.getScheme())) {
                parcelFileDescriptorOpenFileDescriptor = getContext().getContentResolver().openFileDescriptor(uri, "r");
            } else {
                parcelFileDescriptorOpenFileDescriptor = null;
            }
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return;
            }
            P();
            q0();
            this.c = new PdfRenderer(parcelFileDescriptorOpenFileDescriptor);
            this.e = uri.toString();
            this.U = null;
            invalidate();
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    public void s0(String str) {
        try {
            File file = new File(str);
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 268435456);
            P();
            q0();
            this.c = new PdfRenderer(parcelFileDescriptorOpen);
            this.e = file.getName();
            this.m = file.lastModified();
            this.U = null;
            invalidate();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        scrollTo(Math.max(0, Math.round(-this.B.x)) + i, getVerticalScrollOffsetCompat() + i2);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        u0();
        p0();
        z0(a0(-i), b0(-i2), true);
    }

    public void setMaxScale(float f2) {
        this.I = Math.min(f2, 20.0f);
    }

    public void setMinScale(float f2) {
        this.J = Math.max(0.25f, f2);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            py1.a("limit must >= 1");
        } else if (i != this.V) {
            this.V = i;
        }
    }

    public void setOnPageChangedListener(e eVar) {
        this.b0 = eVar;
    }

    public final void t0(float f2, float f3) {
        int iFloor;
        int i;
        float f4 = this.q * this.A;
        if (f4 <= getWidth()) {
            iFloor = Math.round(a0(this.B.x));
            i = iFloor;
        } else {
            iFloor = (int) Math.floor(Math.min(getWidth() - f4, 0.0f));
            i = 0;
        }
        this.L.fling(Math.round(this.B.x), Math.round(this.B.y), Math.round(f2), Math.round(f3), iFloor, i, (int) Math.floor(Math.min(getHeight() - (this.r * this.A), 0.0f)), 0);
        if (this.L.isFinished()) {
            this.O = false;
            this.P = false;
            v0();
        } else {
            this.O = true;
            this.P = false;
            postInvalidateOnAnimation();
        }
    }

    public final void u0() {
        if (!this.L.isFinished()) {
            this.L.abortAnimation();
        }
        this.O = false;
        this.P = false;
    }

    public final void v0() {
        Future future = this.S;
        if (future != null && !future.isDone()) {
            this.S.cancel(true);
        }
        this.S = h0.submit(new g(this));
    }

    public final void w0() {
        if (this.Q != 0) {
            return;
        }
        Future future = this.T;
        if (future != null && !future.isDone()) {
            this.T.cancel(true);
        }
        this.T = h0.submit(new b(this));
    }

    public final void x0() {
        if (this.p.isEmpty()) {
            return;
        }
        int[] displayedPageRange = getDisplayedPageRange();
        boolean z = false;
        int i = displayedPageRange[0];
        if (i < 0 || displayedPageRange[1] < 0) {
            return;
        }
        int iMax = Math.max(0, i - 1);
        int iMin = Math.min(this.n.size() - 1, displayedPageRange[1] + 1);
        for (int size = this.p.size() - 1; size >= 0; size--) {
            int i2 = ((DrawingPage) this.p.get(size)).m;
            if (i2 < iMax || i2 > iMin) {
                this.p.remove(size);
                z = true;
            }
        }
        if (z) {
            invalidate();
        }
    }

    public final void y0(float f2, float f3, PointF pointF) {
        if (Math.abs(this.A - 1.0f) > 0.06f) {
            pointF.set(f2, f3);
            return;
        }
        float fA0 = a0(0.0f);
        if (Math.abs(f2 - fA0) > this.e0 || Math.abs(f3 - 0.0f) > this.e0) {
            pointF.set(f2, f3);
        } else {
            this.A = 1.0f;
            pointF.set(fA0, 0.0f);
        }
    }

    public final boolean z0(float f2, float f3, boolean z) {
        PointF pointF = this.B;
        if (f2 == pointF.x && f3 == pointF.y) {
            return false;
        }
        pointF.set(f2, f3);
        invalidate();
        N();
        if (!z) {
            return true;
        }
        awakenScrollBars();
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class PageRect implements Parcelable {
        public static final Parcelable.Creator<PageRect> CREATOR = new a();
        public final float c;
        public final RectF e;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public PageRect createFromParcel(Parcel parcel) {
                return new PageRect(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public PageRect[] newArray(int i) {
                return new PageRect[i];
            }
        }

        public PageRect(Parcel parcel) {
            this(parcel.readFloat(), (RectF) parcel.readParcelable(Rect.class.getClassLoader()));
        }

        public RectF b() {
            return this.e;
        }

        public float c() {
            return this.c;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.c);
            parcel.writeParcelable(this.e, i);
        }

        public PageRect(float f, RectF rectF) {
            this.c = f;
            this.e = rectF;
        }
    }

    @Override // wy0.c
    public View getFastScrollableView() {
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class DrawingPage implements Parcelable {
        public static final Parcelable.Creator<DrawingPage> CREATOR = new a();
        public final PageRect c;
        public final Bitmap e;
        public final int m;
        public final float n;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public DrawingPage createFromParcel(Parcel parcel) {
                return new DrawingPage(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public DrawingPage[] newArray(int i) {
                return new DrawingPage[i];
            }
        }

        public DrawingPage(Parcel parcel) {
            this((PageRect) parcel.readParcelable(PageRect.class.getClassLoader()), (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader()), parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Bitmap e() {
            return this.e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.c, i);
            parcel.writeParcelable(this.e, i);
            parcel.writeInt(this.m);
            parcel.writeFloat(this.n);
        }

        public DrawingPage(PageRect pageRect, Bitmap bitmap, int i, float f) {
            this.c = pageRect;
            this.e = bitmap;
            this.m = i;
            this.n = f;
        }
    }
}
