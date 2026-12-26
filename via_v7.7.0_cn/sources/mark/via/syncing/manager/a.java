package mark.via.syncing.manager;

import android.content.Context;
import com.tuyafeng.wormhole.SyncData;
import com.tuyafeng.wormhole.SyncMode;
import defpackage.ao3;
import defpackage.he3;
import defpackage.i01;
import defpackage.iw1;
import defpackage.j4;
import defpackage.jo3;
import defpackage.jx2;
import defpackage.kb3;
import defpackage.kc;
import defpackage.l20;
import defpackage.mc;
import defpackage.mo3;
import defpackage.nn1;
import defpackage.nw2;
import defpackage.nz2;
import defpackage.o83;
import defpackage.qo3;
import defpackage.sg1;
import defpackage.t11;
import defpackage.tk2;
import defpackage.z73;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import mark.via.syncing.manager.a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a implements SyncingManager {
    public final Context a;
    public final i01 b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public z73 g;
    public jo3 h;
    public qo3 i;
    public final nn1 j;
    public final kc k = kc.U(Boolean.FALSE);
    public o83 l;
    public o83 m;
    public long n;

    public a(Context context, String str, String str2, String str3, String str4, i01 i01Var) {
        this.b = i01Var;
        this.a = context;
        this.j = new nn1(context, "webdav");
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        o();
    }

    public static /* synthetic */ void i(a aVar, boolean z, o83 o83Var) {
        aVar.getClass();
        if (o83Var.b()) {
            aVar.j.putLong("lastSuccess", System.currentTimeMillis());
        }
        if (z) {
            aVar.m = o83Var;
        } else {
            aVar.l = o83Var;
        }
        aVar.k.onNext(Boolean.FALSE);
    }

    public static /* synthetic */ void l(a aVar, Throwable th) {
        aVar.getClass();
        he3.j(th);
        aVar.k.onNext(Boolean.FALSE);
    }

    @Override // mark.via.syncing.manager.SyncingManager
    public z73 a() {
        return this.g;
    }

    @Override // mark.via.syncing.manager.SyncingManager
    public iw1 b() {
        return this.k.z();
    }

    @Override // mark.via.syncing.manager.SyncingManager
    public void c(SyncingManager.Mode mode) {
        final SyncMode syncMode;
        o83 o83Var;
        if (g() || this.i == null) {
            return;
        }
        boolean z = mode == SyncingManager.Mode.AUTO;
        if (z) {
            mo3 mo3Var = mo3.a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.j.getLong("lastSuccess", 0L);
            o83 o83Var2 = this.m;
            if (!mo3Var.d(jCurrentTimeMillis, j, (o83Var2 != null && o83Var2.l()) || ((o83Var = this.l) != null && o83Var.i()))) {
                return;
            }
        }
        if (mode == SyncingManager.Mode.PULL) {
            syncMode = SyncMode.PULL;
        } else {
            syncMode = mode == SyncingManager.Mode.PUSH ? SyncMode.PUSH : SyncMode.SYNC;
        }
        m(z, new Callable() { // from class: ch0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.i.a(syncMode, null);
            }
        });
    }

    @Override // mark.via.syncing.manager.SyncingManager
    public void d(z73 z73Var) {
        z73 z73Var2;
        if (g()) {
            return;
        }
        this.m = null;
        this.l = null;
        if (this.h != null && (z73Var2 = this.g) != null && (z73Var == null || !z73Var2.d().equals(z73Var.d()))) {
            this.h.g();
            this.j.putLong("lastSuccess", 0L);
        }
        p(z73Var);
        n(z73Var);
    }

    @Override // mark.via.syncing.manager.SyncingManager
    public o83 e(boolean z) {
        o83 o83Var = z ? this.m : this.l;
        if (z) {
            this.m = null;
            return o83Var;
        }
        this.l = null;
        return o83Var;
    }

    @Override // mark.via.syncing.manager.SyncingManager
    public long f() {
        if (g()) {
            return this.n;
        }
        long jMax = 0;
        if (this.i == null) {
            return 0L;
        }
        int iB = this.g.b();
        for (SyncData syncData : SyncData.values()) {
            if ((o83.e(syncData) & iB) != 0) {
                jMax = Math.max(jMax, this.h.e(this.h.d() + syncData.getFileName()));
            }
        }
        return jMax;
    }

    @Override // mark.via.syncing.manager.SyncingManager
    public boolean g() {
        return Boolean.TRUE.equals(this.k.V());
    }

    @Override // mark.via.syncing.manager.SyncingManager
    public void h(Callable callable, boolean z) {
        if (g()) {
            return;
        }
        this.l = null;
        m(z, callable);
    }

    public final void m(final boolean z, Callable callable) {
        this.n = f();
        if (!z) {
            this.l = null;
        }
        this.m = null;
        this.k.onNext(Boolean.TRUE);
        nz2 nz2VarR = nz2.k(callable).r(tk2.c());
        if (!z) {
            nz2VarR = nz2VarR.w(nz2.s(500L, TimeUnit.MILLISECONDS, j4.b()), new mc() { // from class: dh0
                @Override // defpackage.mc
                public final Object apply(Object obj, Object obj2) {
                    return a.k((o83) obj, (Long) obj2);
                }
            });
        }
        nz2VarR.n(j4.b()).a(new l20() { // from class: eh0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                a.i(this.c, z, (o83) obj);
            }
        }, new l20() { // from class: fh0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                a.l(this.c, (Throwable) obj);
            }
        });
    }

    public final void n(z73 z73Var) {
        String str = this.e;
        if (str == null || str.isEmpty()) {
            return;
        }
        File file = new File(this.e);
        if (z73Var == null) {
            t11.f(file);
            return;
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            try {
                bufferedWriter.write(z73Var.j(this.c, this.d).toString());
                bufferedWriter.newLine();
                bufferedWriter.flush();
                bufferedWriter.close();
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            he3.j(e);
        }
    }

    public final void o() {
        String next;
        JSONObject jSONObjectOptJSONObject;
        String str = this.e;
        if (str != null && !str.isEmpty()) {
            File file = new File(this.e);
            if (file.isFile()) {
                this.g = null;
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (!line.isEmpty()) {
                                try {
                                    JSONObject jSONObject = new JSONObject(line);
                                    if (jSONObject.has("id")) {
                                        this.g = z73.a(jSONObject, this.c, this.d);
                                    } else {
                                        Iterator<String> itKeys = jSONObject.keys();
                                        if (itKeys.hasNext() && (jSONObjectOptJSONObject = jSONObject.optJSONObject((next = itKeys.next()))) != null) {
                                            this.g = new z73(next, 16, 1, ao3.b(jSONObjectOptJSONObject, this.c, this.d));
                                        }
                                    }
                                } catch (JSONException e) {
                                    he3.j(e);
                                }
                                if (this.g != null) {
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    bufferedReader.close();
                } catch (IOException e2) {
                    he3.j(e2);
                }
                p(this.g);
                return;
            }
        }
        this.g = null;
        p(null);
    }

    public final void p(z73 z73Var) {
        this.g = z73Var;
        this.i = null;
        this.h = null;
        if (z73Var == null) {
            return;
        }
        this.h = new jo3((ao3) z73Var.e(), this.f);
        int iB = z73Var.b();
        if (iB == 0) {
            return;
        }
        this.i = new qo3(this.h, (iB & 16) == 0 ? null : sg1.d(), (iB & 64) == 0 ? null : this.b, (iB & 32) != 0 ? new jx2(new nw2(this.a, sg1.j(), sg1.f(), sg1.c(), kb3.c().b(), sg1.k())) : null);
    }

    public static /* synthetic */ o83 k(o83 o83Var, Long l) {
        return o83Var;
    }
}
