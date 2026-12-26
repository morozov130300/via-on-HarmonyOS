package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class sn3 {
    public static final int a = ub2.f1;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements View.OnTouchListener {
        public boolean a = false;
        public final /* synthetic */ EditText b;
        public final /* synthetic */ boolean c;

        public b(EditText editText, boolean z) {
            this.b = editText;
            this.c = z;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            boolean z = true;
            if (action == 0) {
                boolean z2 = this.b.getText().length() > 0;
                this.a = z2;
                if (z2) {
                    z = this.c ? false : false;
                    this.a = z;
                }
            } else if (action == 1 && this.a) {
                this.b.setText("");
            }
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements View.OnTouchListener {
        public boolean a = false;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ EditText c;

        public c(boolean z, EditText editText) {
            this.b = z;
            this.c = editText;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            boolean z = true;
            if (action == 0) {
                z = this.b ? false : false;
                this.a = z;
            } else if (action == 1 && this.a) {
                nm3.O(this.c, ub2.D1, null);
            }
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements Runnable {
        public final /* synthetic */ View c;
        public final /* synthetic */ int e;
        public final /* synthetic */ View m;

        public d(View view, int i, View view2) {
            this.c = view;
            this.e = i;
            this.m = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect();
            this.c.getHitRect(rect);
            int i = rect.left;
            int i2 = this.e;
            rect.left = i - i2;
            rect.top -= i2;
            rect.right += i2;
            rect.bottom += i2;
            this.m.setTouchDelegate(new TouchDelegate(rect, this.c));
        }
    }

    public static boolean A(Context context) {
        int i = context.getResources().getConfiguration().screenLayout & 15;
        return (i == 3 || i == 4) && n(context) >= 7.0d;
    }

    public static void B(ImageView imageView, int i) {
        Drawable drawable;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        imageView.setImageDrawable(drawableMutate);
    }

    public static int C(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return (((int) (((i & 255) * f) + ((i2 & 255) * f2))) & 255) | (-16777216) | ((((int) ((((i >> 16) & 255) * f) + (((i2 >> 16) & 255) * f2))) & 255) << 16) | ((((int) ((((i >> 8) & 255) * f) + (((i2 >> 8) & 255) * f2))) & 255) << 8);
    }

    public static int D(int i) {
        int i2 = (i >> 24) & 255;
        return (i & 16777215) | (((i2 < 255 ? i2 + 1 : i2 - 1) & 255) << 24);
    }

    public static int E(Context context, float f) {
        if (f == 0.0f) {
            return 0;
        }
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void F(ViewPager2 viewPager2) {
        try {
            Field declaredField = ViewPager2.class.getDeclaredField("t");
            declaredField.setAccessible(true);
            RecyclerView recyclerView = (RecyclerView) declaredField.get(viewPager2);
            Field declaredField2 = RecyclerView.class.getDeclaredField("h0");
            declaredField2.setAccessible(true);
            declaredField2.set(recyclerView, Integer.valueOf(((Integer) declaredField2.get(recyclerView)).intValue() * 4));
        } catch (Exception unused) {
        }
    }

    public static void G(View view) {
        if (view != null && view.isAttachedToWindow() && view.isShown()) {
            view.requestFocus();
            view.performAccessibilityAction(64, null);
        }
    }

    public static void H(RecyclerView recyclerView) {
        I(recyclerView, 0);
    }

    public static void I(RecyclerView recyclerView, final int i) {
        if (recyclerView == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(recyclerView);
        recyclerView.post(new Runnable() { // from class: on3
            @Override // java.lang.Runnable
            public final void run() {
                sn3.b(weakReference, i);
            }
        });
    }

    public static void J(View view) {
        if (view == null) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) i(view, RecyclerView.class);
        if (recyclerView != null) {
            recyclerView.y1(0);
            return;
        }
        ScrollView scrollView = (ScrollView) i(view, ScrollView.class);
        if (scrollView != null) {
            scrollView.smoothScrollTo(0, 0);
        }
    }

    public static void K(View view, Drawable drawable) {
        if (view == null) {
            return;
        }
        nm3.a0(view, drawable);
    }

    public static void L(EditText editText, Drawable drawable) {
        if (editText == null || drawable == null) {
            return;
        }
        Context context = editText.getContext();
        drawable.setBounds(0, 0, f(context, 18.0f), f(context, 18.0f));
        boolean zB = so1.b(context);
        editText.addTextChangedListener(new a(editText, zB, drawable));
        editText.setOnTouchListener(new b(editText, zB));
    }

    public static void M(EditText editText, Drawable drawable, boolean z) {
        Drawable[] compoundDrawables = editText.getCompoundDrawables();
        if (z) {
            editText.setCompoundDrawables(drawable, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        } else {
            editText.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], drawable, compoundDrawables[3]);
        }
    }

    public static void N(EditText editText) {
        if (editText == null) {
            return;
        }
        Context context = editText.getContext();
        Drawable drawableA = i33.a(context, mb2.h0);
        Drawable drawableA2 = i33.a(context, mb2.g0);
        int iF = f(context, 22.0f);
        drawableA.setBounds(0, 0, iF, iF);
        drawableA2.setBounds(0, 0, iF, iF);
        int iA = e00.a(context, fb2.j);
        bo0.b(drawableA, iA);
        bo0.b(drawableA2, iA);
        boolean zB = so1.b(context);
        V(editText, drawableA, drawableA2, zB);
        editText.setOnTouchListener(new c(zB, editText));
    }

    public static void O(int i, ImageView... imageViewArr) {
        for (ImageView imageView : imageViewArr) {
            if (imageView != null) {
                imageView.setColorFilter(i);
            }
        }
    }

    public static void P(View view, int i, int i2) {
        if (view == null) {
            return;
        }
        view.setPadding(i, i2, i, i2);
    }

    public static void Q(View view, int i, int i2, int i3, int i4) {
        if (view == null) {
            return;
        }
        nm3.f0(view, i, i2, i3, i4);
    }

    public static void R(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 29) {
            view.setHorizontalScrollbarThumbDrawable(drawable);
            view.setVerticalScrollbarThumbDrawable(drawable);
            return;
        }
        try {
            Field declaredField = View.class.getDeclaredField("mScrollCache");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(view);
            Field declaredField2 = obj.getClass().getDeclaredField("scrollBar");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Method declaredMethod = obj2.getClass().getDeclaredMethod("setVerticalThumbDrawable", Drawable.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(obj2, drawable);
            Method declaredMethod2 = obj2.getClass().getDeclaredMethod("setHorizontalThumbDrawable", Drawable.class);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(obj2, drawable);
        } catch (Exception unused) {
        }
    }

    public static void S(RecyclerView recyclerView, final int i) {
        if (recyclerView == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(recyclerView);
        recyclerView.post(new Runnable() { // from class: pn3
            @Override // java.lang.Runnable
            public final void run() {
                sn3.a(weakReference, i);
            }
        });
    }

    public static void T(View view) {
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, f(view.getContext(), 24.0f), 0.0f);
            objectAnimatorOfFloat.setRepeatCount(2);
            objectAnimatorOfFloat.setRepeatMode(1);
            objectAnimatorOfFloat.setDuration(280L);
            objectAnimatorOfFloat.setInterpolator(xd3.c());
            objectAnimatorOfFloat.start();
        }
    }

    public static int U(Context context, float f) {
        if (f == 0.0f) {
            return 0;
        }
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static void V(final EditText editText, final Drawable drawable, final Drawable drawable2, final boolean z) {
        final boolean z2 = (editText.getInputType() & 4080) == 144;
        M(editText, z2 ? drawable : drawable2, z);
        String string = editText.getContext().getString(z2 ? dc2.k6 : dc2.ad);
        nm3.U(editText, new d1.a(ub2.D1, string), string, new g1() { // from class: rn3
            @Override // defpackage.g1
            public final boolean a(View view, g1.a aVar) {
                return sn3.c(editText, z2, drawable, drawable2, z, view, aVar);
            }
        });
    }

    public static View W(Fragment fragment, View view, boolean z) {
        Context contextF = fragment.F();
        view.setBackgroundResource(t(contextF));
        if (!z) {
            return view;
        }
        r73 r73Var = new r73(contextF);
        r73Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r73Var.setId(a);
        r73Var.o(fragment, view);
        r73Var.setEdgeSize(-2);
        r73Var.setScrollThresholdSize(f(contextF, 200.0f));
        return r73Var;
    }

    public static /* synthetic */ void a(final WeakReference weakReference, final int i) {
        RecyclerView recyclerView = (RecyclerView) weakReference.get();
        if (recyclerView == null) {
            return;
        }
        RecyclerView.o layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).B2(i, 20);
        } else {
            recyclerView.q1(i);
        }
        recyclerView.post(new Runnable() { // from class: qn3
            @Override // java.lang.Runnable
            public final void run() {
                sn3.d(weakReference, i);
            }
        });
    }

    public static /* synthetic */ void b(WeakReference weakReference, int i) {
        RecyclerView recyclerView = (RecyclerView) weakReference.get();
        if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
            return;
        }
        RecyclerView.d0 d0VarC0 = recyclerView.c0(i);
        View view = d0VarC0 != null ? d0VarC0.a : null;
        if (view != null) {
            G(view);
        } else {
            recyclerView.m(new e(weakReference, i));
        }
    }

    public static /* synthetic */ boolean c(EditText editText, boolean z, Drawable drawable, Drawable drawable2, boolean z2, View view, g1.a aVar) {
        int selectionStart = editText.getSelectionStart();
        int selectionEnd = editText.getSelectionEnd();
        editText.setInputType((z ? 128 : 144) | (editText.getInputType() & (-4081)));
        if (selectionStart >= 0 && selectionEnd >= 0) {
            editText.setSelection(selectionStart, selectionEnd);
        }
        V(editText, drawable, drawable2, z2);
        return true;
    }

    public static /* synthetic */ void d(WeakReference weakReference, int i) {
        RecyclerView.d0 d0VarC0;
        RecyclerView recyclerView = (RecyclerView) weakReference.get();
        if (recyclerView == null || (d0VarC0 = recyclerView.c0(i)) == null) {
            return;
        }
        T(d0VarC0.a);
    }

    public static int f(Context context, float f) {
        if (f == 0.0f) {
            return 0;
        }
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void g(View view, int i) {
        if (view == null || view.getParent() == null) {
            return;
        }
        View view2 = (View) view.getParent();
        view2.post(new d(view, i, view2));
    }

    public static void h(View view, boolean z) {
        if (view != null) {
            if (z || view.getVisibility() != 0) {
                view.setAlpha(0.0f);
                view.setVisibility(0);
                nm3.c(view).a(1.0f).e(xd3.c()).d(250L).f();
            }
        }
    }

    public static Object i(View view, Class cls) {
        if (view == null) {
            return null;
        }
        if (cls.isInstance(view)) {
            return cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Object objI = i(viewGroup.getChildAt(i), cls);
                if (objI != null) {
                    return objI;
                }
            }
        }
        return null;
    }

    public static int j() {
        return nm3.j();
    }

    public static Activity k(Context context) {
        if (context != null && (context instanceof ContextWrapper)) {
            return context instanceof Activity ? (Activity) context : k(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static int l(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public static int m(Context context) {
        Display defaultDisplay = ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point.y;
    }

    public static double n(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Point point = new Point();
        ((Activity) context).getWindowManager().getDefaultDisplay().getRealSize(point);
        return Math.sqrt(Math.pow(point.x / displayMetrics.xdpi, 2.0d) + Math.pow(point.y / displayMetrics.ydpi, 2.0d));
    }

    public static int o(Context context) {
        Display defaultDisplay = ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point.x;
    }

    public static int p(Context context) {
        WindowManager windowManager;
        if (Build.VERSION.SDK_INT >= 30 && (windowManager = (WindowManager) context.getSystemService(WindowManager.class)) != null) {
            return windowManager.getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.systemBars()).bottom;
        }
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : f(context, 25.0f);
    }

    public static int q(Context context) {
        if ((((Activity) context).getWindow().getAttributes().flags & 1024) == 1024) {
            return 0;
        }
        return p(context);
    }

    public static r73 r(Fragment fragment) {
        View viewX0;
        if (fragment == null || (viewX0 = fragment.X0()) == null) {
            return null;
        }
        View viewFindViewById = viewX0.findViewById(a);
        if (viewFindViewById instanceof r73) {
            return (r73) viewFindViewById;
        }
        return null;
    }

    public static Window s(Context context) {
        Activity activityK;
        if (context == null || (activityK = k(context)) == null) {
            return null;
        }
        return activityK.getWindow();
    }

    public static int t(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.windowBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static int u(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int v(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static boolean w(ViewGroup viewGroup, int i) {
        int i2;
        if (viewGroup == null) {
            return false;
        }
        View viewFindFocus = viewGroup.findFocus();
        if (viewFindFocus == null) {
            viewGroup.requestFocus();
            return true;
        }
        if (i == 21 || i == 22) {
            if (viewFindFocus instanceof EditText) {
                return false;
            }
            i2 = i == 21 ? 17 : 66;
        } else {
            if (i != 19 && i != 20) {
                return false;
            }
            i2 = i == 19 ? 33 : 130;
        }
        View viewFocusSearch = viewFindFocus.focusSearch(i2);
        if (viewFocusSearch == null) {
            return false;
        }
        viewFocusSearch.requestFocus();
        return true;
    }

    public static void x(View view, boolean z) {
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, f(view.getContext(), 10.0f) * (z ? 1 : -1), 0.0f);
            objectAnimatorOfFloat.setDuration(280L);
            objectAnimatorOfFloat.start();
        }
    }

    public static boolean y(int i) {
        return ((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d) >= 192.0d;
    }

    public static boolean z(RecyclerView recyclerView) {
        RecyclerView.l itemAnimator;
        return (recyclerView == null || (itemAnimator = recyclerView.getItemAnimator()) == null || !itemAnimator.p()) ? false : true;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements RecyclerView.q {
        public final /* synthetic */ WeakReference a;
        public final /* synthetic */ int b;

        public e(WeakReference weakReference, int i) {
            this.a = weakReference;
            this.b = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void d(View view) {
            RecyclerView recyclerView = (RecyclerView) this.a.get();
            if (recyclerView == null) {
                return;
            }
            if (recyclerView.k0(view).m() == this.b || recyclerView.getChildCount() == 1) {
                recyclerView.f1(this);
                sn3.G(view);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void b(View view) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements TextWatcher {
        public final /* synthetic */ EditText c;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ Drawable m;

        public a(EditText editText, boolean z, Drawable drawable) {
            this.c = editText;
            this.e = z;
            this.m = drawable;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Drawable[] compoundDrawables = this.c.getCompoundDrawables();
            boolean z = editable.length() <= 0;
            boolean z2 = this.e;
            if (z2) {
                if ((compoundDrawables[0] == null) == z) {
                    return;
                }
            } else {
                if ((compoundDrawables[2] == null) == z) {
                    return;
                }
            }
            sn3.M(this.c, z ? null : this.m, z2);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
