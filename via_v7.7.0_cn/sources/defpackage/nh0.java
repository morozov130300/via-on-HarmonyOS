package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nh0 implements ch3 {
    public final List a = new ArrayList();

    @Override // defpackage.ch3
    public boolean a(Class cls) {
        int i = 0;
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (((ah3) this.a.get(size)).a() == cls) {
                i++;
                this.a.remove(size);
            }
        }
        return i > 0;
    }

    @Override // defpackage.ch3
    public int b(Class cls) {
        int size = this.a.size();
        int i = 0;
        while (true) {
            List list = this.a;
            if (i >= size) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (((ah3) this.a.get(i2)).a().isAssignableFrom(cls)) {
                        return i2;
                    }
                }
                return -1;
            }
            if (((ah3) list.get(i)).a() == cls) {
                return i;
            }
            i++;
        }
    }

    @Override // defpackage.ch3
    public void c(ah3 ah3Var) {
        this.a.add(ah3Var);
    }

    @Override // defpackage.ch3
    public ah3 getType(int i) {
        return (ah3) this.a.get(i);
    }
}
