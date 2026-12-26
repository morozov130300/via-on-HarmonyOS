package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rr2 extends HorizontalScrollView {
    public EditText c;

    public rr2(Context context) {
        super(context);
        a();
    }

    public final void a() {
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setFillViewport(true);
        ce3.g(this);
        EditText editText = new EditText(getContext());
        this.c = editText;
        editText.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        od3.k(this.c);
        ce3.o(this.c);
        this.c.setBackgroundColor(0);
        this.c.setPadding(0, 0, 0, 0);
        od3.h(this.c);
        addView(this.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public EditText getEditText() {
        return this.c;
    }
}
