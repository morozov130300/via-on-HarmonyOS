package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mz2 extends RecyclerView.d0 {
    public SparseArray u;

    public mz2(View view) {
        super(view);
        this.u = null;
    }

    public Context P() {
        return this.a.getContext();
    }

    public View Q(int i) {
        SparseArray sparseArray = this.u;
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            this.u = sparseArray;
        }
        View view = (View) sparseArray.get(i);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.a.findViewById(i);
        this.u.put(i, viewFindViewById);
        return viewFindViewById;
    }

    public mz2 R(int i, float f) {
        Q(i).setAlpha(f);
        return this;
    }

    public mz2 S(int i, int i2) {
        Q(i).setBackgroundColor(i2);
        return this;
    }

    public mz2 T(int i, int i2) {
        Q(i).setBackgroundResource(i2);
        return this;
    }

    public mz2 U(int i, boolean z) {
        ((Checkable) Q(i)).setChecked(z);
        return this;
    }

    public mz2 V(int i, CharSequence charSequence) {
        Q(i).setContentDescription(charSequence);
        return this;
    }

    public mz2 W(int i, Drawable drawable) {
        ((ImageView) Q(i)).setImageDrawable(drawable);
        return this;
    }

    public mz2 X(int i, int i2) {
        ((ImageView) Q(i)).setImageResource(i2);
        return this;
    }

    public mz2 Y(int i, CharSequence charSequence) {
        ((TextView) Q(i)).setText(charSequence);
        return this;
    }

    public mz2 Z(int i, boolean z) {
        Q(i).setVisibility(z ? 0 : 8);
        return this;
    }
}
