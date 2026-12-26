package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class od3 {
    public static volatile Executor a;

    public static /* synthetic */ void a(Reference reference, Runnable runnable) {
        if (((TextView) reference.get()) == null || runnable == null) {
            return;
        }
        runnable.run();
    }

    public static /* synthetic */ void b(final Reference reference, String str, PrecomputedText.Params params, final Runnable runnable, final long j) {
        TextView textView = (TextView) reference.get();
        if (textView == null) {
            return;
        }
        final PrecomputedText precomputedTextCreate = PrecomputedText.create(str, params);
        textView.post(new Runnable() { // from class: md3
            @Override // java.lang.Runnable
            public final void run() {
                od3.c(reference, precomputedTextCreate, runnable, j);
            }
        });
    }

    public static /* synthetic */ void c(final Reference reference, PrecomputedText precomputedText, final Runnable runnable, long j) {
        TextView textView = (TextView) reference.get();
        if (textView == null) {
            return;
        }
        textView.setText(precomputedText);
        textView.postDelayed(new Runnable() { // from class: nd3
            @Override // java.lang.Runnable
            public final void run() {
                od3.a(reference, runnable);
            }
        }, j);
    }

    public static void d(TextView textView) {
        if (textView == null) {
            return;
        }
        Typeface typeface = textView.getTypeface();
        e(textView, typeface == null ? 0 : typeface.getStyle());
    }

    public static void e(TextView textView, int i) {
        if (textView == null) {
            return;
        }
        textView.setTypeface(i(), i);
    }

    public static void f(View view) {
        if ((view instanceof RecyclerView) || (view instanceof ListView) || (view instanceof pe3) || (view instanceof se3) || (view instanceof y11)) {
            return;
        }
        if (!(view instanceof ViewGroup)) {
            if (view instanceof TextView) {
                d((TextView) view);
                return;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof TextView) {
                d((TextView) childAt);
            }
            if (childAt instanceof ViewGroup) {
                f(childAt);
            }
        }
    }

    public static void g(TextView textView, final String str, final Runnable runnable) {
        if (textView == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || str == null || str.length() < 16384) {
            textView.setText(str);
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        textView.setText(str.substring(0, 16384));
        final PrecomputedText.Params textMetricsParams = textView.getTextMetricsParams();
        final WeakReference weakReference = new WeakReference(textView);
        final long jMin = Math.min(50, str.length() / 16384) * 10;
        j().execute(new Runnable() { // from class: ld3
            @Override // java.lang.Runnable
            public final void run() {
                od3.b(weakReference, str, textMetricsParams, runnable, jMin);
            }
        });
    }

    public static void h(EditText editText) {
        if (editText == null || Build.VERSION.SDK_INT < 35) {
            return;
        }
        editText.setLocalePreferredLineHeightForMinimumUsed(false);
    }

    public static Typeface i() {
        Typeface typefaceD1 = sg1.j().D1();
        return typefaceD1 == null ? Typeface.DEFAULT : typefaceD1;
    }

    public static Executor j() {
        if (a == null) {
            synchronized (od3.class) {
                try {
                    if (a == null) {
                        a = Executors.newFixedThreadPool(1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static void k(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setSingleLine();
        textView.setMaxLines(1);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
    }

    public static void l(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setTextColor(e00.a(textView.getContext(), fb2.m));
    }

    public static void m(TextView textView, int i) {
        textView.setTextSize(0, i);
    }
}
