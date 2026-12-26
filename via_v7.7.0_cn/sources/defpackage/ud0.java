package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ud0 implements uh2 {
    public de2 a;
    public List b = new ArrayList();

    public ud0(de2 de2Var) {
        this.a = de2Var;
    }

    @Override // defpackage.uh2
    public void a(th2 th2Var) {
        this.b.add(th2Var);
    }

    public sh2 b(pc pcVar) {
        this.b.clear();
        try {
            de2 de2Var = this.a;
            return de2Var instanceof pt1 ? ((pt1) de2Var).d(pcVar) : de2Var.b(pcVar);
        } catch (Exception unused) {
            return null;
        } finally {
            this.a.reset();
        }
    }

    public sh2 c(dq1 dq1Var) {
        return b(e(dq1Var));
    }

    public List d() {
        return new ArrayList(this.b);
    }

    public pc e(dq1 dq1Var) {
        return new pc(new we1(dq1Var));
    }
}
