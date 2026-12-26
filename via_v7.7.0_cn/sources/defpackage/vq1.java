package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vq1 extends sq1 {
    public final TextView.BufferType a;
    public final p22 b;
    public final br1 c;
    public final uq1 d;
    public final List e;
    public final boolean f;

    public vq1(TextView.BufferType bufferType, sq1.b bVar, p22 p22Var, br1 br1Var, uq1 uq1Var, List list, boolean z) {
        this.a = bufferType;
        this.b = p22Var;
        this.c = br1Var;
        this.d = uq1Var;
        this.e = list;
        this.f = z;
    }

    @Override // defpackage.sq1
    public Spanned b(String str) {
        Spanned spannedD = d(c(str));
        return (TextUtils.isEmpty(spannedD) && this.f && !TextUtils.isEmpty(str)) ? new SpannableStringBuilder(str) : spannedD;
    }

    public qu1 c(String str) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            str = ((wq1) it.next()).c(str);
        }
        return this.b.b(str);
    }

    public Spanned d(qu1 qu1Var) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((wq1) it.next()).e(qu1Var);
        }
        ar1 ar1VarA = this.c.a();
        qu1Var.a(ar1VarA);
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            ((wq1) it2.next()).f(qu1Var, ar1VarA);
        }
        return ar1VarA.builder().m();
    }
}
