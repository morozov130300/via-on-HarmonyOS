package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class at1 implements o43 {
    public final int a;
    public final o43[] b;
    public final bt1 c;

    public at1(int i, o43... o43VarArr) {
        this.a = i;
        this.b = o43VarArr;
        this.c = new bt1(i);
    }

    @Override // defpackage.o43
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (o43 o43Var : this.b) {
            if (stackTraceElementArrA.length <= this.a) {
                break;
            }
            stackTraceElementArrA = o43Var.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > this.a ? this.c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }
}
