package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c61 extends RecyclerView.d0 {
    public c61(FrameLayout frameLayout) {
        super(frameLayout);
    }

    public static c61 P(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(nm3.j());
        frameLayout.setSaveEnabled(false);
        return new c61(frameLayout);
    }

    public FrameLayout Q() {
        return (FrameLayout) this.a;
    }
}
