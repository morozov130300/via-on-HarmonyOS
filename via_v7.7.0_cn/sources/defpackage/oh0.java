package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class oh0 implements tj3 {
    public static oh0 c;
    public final HashMap a = new HashMap();
    public final tw2 b = sg1.f().v();

    public static tj3 d() {
        oh0 oh0Var;
        oh0 oh0Var2 = c;
        if (oh0Var2 != null) {
            return oh0Var2;
        }
        synchronized (oh0.class) {
            try {
                oh0Var = c;
                if (oh0Var == null) {
                    oh0Var = new oh0();
                    c = oh0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oh0Var;
    }

    @Override // defpackage.tj3
    public boolean a() {
        this.a.clear();
        return true;
    }

    @Override // defpackage.tj3
    public boolean b(int i) {
        this.a.remove(Integer.valueOf(i));
        return true;
    }

    @Override // defpackage.tj3
    public String c(int i) {
        String strA = (String) this.a.get(Integer.valueOf(i));
        if (strA == null) {
            rw2 rw2VarD = this.b.d(i);
            if (rw2VarD == null || rw2VarD.h() != 1) {
                this.a.put(Integer.valueOf(i), "");
            } else {
                strA = rw2VarD.a();
                this.a.put(Integer.valueOf(i), strA);
            }
        }
        if (strA == null || strA.isEmpty()) {
            return null;
        }
        return strA;
    }
}
