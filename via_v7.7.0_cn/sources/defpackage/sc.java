package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class sc {
    public static sc b;
    public long a;

    public static sc a() {
        sc scVar = b;
        if (scVar != null) {
            return scVar;
        }
        sc scVar2 = new sc();
        b = scVar2;
        return scVar2;
    }

    public boolean b() {
        return System.currentTimeMillis() < this.a;
    }

    public void c() {
        this.a = System.currentTimeMillis() + 120000;
    }
}
