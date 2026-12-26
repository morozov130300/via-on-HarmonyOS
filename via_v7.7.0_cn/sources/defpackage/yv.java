package defpackage;

import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yv {
    public final yg2 a;
    public final oh2 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public final long a;
        public final yg2 b;
        public final oh2 c;
        public Date d;
        public String e;
        public Date f;
        public String g;
        public Date h;
        public long i;
        public long j;
        public String k;
        public int l;

        public a(long j, yg2 yg2Var, oh2 oh2Var) {
            this.l = -1;
            this.a = j;
            this.b = yg2Var;
            this.c = oh2Var;
            if (oh2Var != null) {
                this.i = oh2Var.p();
                this.j = oh2Var.n();
                hb1 hb1VarH = oh2Var.h();
                int i = hb1VarH.i();
                for (int i2 = 0; i2 < i; i2++) {
                    String strE = hb1VarH.e(i2);
                    String strJ = hb1VarH.j(i2);
                    if ("Date".equalsIgnoreCase(strE)) {
                        this.d = ie1.b(strJ);
                        this.e = strJ;
                    } else if ("Expires".equalsIgnoreCase(strE)) {
                        this.h = ie1.b(strJ);
                    } else if ("Last-Modified".equalsIgnoreCase(strE)) {
                        this.f = ie1.b(strJ);
                        this.g = strJ;
                    } else if ("ETag".equalsIgnoreCase(strE)) {
                        this.k = strJ;
                    } else if ("Age".equalsIgnoreCase(strE)) {
                        this.l = le1.d(strJ, -1);
                    }
                }
            }
        }

        public static boolean e(yg2 yg2Var) {
            return (yg2Var.c("If-Modified-Since") == null && yg2Var.c("If-None-Match") == null) ? false : true;
        }

        public final long a() {
            Date date = this.d;
            long jMax = date != null ? Math.max(0L, this.j - date.getTime()) : 0L;
            int i = this.l;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.j;
            return jMax + (j - this.i) + (this.a - j);
        }

        public final long b() {
            vv vvVarB = this.c.b();
            if (vvVarB.d() != -1) {
                return TimeUnit.SECONDS.toMillis(vvVarB.d());
            }
            if (this.h != null) {
                Date date = this.d;
                long time = this.h.getTime() - (date != null ? date.getTime() : this.j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f != null && this.c.o().h().z() == null) {
                Date date2 = this.d;
                long time2 = (date2 != null ? date2.getTime() : this.i) - this.f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        public yv c() {
            yv yvVarD = d();
            return (yvVarD.a == null || !this.b.b().j()) ? yvVarD : new yv(null, null);
        }

        public final yv d() {
            String str;
            oh2 oh2Var = this.c;
            yg2 yg2Var = this.b;
            if (oh2Var == null) {
                return new yv(yg2Var, null);
            }
            if (yg2Var.e() && this.c.e() == null) {
                return new yv(this.b, null);
            }
            boolean zA = yv.a(this.c, this.b);
            yg2 yg2Var2 = this.b;
            if (!zA) {
                return new yv(yg2Var2, null);
            }
            vv vvVarB = yg2Var2.b();
            if (vvVarB.h() || e(this.b)) {
                return new yv(this.b, null);
            }
            vv vvVarB2 = this.c.b();
            long jA = a();
            long jB = b();
            int iD = vvVarB.d();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (iD != -1) {
                jB = Math.min(jB, timeUnit.toMillis(vvVarB.d()));
            }
            long millis = 0;
            long millis2 = vvVarB.f() != -1 ? timeUnit.toMillis(vvVarB.f()) : 0L;
            if (!vvVarB2.g() && vvVarB.e() != -1) {
                millis = timeUnit.toMillis(vvVarB.e());
            }
            if (!vvVarB2.h()) {
                long j = millis2 + jA;
                if (j < millis + jB) {
                    oh2.a aVarL = this.c.l();
                    if (j >= jB) {
                        aVarL.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > 86400000 && f()) {
                        aVarL.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new yv(null, aVarL.c());
                }
            }
            String str2 = this.k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                str = "If-Modified-Since";
                if (this.f != null) {
                    str2 = this.g;
                } else {
                    if (this.d == null) {
                        return new yv(this.b, null);
                    }
                    str2 = this.e;
                }
            }
            hb1.a aVarG = this.b.d().g();
            th1.a.b(aVarG, str, str2);
            return new yv(this.b.g().d(aVarG.d()).b(), this.c);
        }

        public final boolean f() {
            return this.c.b().d() == -1 && this.h == null;
        }
    }

    public yv(yg2 yg2Var, oh2 oh2Var) {
        this.a = yg2Var;
        this.b = oh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.b().b() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(defpackage.oh2 r3, defpackage.yg2 r4) {
        /*
            int r0 = r3.d()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.f(r0)
            if (r0 != 0) goto L5a
            vv r0 = r3.b()
            int r0 = r0.d()
            r1 = -1
            if (r0 != r1) goto L5a
            vv r0 = r3.b()
            boolean r0 = r0.c()
            if (r0 != 0) goto L5a
            vv r0 = r3.b()
            boolean r0 = r0.b()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            vv r3 = r3.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L70
            vv r3 = r4.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L70
            r3 = 1
            return r3
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv.a(oh2, yg2):boolean");
    }
}
