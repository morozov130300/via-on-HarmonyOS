package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc {
    public static tc a(List list) {
        int size = list.size() * 2;
        int i = size - 1;
        if (((yx0) list.get(list.size() - 1)).c() == null) {
            i = size - 2;
        }
        tc tcVar = new tc(i * 12);
        int i2 = 0;
        int iB = ((yx0) list.get(0)).c().b();
        for (int i3 = 11; i3 >= 0; i3--) {
            if (((1 << i3) & iB) != 0) {
                tcVar.s(i2);
            }
            i2++;
        }
        for (int i4 = 1; i4 < list.size(); i4++) {
            yx0 yx0Var = (yx0) list.get(i4);
            int iB2 = yx0Var.b().b();
            for (int i5 = 11; i5 >= 0; i5--) {
                if (((1 << i5) & iB2) != 0) {
                    tcVar.s(i2);
                }
                i2++;
            }
            if (yx0Var.c() != null) {
                int iB3 = yx0Var.c().b();
                for (int i6 = 11; i6 >= 0; i6--) {
                    if (((1 << i6) & iB3) != 0) {
                        tcVar.s(i2);
                    }
                    i2++;
                }
            }
        }
        return tcVar;
    }
}
