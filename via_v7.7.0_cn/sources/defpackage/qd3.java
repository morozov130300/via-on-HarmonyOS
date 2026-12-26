package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qd3 extends n {
    public final pd3 a = new pd3();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends o {
        @Override // defpackage.sd
        public yd a(r22 r22Var, hr1 hr1Var) {
            if (r22Var.b() >= 4) {
                return yd.c();
            }
            int iD = r22Var.d();
            CharSequence charSequenceC = r22Var.c();
            return qd3.j(charSequenceC, iD) ? yd.d(new qd3()).b(charSequenceC.length()) : yd.c();
        }
    }

    public static boolean j(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '*') {
                    i4++;
                } else if (cCharAt == '-') {
                    i2++;
                } else {
                    if (cCharAt != '_') {
                        return false;
                    }
                    i3++;
                }
            }
            i++;
        }
        if (i2 >= 3 && i3 == 0 && i4 == 0) {
            return true;
        }
        if (i3 >= 3 && i2 == 0 && i4 == 0) {
            return true;
        }
        return i4 >= 3 && i2 == 0 && i3 == 0;
    }

    @Override // defpackage.rd
    public md b(r22 r22Var) {
        return md.d();
    }

    @Override // defpackage.rd
    public kd g() {
        return this.a;
    }
}
