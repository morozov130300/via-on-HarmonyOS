package defpackage;

import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hd3 {
    public static TextView a(Spanned spanned) {
        hd3[] hd3VarArr = (hd3[]) spanned.getSpans(0, spanned.length(), hd3.class);
        if (hd3VarArr == null || hd3VarArr.length <= 0) {
            return null;
        }
        hd3 hd3Var = hd3VarArr[0];
        throw null;
    }
}
