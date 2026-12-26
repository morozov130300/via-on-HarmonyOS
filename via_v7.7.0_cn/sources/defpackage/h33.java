package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class h33 {
    public static final h33 h = new h33();
    public final Handler a = new Handler(Looper.getMainLooper());
    public final ExecutorService b = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: e33
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return h33.b(runnable);
        }
    });
    public final bq1 c = new bq1(32);
    public final Map d = new HashMap();
    public final Set e = new HashSet();
    public String f;
    public int g;

    public static /* synthetic */ Thread b(final Runnable runnable) {
        return new Thread(new Runnable() { // from class: g33
            @Override // java.lang.Runnable
            public final void run() {
                h33.c(runnable);
            }
        }, "skin-loader");
    }

    public static /* synthetic */ void c(Runnable runnable) {
        Process.setThreadPriority(10);
        runnable.run();
    }

    public static /* synthetic */ void d(final h33 h33Var, final int i, String str, final String str2) throws Throwable {
        synchronized (h33Var) {
            try {
                if (h33Var.g != i) {
                    return;
                }
                final Bitmap bitmapK = k(str);
                h33Var.a.post(new Runnable() { // from class: f33
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.e(str2, i, bitmapK);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static h33 i() {
        return h;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0055: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:86), block:B:15:0x0055 */
    public static Bitmap k(String str) throws Throwable {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        BitmapRegionDecoder bitmapRegionDecoder;
        BitmapRegionDecoder bitmapRegionDecoder2 = null;
        if (!new File(str).isFile()) {
            return null;
        }
        try {
            try {
                bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(str, false);
                try {
                    int width = bitmapRegionDecoderNewInstance.getWidth();
                    int height = bitmapRegionDecoderNewInstance.getHeight();
                    int iMin = Math.min(width, height);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = xc.a(iMin, iMin, 96, 96);
                    Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(new Rect((width - iMin) / 2, (height - iMin) / 2, (width + iMin) / 2, (height + iMin) / 2), options);
                    if (bitmapDecodeRegion == null) {
                        bitmapRegionDecoderNewInstance.recycle();
                        return null;
                    }
                    Bitmap bitmapCreateScaledBitmap = bitmapDecodeRegion.getWidth() > 96 ? Bitmap.createScaledBitmap(bitmapDecodeRegion, 96, 96, true) : bitmapDecodeRegion;
                    if (bitmapCreateScaledBitmap != bitmapDecodeRegion) {
                        bitmapDecodeRegion.recycle();
                    }
                    bitmapRegionDecoderNewInstance.recycle();
                    return bitmapCreateScaledBitmap;
                } catch (IOException e) {
                    e = e;
                    he3.k(e, "Failed to load skin icon: %s", str);
                    if (bitmapRegionDecoderNewInstance != null) {
                        bitmapRegionDecoderNewInstance.recycle();
                    }
                    return null;
                } catch (OutOfMemoryError e2) {
                    e = e2;
                    he3.k(e, "Failed to load skin icon: %s", str);
                    if (bitmapRegionDecoderNewInstance != null) {
                        bitmapRegionDecoderNewInstance.recycle();
                    }
                    return null;
                } catch (RuntimeException e3) {
                    e = e3;
                    he3.k(e, "Failed to load skin icon: %s", str);
                    if (bitmapRegionDecoderNewInstance != null) {
                        bitmapRegionDecoderNewInstance.recycle();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bitmapRegionDecoder2 = bitmapRegionDecoder;
                if (bitmapRegionDecoder2 != null) {
                    bitmapRegionDecoder2.recycle();
                }
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            bitmapRegionDecoderNewInstance = null;
            he3.k(e, "Failed to load skin icon: %s", str);
            if (bitmapRegionDecoderNewInstance != null) {
                bitmapRegionDecoderNewInstance.recycle();
            }
            return null;
        } catch (OutOfMemoryError e5) {
            e = e5;
            bitmapRegionDecoderNewInstance = null;
            he3.k(e, "Failed to load skin icon: %s", str);
            if (bitmapRegionDecoderNewInstance != null) {
                bitmapRegionDecoderNewInstance.recycle();
            }
            return null;
        } catch (RuntimeException e6) {
            e = e6;
            bitmapRegionDecoderNewInstance = null;
            he3.k(e, "Failed to load skin icon: %s", str);
            if (bitmapRegionDecoderNewInstance != null) {
                bitmapRegionDecoderNewInstance.recycle();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            if (bitmapRegionDecoder2 != null) {
                bitmapRegionDecoder2.recycle();
            }
            throw th;
        }
    }

    public final synchronized void e(String str, int i, Bitmap bitmap) {
        if (this.g != i) {
            return;
        }
        List list = (List) this.d.remove(str);
        Bitmap bitmap2 = (Bitmap) this.c.d(str);
        if (bitmap2 != null) {
            bitmap = bitmap2;
        }
        if (bitmap == null) {
            this.e.add(str);
            return;
        }
        this.c.e(str, bitmap);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a33 a33Var = (a33) ((WeakReference) it.next()).get();
            if (a33Var != null) {
                a33Var.a(bitmap);
            }
        }
    }

    public Drawable f(String str, Drawable drawable) {
        return g(str, drawable, false);
    }

    public final Drawable g(final String str, Drawable drawable, boolean z) throws Throwable {
        synchronized (this) {
            String str2 = this.f;
            if (str2 != null && !str2.isEmpty() && str != null && str.startsWith("ic_") && !this.e.contains(str)) {
                Bitmap bitmap = (Bitmap) this.c.d(str);
                final String str3 = this.f + File.separator + str + ".png";
                final int i = this.g;
                if (bitmap == null && z) {
                    Bitmap bitmapK = k(str3);
                    synchronized (this) {
                        try {
                            if (this.g != i) {
                                return drawable;
                            }
                            Bitmap bitmap2 = (Bitmap) this.c.d(str);
                            if (bitmap2 != null) {
                                bitmapK = bitmap2;
                            }
                            if (bitmapK == null) {
                                return drawable;
                            }
                            this.c.e(str, bitmapK);
                            this.e.remove(str);
                            a33 a33Var = new a33(drawable);
                            a33Var.a(bitmapK);
                            return a33Var;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                a33 a33Var2 = new a33(drawable);
                if (bitmap != null) {
                    a33Var2.a(bitmap);
                    return a33Var2;
                }
                List arrayList = (List) this.d.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.d.put(str, arrayList);
                    this.b.execute(new Runnable() { // from class: d33
                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            h33.d(this.c, i, str3, str);
                        }
                    });
                }
                arrayList.add(new WeakReference(a33Var2));
                return a33Var2;
            }
            return drawable;
        }
    }

    public Drawable h(String str, Drawable drawable) {
        return g(str, drawable, true);
    }

    public synchronized String j() {
        return this.f;
    }

    public synchronized void l(String str) {
        if (TextUtils.equals(this.f, str)) {
            return;
        }
        this.f = str;
        this.g++;
        this.c.c();
        this.d.clear();
        this.e.clear();
    }
}
