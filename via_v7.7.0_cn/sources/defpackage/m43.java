package defpackage;

import android.content.Context;
import android.net.http.SslError;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class m43 extends g5 {
    public final r82 a;
    public final n43 b = n43.c();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends ClickableSpan {
        public final /* synthetic */ Context c;
        public final /* synthetic */ CharSequence e;

        public a(Context context, CharSequence charSequence) {
            this.c = context;
            this.e = charSequence;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup instanceof ScrollView) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                layoutParams.height = Math.max(view.getMeasuredHeight(), (sn3.l(this.c) * 2) / 5);
                viewGroup.setLayoutParams(layoutParams);
            }
            if (view instanceof TextView) {
                ((TextView) view).setText(this.e);
            }
        }
    }

    public m43(r82 r82Var) {
        this.a = r82Var;
    }

    public static /* synthetic */ void J(m43 m43Var, String str, SslError sslError, SslErrorHandler sslErrorHandler, View view, com.tuyafeng.support.dialog.a.d dVar) {
        m43Var.getClass();
        if (dVar.b) {
            m43Var.b.e(str, 2);
        }
        List listF = m43Var.b.f(str, sslError);
        if (listF == null) {
            sslErrorHandler.cancel();
            return;
        }
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            ((SslErrorHandler) it.next()).cancel();
        }
    }

    public static /* synthetic */ void K(m43 m43Var, String str, SslError sslError, SslErrorHandler sslErrorHandler, View view, com.tuyafeng.support.dialog.a.d dVar) {
        m43Var.getClass();
        if (dVar.b) {
            m43Var.b.e(str, 1);
        }
        List listF = m43Var.b.f(str, sslError);
        if (listF == null) {
            sslErrorHandler.proceed();
            return;
        }
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            ((SslErrorHandler) it.next()).proceed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    public final int L(SslError sslError) {
        boolean zHasError = sslError.hasError(3);
        ?? r0 = zHasError;
        if (sslError.hasError(4)) {
            r0 = (zHasError ? 1 : 0) | 2;
        }
        ?? r1 = r0;
        if (sslError.hasError(1)) {
            r1 = (r0 == true ? 1 : 0) | 4;
        }
        ?? r2 = r1;
        if (sslError.hasError(2)) {
            r2 = (r1 == true ? 1 : 0) | 8;
        }
        ?? r3 = r2;
        if (sslError.hasError(0)) {
            r3 = (r2 == true ? 1 : 0) | 16;
        }
        return sslError.hasError(5) ? r3 | 32 : r3;
    }

    public final List M(Context context, SslError sslError) {
        ArrayList arrayList = new ArrayList();
        if (sslError.hasError(3)) {
            arrayList.add(context.getString(dc2.Kd));
        }
        if (sslError.hasError(4)) {
            arrayList.add(context.getString(dc2.Fd));
        }
        if (sslError.hasError(1)) {
            arrayList.add(context.getString(dc2.Hd));
        }
        if (sslError.hasError(2)) {
            arrayList.add(context.getString(dc2.Gd));
        }
        if (sslError.hasError(0)) {
            arrayList.add(context.getString(dc2.Jd));
        }
        if (sslError.hasError(5)) {
            arrayList.add(context.getString(dc2.Id));
        }
        return arrayList;
    }

    @Override // defpackage.g5
    public boolean x(f5 f5Var, final SslErrorHandler sslErrorHandler, final SslError sslError) {
        int iZ2 = this.a.z2();
        if (iZ2 != 0) {
            int iL = L(sslError);
            if ((iZ2 & iL) == iL) {
                sslErrorHandler.proceed();
                return true;
            }
        }
        Context context = f5Var.getContext();
        String url = sslError.getUrl();
        String url2 = f5Var.getUrl();
        sj3 sj3Var = sj3.a;
        String strG = sj3Var.g(url);
        String strG2 = sj3Var.g(url2);
        final String str = TextUtils.isEmpty(strG) ? strG2 : strG;
        int iD = this.b.d(str);
        if (iD == 1) {
            sslErrorHandler.proceed();
            return true;
        }
        if (iD == 2) {
            sslErrorHandler.cancel();
            return true;
        }
        if (!strG.isEmpty() && !strG2.isEmpty() && !strG.equals(strG2) && sslError.getPrimaryError() != 3) {
            sslErrorHandler.cancel();
            return true;
        }
        if (this.b.g(str, sslError, sslErrorHandler)) {
            return true;
        }
        List<String> listM = M(context, sslError);
        StringBuilder sb = new StringBuilder();
        for (String str2 : listM) {
            sb.append("- ");
            sb.append(str2);
            sb.append('\n');
        }
        String string = sb.toString();
        String string2 = context.getString(dc2.c2, TextUtils.isEmpty(str) ? context.getString(dc2.ve).toLowerCase(Locale.ROOT) : str, string);
        com.tuyafeng.support.dialog.a aVarX = com.tuyafeng.support.dialog.a.m(context).k0(dc2.hg).z(dc2.Ld, false).v(false).w(false).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: k43
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                m43.K(this.a, str, sslError, sslErrorHandler, view, dVar);
            }
        }).X(dc2.U0, new com.tuyafeng.support.dialog.a.c() { // from class: l43
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                m43.J(this.a, str, sslError, sslErrorHandler, view, dVar);
            }
        });
        if (sslError.getCertificate() != null) {
            CharSequence charSequenceT = uu.t(context, sslError.getCertificate());
            SpannableString spannableString = new SpannableString(string2);
            a aVar = new a(context, charSequenceT);
            int iIndexOf = string2.indexOf(string);
            int length = string.length() + iIndexOf;
            spannableString.setSpan(aVar, iIndexOf, length, 33);
            spannableString.setSpan(new ForegroundColorSpan(xd3.m(context)), iIndexOf, length, 33);
            aVarX.P(spannableString);
        } else {
            aVarX.P(string2);
        }
        aVarX.m0();
        return true;
    }
}
