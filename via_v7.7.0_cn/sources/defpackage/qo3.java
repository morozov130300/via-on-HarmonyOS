package defpackage;

import com.tuyafeng.wormhole.SyncMode;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qo3 {
    public final jo3 a;
    public final cj b;
    public final i01 c;
    public final ix2 d;

    public qo3(jo3 jo3Var, cj cjVar, i01 i01Var, ix2 ix2Var) {
        this.a = jo3Var;
        this.b = cjVar;
        this.c = i01Var;
        this.d = ix2Var;
    }

    public o83 a(SyncMode syncMode, po3 po3Var) {
        SyncMode syncMode2;
        po3 po3Var2;
        synchronized (qo3.class) {
            try {
                try {
                    mo3 mo3Var = mo3.a;
                    yn3 yn3VarC = this.a.c();
                    String strD = this.a.d();
                    jo3 jo3Var = this.a;
                    cj cjVar = this.b;
                    syncMode2 = syncMode;
                    po3Var2 = po3Var;
                    try {
                        po3 po3VarI = mo3Var.i(yn3VarC, strD, syncMode2, po3Var2, jo3Var, cjVar == null ? null : new oj(cjVar, jo3Var), this.c, this.d);
                        this.a.f(po3VarI.i());
                        return new o83(this, po3VarI, syncMode2, po3Var2 != null);
                    } catch (IOException e) {
                        e = e;
                        return new o83(e, syncMode2, po3Var2 != null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                syncMode2 = syncMode;
                po3Var2 = po3Var;
            }
        }
    }
}
