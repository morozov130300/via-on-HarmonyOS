package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.e;
import androidx.fragment.app.g;
import androidx.fragment.app.strictmode.FragmentStrictMode;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class k51 implements LayoutInflater.Factory2 {
    public final FragmentManager c;

    public k51(FragmentManager fragmentManager) {
        this.c = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        g gVarA;
        if (h51.class.getName().equals(str)) {
            return new h51(context, attributeSet, this.c);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, gc2.a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(gc2.b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(gc2.c, -1);
        String string = typedArrayObtainStyledAttributes.getString(gc2.d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !e.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentM0 = resourceId != -1 ? this.c.m0(resourceId) : null;
        if (fragmentM0 == null && string != null) {
            fragmentM0 = this.c.n0(string);
        }
        if (fragmentM0 == null && id != -1) {
            fragmentM0 = this.c.m0(id);
        }
        if (fragmentM0 == null) {
            fragmentM0 = this.c.z0().a(context.getClassLoader(), attributeValue);
            fragmentM0.z = true;
            fragmentM0.I = resourceId != 0 ? resourceId : id;
            fragmentM0.J = id;
            fragmentM0.K = string;
            fragmentM0.A = true;
            FragmentManager fragmentManager = this.c;
            fragmentM0.E = fragmentManager;
            fragmentM0.F = fragmentManager.B0();
            fragmentM0.F1(this.c.B0().q(), attributeSet, fragmentM0.e);
            gVarA = this.c.k(fragmentM0);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentM0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentM0.A) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentM0.A = true;
            FragmentManager fragmentManager2 = this.c;
            fragmentM0.E = fragmentManager2;
            fragmentM0.F = fragmentManager2.B0();
            fragmentM0.F1(this.c.B0().q(), attributeSet, fragmentM0.e);
            gVarA = this.c.A(fragmentM0);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentM0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        FragmentStrictMode.f(fragmentM0, viewGroup);
        fragmentM0.S = viewGroup;
        gVarA.m();
        gVarA.j();
        View view2 = fragmentM0.T;
        if (view2 == null) {
            qm1.a("Fragment ", attributeValue, " did not create a view.");
            return null;
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentM0.T.getTag() == null) {
            fragmentM0.T.setTag(string);
        }
        fragmentM0.T.addOnAttachStateChangeListener(new a(gVarA));
        return fragmentM0.T;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ g c;

        public a(g gVar) {
            this.c = gVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.c.k();
            this.c.m();
            SpecialEffectsController.t((ViewGroup) fragmentK.T.getParent(), k51.this.c).o();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
