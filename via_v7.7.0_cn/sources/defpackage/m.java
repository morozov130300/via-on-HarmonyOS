package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class m extends ag2 {
    public static /* synthetic */ boolean c3(m mVar, View view) {
        mVar.k3();
        return true;
    }

    public static List f3(Context context) {
        ex2 ex2Var = new ex2(context, m.class, dc2.Nc);
        ex2Var.b(12, dc2.f1, new String[0]);
        if (gx.f() || gx.e() || gx.c()) {
            ex2Var.b(5, dc2.s7, new String[0]);
        }
        if (m6.f()) {
            ex2Var.b(6, dc2.r7, new String[0]);
        }
        ex2Var.b(13, dc2.h4, new String[0]);
        if (m6.f()) {
            ex2Var.b(14, dc2.Jg, new String[0]);
        }
        ex2Var.b(4, dc2.h6, new String[0]);
        ex2Var.b(2, dc2.re, new String[0]);
        ex2Var.b(3, dc2.La, new String[0]);
        ex2Var.b(1, dc2.p9, new String[0]);
        if (m6.f()) {
            ex2Var.d("about.filing", 16, "备案号", new String[0]);
        }
        return ex2Var.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g3(View view, int i, jc3 jc3Var) {
        switch (jc3Var.d()) {
            case 1:
                FragmentUtils.i(this, ll1.class);
                break;
            case 2:
                h3(sg1.j().N0());
                break;
            case 3:
                h3(sg1.j().F());
                break;
            case 4:
                h3("https://github.com/tuyafeng/Via");
                break;
            case 5:
                if (gx.f() && !m6.f()) {
                    h3("https://t.me/+Pictizadh7ozOGNl");
                } else {
                    h3("https://t.me/+bMMIgOk0cnA3YjI9");
                }
                break;
            case 6:
                h3("https://pd.qq.com/s/48g9do5ay");
                break;
            case 7:
                j3();
                break;
            case 12:
                m6.e(F(), "mark.via");
                break;
            case 13:
                L2(Intent.createChooser(rh1.g("yafengtu@gmail.com", "", "", ""), U0(dc2.h4)));
                break;
            case 14:
                ta2.p3("http://weixin.qq.com/r/QhxbQ9PE546YrZcg90lQ", dc2.Kg).f3(u0(), null);
                break;
            case 16:
                h3("https://beian.miit.gov.cn/");
                break;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(null);
        ce3.e(this.t0);
        boolean zF = m6.f();
        boolean zF2 = gx.f();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new q5(U0(dc2.Z), "7.7.0", m6.a(), U0(dc2.Y2), mb2.w1));
        arrayList.add(new jc3(12, U0(dc2.f1)));
        if (zF2 || gx.e() || gx.c()) {
            arrayList.add(new jc3(5, U0(dc2.s7)));
        }
        if (zF) {
            arrayList.add(new jc3(6, U0(dc2.r7)));
        }
        arrayList.add(new jc3(13, U0(dc2.h4)));
        if (zF) {
            arrayList.add(new jc3(14, U0(dc2.Jg)));
        }
        arrayList.add(new jc3(4, U0(dc2.h6)));
        arrayList.add(new jc3(2, U0(dc2.re)));
        arrayList.add(new jc3(3, U0(dc2.La)));
        arrayList.add(new jc3(1, U0(dc2.p9)));
        if (zF) {
            arrayList.add(new jc3(16, "备案号", "沪ICP备2022019616号-3A"));
        }
        st1 st1Var = new st1(arrayList);
        s5 s5Var = new s5();
        s5Var.u(new s5.c() { // from class: j
            @Override // s5.c
            public final void a(View view2) {
                this.a.i3();
            }
        });
        s5Var.v(new s5.d() { // from class: k
            @Override // s5.d
            public final boolean a(View view2) {
                return m.c3(this.a, view2);
            }
        });
        st1Var.L(q5.class, s5Var);
        st1Var.L(jc3.class, new lc3(new gz1() { // from class: l
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.g3(view2, i, (jc3) obj);
            }
        }));
        this.t0.setAdapter(st1Var);
        SettingsSearchLocator.b(this, this.t0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.Nc);
    }

    public final void h3(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        uu.P(F(), str);
    }

    public final void i3() {
        FragmentUtils.i(this, od0.class);
    }

    public final void j3() {
        a.m(F()).k0(dc2.y3).O(dc2.z3).d0(dc2.U8, null).m0();
    }

    public final void k3() {
        try {
            L2(new Intent("com.android.webview.SHOW_DEV_UI"));
        } catch (Exception unused) {
        }
    }
}
