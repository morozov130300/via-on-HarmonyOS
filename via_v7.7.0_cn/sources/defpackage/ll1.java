package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ll1 extends ag2 {
    public static /* synthetic */ void c3(ll1 ll1Var, List list, View view, int i, jc3 jc3Var) {
        ll1Var.getClass();
        uu.P(ll1Var.F(), ((xc1) list.get(jc3Var.d())).g());
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        final ArrayList arrayList = new ArrayList();
        arrayList.add(new xc1("https://github.com/androidx/androidx", "AndroidX - AndroidX", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/google/dagger", "Dagger - Google", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/ReactiveX/RxJava", "RxJava - ReactiveX", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/ReactiveX/RxAndroid", "RxAndroid - ReactiveX", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/uber/AutoDispose", "AutoDispose - Uber", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/square/okhttp", "OkHttp - Square", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/square/leakcanary/", "LeakCanary - Square", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/shwenzhang/AndResGuard", "AndResGuard - shwenzhang", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/Tencent/VasDolly", "VasDolly - Tencent", "BSD 3-Clause License"));
        arrayList.add(new xc1("https://github.com/JakeWharton/timber", "Timber - Jake Wharton", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/promeG/TinyPinyin", "TinyPinyin - promeG", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/zxing/zxing", "ZXing - ZXing", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/rburgst/okhttp-digest", "okhttp-digest - rburgst", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/AirBashX/UserScript", "AutoUnfold - AirBashX", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/mozilla/readability", "readability - mozilla", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/afollestad/drag-select-recyclerview", "drag-select-recyclerview - afollestad", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/fengyuanchen/viewerjs", "Viewer.js - Chen Fengyuan", "MIT License"));
        arrayList.add(new xc1("https://github.com/xnx3/translate", "translate - xnx3", "MIT License"));
        arrayList.add(new xc1("https://github.com/launchdarkly/okhttp-eventsource", "okhttp-eventsource - LaunchDarkly", "Apache License 2.0"));
        arrayList.add(new xc1("https://github.com/noties/Markwon", "Markwon - Dimitry", "Apache License 2.0"));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xc1 xc1Var = (xc1) arrayList.get(i);
            arrayList2.add(new jc3(i, xc1Var.e(), xc1Var.b()));
        }
        st1 st1Var = new st1(arrayList2);
        st1Var.L(jc3.class, new lc3(new gz1() { // from class: kl1
            @Override // defpackage.gz1
            public final void a(View view2, int i2, Object obj) {
                ll1.c3(this.a, arrayList, view2, i2, (jc3) obj);
            }
        }));
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setAdapter(st1Var);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.p9);
    }
}
