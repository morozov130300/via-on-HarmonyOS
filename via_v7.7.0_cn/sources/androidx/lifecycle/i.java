package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.lifecycle.i;
import defpackage.mv;
import defpackage.se1;
import defpackage.su1;
import defpackage.wt1;
import defpackage.xe0;
import defpackage.xu;
import defpackage.zg3;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final a f = new a(null);
    public static final Class[] g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final androidx.savedstate.a.c e;

    public i(Map map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new androidx.savedstate.a.c() { // from class: vj2
            @Override // androidx.savedstate.a.c
            public final Bundle b() {
                return i.a(this.a);
            }
        };
        linkedHashMap.putAll(map);
    }

    public static Bundle a(i iVar) {
        iVar.getClass();
        for (Map.Entry entry : kotlin.collections.a.s(iVar.b).entrySet()) {
            iVar.d((String) entry.getKey(), ((androidx.savedstate.a.c) entry.getValue()).b());
        }
        Set<String> setKeySet = iVar.a.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(iVar.a.get(str));
        }
        return mv.a(zg3.a("keys", arrayList), zg3.a("values", arrayList2));
    }

    public final androidx.savedstate.a.c c() {
        return this.e;
    }

    public final void d(String str, Object obj) {
        str.getClass();
        if (!f.b(obj)) {
            obj.getClass();
            se1.a("Can't put value with type ", obj.getClass(), " into saved state");
            return;
        }
        Object obj2 = this.c.get(str);
        wt1 wt1Var = obj2 instanceof wt1 ? (wt1) obj2 : null;
        if (wt1Var != null) {
            wt1Var.m(obj);
        } else {
            this.a.put(str, obj);
        }
        su1.a(this.d.get(str));
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final i a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new i();
                }
                HashMap map = new HashMap();
                for (String str : bundle2.keySet()) {
                    str.getClass();
                    map.put(str, bundle2.get(str));
                }
                return new i(map);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                xu.a("Invalid bundle passed as restored state");
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i = 0; i < size; i++) {
                Object obj = parcelableArrayList.get(i);
                obj.getClass();
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i));
            }
            return new i(linkedHashMap);
        }

        public final boolean b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : i.g) {
                cls.getClass();
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        public a() {
        }
    }

    public i() {
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new androidx.savedstate.a.c() { // from class: vj2
            @Override // androidx.savedstate.a.c
            public final Bundle b() {
                return i.a(this.a);
            }
        };
    }
}
