package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableCell;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qa3 extends w {
    public final ua3 a;
    public final b b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TableCell.Alignment.values().length];
            a = iArr;
            try {
                iArr[TableCell.Alignment.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TableCell.Alignment.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final ua3 a;
        public List b;
        public boolean c;
        public int d;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements ar1.c {
            public a() {
            }

            @Override // ar1.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(ar1 ar1Var, TableCell tableCell) {
                int length = ar1Var.length();
                ar1Var.F(tableCell);
                if (b.this.b == null) {
                    b.this.b = new ArrayList(2);
                }
                b.this.b.add(new sa3.b(b.i(tableCell.m()), ar1Var.builder().i(length)));
                b.this.c = tableCell.n();
            }
        }

        /* JADX INFO: renamed from: qa3$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class C0049b implements ar1.c {
            public C0049b() {
            }

            @Override // ar1.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(ar1 ar1Var, pa3 pa3Var) {
                b.this.j(ar1Var, pa3Var);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class c implements ar1.c {
            public c() {
            }

            @Override // ar1.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(ar1 ar1Var, ra3 ra3Var) {
                b.this.j(ar1Var, ra3Var);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class d implements ar1.c {
            public d() {
            }

            @Override // ar1.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(ar1 ar1Var, oa3 oa3Var) {
                ar1Var.F(oa3Var);
                b.this.d = 0;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class e implements ar1.c {
            public e() {
            }

            @Override // ar1.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(ar1 ar1Var, ma3 ma3Var) {
                ar1Var.c(ma3Var);
                int length = ar1Var.length();
                ar1Var.F(ma3Var);
                ar1Var.d(length, new ta3());
                ar1Var.j(ma3Var);
            }
        }

        public b(ua3 ua3Var) {
            this.a = ua3Var;
        }

        public static int i(TableCell.Alignment alignment) {
            if (alignment == null) {
                return 0;
            }
            int i = a.a[alignment.ordinal()];
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    return 0;
                }
            }
            return i2;
        }

        public void g() {
            this.b = null;
            this.c = false;
            this.d = 0;
        }

        public void h(ar1.b bVar) {
            bVar.b(ma3.class, new e()).b(oa3.class, new d()).b(ra3.class, new c()).b(pa3.class, new C0049b()).b(TableCell.class, new a());
        }

        public final void j(ar1 ar1Var, qu1 qu1Var) {
            int length = ar1Var.length();
            ar1Var.F(qu1Var);
            if (this.b != null) {
                b43 b43VarBuilder = ar1Var.builder();
                int length2 = b43VarBuilder.length();
                boolean z = length2 > 0 && '\n' != b43VarBuilder.charAt(length2 - 1);
                if (z) {
                    ar1Var.v();
                }
                b43VarBuilder.append((char) 160);
                sa3 sa3Var = new sa3(this.a, this.b, this.c, this.d % 2 == 1);
                this.d = this.c ? 0 : this.d + 1;
                if (z) {
                    length++;
                }
                ar1Var.d(length, sa3Var);
                this.b = null;
            }
        }
    }

    public qa3(ua3 ua3Var) {
        this.a = ua3Var;
        this.b = new b(ua3Var);
    }

    public static qa3 j(ua3 ua3Var) {
        return new qa3(ua3Var);
    }

    @Override // defpackage.w, defpackage.wq1
    public void e(qu1 qu1Var) {
        this.b.g();
    }

    @Override // defpackage.w, defpackage.wq1
    public void g(p22.b bVar) {
        bVar.h(Collections.singleton(va3.b()));
    }

    @Override // defpackage.w, defpackage.wq1
    public void i(ar1.b bVar) {
        this.b.h(bVar);
    }
}
