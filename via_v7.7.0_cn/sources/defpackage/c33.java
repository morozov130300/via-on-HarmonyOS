package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class c33 extends ag2 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends GridLayoutManager.c {
        public final /* synthetic */ List e;

        public a(List list) {
            this.e = list;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i) {
            return (i >= this.e.size() || !(this.e.get(i) instanceof c)) ? 5 : 1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends sb {
        public b() {
        }

        @Override // defpackage.hi1
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void e(mz2 mz2Var, c cVar) {
            super.e(mz2Var, cVar);
            wf1 wf1Var = (wf1) mz2Var.a;
            wf1Var.setText(i33.c(cVar.b));
            wf1Var.d(cVar.c, cVar.c);
            wf1Var.setCompoundDrawables(null, i33.a(cVar.a, cVar.b), null, null);
        }

        @Override // defpackage.hi1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public mz2 h(Context context, ViewGroup viewGroup) {
            wf1 wf1Var = new wf1(context);
            wf1Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            wf1Var.setBackground(s20.e(context, mb2.c));
            int iF = sn3.f(context, 4.0f);
            int iF2 = sn3.f(context, 12.0f);
            wf1Var.setPadding(iF, iF2, iF, iF2);
            wf1Var.setCompoundDrawablePadding(sn3.f(context, 6.0f));
            od3.m(wf1Var, xd3.A(context));
            wf1Var.setTextColor(xd3.v(context));
            wf1Var.setDrawableTint(xd3.o(context));
            wf1Var.setGravity(17);
            od3.d(wf1Var);
            return new mz2(wf1Var);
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
        List listE3 = e3();
        st1 st1Var = new st1(listE3);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(F(), 5);
        gridLayoutManager.f3(new a(listE3));
        this.t0.setLayoutManager(gridLayoutManager);
        b bVar = new b();
        bVar.q(new gz1() { // from class: b33
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                ab2.b(this.a.F(), i33.c(((c33.c) obj).b), dc2.D2);
            }
        });
        st1Var.L(c.class, bVar);
        st1Var.L(dz2.class, new ez2());
        this.t0.setAdapter(st1Var);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.ud);
    }

    public final void d3(List list, Context context, int i, int[] iArr, int i2, int i3) {
        list.add(new dz2(i != 0 ? U0(i) + " (" + i2 + "x" + i2 + ")" : ""));
        int iF = sn3.f(context, i3);
        for (int i4 : iArr) {
            list.add(new c(context, i4, iF, null));
        }
    }

    public final List e3() {
        ArrayList arrayList = new ArrayList();
        Context contextF = F();
        d3(arrayList, contextF, dc2.td, i33.b, 88, 22);
        d3(arrayList, contextF, 0, i33.c, 88, 22);
        d3(arrayList, contextF, 0, i33.d, 88, 22);
        d3(arrayList, contextF, 0, i33.e, 88, 22);
        d3(arrayList, contextF, 0, i33.f, 88, 22);
        d3(arrayList, new ContextThemeWrapper(contextF, fc2.c), dc2.sd, i33.g, 104, 26);
        return arrayList;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c {
        public final Context a;
        public final int b;
        public final int c;

        public c(Context context, int i, int i2) {
            this.a = context;
            this.b = i;
            this.c = i2;
        }

        public /* synthetic */ c(Context context, int i, int i2, a aVar) {
            this(context, i, i2);
        }
    }
}
