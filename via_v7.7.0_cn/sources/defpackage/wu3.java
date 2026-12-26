package defpackage;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wu3 extends h94 {
    public final /* synthetic */ qb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu3(qb qbVar, Looper looper) {
        super(looper);
        this.a = qbVar;
    }

    public static final void a(Message message) {
        gx3 gx3Var = (gx3) message.obj;
        gx3Var.b();
        gx3Var.e();
    }

    public static final boolean b(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.a.C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !this.a.f()) || message.what == 5)) && !this.a.w()) {
            a(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            this.a.z = new ConnectionResult(message.arg2);
            if (qb.U(this.a)) {
                qb qbVar = this.a;
                if (!qbVar.A) {
                    qbVar.V(3, null);
                    return;
                }
            }
            qb qbVar2 = this.a;
            ConnectionResult connectionResult = qbVar2.z != null ? qbVar2.z : new ConnectionResult(8);
            this.a.p.a(connectionResult);
            this.a.y(connectionResult);
            return;
        }
        if (i2 == 5) {
            qb qbVar3 = this.a;
            ConnectionResult connectionResult2 = qbVar3.z != null ? qbVar3.z : new ConnectionResult(8);
            this.a.p.a(connectionResult2);
            this.a.y(connectionResult2);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.a.p.a(connectionResult3);
            this.a.y(connectionResult3);
            return;
        }
        if (i2 == 6) {
            this.a.V(5, null);
            qb qbVar4 = this.a;
            if (qbVar4.u != null) {
                qbVar4.u.a(message.arg2);
            }
            this.a.z(message.arg2);
            qb.T(this.a, 5, 1, null);
            return;
        }
        if (i2 == 2 && !this.a.v()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((gx3) message.obj).c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
