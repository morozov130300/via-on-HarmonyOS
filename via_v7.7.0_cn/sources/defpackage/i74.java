package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzha;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i74 {
    public static final i74 c = new i74(null, null, 100);
    public final EnumMap a;
    public final int b;

    public i74(Boolean bool, Boolean bool2, int i) {
        EnumMap enumMap = new EnumMap(zzha.class);
        this.a = enumMap;
        enumMap.put(zzha.AD_STORAGE, bool);
        enumMap.put(zzha.ANALYTICS_STORAGE, bool2);
        this.b = i;
    }

    public static i74 b(Bundle bundle, int i) {
        if (bundle == null) {
            return new i74(null, null, i);
        }
        EnumMap enumMap = new EnumMap(zzha.class);
        for (zzha zzhaVar : zzha.values()) {
            enumMap.put(zzhaVar, p(bundle.getString(zzhaVar.zzd)));
        }
        return new i74(enumMap, i);
    }

    public static i74 c(String str, int i) {
        EnumMap enumMap = new EnumMap(zzha.class);
        if (str != null) {
            int i2 = 0;
            while (true) {
                zzha[] zzhaVarArr = zzha.zzc;
                int length = zzhaVarArr.length;
                if (i2 >= 2) {
                    break;
                }
                zzha zzhaVar = zzhaVarArr[i2];
                int i3 = i2 + 2;
                if (i3 < str.length()) {
                    char cCharAt = str.charAt(i3);
                    Boolean bool = null;
                    if (cCharAt != '-') {
                        if (cCharAt == '0') {
                            bool = Boolean.FALSE;
                        } else if (cCharAt == '1') {
                            bool = Boolean.TRUE;
                        }
                    }
                    enumMap.put(zzhaVar, bool);
                }
                i2++;
            }
        }
        return new i74(enumMap, i);
    }

    public static String h(Bundle bundle) {
        String string;
        for (zzha zzhaVar : zzha.values()) {
            if (bundle.containsKey(zzhaVar.zzd) && (string = bundle.getString(zzhaVar.zzd)) != null && p(string) == null) {
                return string;
            }
        }
        return null;
    }

    public static boolean k(int i, int i2) {
        return i <= i2;
    }

    public static final int o(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    public static Boolean p(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final int a() {
        return this.b;
    }

    public final i74 d(i74 i74Var) {
        EnumMap enumMap = new EnumMap(zzha.class);
        for (zzha zzhaVar : zzha.values()) {
            Boolean boolValueOf = (Boolean) this.a.get(zzhaVar);
            Boolean bool = (Boolean) i74Var.a.get(zzhaVar);
            if (boolValueOf == null) {
                boolValueOf = bool;
            } else if (bool != null) {
                boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() && bool.booleanValue());
            }
            enumMap.put(zzhaVar, boolValueOf);
        }
        return new i74(enumMap, 100);
    }

    public final i74 e(i74 i74Var) {
        EnumMap enumMap = new EnumMap(zzha.class);
        for (zzha zzhaVar : zzha.values()) {
            Boolean bool = (Boolean) this.a.get(zzhaVar);
            if (bool == null) {
                bool = (Boolean) i74Var.a.get(zzhaVar);
            }
            enumMap.put(zzhaVar, bool);
        }
        return new i74(enumMap, this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i74)) {
            return false;
        }
        i74 i74Var = (i74) obj;
        for (zzha zzhaVar : zzha.values()) {
            if (o((Boolean) this.a.get(zzhaVar)) != o((Boolean) i74Var.a.get(zzhaVar))) {
                return false;
            }
        }
        return this.b == i74Var.b;
    }

    public final Boolean f() {
        return (Boolean) this.a.get(zzha.AD_STORAGE);
    }

    public final Boolean g() {
        return (Boolean) this.a.get(zzha.ANALYTICS_STORAGE);
    }

    public final int hashCode() {
        int iO = this.b * 17;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            iO = (iO * 31) + o((Boolean) it.next());
        }
        return iO;
    }

    public final String i() {
        StringBuilder sb = new StringBuilder("G1");
        zzha[] zzhaVarArr = zzha.zzc;
        int length = zzhaVarArr.length;
        for (int i = 0; i < 2; i++) {
            Boolean bool = (Boolean) this.a.get(zzhaVarArr[i]);
            sb.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        }
        return sb.toString();
    }

    public final boolean j(zzha zzhaVar) {
        Boolean bool = (Boolean) this.a.get(zzhaVar);
        return bool == null || bool.booleanValue();
    }

    public final boolean l() {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            if (((Boolean) it.next()) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean m(i74 i74Var) {
        return n(i74Var, (zzha[]) this.a.keySet().toArray(new zzha[0]));
    }

    public final boolean n(i74 i74Var, zzha... zzhaVarArr) {
        for (zzha zzhaVar : zzhaVarArr) {
            Boolean bool = (Boolean) this.a.get(zzhaVar);
            Boolean bool2 = (Boolean) i74Var.a.get(zzhaVar);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("settings: source=");
        sb.append(this.b);
        for (zzha zzhaVar : zzha.values()) {
            sb.append(", ");
            sb.append(zzhaVar.name());
            sb.append("=");
            Boolean bool = (Boolean) this.a.get(zzhaVar);
            if (bool == null) {
                sb.append("uninitialized");
            } else {
                sb.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb.toString();
    }

    public i74(EnumMap enumMap, int i) {
        EnumMap enumMap2 = new EnumMap(zzha.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i;
    }
}
