package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.text.format.DateFormat;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.wormhole.BookmarkSyncConflict;
import com.tuyafeng.wormhole.SyncMode;
import java.util.Date;
import java.util.concurrent.Callable;
import mark.via.syncing.manager.SyncingManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sf {
    public a a;

    public static /* synthetic */ void a(z73 z73Var, SyncingManager syncingManager, final o83 o83Var, boolean z, final SyncMode syncMode) {
        if (z73Var == syncingManager.a()) {
            syncingManager.h(new Callable() { // from class: rf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return o83Var.k(syncMode);
                }
            }, z);
        }
    }

    public static /* synthetic */ void c(sf sfVar, ql1 ql1Var, Lifecycle.Event event) {
        a aVar;
        sfVar.getClass();
        if (event != Lifecycle.Event.ON_DESTROY || (aVar = sfVar.a) == null) {
            return;
        }
        aVar.p();
    }

    public static /* synthetic */ void f(sf sfVar, ql1 ql1Var, d dVar, DialogInterface dialogInterface) {
        sfVar.getClass();
        ql1Var.e0().c(dVar);
        sfVar.a = null;
    }

    public boolean g(Context context, final ql1 ql1Var, final SyncingManager syncingManager, final o83 o83Var, final boolean z) {
        String string;
        if (o83Var.j()) {
            if (o83Var.f().isEmpty()) {
                ab2.p(context, dc2.O0, mb2.C1);
            } else {
                ab2.m(context, context.getString(o83Var.h()), o83Var.g(context));
            }
            return true;
        }
        BookmarkSyncConflict bookmarkSyncConflictC = o83Var.c();
        if (bookmarkSyncConflictC == null) {
            return false;
        }
        if (h()) {
            return true;
        }
        final z73 z73VarA = syncingManager.a();
        Date date = new Date(bookmarkSyncConflictC.getModifiedMillis());
        if (bookmarkSyncConflictC.getModifiedMillis() > 0) {
            string = DateFormat.getDateFormat(context).format(date) + " " + DateFormat.getTimeFormat(context).format(date);
        } else {
            string = context.getString(dc2.kf);
        }
        StringBuilder sb = new StringBuilder(context.getString(dc2.F0, string));
        String strG = o83Var.g(context);
        if (!strG.isEmpty()) {
            sb.append("\n\n");
            sb.append(strG);
        }
        final d dVar = new d() { // from class: mf
            @Override // androidx.lifecycle.d
            public final void b(ql1 ql1Var2, Lifecycle.Event event) {
                sf.c(this.c, ql1Var2, event);
            }
        };
        final m20 m20Var = new m20() { // from class: nf
            @Override // defpackage.m20
            public final void accept(Object obj) {
                sf.a(z73VarA, syncingManager, o83Var, z, (SyncMode) obj);
            }
        };
        this.a = a.m(context).k0(dc2.H0).P(sb.toString()).Z(dc2.U0, null).V(dc2.J0, new View.OnClickListener() { // from class: of
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m20Var.accept(SyncMode.PULL);
            }
        }).d0(dc2.K0, new a.c() { // from class: pf
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar2) {
                m20Var.accept(SyncMode.PUSH);
            }
        }).c0(new DialogInterface.OnDismissListener() { // from class: qf
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                sf.f(this.c, ql1Var, dVar, dialogInterface);
            }
        });
        ql1Var.e0().a(dVar);
        this.a.m0();
        return true;
    }

    public boolean h() {
        a aVar = this.a;
        return aVar != null && aVar.t();
    }
}
