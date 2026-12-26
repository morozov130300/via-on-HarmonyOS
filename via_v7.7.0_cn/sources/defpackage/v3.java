package defpackage;

import com.tuyafeng.wormhole.AndroidBookmarkHtml;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v3 implements lj {
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final String e;

    public v3(File file, File file2, File file3, File file4) {
        file.getClass();
        file2.getClass();
        file3.getClass();
        file4.getClass();
        this.a = file;
        this.b = file2;
        this.c = file3;
        this.d = file4;
        this.e = file.getPath() + ".lock";
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Exception] */
    public static void k(Object obj, ScheduledExecutorService scheduledExecutorService, Ref$ObjectRef ref$ObjectRef, w61 w61Var) {
        synchronized (obj) {
            if (!scheduledExecutorService.isShutdown() && ref$ObjectRef.element == 0) {
                try {
                    w61Var.invoke();
                } catch (Exception e) {
                    ref$ObjectRef.element = e;
                }
            }
            uh3 uh3Var = uh3.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static uh3 l(Object obj, Ref$ObjectRef ref$ObjectRef, w61 w61Var) {
        synchronized (obj) {
            Exception exc = (Exception) ref$ObjectRef.element;
            if (exc != null) {
                throw exc;
            }
            w61Var.invoke();
        }
        return uh3.a;
    }

    @Override // defpackage.lj
    public void a(String str) {
        str.getClass();
        String path = this.a.getPath();
        path.getClass();
        w3.f(path, str);
    }

    @Override // defpackage.lj
    public void b(ki kiVar) throws IllegalAccessException, IOException, InvocationTargetException {
        kiVar.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(this.c);
        try {
            AndroidBookmarkHtml.a.d(fileOutputStream, kiVar);
            vy.a(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vy.a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.lj
    public String c() {
        if (this.a.exists()) {
            return w11.c(this.a, null, 1, null);
        }
        return null;
    }

    @Override // defpackage.lj
    public void d(String str) {
        str.getClass();
        new File(str).delete();
    }

    @Override // defpackage.lj
    public String e() {
        return this.d.getPath();
    }

    @Override // defpackage.lj
    public String f() {
        return this.b.getPath();
    }

    @Override // defpackage.lj
    public Object g(long j, final w61 w61Var, final w61 w61Var2, y61 y61Var) {
        w61Var.getClass();
        w61Var2.getClass();
        y61Var.getClass();
        final ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        final Object obj = new Object();
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        try {
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: t3
                @Override // java.lang.Runnable
                public final void run() {
                    v3.k(obj, scheduledExecutorServiceNewSingleThreadScheduledExecutor, ref$ObjectRef, w61Var);
                }
            }, j, j, TimeUnit.MILLISECONDS);
            Object objInvoke = y61Var.invoke(new w61() { // from class: u3
                @Override // defpackage.w61
                public final Object invoke() {
                    return v3.l(obj, ref$ObjectRef, w61Var2);
                }
            });
            synchronized (obj) {
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
                uh3 uh3Var = uh3.a;
            }
            return objInvoke;
        } catch (Throwable th) {
            synchronized (obj) {
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
                uh3 uh3Var2 = uh3.a;
                throw th;
            }
        }
    }

    @Override // defpackage.lj
    public String h() {
        return this.e;
    }

    @Override // defpackage.lj
    public String i() {
        return this.c.getPath();
    }

    @Override // defpackage.lj
    public ki j() throws IllegalAccessException, IOException, InvocationTargetException {
        FileInputStream fileInputStream = new FileInputStream(this.b);
        try {
            ki kiVarB = AndroidBookmarkHtml.a.b(fileInputStream);
            vy.a(fileInputStream, null);
            return kiVarB;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vy.a(fileInputStream, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.lj
    public String readLock() {
        return w11.c(this.d, null, 1, null);
    }
}
