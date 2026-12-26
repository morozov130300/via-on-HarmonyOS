package defpackage;

import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ic3 {
    public final WeakReference a;

    public ic3(Layout layout) {
        this.a = new WeakReference(layout);
    }

    public static void a(Spannable spannable, Layout layout) {
        ic3[] ic3VarArr = (ic3[]) spannable.getSpans(0, spannable.length(), ic3.class);
        if (ic3VarArr != null) {
            for (ic3 ic3Var : ic3VarArr) {
                spannable.removeSpan(ic3Var);
            }
        }
        spannable.setSpan(new ic3(layout), 0, spannable.length(), 18);
    }

    public static Layout c(Spanned spanned) {
        ic3[] ic3VarArr = (ic3[]) spanned.getSpans(0, spanned.length(), ic3.class);
        if (ic3VarArr == null || ic3VarArr.length <= 0) {
            return null;
        }
        return ic3VarArr[0].b();
    }

    public Layout b() {
        return (Layout) this.a.get();
    }
}
