package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ce3 {
    public static void a(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        recyclerView.k(new w23(s20.b(recyclerView.getContext(), ib2.e)));
    }

    public static TextView b(Context context) {
        TextView textView = new TextView(context);
        textView.setTextColor(e00.a(context, fb2.n));
        textView.setTextSize(0, xd3.y(context));
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        textView.setGravity(17);
        sn3.P(textView, 0, sn3.f(context, 20.0f));
        textView.setId(-1);
        f(textView);
        return textView;
    }

    public static StateListDrawable c(Context context, boolean z, int i, int i2) {
        float[] fArr;
        LayerDrawable layerDrawable;
        int iM = xd3.m(context);
        int iF = sn3.f(context, i - 6);
        int iF2 = sn3.f(context, i - 5);
        int iF3 = sn3.f(context, 999.0f);
        if (z) {
            float f = iF3;
            fArr = new float[]{0.0f, 0.0f, f, f, f, f, 0.0f, 0.0f};
        } else {
            float f2 = iF3;
            fArr = new float[]{f2, f2, 0.0f, 0.0f, 0.0f, 0.0f, f2, f2};
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setColor(iM);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadii(fArr);
        gradientDrawable2.setColor(i2);
        LayerDrawable layerDrawable2 = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
        LayerDrawable layerDrawable3 = new LayerDrawable(new GradientDrawable[]{gradientDrawable2});
        if (z) {
            layerDrawable2.setLayerInset(0, 0, 0, iF, 0);
            layerDrawable = layerDrawable3;
            layerDrawable.setLayerInset(0, 0, 0, iF2, 0);
        } else {
            layerDrawable2.setLayerInset(0, iF, 0, 0, 0);
            layerDrawable = layerDrawable3;
            layerDrawable.setLayerInset(0, iF2, 0, 0, 0);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, layerDrawable2);
        stateListDrawable.addState(new int[0], layerDrawable);
        return stateListDrawable;
    }

    public static void d(RecyclerView recyclerView) {
        RecyclerView.o layoutManager = recyclerView.getLayoutManager();
        if (recyclerView.getAdapter() == null || layoutManager == null) {
            return;
        }
        Parcelable parcelableE1 = layoutManager.e1();
        recyclerView.F1(recyclerView.getAdapter(), true);
        recyclerView.getRecycledViewPool().b();
        layoutManager.d1(parcelableE1);
    }

    public static void e(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        recyclerView.setOverScrollMode(1);
        recyclerView.setEdgeEffectFactory(new ck2());
    }

    public static void f(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setText("¯\\_(ツ)_/¯");
        textView.setContentDescription(textView.getContext().getString(dc2.i4));
    }

    public static void g(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof RecyclerView) {
            view.setOverScrollMode(1);
        } else {
            view.setOverScrollMode(Build.VERSION.SDK_INT < 32 ? 2 : 1);
        }
    }

    public static void h(SeekBar seekBar) {
        if (seekBar == null) {
            return;
        }
        seekBar.setProgressDrawable(xd3.r(seekBar.getContext()));
        seekBar.setThumb(xd3.B(seekBar.getContext()));
    }

    public static void i(View view) {
        j(view, -2139062144);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(View view, int i) {
        if (view != 0 && (view instanceof wy0.c)) {
            wy0 fastScrollDelegate = ((wy0.c) view).getFastScrollDelegate();
            fastScrollDelegate.u(true);
            fastScrollDelegate.v(24, 64);
            boolean zB = so1.b(view.getContext());
            fastScrollDelegate.s(zB);
            fastScrollDelegate.w(sn3.f(view.getContext(), 4.0f));
            fastScrollDelegate.t(c(view.getContext(), zB, 24, i));
        }
    }

    public static void k(EditText editText) {
        if (editText == null || editText.getContext() == null) {
            return;
        }
        od3.l(editText);
        Context context = editText.getContext();
        editText.setHintTextColor(xd3.v(context));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.textColorHighlight, R.attr.textSelectHandleLeft, R.attr.textSelectHandleRight, R.attr.textSelectHandle, R.attr.textCursorDrawable}, R.attr.editTextStyle, 0);
        try {
            editText.setHighlightColor(typedArrayObtainStyledAttributes.getColor(0, editText.getHighlightColor()));
            if (Build.VERSION.SDK_INT >= 29) {
                if (typedArrayObtainStyledAttributes.hasValue(1)) {
                    editText.setTextSelectHandleLeft(typedArrayObtainStyledAttributes.getDrawable(1));
                }
                if (typedArrayObtainStyledAttributes.hasValue(2)) {
                    editText.setTextSelectHandleRight(typedArrayObtainStyledAttributes.getDrawable(2));
                }
                if (typedArrayObtainStyledAttributes.hasValue(3)) {
                    editText.setTextSelectHandle(typedArrayObtainStyledAttributes.getDrawable(3));
                }
                if (typedArrayObtainStyledAttributes.hasValue(4)) {
                    editText.setTextCursorDrawable(typedArrayObtainStyledAttributes.getDrawable(4));
                }
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static void l(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? 1.0f : 0.5f);
    }

    public static void m(ImageView imageView, int i) {
        if (imageView == null) {
            return;
        }
        imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public static void n(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        m(imageView, e00.a(imageView.getContext(), fb2.j));
    }

    public static void o(TextView textView) {
        p(textView, true);
    }

    public static void p(TextView textView, boolean z) {
        if (textView == null || textView.getContext() == null) {
            return;
        }
        if (z) {
            textView.setTextDirection(5);
        } else {
            textView.setTextDirection(3);
        }
    }

    public static void q(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setEllipsize(null);
        textView.setSingleLine(true);
        textView.setFadingEdgeLength(sn3.f(textView.getContext(), 24.0f));
        textView.setHorizontalFadingEdgeEnabled(true);
    }

    public static void r(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setHorizontalFadingEdgeEnabled(false);
    }
}
