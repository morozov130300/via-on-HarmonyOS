package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zl1 extends cy0 {
    public final TextView q;
    public final Context r;
    public final String s;
    public final Rect t;

    public zl1(TextView textView, Context context, String str) {
        super(textView);
        this.t = new Rect();
        this.q = textView;
        this.r = context;
        this.s = str;
    }

    @Override // defpackage.cy0
    public void B(int i, d1 d1Var) {
        String str = this.s;
        if (str != null) {
            d1Var.k0(str);
        }
        ClickableSpan clickableSpanK = K(i);
        if (clickableSpanK != null) {
            d1Var.X(L(clickableSpanK).toString());
        } else {
            he3.d("LinkSpan is null for offset: %s", Integer.valueOf(i));
            d1Var.X(this.q.getText());
        }
        d1Var.Z(true);
        d1Var.U(true);
        J(clickableSpanK, this.t);
        if (this.t.isEmpty()) {
            he3.d("LinkSpan bounds is empty for: %s", Integer.valueOf(i));
            this.t.set(0, 0, 1, 1);
        }
        d1Var.R(this.t);
        d1Var.a(16);
    }

    public final Rect J(ClickableSpan clickableSpan, Rect rect) {
        Layout layout;
        CharSequence text = this.q.getText();
        rect.setEmpty();
        if ((text instanceof Spanned) && (layout = this.q.getLayout()) != null) {
            Spanned spanned = (Spanned) text;
            int spanStart = spanned.getSpanStart(clickableSpan);
            int spanEnd = spanned.getSpanEnd(clickableSpan);
            float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
            float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
            int lineForOffset = layout.getLineForOffset(spanStart);
            int lineForOffset2 = layout.getLineForOffset(spanEnd);
            layout.getLineBounds(lineForOffset, rect);
            if (lineForOffset2 == lineForOffset) {
                rect.left = (int) Math.min(primaryHorizontal, primaryHorizontal2);
                rect.right = (int) Math.max(primaryHorizontal, primaryHorizontal2);
                return rect;
            }
            if (layout.getParagraphDirection(lineForOffset) == -1) {
                rect.right = (int) primaryHorizontal;
            } else {
                rect.left = (int) primaryHorizontal;
            }
            rect.offset(this.q.getTotalPaddingLeft(), this.q.getTotalPaddingTop());
        }
        return rect;
    }

    public final ClickableSpan K(int i) {
        CharSequence text = this.q.getText();
        if (!(text instanceof Spanned)) {
            return null;
        }
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(i, i, ClickableSpan.class);
        if (clickableSpanArr.length == 1) {
            return clickableSpanArr[0];
        }
        return null;
    }

    public final CharSequence L(ClickableSpan clickableSpan) {
        CharSequence text = this.q.getText();
        if (!(text instanceof Spanned)) {
            return text;
        }
        Spanned spanned = (Spanned) text;
        return spanned.subSequence(spanned.getSpanStart(clickableSpan), spanned.getSpanEnd(clickableSpan));
    }

    @Override // defpackage.cy0
    public void u(List list) {
        CharSequence text = this.q.getText();
        if (text instanceof Spanned) {
            Spanned spanned = (Spanned) text;
            for (ClickableSpan clickableSpan : (ClickableSpan[]) spanned.getSpans(0, text.length(), ClickableSpan.class)) {
                list.add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
            }
        }
    }

    @Override // defpackage.cy0
    public boolean x(int i, int i2, Bundle bundle) {
        if (i2 == 16) {
            ClickableSpan clickableSpanK = K(i);
            if (clickableSpanK != null) {
                clickableSpanK.onClick(this.q);
                return true;
            }
            he3.d("LinkSpan is null for offset: %s", Integer.valueOf(i));
        }
        return false;
    }

    @Override // defpackage.cy0
    public void z(int i, AccessibilityEvent accessibilityEvent) {
        ClickableSpan clickableSpanK = K(i);
        if (clickableSpanK == null) {
            he3.d("LinkSpan is null for offset: %s", Integer.valueOf(i));
            accessibilityEvent.setContentDescription(this.q.getText().toString());
        } else {
            accessibilityEvent.setContentDescription(L(clickableSpanK).toString() + "link.");
        }
    }
}
