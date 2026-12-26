package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class j51 extends g51 {
    public final Activity c;
    public final Context e;
    public final Handler m;
    public final int n;
    public final FragmentManager o;

    public j51(Activity activity, Context context, Handler handler, int i) {
        context.getClass();
        handler.getClass();
        this.c = activity;
        this.e = context;
        this.m = handler;
        this.n = i;
        this.o = new s51();
    }

    public final Activity p() {
        return this.c;
    }

    public final Context q() {
        return this.e;
    }

    public final FragmentManager r() {
        return this.o;
    }

    public final Handler s() {
        return this.m;
    }

    public abstract void t(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object u();

    public abstract LayoutInflater v();

    public void w(Fragment fragment, String[] strArr, int i) {
        fragment.getClass();
        strArr.getClass();
    }

    public void x(Fragment fragment, Intent intent, int i, Bundle bundle) {
        fragment.getClass();
        intent.getClass();
        if (i == -1) {
            q20.k(this.e, intent, bundle);
        } else {
            xu.a("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public abstract void y();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j51(f51 f51Var) {
        this(f51Var, f51Var, new Handler(), 0);
        f51Var.getClass();
    }
}
