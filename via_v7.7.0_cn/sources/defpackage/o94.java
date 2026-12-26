package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.internal.measurement.c0;
import com.google.android.gms.internal.measurement.zzii;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class o94 {
    public static volatile e94 g;
    public final c94 a;
    public final String b;
    public final Object c;
    public volatile int d = -1;
    public volatile Object e;
    public static final Object f = new Object();
    public static final AtomicReference h = new AtomicReference();
    public static final s94 i = new s94(s84.a);
    public static final AtomicInteger j = new AtomicInteger();

    public /* synthetic */ o94(c94 c94Var, String str, Object obj, boolean z, m94 m94Var) {
        if (c94Var.a == null) {
            py1.a("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.a = c94Var;
        this.b = str;
        this.c = obj;
    }

    public static void c() {
        j.incrementAndGet();
    }

    public static void d(final Context context) {
        if (g != null || context == null) {
            return;
        }
        Object obj = f;
        synchronized (obj) {
            try {
                if (g == null) {
                    synchronized (obj) {
                        try {
                            e94 e94Var = g;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (e94Var == null || e94Var.a() != context) {
                                r74.e();
                                q94.c();
                                g84.e();
                                g = new l74(context, c0.a(new ha4() { // from class: q84
                                    @Override // defpackage.ha4
                                    public final Object zza() {
                                        Context context2 = context;
                                        Object obj2 = o94.f;
                                        return j84.a(context2);
                                    }
                                }));
                                j.incrementAndGet();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract Object a(Object obj);

    /* JADX WARN: Code duplicated, block: B:14:0x003e A[PHI: r2
  0x003e: PHI (r2v1 com.google.android.gms.internal.measurement.zzii) = (r2v0 com.google.android.gms.internal.measurement.zzii), (r2v5 com.google.android.gms.internal.measurement.zzii) binds: [B:8:0x0016, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x0028, B:17:0x0043, B:19:0x0049, B:21:0x0053, B:25:0x0074, B:27:0x007c, B:30:0x0084, B:32:0x008a, B:36:0x009c, B:38:0x00a2, B:35:0x009a, B:40:0x00a8, B:42:0x00ac, B:45:0x00b4, B:46:0x00b7, B:47:0x00bb, B:23:0x0068, B:48:0x00c0, B:49:0x00c5, B:50:0x00c6), top: B:56:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x0028, B:17:0x0043, B:19:0x0049, B:21:0x0053, B:25:0x0074, B:27:0x007c, B:30:0x0084, B:32:0x008a, B:36:0x009c, B:38:0x00a2, B:35:0x009a, B:40:0x00a8, B:42:0x00ac, B:45:0x00b4, B:46:0x00b7, B:47:0x00bb, B:23:0x0068, B:48:0x00c0, B:49:0x00c5, B:50:0x00c6), top: B:56:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x0028, B:17:0x0043, B:19:0x0049, B:21:0x0053, B:25:0x0074, B:27:0x007c, B:30:0x0084, B:32:0x008a, B:36:0x009c, B:38:0x00a2, B:35:0x009a, B:40:0x00a8, B:42:0x00ac, B:45:0x00b4, B:46:0x00b7, B:47:0x00bb, B:23:0x0068, B:48:0x00c0, B:49:0x00c5, B:50:0x00c6), top: B:56:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x0028, B:17:0x0043, B:19:0x0049, B:21:0x0053, B:25:0x0074, B:27:0x007c, B:30:0x0084, B:32:0x008a, B:36:0x009c, B:38:0x00a2, B:35:0x009a, B:40:0x00a8, B:42:0x00ac, B:45:0x00b4, B:46:0x00b7, B:47:0x00bb, B:23:0x0068, B:48:0x00c0, B:49:0x00c5, B:50:0x00c6), top: B:56:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x0028, B:17:0x0043, B:19:0x0049, B:21:0x0053, B:25:0x0074, B:27:0x007c, B:30:0x0084, B:32:0x008a, B:36:0x009c, B:38:0x00a2, B:35:0x009a, B:40:0x00a8, B:42:0x00ac, B:45:0x00b4, B:46:0x00b7, B:47:0x00bb, B:23:0x0068, B:48:0x00c0, B:49:0x00c5, B:50:0x00c6), top: B:56:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x0028, B:17:0x0043, B:19:0x0049, B:21:0x0053, B:25:0x0074, B:27:0x007c, B:30:0x0084, B:32:0x008a, B:36:0x009c, B:38:0x00a2, B:35:0x009a, B:40:0x00a8, B:42:0x00ac, B:45:0x00b4, B:46:0x00b7, B:47:0x00bb, B:23:0x0068, B:48:0x00c0, B:49:0x00c5, B:50:0x00c6), top: B:56:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x0028, B:17:0x0043, B:19:0x0049, B:21:0x0053, B:25:0x0074, B:27:0x007c, B:30:0x0084, B:32:0x008a, B:36:0x009c, B:38:0x00a2, B:35:0x009a, B:40:0x00a8, B:42:0x00ac, B:45:0x00b4, B:46:0x00b7, B:47:0x00bb, B:23:0x0068, B:48:0x00c0, B:49:0x00c5, B:50:0x00c6), top: B:56:0x000b }] */
    public final Object b() {
        String strA;
        r74 r74VarB;
        Object objA;
        String str;
        String strC;
        Object objA2;
        int i2 = j.get();
        if (this.d < i2) {
            synchronized (this) {
                try {
                    if (this.d < i2) {
                        e94 e94Var = g;
                        zzii zziiVarZzc = zzii.zzc();
                        Object objA3 = null;
                        if (e94Var != null) {
                            zziiVarZzc = (zzii) e94Var.b().zza();
                            if (zziiVarZzc.zzb()) {
                                u74 u74Var = (u74) zziiVarZzc.zza();
                                c94 c94Var = this.a;
                                strA = u74Var.a(c94Var.a, null, c94Var.c, this.b);
                            } else {
                                strA = null;
                            }
                        } else {
                            strA = null;
                        }
                        if (e94Var == null) {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                        Uri uri = this.a.a;
                        if (uri != null) {
                            if (l84.a(e94Var.a(), uri)) {
                                r74VarB = r74.b(e94Var.a().getContentResolver(), this.a.a, new Runnable() { // from class: o84
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        o94.c();
                                    }
                                });
                            }
                            if (r74VarB != null || (objA2 = r74VarB.a(this.b)) == null) {
                                objA = null;
                            } else {
                                objA = a(objA2);
                            }
                            if (objA == null) {
                                if (!this.a.d) {
                                    g84 g84VarB = g84.b(e94Var.a());
                                    if (this.a.d) {
                                        str = null;
                                    } else {
                                        str = this.b;
                                    }
                                    strC = g84VarB.a(str);
                                    if (strC != null) {
                                        objA3 = a(strC);
                                    }
                                }
                                if (objA3 == null) {
                                    objA = this.c;
                                } else {
                                    objA = objA3;
                                }
                            }
                            if (zziiVarZzc.zzb()) {
                                if (strA == null) {
                                    objA = this.c;
                                } else {
                                    objA = a(strA);
                                }
                            }
                            this.e = objA;
                            this.d = i2;
                        } else {
                            q94.b(e94Var.a(), null, new Runnable() { // from class: o84
                                @Override // java.lang.Runnable
                                public final void run() {
                                    o94.c();
                                }
                            });
                        }
                        r74VarB = null;
                        if (r74VarB != null) {
                            objA = null;
                        } else {
                            objA = null;
                        }
                        if (objA == null) {
                            if (!this.a.d) {
                                g84 g84VarB2 = g84.b(e94Var.a());
                                if (this.a.d) {
                                    str = null;
                                } else {
                                    str = this.b;
                                }
                                strC = g84VarB2.a(str);
                                if (strC != null) {
                                    objA3 = a(strC);
                                }
                            }
                            if (objA3 == null) {
                                objA = this.c;
                            } else {
                                objA = objA3;
                            }
                        }
                        if (zziiVarZzc.zzb()) {
                            if (strA == null) {
                                objA = this.c;
                            } else {
                                objA = a(strA);
                            }
                        }
                        this.e = objA;
                        this.d = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.e;
    }
}
