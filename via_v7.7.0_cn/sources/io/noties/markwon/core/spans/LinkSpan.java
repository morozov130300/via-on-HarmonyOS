package io.noties.markwon.core.spans;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import defpackage.cm1;
import defpackage.zq1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class LinkSpan extends URLSpan {
    public final zq1 c;
    public final String e;
    public final cm1 m;

    public LinkSpan(zq1 zq1Var, String str, cm1 cm1Var) {
        super(str);
        this.c = zq1Var;
        this.e = str;
        this.m = cm1Var;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        this.m.a(view, this.e);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.c.f(textPaint);
    }
}
