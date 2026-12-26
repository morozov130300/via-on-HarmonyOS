package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ac1 {
    public static final b d = new b(null);
    public static final ac1 e;
    public static final ac1 f;
    public final boolean a;
    public final a b;
    public final c c;

    static {
        a.C0000a c0000a = a.j;
        a aVarA = c0000a.a();
        c.a aVar = c.h;
        e = new ac1(false, aVarA, aVar.a());
        f = new ac1(true, c0000a.a(), aVar.a());
    }

    public ac1(boolean z, a aVar, c cVar) {
        aVar.getClass();
        cVar.getClass();
        this.a = z;
        this.b = aVar;
        this.c = cVar;
    }

    public final a b() {
        return this.b;
    }

    public final boolean c() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HexFormat(\n    upperCase = ");
        sb.append(this.a);
        sb.append(",\n    bytes = BytesHexFormat(\n");
        this.b.b(sb, "        ").append('\n');
        sb.append("    ),");
        sb.append('\n');
        sb.append("    number = NumberHexFormat(");
        sb.append('\n');
        this.c.b(sb, "        ").append('\n');
        sb.append("    )");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public static final C0000a j = new C0000a(null);
        public static final a k = new a(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");
        public final int a;
        public final int b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;
        public final boolean g;
        public final boolean h;
        public final boolean i;

        public a(int i, int i2, String str, String str2, String str3, String str4) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            this.a = i;
            this.b = i2;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = str4;
            this.g = i == Integer.MAX_VALUE && i2 == Integer.MAX_VALUE;
            this.h = str3.length() == 0 && str4.length() == 0 && str2.length() <= 1;
            this.i = bc1.b(str) || bc1.b(str2) || bc1.b(str3) || bc1.b(str4);
        }

        public final StringBuilder b(StringBuilder sb, String str) {
            sb.getClass();
            str.getClass();
            sb.append(str);
            sb.append("bytesPerLine = ");
            sb.append(this.a);
            sb.append(",");
            sb.append('\n');
            sb.append(str);
            sb.append("bytesPerGroup = ");
            sb.append(this.b);
            sb.append(",");
            sb.append('\n');
            sb.append(str);
            sb.append("groupSeparator = \"");
            sb.append(this.c);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("byteSeparator = \"");
            sb.append(this.d);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("bytePrefix = \"");
            sb.append(this.e);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("byteSuffix = \"");
            sb.append(this.f);
            sb.append("\"");
            return sb;
        }

        public final String c() {
            return this.e;
        }

        public final String d() {
            return this.d;
        }

        public final String e() {
            return this.f;
        }

        public final int f() {
            return this.b;
        }

        public final int g() {
            return this.a;
        }

        public final String h() {
            return this.c;
        }

        public final boolean i() {
            return this.g;
        }

        public final boolean j() {
            return this.h;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("BytesHexFormat(\n");
            b(sb, "    ").append('\n');
            sb.append(")");
            return sb.toString();
        }

        /* JADX INFO: renamed from: ac1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class C0000a {
            public /* synthetic */ C0000a(xe0 xe0Var) {
                this();
            }

            public final a a() {
                return a.k;
            }

            public C0000a() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c {
        public static final a h = new a(null);
        public static final c i = new c("", "", false, 1);
        public final String a;
        public final String b;
        public final boolean c;
        public final int d;
        public final boolean e;
        public final boolean f;
        public final boolean g;

        public c(String str, String str2, boolean z, int i2) {
            str.getClass();
            str2.getClass();
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = i2;
            boolean z2 = str.length() == 0 && str2.length() == 0;
            this.e = z2;
            this.f = z2 && i2 == 1;
            this.g = bc1.b(str) || bc1.b(str2);
        }

        public final StringBuilder b(StringBuilder sb, String str) {
            sb.getClass();
            str.getClass();
            sb.append(str);
            sb.append("prefix = \"");
            sb.append(this.a);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("suffix = \"");
            sb.append(this.b);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("removeLeadingZeros = ");
            sb.append(this.c);
            sb.append(',');
            sb.append('\n');
            sb.append(str);
            sb.append("minLength = ");
            sb.append(this.d);
            return sb;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("NumberHexFormat(\n");
            b(sb, "    ").append('\n');
            sb.append(")");
            return sb.toString();
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class a {
            public /* synthetic */ a(xe0 xe0Var) {
                this();
            }

            public final c a() {
                return c.i;
            }

            public a() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public /* synthetic */ b(xe0 xe0Var) {
            this();
        }

        public final ac1 a() {
            return ac1.e;
        }

        public b() {
        }
    }
}
