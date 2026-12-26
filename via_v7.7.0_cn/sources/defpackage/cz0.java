package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.LruCache;
import android.view.View;
import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cz0 {
    public static final cz0 d = new cz0();
    public int c;
    public final LruCache b = new LruCache(512);
    public final LruCache a = new a(Math.max(2048, ((int) (Runtime.getRuntime().maxMemory() / 1024)) / 64));

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends LruCache {
        public a(int i) {
            super(i);
        }

        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, Bitmap bitmap) {
            if (bitmap.isRecycled()) {
                return 0;
            }
            return Math.max(1, bitmap.getByteCount() / 1024);
        }
    }

    public static void d(final View view, String str, Bitmap bitmap, Drawable drawable) {
        g(view);
        if (bitmap != null || str == null) {
            dz0.g(view, bitmap, drawable);
            return;
        }
        final cz0 cz0VarI = i();
        final String strA = dz0.a(str);
        Bitmap bitmapF = cz0VarI.f(strA);
        dz0.g(view, bitmapF, drawable);
        if (bitmapF != null || strA.isEmpty() || cz0VarI.k(strA)) {
            return;
        }
        final Context applicationContext = view.getContext().getApplicationContext();
        view.setTag(ub2.G, pr1.i(new Callable() { // from class: zy0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.l(applicationContext, strA);
            }
        }).o(tk2.d()).l(j4.b()).d(new h1() { // from class: az0
            @Override // defpackage.h1
            public final void run() {
                view.setTag(ub2.G, null);
            }
        }).a(new l20() { // from class: bz0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                dz0.g(view, (Bitmap) obj, null);
            }
        }, new qx2()));
    }

    public static void e(View view, String str, Drawable drawable) {
        d(view, str, null, drawable);
    }

    public static void g(View view) {
        wj0 wj0Var = (wj0) view.getTag(ub2.G);
        if (wj0Var != null) {
            wj0Var.dispose();
        }
    }

    public static cz0 i() {
        return d;
    }

    public final Bitmap f(String str) {
        Bitmap bitmap = (Bitmap) this.a.get(str);
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        return bitmap;
    }

    public synchronized void h() {
        this.c++;
        this.a.evictAll();
        this.b.evictAll();
    }

    public synchronized void j(String str) {
        this.c++;
        String strA = dz0.a(str);
        this.a.remove(strA);
        this.b.remove(strA);
    }

    public final boolean k(String str) {
        Long l = (Long) this.b.get(str);
        return l != null && SystemClock.elapsedRealtime() < l.longValue();
    }

    public final Bitmap l(Context context, String str) {
        synchronized (this) {
            Bitmap bitmapF = f(str);
            if (bitmapF == null && !k(str)) {
                int i = this.c;
                String strC = dz0.c(context, str);
                if (strC == null) {
                    return null;
                }
                boolean zExists = new File(strC).exists();
                int iF = sn3.f(context, 24.0f);
                Bitmap bitmapC = zExists ? xc.c(strC, iF, iF) : null;
                synchronized (this) {
                    try {
                        if (i == this.c) {
                            if (bitmapC != null) {
                                this.a.put(str, bitmapC);
                            } else if (!zExists && str.length() <= 255) {
                                this.b.put(str, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return bitmapC;
            }
            return bitmapF;
        }
    }
}
