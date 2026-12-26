package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class r92 {
    public final List a;
    public final List b;
    public final boolean c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public boolean c = false;
        public final List a = new ArrayList();
        public final List b = new ArrayList();

        public a a(String str) {
            this.b.add(str);
            return this;
        }

        public a b() {
            return c("*");
        }

        public a c(String str) {
            this.a.add(new b(str, "direct://"));
            return this;
        }

        public a d(String str) {
            this.a.add(new b(str));
            return this;
        }

        public r92 e() {
            return new r92(h(), f(), i());
        }

        public final List f() {
            return this.b;
        }

        public a g() {
            return a("<local>");
        }

        public final List h() {
            return this.a;
        }

        public final boolean i() {
            return this.c;
        }

        public a j(boolean z) {
            this.c = z;
            return this;
        }
    }

    public r92(List list, List list2, boolean z) {
        this.a = list;
        this.b = list2;
        this.c = z;
    }

    public List a() {
        return Collections.unmodifiableList(this.b);
    }

    public List b() {
        return Collections.unmodifiableList(this.a);
    }

    public boolean c() {
        return this.c;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public final String a;
        public final String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public b(String str) {
            this("*", str);
        }
    }
}
