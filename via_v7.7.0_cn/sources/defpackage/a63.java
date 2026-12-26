package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class a63 extends x53 {
    public static List R0(CharSequence charSequence, int i) {
        charSequence.getClass();
        return c1(charSequence, i, i, true);
    }

    public static String S0(String str, int i) {
        str.getClass();
        if (i >= 0) {
            return str.substring(tc2.b(i, str.length()));
        }
        y53.a("Requested character count ", i);
        return null;
    }

    public static String T0(String str, int i) {
        str.getClass();
        if (i >= 0) {
            return Y0(str, tc2.a(str.length() - i, 0));
        }
        y53.a("Requested character count ", i);
        return null;
    }

    public static char U0(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static Character V0(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i));
    }

    public static char W0(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(w53.Q(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static Character X0(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(charSequence.length() - 1));
    }

    public static String Y0(String str, int i) {
        str.getClass();
        if (i >= 0) {
            return str.substring(0, tc2.b(i, str.length()));
        }
        y53.a("Requested character count ", i);
        return null;
    }

    public static final Collection Z0(CharSequence charSequence, Collection collection) {
        charSequence.getClass();
        collection.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            collection.add(Character.valueOf(charSequence.charAt(i)));
        }
        return collection;
    }

    public static List a1(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length();
        if (length != 0) {
            return length != 1 ? b1(charSequence) : kz.e(Character.valueOf(charSequence.charAt(0)));
        }
        return lz.h();
    }

    public static final List b1(CharSequence charSequence) {
        charSequence.getClass();
        return (List) Z0(charSequence, new ArrayList(charSequence.length()));
    }

    public static final List c1(CharSequence charSequence, int i, int i2, boolean z) {
        charSequence.getClass();
        return d1(charSequence, i, i2, z, new y61() { // from class: z53
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return a63.e1((CharSequence) obj);
            }
        });
    }

    public static final List d1(CharSequence charSequence, int i, int i2, boolean z, y61 y61Var) {
        charSequence.getClass();
        y61Var.getClass();
        t33.a(i, i2);
        int length = charSequence.length();
        int i3 = 0;
        ArrayList arrayList = new ArrayList((length / i2) + (length % i2 == 0 ? 0 : 1));
        while (i3 >= 0 && i3 < length) {
            int i4 = i3 + i;
            if (i4 < 0 || i4 > length) {
                if (!z) {
                    break;
                }
                i4 = length;
            }
            arrayList.add(y61Var.invoke(charSequence.subSequence(i3, i4)));
            i3 += i2;
        }
        return arrayList;
    }

    public static final String e1(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.toString();
    }
}
