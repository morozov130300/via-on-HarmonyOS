package mark.via;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.c80;
import defpackage.ej0;
import defpackage.eq3;
import defpackage.f51;
import defpackage.fc2;
import defpackage.jz1;
import defpackage.m6;
import defpackage.nm3;
import defpackage.q73;
import defpackage.r82;
import defpackage.ro1;
import defpackage.sg1;
import defpackage.zj2;
import mark.via.CustomTab;
import mark.via.browser.d;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class CustomTab extends f51 {
    public static final int K = FragmentUtils.a;

    public static /* synthetic */ void S(FrameLayout frameLayout) {
        eq3 eq3VarY = nm3.y(frameLayout);
        ej0.m((eq3VarY == null || eq3VarY.e() == null) ? false : true);
    }

    public d T() {
        Fragment fragmentN0 = K().n0(d.class.getName());
        if (fragmentN0 instanceof d) {
            return (d) fragmentN0;
        }
        return null;
    }

    public final void U(Bundle bundle) {
        if (sg1.o().f()) {
            FragmentUtils.l(this, c80.class, c80.U2(1), null);
        } else {
            K().q().u(K, d.class, bundle, d.class.getName()).i();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        String strG0 = sg1.j().G0();
        if (TextUtils.isEmpty(strG0)) {
            super.attachBaseContext(context);
            return;
        }
        Configuration configuration = new Configuration();
        ro1.p(context, configuration, strG0);
        ro1.l(configuration);
        super.attachBaseContext(context.createConfigurationContext(configuration));
    }

    @Override // android.app.Activity
    public void finish() {
        if (isTaskRoot()) {
            finishAndRemoveTask();
        } else {
            super.finish();
        }
    }

    @Override // defpackage.f51, androidx.activity.ComponentActivity, defpackage.a10, android.app.Activity
    public void onCreate(Bundle bundle) {
        Intent intent = getIntent();
        Bundle extras = intent == null ? null : intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        r82 r82VarJ = sg1.j();
        int i = extras.getInt("androidx.browser.customtabs.extra.COLOR_SCHEME", 0);
        if (i == 0) {
            r82VarJ.i0(q73.a(this));
            setTheme(r82VarJ.e() ? fc2.a : fc2.b);
        } else {
            setTheme(i == 2 ? fc2.a : fc2.b);
        }
        super.onCreate(bundle);
        final FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setId(K);
        setContentView(frameLayout);
        m6.d(this);
        if (intent != null) {
            extras.putString("KEY_URL", intent.getDataString());
        }
        extras.putBoolean("CUSTOM_TAB", true);
        U(extras);
        frameLayout.post(new Runnable() { // from class: eb0
            @Override // java.lang.Runnable
            public final void run() {
                CustomTab.S(frameLayout);
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null) {
            return;
        }
        for (zj2 zj2Var : K().A0()) {
            if ((zj2Var instanceof jz1) && ((jz1) zj2Var).T(intent)) {
                return;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        d dVarT = T();
        if (dVarT != null) {
            dVarT.e8(z);
        }
    }
}
