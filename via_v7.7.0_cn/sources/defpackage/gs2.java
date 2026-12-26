package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gs2 implements p82 {
    public final s82 a;
    public final r82 b;

    public gs2(s82 s82Var, r82 r82Var) {
        this.a = s82Var;
        this.b = r82Var;
    }

    @Override // defpackage.p82
    public void a() {
        int[] iArr;
        int i = this.a.getInt("searchweb", -1);
        if (i == -1) {
            return;
        }
        String country = Locale.getDefault().getCountry();
        Locale locale = Locale.ROOT;
        String upperCase = country.toUpperCase(locale);
        String upperCase2 = Locale.getDefault().getLanguage().toUpperCase(locale);
        if ("CN".equalsIgnoreCase(upperCase)) {
            iArr = new int[]{-999, -2, -1, -3, -4, -5, -6};
        } else {
            iArr = "RU".equalsIgnoreCase(upperCase2) ? new int[]{-999, -2, -1, -3, -7, -9, -10} : new int[]{-999, -2, -1, -3, -8, -9, -10};
        }
        if (i < 0 || i >= iArr.length) {
            return;
        }
        this.b.r(iArr[i]);
    }

    @Override // defpackage.p82
    public int b() {
        return 7;
    }
}
