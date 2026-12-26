package defpackage;

import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ky2 {
    public Context a;
    public String b;
    public Intent[] c;
    public ComponentName d;
    public CharSequence e;
    public CharSequence f;
    public CharSequence g;
    public IconCompat h;
    public boolean i;
    public s52[] j;
    public Set k;
    public ep1 l;
    public boolean m;
    public int n;
    public PersistableBundle o;
    public boolean p = true;
    public int q;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public final ky2 a;
        public boolean b;
        public Set c;
        public Map d;
        public Uri e;

        public a(Context context, String str) {
            ky2 ky2Var = new ky2();
            this.a = ky2Var;
            ky2Var.a = context;
            ky2Var.b = str;
        }

        public ky2 a() {
            if (TextUtils.isEmpty(this.a.e)) {
                py1.a("Shortcut must have a non-empty label");
                return null;
            }
            ky2 ky2Var = this.a;
            Intent[] intentArr = ky2Var.c;
            if (intentArr == null || intentArr.length == 0) {
                py1.a("Shortcut must have an intent");
                return null;
            }
            if (this.b) {
                if (ky2Var.l == null) {
                    ky2Var.l = new ep1(ky2Var.b);
                }
                ky2Var = this.a;
                ky2Var.m = true;
            }
            if (this.c != null) {
                if (ky2Var.k == null) {
                    ky2Var.k = new HashSet();
                }
                this.a.k.addAll(this.c);
            }
            if (this.d != null) {
                ky2 ky2Var2 = this.a;
                if (ky2Var2.o == null) {
                    ky2Var2.o = new PersistableBundle();
                }
                for (String str : this.d.keySet()) {
                    Map map = (Map) this.d.get(str);
                    this.a.o.putStringArray(str, (String[]) map.keySet().toArray(new String[0]));
                    for (String str2 : map.keySet()) {
                        List list = (List) map.get(str2);
                        this.a.o.putStringArray(str + "/" + str2, list == null ? new String[0] : (String[]) list.toArray(new String[0]));
                    }
                }
            }
            if (this.e != null) {
                ky2 ky2Var3 = this.a;
                if (ky2Var3.o == null) {
                    ky2Var3.o = new PersistableBundle();
                }
                this.a.o.putString("extraSliceUri", mi3.a(this.e));
            }
            return this.a;
        }

        public a b(IconCompat iconCompat) {
            this.a.h = iconCompat;
            return this;
        }

        public a c(Intent intent) {
            return d(new Intent[]{intent});
        }

        public a d(Intent[] intentArr) {
            this.a.c = intentArr;
            return this;
        }

        public a e(CharSequence charSequence) {
            this.a.e = charSequence;
            return this;
        }
    }

    public Intent a(Intent intent) {
        Intent[] intentArr = this.c;
        intent.putExtra("android.intent.extra.shortcut.INTENT", intentArr[intentArr.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.e.toString());
        if (this.h != null) {
            Drawable activityIcon = null;
            if (this.i) {
                PackageManager packageManager = this.a.getPackageManager();
                ComponentName componentName = this.d;
                if (componentName != null) {
                    try {
                        activityIcon = packageManager.getActivityIcon(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                if (activityIcon == null) {
                    activityIcon = this.a.getApplicationInfo().loadIcon(packageManager);
                }
            }
            this.h.a(intent, activityIcon, this.a);
        }
        return intent;
    }

    public final PersistableBundle b() {
        PersistableBundle persistableBundle = this.o;
        if (persistableBundle == null) {
            persistableBundle = new PersistableBundle();
            this.o = persistableBundle;
        }
        s52[] s52VarArr = this.j;
        if (s52VarArr != null && s52VarArr.length > 0) {
            persistableBundle.putInt("extraPersonCount", s52VarArr.length);
            if (this.j.length > 0) {
                new StringBuilder("extraPerson_").append(1);
                s52 s52Var = this.j[0];
                throw null;
            }
        }
        ep1 ep1Var = this.l;
        if (ep1Var != null) {
            this.o.putString("extraLocusId", ep1Var.a());
        }
        this.o.putBoolean("extraLongLived", this.m);
        return this.o;
    }

    public String c() {
        return this.b;
    }

    public boolean d(int i) {
        return (i & this.q) != 0;
    }

    public ShortcutInfo e() {
        by2.a();
        ShortcutInfo.Builder intents = ux2.a(this.a, this.b).setShortLabel(this.e).setIntents(this.c);
        IconCompat iconCompat = this.h;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.q(this.a));
        }
        if (!TextUtils.isEmpty(this.f)) {
            intents.setLongLabel(this.f);
        }
        if (!TextUtils.isEmpty(this.g)) {
            intents.setDisabledMessage(this.g);
        }
        ComponentName componentName = this.d;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set set = this.k;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.n);
        PersistableBundle persistableBundle = this.o;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            s52[] s52VarArr = this.j;
            if (s52VarArr != null && s52VarArr.length > 0) {
                int length = s52VarArr.length;
                Person[] personArr = new Person[length];
                if (length > 0) {
                    s52 s52Var = s52VarArr[0];
                    throw null;
                }
                intents.setPersons(personArr);
            }
            ep1 ep1Var = this.l;
            if (ep1Var != null) {
                intents.setLocusId(ep1Var.c());
            }
            intents.setLongLived(this.m);
        } else {
            intents.setExtras(b());
        }
        return intents.build();
    }
}
