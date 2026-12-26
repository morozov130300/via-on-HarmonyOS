package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ex2 {
    public final Context a;
    public final Class b;
    public final String[] c;
    public final List d;
    public final Bundle e;
    public final boolean f;

    public ex2(Context context, Class cls, Bundle bundle, int... iArr) {
        this.d = new ArrayList();
        this.a = context;
        this.b = cls;
        this.e = bundle;
        this.f = "zh".equals(ro1.b(context));
        this.c = new String[iArr.length];
        int i = 0;
        while (true) {
            String[] strArr = this.c;
            if (i >= strArr.length) {
                return;
            }
            strArr[i] = context.getString(iArr[i]);
            i++;
        }
    }

    public static boolean g(String str) {
        if (str == null) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (y52.e(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    public void a(int i, int i2, int i3) {
        e(this.b.getName() + "." + i, i, this.a.getString(i2), this.a.getResources().getStringArray(i3));
    }

    public void b(int i, int i2, String... strArr) {
        c(this.b.getName() + "." + i, i, i2, strArr);
    }

    public void c(String str, int i, int i2, String... strArr) {
        d(str, i, this.a.getString(i2), strArr);
    }

    public void d(String str, int i, String str2, String... strArr) {
        if (!this.f && strArr != null) {
            ArrayList arrayList = new ArrayList();
            for (String str3 : strArr) {
                if (!g(str3)) {
                    arrayList.add(str3);
                }
            }
            strArr = (String[]) arrayList.toArray(new String[0]);
        }
        e(str, i, str2, strArr);
    }

    public final void e(String str, int i, String str2, String[] strArr) {
        this.d.add(new bx2(str, str2, this.c, this.b, this.e, i, strArr));
    }

    public List f() {
        return new ArrayList(this.d);
    }

    public ex2(Context context, Class cls, int... iArr) {
        this(context, cls, null, iArr);
    }
}
