package defpackage;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class f70 extends gc3 {
    @Override // defpackage.hc3
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void x(TextView textView, e70 e70Var, int i) {
        if ("default".equals(e70Var.a().d())) {
            textView.setText(dc2.Z0);
        } else {
            textView.setText(e70Var.a().e());
        }
        textView.setSelected(e70Var.b());
    }
}
