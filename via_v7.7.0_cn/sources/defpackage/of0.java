package defpackage;

import android.content.Context;
import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class of0 implements ob1, pb1 {
    public final q92 a;
    public final Context b;
    public final q92 c;
    public final Set d;
    public final Executor e;

    public of0(final Context context, final String str, Set set, q92 q92Var, Executor executor) {
        this(new q92() { // from class: lf0
            @Override // defpackage.q92
            public final Object get() {
                return of0.c(context, str);
            }
        }, set, executor, q92Var, context);
    }

    public static /* synthetic */ String b(of0 of0Var) {
        String string;
        synchronized (of0Var) {
            try {
                wb1 wb1Var = (wb1) of0Var.a.get();
                List listC = wb1Var.c();
                wb1Var.b();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < listC.size(); i++) {
                    xb1 xb1Var = (xb1) listC.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", xb1Var.c());
                    jSONObject.put("dates", new JSONArray((Collection) xb1Var.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    public static /* synthetic */ wb1 c(Context context, String str) {
        return new wb1(context, str);
    }

    public static /* synthetic */ of0 d(ua2 ua2Var, c10 c10Var) {
        return new of0((Context) c10Var.a(Context.class), ((d31) c10Var.a(d31.class)).o(), c10Var.e(mb1.class), c10Var.c(xj3.class), (Executor) c10Var.h(ua2Var));
    }

    public static /* synthetic */ Void e(of0 of0Var) {
        synchronized (of0Var) {
            ((wb1) of0Var.a.get()).g(System.currentTimeMillis(), ((xj3) of0Var.c.get()).a());
        }
        return null;
    }

    public static u00 f() {
        final ua2 ua2VarA = ua2.a(ba.class, Executor.class);
        return u00.f(of0.class, ob1.class, pb1.class).b(ki0.j(Context.class)).b(ki0.j(d31.class)).b(ki0.l(mb1.class)).b(ki0.k(xj3.class)).b(ki0.i(ua2VarA)).e(new i10() { // from class: kf0
            @Override // defpackage.i10
            public final Object a(c10 c10Var) {
                return of0.d(ua2VarA, c10Var);
            }
        }).c();
    }

    @Override // defpackage.ob1
    public xb3 a() {
        return !xk3.a(this.b) ? dc3.e("") : dc3.c(this.e, new Callable() { // from class: mf0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return of0.b(this.c);
            }
        });
    }

    public xb3 g() {
        if (this.d.size() <= 0) {
            return dc3.e(null);
        }
        return !xk3.a(this.b) ? dc3.e(null) : dc3.c(this.e, new Callable() { // from class: nf0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return of0.e(this.c);
            }
        });
    }

    public of0(q92 q92Var, Set set, Executor executor, q92 q92Var2, Context context) {
        this.a = q92Var;
        this.d = set;
        this.e = executor;
        this.c = q92Var2;
        this.b = context;
    }
}
