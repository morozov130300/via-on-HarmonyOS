package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import com.tuyafeng.support.dialog.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rj1 extends g5 {
    public final sj1 a = sj1.a();

    public static /* synthetic */ void L(rj1 rj1Var, JsResult jsResult, String str, boolean z, View view, a.d dVar) {
        rj1Var.getClass();
        jsResult.confirm();
        rj1Var.a.c(str, true, z && dVar.b);
    }

    public static /* synthetic */ void P(rj1 rj1Var, JsResult jsResult, String str, boolean z, View view, a.d dVar) {
        rj1Var.getClass();
        jsResult.confirm();
        rj1Var.a.c(str, false, z && dVar.b);
    }

    public static /* synthetic */ void R(rj1 rj1Var, JsResult jsResult, String str, boolean z, View view, a.d dVar) {
        rj1Var.getClass();
        jsResult.cancel();
        rj1Var.a.c(str, true, z && dVar.b);
    }

    public static /* synthetic */ void V(JsPromptResult jsPromptResult, View view, a.d dVar) {
        String[] strArr = dVar.c;
        String str = (strArr == null || strArr.length < 1) ? null : strArr[0];
        if (str == null) {
            str = "";
        }
        jsPromptResult.confirm(str);
    }

    @Override // defpackage.g5
    public boolean f(f5 f5Var, final Message message, final Message message2) {
        if (f5Var.isShown()) {
            a.m(f5Var.getContext()).k0(dc2.O5).O(dc2.Y1).v(true).w(false).b0(new DialogInterface.OnCancelListener() { // from class: dj1
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    message.sendToTarget();
                }
            }).d0(dc2.U8, new a.c() { // from class: ij1
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    message2.sendToTarget();
                }
            }).V(dc2.U0, new View.OnClickListener() { // from class: jj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    message.sendToTarget();
                }
            }).m0();
            return true;
        }
        message.sendToTarget();
        return true;
    }

    @Override // defpackage.g5
    public boolean j(f5 f5Var, String str, String str2, final JsResult jsResult) {
        if (!f5Var.isShown()) {
            jsResult.cancel();
            return true;
        }
        String strG = sj3.a.g(str);
        final String str3 = TextUtils.isEmpty(strG) ? "default" : strG;
        int iB = this.a.b(str3, false);
        if (iB == 2) {
            jsResult.cancel();
            return true;
        }
        final boolean z = iB == 1;
        Context context = f5Var.getContext();
        a aVarD0 = a.m(context).l0(TextUtils.isEmpty(strG) ? context.getString(dc2.P8) : context.getString(dc2.Z7, strG)).P(str2).v(true).w(false).b0(new DialogInterface.OnCancelListener() { // from class: nj1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                jsResult.cancel();
            }
        }).d0(dc2.U8, new a.c() { // from class: oj1
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                rj1.P(this.a, jsResult, str3, z, view, dVar);
            }
        });
        if (z) {
            aVarD0.z(dc2.v6, false);
        }
        aVarD0.m0();
        return true;
    }

    @Override // defpackage.g5
    public boolean k(f5 f5Var, String str, String str2, final JsResult jsResult) {
        if (f5Var.isShown()) {
            a.m(f5Var.getContext()).k0(dc2.i2).P(str2).v(true).w(false).b0(new DialogInterface.OnCancelListener() { // from class: fj1
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    jsResult.cancel();
                }
            }).d0(dc2.B7, new a.c() { // from class: gj1
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    jsResult.confirm();
                }
            }).V(dc2.Nd, new View.OnClickListener() { // from class: hj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    jsResult.cancel();
                }
            }).m0();
            return true;
        }
        jsResult.confirm();
        return true;
    }

    @Override // defpackage.g5
    public boolean l(f5 f5Var, String str, String str2, final JsResult jsResult) {
        if (!f5Var.isShown()) {
            jsResult.cancel();
            return true;
        }
        String strG = sj3.a.g(str);
        final String str3 = TextUtils.isEmpty(strG) ? "default" : strG;
        int iB = this.a.b(str3, true);
        if (iB == 2) {
            jsResult.cancel();
            return true;
        }
        final boolean z = iB == 1;
        Context context = f5Var.getContext();
        a aVarX = a.m(context).l0(TextUtils.isEmpty(strG) ? context.getString(dc2.P8) : context.getString(dc2.Z7, strG)).P(str2).v(true).w(false).b0(new DialogInterface.OnCancelListener() { // from class: pj1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                jsResult.cancel();
            }
        }).d0(dc2.U8, new a.c() { // from class: qj1
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                rj1.L(this.a, jsResult, str3, z, view, dVar);
            }
        }).X(dc2.U0, new a.c() { // from class: ej1
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                rj1.R(this.a, jsResult, str3, z, view, dVar);
            }
        });
        if (z) {
            aVarX.z(dc2.v6, false);
        }
        aVarX.m0();
        return true;
    }

    @Override // defpackage.g5
    public boolean m(f5 f5Var, String str, String str2, String str3, final JsPromptResult jsPromptResult) {
        if (!f5Var.isShown()) {
            jsPromptResult.cancel();
            return true;
        }
        if (str2 != null && str2.startsWith("BdboxApp:{\"obj\":\"")) {
            jsPromptResult.confirm("");
            return true;
        }
        String strG = sj3.a.g(str);
        Context context = f5Var.getContext();
        a aVarV = a.m(context).l0(TextUtils.isEmpty(strG) ? context.getString(dc2.P8) : context.getString(dc2.Z7, strG)).j(str3, str3, 1).v(true).w(false).b0(new DialogInterface.OnCancelListener() { // from class: kj1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                jsPromptResult.cancel();
            }
        }).d0(dc2.U8, new a.c() { // from class: lj1
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                rj1.V(jsPromptResult, view, dVar);
            }
        }).V(dc2.U0, new View.OnClickListener() { // from class: mj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jsPromptResult.cancel();
            }
        });
        if (str2 != null && !str2.isEmpty()) {
            aVarV.P(str2);
        }
        aVarV.m0();
        return true;
    }
}
