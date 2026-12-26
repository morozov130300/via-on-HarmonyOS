package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i51 {
    public final j51 a;

    public i51(j51 j51Var) {
        this.a = j51Var;
    }

    public static i51 b(j51 j51Var) {
        return new i51((j51) f82.c(j51Var, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        FragmentManager fragmentManagerR = this.a.r();
        j51 j51Var = this.a;
        fragmentManagerR.o(j51Var, j51Var, fragment);
    }

    public void c() {
        this.a.r().C();
    }

    public boolean d(MenuItem menuItem) {
        return this.a.r().F(menuItem);
    }

    public void e() {
        this.a.r().G();
    }

    public void f() {
        this.a.r().I();
    }

    public void g() {
        this.a.r().R();
    }

    public void h() {
        this.a.r().V();
    }

    public void i() {
        this.a.r().W();
    }

    public void j() {
        this.a.r().Y();
    }

    public boolean k() {
        return this.a.r().f0(true);
    }

    public FragmentManager l() {
        return this.a.r();
    }

    public void m() {
        this.a.r().Z0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.a.r().C0().onCreateView(view, str, context, attributeSet);
    }
}
