package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ab2 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public final /* synthetic */ Context c;
        public final /* synthetic */ int e;
        public final /* synthetic */ String m;
        public final /* synthetic */ String n;
        public final /* synthetic */ View.OnClickListener o;
        public final /* synthetic */ q61.c p;

        public a(Context context, int i, String str, String str2, View.OnClickListener onClickListener, q61.c cVar) {
            this.c = context;
            this.e = i;
            this.m = str;
            this.n = str2;
            this.o = onClickListener;
            this.p = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            new q61.b(s20.a(this.c)).h(this.e).k(this.m).d(this.n).e(this.o).f(null).g(this.p).a().q();
        }
    }

    public static void a(Context context, String str) {
        e(context, str, false, context.getString(dc2.E2), mb2.J);
    }

    public static void b(Context context, String str, int i) {
        c(context, str, context.getString(i));
    }

    public static void c(Context context, String str, String str2) {
        d(context, str, false, str2);
    }

    public static void d(Context context, String str, boolean z, String str2) {
        e(context, str, z, str2, mb2.K);
    }

    public static void e(Context context, String str, boolean z, String str2, int i) {
        if (str == null) {
            return;
        }
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        ClipData clipDataNewPlainText = ClipData.newPlainText(null, str);
        if (Build.VERSION.SDK_INT >= 33 && z) {
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
            clipDataNewPlainText.getDescription().setExtras(persistableBundle);
        }
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        }
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        s(context, str2, i);
    }

    public static String f(Context context) {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            return (clipboardManager == null || !clipboardManager.hasPrimaryClip() || clipboardManager.getPrimaryClip().getItemAt(0).getText() == null) ? "" : clipboardManager.getPrimaryClip().getItemAt(0).getText().toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static void g(Context context, int i, int i2, com.tuyafeng.support.dialog.a.c cVar) {
        h(context, context.getString(i), context.getString(i2), cVar, null);
    }

    public static void h(Context context, String str, String str2, com.tuyafeng.support.dialog.a.c cVar, View.OnClickListener onClickListener) {
        com.tuyafeng.support.dialog.a.m(context).l0(str).P(str2).d0(dc2.U8, cVar).V(dc2.U0, onClickListener).m0();
    }

    public static void i(EditText editText) {
        j(editText, false);
    }

    public static void j(EditText editText, boolean z) {
        if (editText == null) {
            return;
        }
        Context context = editText.getContext();
        s(s20.a(context), context.getString(dc2.j7, editText.getHint()), mb2.r2);
        if (z) {
            sn3.T(editText);
        }
    }

    public static void k(Context context, int i, int i2) {
        m(context, context.getString(i), context.getString(i2));
    }

    public static void l(Context context, int i, String str) {
        m(context, context.getString(i), str);
    }

    public static void m(Context context, String str, String str2) {
        n(context, str, str2, null);
    }

    public static void n(Context context, String str, String str2, com.tuyafeng.support.dialog.a.c cVar) {
        com.tuyafeng.support.dialog.a.m(context).l0(str).P(str2).d0(dc2.U8, cVar).m0();
    }

    public static void o(Context context, int i) {
        p(context, i, 0);
    }

    public static void p(Context context, int i, int i2) {
        s(context, context.getString(i), i2);
    }

    public static void q(Context context, int i, int i2, int i3, View.OnClickListener onClickListener) {
        t(context, context.getString(i), i2, i3, onClickListener);
    }

    public static void r(Context context, String str) {
        v(context, str, null, null, null);
    }

    public static void s(Context context, String str, int i) {
        u(context, str, i, null, null, null);
    }

    public static void t(Context context, String str, int i, int i2, View.OnClickListener onClickListener) {
        u(context, str, i, context.getString(i2), onClickListener, null);
    }

    public static void u(Context context, String str, int i, String str2, View.OnClickListener onClickListener, q61.c cVar) {
        s20.a(context).runOnUiThread(new a(context, i, str, str2, onClickListener, cVar));
    }

    public static void v(Context context, String str, String str2, View.OnClickListener onClickListener, q61.c cVar) {
        u(context, str, 0, str2, onClickListener, cVar);
    }
}
