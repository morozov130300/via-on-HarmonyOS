package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ed3 extends og1 {
    public final TextView c;

    public ed3(TextView textView) {
        this.c = textView;
    }

    @Override // defpackage.og1
    public void T(ex1 ex1Var) {
        a aVar = new a(this.c, ex1Var);
        ex1Var.onSubscribe(aVar);
        this.c.addTextChangedListener(aVar);
    }

    @Override // defpackage.og1
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public CharSequence S() {
        return this.c.getText();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends gq1 implements TextWatcher {
        public final TextView e;
        public final ex1 m;

        public a(TextView textView, ex1 ex1Var) {
            this.e = textView;
            this.m = ex1Var;
        }

        @Override // defpackage.gq1
        public void a() {
            this.e.removeTextChangedListener(this);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (isDisposed()) {
                return;
            }
            this.m.onNext(charSequence);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
