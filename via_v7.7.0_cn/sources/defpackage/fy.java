package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class fy {
    public static final fy e = new a().b();
    public final me3 a;
    public final List b;
    public final ca1 c;
    public final String d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public me3 a = null;
        public List b = new ArrayList();
        public ca1 c = null;
        public String d = "";

        public a a(kp1 kp1Var) {
            this.b.add(kp1Var);
            return this;
        }

        public fy b() {
            return new fy(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
        }

        public a c(String str) {
            this.d = str;
            return this;
        }

        public a d(ca1 ca1Var) {
            this.c = ca1Var;
            return this;
        }

        public a e(me3 me3Var) {
            this.a = me3Var;
            return this;
        }
    }

    public fy(me3 me3Var, List list, ca1 ca1Var, String str) {
        this.a = me3Var;
        this.b = list;
        this.c = ca1Var;
        this.d = str;
    }

    public static a e() {
        return new a();
    }

    public String a() {
        return this.d;
    }

    public ca1 b() {
        return this.c;
    }

    public List c() {
        return this.b;
    }

    public me3 d() {
        return this.a;
    }

    public byte[] f() {
        return j92.a(this);
    }
}
