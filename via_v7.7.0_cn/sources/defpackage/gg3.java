package defpackage;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tuyafeng.support.dialog.DialogItemViewDelegate;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gg3 extends ob {
    public static final oy1 M0 = new oy1.b().d(5, TimeUnit.SECONDS).c();
    public JSONObject E0;
    public JSONArray F0;
    public int G0;
    public String H0;
    public boolean I0;
    public boolean J0;
    public ViewPager2 K0;
    public qv2 L0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends RecyclerView.y {
        public final int a;
        public float b;
        public float c;
        public final /* synthetic */ Context d;

        public a(Context context) {
            this.d = context;
            this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
            } else if (motionEvent.getActionMasked() == 2) {
                float fAbs = Math.abs(motionEvent.getX() - this.b);
                if (fAbs > this.a && fAbs > Math.abs(motionEvent.getY() - this.c)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends uy1 {
        public c(boolean z) {
            super(z);
        }

        @Override // defpackage.uy1
        public void d() {
            gg3.this.K0.j(0, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends ViewPager2.i {
        public final /* synthetic */ uy1 a;

        public d(uy1 uy1Var) {
            this.a = uy1Var;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i) {
            this.a.j(i == 1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e extends FrameLayout {
        public final /* synthetic */ View c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, View view) {
            super(context);
            this.c = view;
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i, int i2) {
            this.c.measure(i, i2);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.c.getMeasuredHeight(), 1073741824));
        }
    }

    public static int A3(JSONArray jSONArray, String str) {
        for (int i = 0; i < jSONArray.length(); i++) {
            if (str.equals(jSONArray.optJSONObject(i).optString("id"))) {
                return i;
            }
        }
        return -1;
    }

    public static String[] C3(JSONArray jSONArray) {
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArray.optJSONObject(i).optString("name");
        }
        return strArr;
    }

    public static gg3 D3(JSONObject jSONObject) {
        JSONArray jSONArray = jSONObject.getJSONArray("sources");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            jSONObject2.getString("id");
            jSONObject2.getString("name");
            JSONArray jSONArray2 = jSONObject2.getJSONArray("languages");
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                jSONObject3.getString("id");
                jSONObject3.getString("name");
            }
            if (A3(jSONArray2, "en") < 0) {
                throw new JSONException("Missing fallback language");
            }
        }
        JSONArray jSONArray3 = jSONArray.getJSONObject(A3(jSONArray, jSONObject.getString("provider"))).getJSONArray("languages");
        jSONArray3.getJSONObject(A3(jSONArray3, jSONObject.getString("language")));
        gg3 gg3Var = new gg3();
        Bundle bundle = new Bundle();
        bundle.putString("state", jSONObject.toString());
        gg3Var.D2(bundle);
        return gg3Var;
    }

    public static void G3(ImageButton imageButton, int i, int i2, int i3) {
        imageButton.setImageDrawable(i33.a(imageButton.getContext(), i));
        imageButton.setColorFilter(i2);
        imageButton.setContentDescription(imageButton.getContext().getString(i3));
        imageButton.setEnabled(true);
    }

    public static g00 H3(final oy1 oy1Var, String str) {
        final yg2.a aVar = new yg2.a();
        final boolean zEquals = "google".equals(str);
        if (zEquals) {
            aVar.i("https://translate.googleapis.com/translate_a/single?client=gtx&sl=en&tl=es&dt=t&q=Hello");
        } else {
            if (!"edge".equals(str)) {
                return g00.f(new IllegalArgumentException(str));
            }
            aVar.i("https://edge.microsoft.com/translate/translatetext?from=en&to=es&isEnterpriseClient=false").f(zg2.d(bs1.d("application/json"), "[\"Hello\"]"));
        }
        return g00.d(new o00() { // from class: uf3
            @Override // defpackage.o00
            public final void a(j00 j00Var) {
                gg3.s3(oy1Var, aVar, zEquals, j00Var);
            }
        });
    }

    public static TextView I3(Context context, int i, int i2) {
        TextView textView = new TextView(context, null, 0, i);
        if (i2 != 0) {
            textView.setText(i2);
        }
        od3.d(textView);
        return textView;
    }

    public static /* synthetic */ void h3(gg3 gg3Var, ProgressBar progressBar, ImageButton imageButton, Context context, Throwable th) {
        String strU0;
        gg3Var.getClass();
        progressBar.setVisibility(8);
        G3(imageButton, mb2.F, xd3.f(context), dc2.Ue);
        if (th instanceof JSONException) {
            strU0 = gg3Var.U0(dc2.Qe);
        } else {
            strU0 = th instanceof InterruptedIOException ? gg3Var.U0(dc2.m2) : th.getLocalizedMessage();
        }
        q61.b bVarL = new q61.b(context).l(gg3Var.c3());
        if (strU0 == null) {
            strU0 = gg3Var.U0(dc2.Ue);
        }
        bVarL.k(strU0).a().q();
    }

    public static /* synthetic */ void i3(gg3 gg3Var, String str, View view) {
        gg3Var.F3(str);
        gg3Var.T2();
    }

    public static /* synthetic */ void j3(gg3 gg3Var, JSONArray jSONArray, TextView textView, View view, int i, long j) {
        gg3Var.getClass();
        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
        gg3Var.H0 = jSONObjectOptJSONObject.optString("id");
        textView.setText(jSONObjectOptJSONObject.optString("name"));
        gg3Var.K0.j(0, true);
    }

    public static /* synthetic */ void k3(gg3 gg3Var, Integer num) {
        gg3Var.getClass();
        gg3Var.I0 = num.intValue() == 1;
    }

    public static /* synthetic */ void l3(Context context, final TextView textView, String[] strArr, final m20 m20Var, View view) {
        PopupMenu popupMenu = new PopupMenu(new ContextThemeWrapper(context, sn3.y(xd3.b(context)) ? R.style.Theme.Material.Light : R.style.Theme.Material), textView, 8388613);
        for (int i = 0; i < strArr.length; i++) {
            popupMenu.getMenu().add(0, i, i, strArr[i]);
        }
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: vf3
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return gg3.r3(textView, m20Var, menuItem);
            }
        });
        popupMenu.show();
    }

    public static /* synthetic */ void m3(gg3 gg3Var, TextView textView, ProgressBar progressBar, ImageButton imageButton, int i, Integer num) {
        if (gg3Var.G0 == num.intValue()) {
            return;
        }
        gg3Var.G0 = num.intValue();
        if (A3(gg3Var.B3(), gg3Var.H0) < 0) {
            gg3Var.H0 = "en";
        }
        textView.setText(gg3Var.B3().optJSONObject(A3(gg3Var.B3(), gg3Var.H0)).optString("name"));
        gg3Var.L0.a(null);
        progressBar.setVisibility(8);
        G3(imageButton, mb2.x1, i, dc2.Ve);
    }

    public static /* synthetic */ void p3(final gg3 gg3Var, final ImageButton imageButton, final ProgressBar progressBar, final Context context, View view) {
        gg3Var.getClass();
        imageButton.setEnabled(false);
        imageButton.setImageDrawable(null);
        imageButton.setContentDescription(gg3Var.U0(dc2.Xe));
        progressBar.setVisibility(0);
        gg3Var.L0.a(H3(M0, gg3Var.F0.optJSONObject(gg3Var.G0).optString("id")).j(tk2.c()).h(j4.b()).b(new h1() { // from class: fg3
            @Override // defpackage.h1
            public final void run() {
                gg3.t3(progressBar, imageButton, context);
            }
        }, new l20() { // from class: tf3
            @Override // defpackage.l20
            public final void accept(Object obj) {
                gg3.h3(this.c, progressBar, imageButton, context, (Throwable) obj);
            }
        }));
    }

    public static /* synthetic */ void q3(final gg3 gg3Var, final TextView textView, RecyclerView recyclerView, View view) {
        final JSONArray jSONArrayB3 = gg3Var.B3();
        int iA3 = A3(jSONArrayB3, gg3Var.H0);
        st1 st1Var = new st1(DialogItemViewDelegate.u(C3(jSONArrayB3)));
        st1Var.L(ds1.class, DialogItemViewDelegate.x(iA3, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: eg3
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i, long j) {
                gg3.j3(this.a, jSONArrayB3, textView, view2, i, j);
            }
        }));
        recyclerView.setAdapter(st1Var);
        recyclerView.q1(iA3);
        gg3Var.K0.j(1, true);
    }

    public static /* synthetic */ boolean r3(TextView textView, m20 m20Var, MenuItem menuItem) {
        textView.setText(menuItem.getTitle());
        m20Var.accept(Integer.valueOf(menuItem.getItemId()));
        return true;
    }

    public static /* synthetic */ void s3(oy1 oy1Var, yg2.a aVar, boolean z, j00 j00Var) {
        final aw awVarV = oy1Var.v(aVar.b());
        Objects.requireNonNull(awVarV);
        j00Var.setCancellable(new tw() { // from class: wf3
            @Override // defpackage.tw
            public final void cancel() {
                awVarV.cancel();
            }
        });
        try {
            oh2 oh2VarA = awVarV.a();
            try {
                if (!oh2VarA.j()) {
                    throw new IOException("HTTP " + oh2VarA.d());
                }
                if (oh2VarA.a() == null) {
                    throw new JSONException("Missing translation");
                }
                JSONArray jSONArray = new JSONArray(oh2VarA.a().k());
                Object obj = z ? jSONArray.getJSONArray(0).getJSONArray(0).get(0) : jSONArray.getJSONObject(0).getJSONArray("translations").getJSONObject(0).get("text");
                if (!(obj instanceof String) || ((String) obj).isEmpty()) {
                    throw new JSONException("Missing translation");
                }
                j00Var.onComplete();
                oh2VarA.close();
            } catch (Throwable th) {
                if (oh2VarA != null) {
                    try {
                        oh2VarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException | JSONException e2) {
            j00Var.tryOnError(e2);
        }
    }

    public static /* synthetic */ void t3(ProgressBar progressBar, ImageButton imageButton, Context context) {
        progressBar.setVisibility(8);
        G3(imageButton, mb2.D, context.getResources().getColor(ib2.m), dc2.We);
    }

    public static LinearLayout w3(LinearLayout linearLayout, int i, final String[] strArr, int i2, final m20 m20Var) {
        final Context context = linearLayout.getContext();
        final TextView textViewI3 = I3(context, fc2.n, 0);
        textViewI3.setText(strArr[i2]);
        LinearLayout linearLayoutY3 = y3(linearLayout, i, textViewI3);
        linearLayoutY3.setOnClickListener(new View.OnClickListener() { // from class: dg3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gg3.l3(context, textViewI3, strArr, m20Var, view);
            }
        });
        return linearLayoutY3;
    }

    public static void x3(LinearLayout linearLayout, View view) {
        Context context = linearLayout.getContext();
        int iF = sn3.f(context, 16.0f);
        int iF2 = sn3.f(context, 8.0f);
        view.setPaddingRelative(view instanceof CheckBox ? 0 : iF, iF2, iF, iF2);
        view.setMinimumHeight(context.getResources().getDimensionPixelSize(kb2.d));
        view.setBackgroundResource(mb2.d);
        linearLayout.addView(view, -1, -2);
    }

    public static LinearLayout y3(LinearLayout linearLayout, int i, TextView textView) {
        Context context = linearLayout.getContext();
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setGravity(16);
        TextView textViewI3 = I3(context, fc2.n, i);
        textViewI3.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textViewI3.setEllipsize(truncateAt);
        textView.setSingleLine();
        textView.setEllipsize(truncateAt);
        textView.setGravity(8388629);
        if (textView.getId() == -1) {
            textView.setId(View.generateViewId());
        }
        textViewI3.setLabelFor(textView.getId());
        linearLayout2.addView(textViewI3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        x3(linearLayout, linearLayout2);
        return linearLayout2;
    }

    @Override // defpackage.gj0, androidx.fragment.app.Fragment
    public void A1() {
        this.L0.dispose();
        this.K0 = null;
        super.A1();
    }

    public final JSONArray B3() {
        return this.F0.optJSONObject(this.G0).optJSONArray("languages");
    }

    public final LinearLayout E3(Context context, int i, boolean z) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        int iF = sn3.f(context, 16.0f);
        linearLayout.setPadding(0, sn3.f(context, 12.0f), 0, 0);
        LinearLayout linearLayout2 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = sn3.f(context, 6.0f);
        linearLayout.addView(linearLayout2, layoutParams);
        if (z) {
            ImageButton imageButton = new ImageButton(context);
            imageButton.setImageDrawable(i33.a(imageButton.getContext(), mb2.u));
            imageButton.setBackgroundResource(mb2.c);
            imageButton.setColorFilter(xd3.o(context));
            imageButton.setPadding(0, 0, 0, 0);
            imageButton.setContentDescription(U0(dc2.W5));
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: sf3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.K0.j(0, true);
                }
            });
            linearLayout2.addView(imageButton, O0().getDimensionPixelSize(kb2.e), -1);
        }
        TextView textViewI3 = I3(context, fc2.l, i);
        textViewI3.setTypeface(textViewI3.getTypeface(), 1);
        textViewI3.setTextDirection(5);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMarginStart(z ? 0 : iF);
        layoutParams2.setMarginEnd(iF);
        linearLayout2.addView(textViewI3, layoutParams2);
        return linearLayout;
    }

    public final void F3(String str) {
        HashMap map = new HashMap();
        if (!"cancel".equals(str)) {
            map.put("provider", this.F0.optJSONObject(this.G0).optString("id"));
            map.put("language", this.H0);
            map.put("bilingual", Boolean.valueOf(this.I0));
            map.put("automatic", Boolean.valueOf(this.J0));
        }
        map.put("command", str);
        Bundle bundle = new Bundle();
        bundle.putString("translationSettingsResult", new JSONObject(map).toString());
        I0().y1("translationSettingsResult", bundle);
    }

    @Override // defpackage.gj0, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        F3("save");
    }

    @Override // defpackage.ob, defpackage.gj0, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        try {
            JSONObject jSONObject = new JSONObject(w2().getString("state"));
            this.E0 = jSONObject;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sources");
            this.F0 = jSONArrayOptJSONArray;
            this.G0 = A3(jSONArrayOptJSONArray, this.E0.optString("provider"));
            this.H0 = this.E0.optString("language");
            this.I0 = this.E0.optBoolean("bilingual");
            this.J0 = this.E0.optBoolean("automatic");
        } catch (JSONException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public final TextView v3(LinearLayout linearLayout, int i, int i2, final String str) {
        TextView textViewI3 = I3(linearLayout.getContext(), fc2.k, i);
        textViewI3.setId(i2);
        textViewI3.setOnClickListener(new View.OnClickListener() { // from class: cg3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gg3.i3(this.a, str, view);
            }
        });
        linearLayout.addView(textViewI3);
        return textViewI3;
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextF = F();
        this.L0 = new qv2();
        LinearLayout linearLayoutE3 = E3(contextF, dc2.qe, true);
        RecyclerView recyclerView = new RecyclerView(contextF);
        recyclerView.setId(ub2.E0);
        recyclerView.setLayoutManager(new LinearLayoutManager(contextF));
        ce3.e(recyclerView);
        ce3.a(recyclerView);
        recyclerView.n(new a(contextF));
        linearLayoutE3.addView(recyclerView, -1, -1);
        View viewZ3 = z3(contextF, recyclerView);
        ViewPager2 viewPager2 = new ViewPager2(contextF);
        this.K0 = viewPager2;
        viewPager2.setUserInputEnabled(false);
        this.K0.setOffscreenPageLimit(1);
        this.K0.setAdapter(new b(viewZ3, linearLayoutE3));
        c cVar = new c(false);
        ((f10) c3()).g().h(Y0(), cVar);
        this.K0.g(new d(cVar));
        e eVar = new e(contextF, viewZ3);
        eVar.addView(this.K0);
        if (bundle != null) {
            U2();
        }
        return eVar;
    }

    public final View z3(final Context context, final RecyclerView recyclerView) {
        int i;
        LinearLayout linearLayoutE3 = E3(context, dc2.Ke, false);
        final TextView textViewI3 = I3(context, fc2.n, 0);
        textViewI3.setId(ub2.D0);
        y3(linearLayoutE3, dc2.qe, textViewI3).setOnClickListener(new View.OnClickListener() { // from class: xf3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gg3.q3(this.a, textViewI3, recyclerView, view);
            }
        });
        w3(linearLayoutE3, dc2.Oe, new String[]{U0(dc2.Se), U0(dc2.Me)}, this.I0 ? 1 : 0, new m20() { // from class: yf3
            @Override // defpackage.m20
            public final void accept(Object obj) {
                gg3.k3(this.a, (Integer) obj);
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        final ImageButton imageButton = new ImageButton(context);
        imageButton.setBackgroundResource(mb2.e);
        final int iO = xd3.o(context);
        G3(imageButton, mb2.x1, iO, dc2.Ve);
        imageButton.setScaleType(ImageView.ScaleType.CENTER);
        imageButton.setPadding(0, 0, 0, 0);
        imageButton.setAccessibilityLiveRegion(1);
        frameLayout.addView(imageButton, -1, -1);
        final ProgressBar progressBar = new ProgressBar(context, null, R.attr.progressBarStyleSmall);
        progressBar.setIndeterminateTintList(null);
        progressBar.setIndeterminateDrawable(context.getDrawable(mb2.j));
        int iF = sn3.f(context, 24.0f);
        frameLayout.addView(progressBar, new FrameLayout.LayoutParams(iF, iF, 17));
        progressBar.setVisibility(8);
        LinearLayout linearLayoutW3 = w3(linearLayoutE3, dc2.Le, C3(this.F0), this.G0, new m20() { // from class: zf3
            @Override // defpackage.m20
            public final void accept(Object obj) {
                gg3.m3(this.a, textViewI3, progressBar, imageButton, iO, (Integer) obj);
            }
        });
        linearLayoutW3.setPaddingRelative(linearLayoutW3.getPaddingStart(), 0, sn3.f(context, 8.0f), 0);
        int dimensionPixelSize = O0().getDimensionPixelSize(kb2.d);
        linearLayoutW3.addView(frameLayout, dimensionPixelSize, dimensionPixelSize);
        textViewI3.setText(B3().optJSONObject(A3(B3(), this.H0)).optString("name"));
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: ag3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gg3.p3(this.a, imageButton, progressBar, context, view);
            }
        });
        CheckBox checkBox = new CheckBox(context);
        checkBox.setTextAppearance(context, fc2.m);
        checkBox.setText(dc2.h0);
        checkBox.setTextDirection(5);
        od3.d(checkBox);
        int iF2 = sn3.f(context, 16.0f);
        checkBox.setButtonDrawable(new InsetDrawable(xd3.d(context), iF2, 0, iF2, 0));
        checkBox.setId(ub2.d);
        checkBox.setChecked(this.J0);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: bg3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.J0 = z;
            }
        });
        x3(linearLayoutE3, checkBox);
        String strOptString = this.E0.optString("problem");
        if (!strOptString.isEmpty()) {
            int i2 = fc2.m;
            if ("paused".equals(strOptString)) {
                i = dc2.Te;
            } else {
                i = "start".equals(strOptString) ? dc2.Ze : dc2.Pe;
            }
            TextView textViewI4 = I3(context, i2, i);
            textViewI4.setPadding(iF2, 0, iF2, 0);
            linearLayoutE3.addView(textViewI4);
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(16);
        if (this.E0.optBoolean("restorable")) {
            v3(linearLayout, dc2.Fb, -1, "restore").setTextColor(xd3.f(context));
        }
        linearLayout.addView(new Space(context), new LinearLayout.LayoutParams(0, 1, 1.0f));
        v3(linearLayout, dc2.U0, -1, "cancel");
        v3(linearLayout, dc2.Je, ub2.M1, "translate");
        linearLayoutE3.addView(linearLayout);
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayoutE3);
        return scrollView;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends RecyclerView.Adapter {
        public final /* synthetic */ View d;
        public final /* synthetic */ LinearLayout e;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a extends RecyclerView.d0 {
            public a(View view) {
                super(view);
            }
        }

        public b(View view, LinearLayout linearLayout) {
            this.d = view;
            this.e = linearLayout;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int g() {
            return 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.d0 y(ViewGroup viewGroup, int i) {
            View view = i == 0 ? this.d : this.e;
            view.setLayoutParams(new RecyclerView.p(-1, -1));
            return new a(view);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int i(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void w(RecyclerView.d0 d0Var, int i) {
        }
    }
}
