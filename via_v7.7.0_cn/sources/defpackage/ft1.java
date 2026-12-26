package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ft1 extends ud0 {
    public boolean c;

    public ft1(de2 de2Var) {
        super(de2Var);
        this.c = true;
    }

    @Override // defpackage.ud0
    public pc e(dq1 dq1Var) {
        if (this.c) {
            this.c = false;
            return new pc(new we1(dq1Var.e()));
        }
        this.c = true;
        return new pc(new we1(dq1Var));
    }
}
