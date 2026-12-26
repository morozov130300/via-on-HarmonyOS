package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public final tc a;
    public final z71 b;

    public r(tc tcVar) {
        this.a = tcVar;
        this.b = new z71(tcVar);
    }

    public static r a(tc tcVar) {
        if (tcVar.k(1)) {
            return new g(tcVar);
        }
        if (!tcVar.k(2)) {
            return new q4(tcVar);
        }
        int iG = z71.g(tcVar, 1, 4);
        if (iG == 4) {
            return new a(tcVar);
        }
        if (iG == 5) {
            return new b(tcVar);
        }
        int iG2 = z71.g(tcVar, 1, 5);
        if (iG2 == 12) {
            return new c(tcVar);
        }
        if (iG2 == 13) {
            return new d(tcVar);
        }
        switch (z71.g(tcVar, 1, 7)) {
            case 56:
                return new e(tcVar, "310", "11");
            case 57:
                return new e(tcVar, "320", "11");
            case 58:
                return new e(tcVar, "310", "13");
            case 59:
                return new e(tcVar, "320", "13");
            case 60:
                return new e(tcVar, "310", "15");
            case 61:
                return new e(tcVar, "320", "15");
            case 62:
                return new e(tcVar, "310", "17");
            case 63:
                return new e(tcVar, "320", "17");
            default:
                ig2.a("unknown decoder: ", tcVar);
                return null;
        }
    }

    public final z71 b() {
        return this.b;
    }

    public final tc c() {
        return this.a;
    }

    public abstract String d();
}
