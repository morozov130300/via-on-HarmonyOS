package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class f11 implements bc3 {
    public final rl0 c;
    public final rn0 e;
    public final x01 m;
    public final pz1 n;
    public volatile boolean o;

    public f11(rl0 rl0Var, rn0 rn0Var, x01 x01Var, pz1 pz1Var) {
        this.c = rl0Var;
        this.e = rn0Var;
        this.m = x01Var;
        this.n = pz1Var;
    }

    @Override // defpackage.bc3
    public void a() {
        this.o = true;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:141:0x0203  */
    /* JADX WARN: Code duplicated, block: B:143:0x0209  */
    /* JADX WARN: Code duplicated, block: B:145:0x0225  */
    /* JADX WARN: Code duplicated, block: B:147:0x0229  */
    /* JADX WARN: Code duplicated, block: B:149:0x0235  */
    /* JADX WARN: Code duplicated, block: B:174:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0161 A[EDGE_INSN: B:177:0x0161->B:67:0x0161 BREAK  A[LOOP:0: B:51:0x0128->B:58:0x013c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x005f A[Catch: IOException | IllegalArgumentException -> 0x01e2, IOException -> 0x01e7, TRY_ENTER, TryCatch #20 {IOException | IllegalArgumentException -> 0x01e2, blocks: (B:11:0x0029, B:13:0x003e, B:26:0x0069, B:33:0x009b, B:48:0x010d, B:24:0x005f), top: B:170:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca A[Catch: IOException | IllegalArgumentException -> 0x0057, IOException -> 0x005d, TRY_ENTER, TryCatch #21 {IOException | IllegalArgumentException -> 0x0057, blocks: (B:16:0x004c, B:28:0x007f, B:31:0x0093, B:32:0x009a, B:35:0x00ca, B:37:0x00df, B:39:0x00ed, B:41:0x00f3, B:43:0x00fb, B:44:0x0102, B:45:0x0103, B:46:0x010a), top: B:169:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00df A[Catch: IOException | IllegalArgumentException -> 0x0057, IOException -> 0x005d, TryCatch #21 {IOException | IllegalArgumentException -> 0x0057, blocks: (B:16:0x004c, B:28:0x007f, B:31:0x0093, B:32:0x009a, B:35:0x00ca, B:37:0x00df, B:39:0x00ed, B:41:0x00f3, B:43:0x00fb, B:44:0x0102, B:45:0x0103, B:46:0x010a), top: B:169:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0103 A[Catch: IOException | IllegalArgumentException -> 0x0057, IOException -> 0x005d, TryCatch #21 {IOException | IllegalArgumentException -> 0x0057, blocks: (B:16:0x004c, B:28:0x007f, B:31:0x0093, B:32:0x009a, B:35:0x00ca, B:37:0x00df, B:39:0x00ed, B:41:0x00f3, B:43:0x00fb, B:44:0x0102, B:45:0x0103, B:46:0x010a), top: B:169:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:53:0x012c A[Catch: all -> 0x0164, IOException -> 0x016a, TRY_LEAVE, TryCatch #23 {IOException -> 0x016a, all -> 0x0164, blocks: (B:50:0x0121, B:51:0x0128, B:53:0x012c), top: B:166:0x0121 }] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ol0 call() {
        int i;
        yk0 yk0VarH;
        URI uriCreate;
        int i2;
        uk0 uk0Var;
        rn0 rn0Var;
        uk0 uk0Var2;
        FileInputStream fileInputStream;
        Throwable th;
        yk0 yk0VarH2;
        r01 r01VarA;
        r01 r01Var;
        yk0 yk0VarH3;
        byte[] bArr;
        int i3;
        List listG;
        if (ql0.e(this.c.q())) {
            return ol0.d();
        }
        if (this.o) {
            c(80);
            return ol0.c(yk0.f(1));
        }
        try {
            File file = new File(URI.create(this.c.t()));
            try {
                if (!file.isFile()) {
                    throw new IOException("Local source is missing");
                }
                long length = file.length();
                long j = 0;
                if (this.c.u()) {
                    if (this.c.r() != length) {
                        throw new IOException("Local source length changed");
                    }
                    uriCreate = URI.create(this.c.g());
                    if ("file".equals(uriCreate.getScheme())) {
                        throw new IOException("Source and destination are the same file");
                    }
                    this.c.R(length);
                    this.c.F(true);
                    this.c.z(0L);
                    this.c.x(1);
                    i2 = 0;
                    this.c.O(false);
                    uk0Var = new uk0();
                    uk0Var.n(this.c.j());
                    uk0Var.k(length);
                    rn0Var = this.e;
                    if (rn0Var != null) {
                        rn0Var.m(this.c.j());
                        if (this.e.j(Collections.singletonList(uk0Var))) {
                            throw new IOException("Cannot create copy progress");
                        }
                        listG = this.e.g(this.c.j());
                        if (listG != null) {
                        }
                        throw new IOException("Cannot load copy progress");
                    }
                    uk0Var2 = uk0Var;
                    c(92);
                    fileInputStream = new FileInputStream(file);
                    r01VarA = this.m.a(this.c.g());
                    r01VarA.a(0L);
                    bArr = new byte[65536];
                    while (true) {
                        if (this.o) {
                            i3 = fileInputStream.read(bArr);
                            i = 1;
                            if (i3 != -1) {
                                break;
                                break;
                            }
                            r01VarA.write(bArr, i2, i3);
                            r01Var = r01VarA;
                            long j2 = j + ((long) i3);
                            uk0Var2.i(j2);
                            this.n.a(this.c, uk0Var2, j2, length);
                            j = j2;
                            bArr = bArr;
                            r01VarA = r01Var;
                            i2 = 0;
                        } else {
                            i = 1;
                            break;
                        }
                    }
                    r01 r01Var2 = r01VarA;
                    this.c.z(j);
                    if (!this.o) {
                        throw new IOException("Local copy length mismatch");
                    }
                    r01Var2.b();
                    r01Var2.close();
                    yk0VarH = null;
                    fileInputStream.close();
                } else {
                    try {
                        if (this.c.r() > 0) {
                            if (this.c.r() != length) {
                                throw new IOException("Local source length changed");
                            }
                        }
                        uriCreate = URI.create(this.c.g());
                        if ("file".equals(uriCreate.getScheme()) && file.getCanonicalFile().equals(new File(uriCreate).getCanonicalFile())) {
                            throw new IOException("Source and destination are the same file");
                        }
                        this.c.R(length);
                        this.c.F(true);
                        this.c.z(0L);
                        this.c.x(1);
                        i2 = 0;
                        this.c.O(false);
                        uk0Var = new uk0();
                        uk0Var.n(this.c.j());
                        uk0Var.k(length);
                        rn0Var = this.e;
                        if (rn0Var != null) {
                            rn0Var.m(this.c.j());
                            if (this.e.j(Collections.singletonList(uk0Var))) {
                                throw new IOException("Cannot create copy progress");
                            }
                            listG = this.e.g(this.c.j());
                            if (listG != null || listG.size() != 1) {
                                throw new IOException("Cannot load copy progress");
                            }
                            uk0Var = (uk0) listG.get(0);
                        }
                        uk0Var2 = uk0Var;
                        c(92);
                        fileInputStream = new FileInputStream(file);
                        try {
                            try {
                                r01VarA = this.m.a(this.c.g());
                                try {
                                    r01VarA.a(0L);
                                    bArr = new byte[65536];
                                    while (true) {
                                        if (this.o) {
                                            i = 1;
                                            break;
                                        }
                                        i3 = fileInputStream.read(bArr);
                                        i = 1;
                                        if (i3 != -1) {
                                            break;
                                        }
                                        try {
                                            r01VarA.write(bArr, i2, i3);
                                            r01Var = r01VarA;
                                            long j3 = j + ((long) i3);
                                            try {
                                                try {
                                                    uk0Var2.i(j3);
                                                    this.n.a(this.c, uk0Var2, j3, length);
                                                    j = j3;
                                                    bArr = bArr;
                                                    r01VarA = r01Var;
                                                    i2 = 0;
                                                } catch (IOException e) {
                                                    e = e;
                                                    yk0VarH = yk0.h(12, e);
                                                    try {
                                                        try {
                                                            r01Var.close();
                                                        } catch (IOException e2) {
                                                            yk0VarH3 = yk0VarH == null ? yk0.h(12, e2) : yk0VarH;
                                                            yk0VarH = yk0VarH3;
                                                            fileInputStream.close();
                                                            if (yk0VarH != null) {
                                                                this.c.A(yk0VarH.c());
                                                                this.c.B(yk0VarH.d());
                                                                c(200);
                                                                return ol0.c(yk0VarH);
                                                            }
                                                            if (this.o) {
                                                                c(80);
                                                                return ol0.c(yk0.f(i));
                                                            }
                                                            this.c.A(null);
                                                            this.c.B(null);
                                                            c(100);
                                                            return ol0.d();
                                                        }
                                                        fileInputStream.close();
                                                        if (yk0VarH != null) {
                                                            this.c.A(yk0VarH.c());
                                                            this.c.B(yk0VarH.d());
                                                            c(200);
                                                            return ol0.c(yk0VarH);
                                                        }
                                                        if (this.o) {
                                                            c(80);
                                                            return ol0.c(yk0.f(i));
                                                        }
                                                        this.c.A(null);
                                                        this.c.B(null);
                                                        c(100);
                                                        return ol0.d();
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        yk0VarH2 = yk0VarH;
                                                        th = th;
                                                        try {
                                                            try {
                                                                fileInputStream.close();
                                                                throw th;
                                                            } catch (Throwable th3) {
                                                                th.addSuppressed(th3);
                                                                throw th;
                                                            }
                                                        } catch (IOException | IllegalArgumentException e3) {
                                                            e = e3;
                                                            yk0VarH = yk0VarH2;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                Throwable th5 = th;
                                                try {
                                                    r01Var.close();
                                                    yk0VarH2 = null;
                                                } catch (IOException e4) {
                                                    yk0VarH2 = yk0.h(12, e4);
                                                }
                                                try {
                                                    throw th5;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    th = th;
                                                    fileInputStream.close();
                                                    throw th;
                                                }
                                            }
                                        } catch (IOException e5) {
                                            e = e5;
                                            r01Var = r01VarA;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            r01Var = r01VarA;
                                        }
                                    }
                                    r01 r01Var3 = r01VarA;
                                    this.c.z(j);
                                    if (!this.o && (j != length || file.length() != length)) {
                                        throw new IOException("Local copy length mismatch");
                                    }
                                    r01Var3.b();
                                    try {
                                        r01Var3.close();
                                        yk0VarH = null;
                                    } catch (IOException e6) {
                                        yk0VarH3 = yk0.h(12, e6);
                                        yk0VarH = yk0VarH3;
                                    }
                                } catch (IOException e7) {
                                    e = e7;
                                    r01Var = r01VarA;
                                    i = 1;
                                } catch (Throwable th8) {
                                    th = th8;
                                    r01Var = r01VarA;
                                    i = 1;
                                }
                                try {
                                    fileInputStream.close();
                                } catch (IOException e8) {
                                    e = e8;
                                    if (yk0VarH == null) {
                                        yk0VarH = yk0.h(12, e);
                                    }
                                } catch (IllegalArgumentException e9) {
                                    e = e9;
                                    if (yk0VarH == null) {
                                        yk0VarH = yk0.h(12, e);
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                i = 1;
                                th = th;
                                yk0VarH2 = null;
                                fileInputStream.close();
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            th = th;
                            yk0VarH2 = null;
                            fileInputStream.close();
                            throw th;
                        }
                    } catch (IOException | IllegalArgumentException e10) {
                        e = e10;
                        yk0VarH = null;
                        i = 1;
                    }
                }
                if (yk0VarH != null) {
                    this.c.A(yk0VarH.c());
                    this.c.B(yk0VarH.d());
                    c(200);
                    return ol0.c(yk0VarH);
                }
                if (this.o) {
                    c(80);
                    return ol0.c(yk0.f(i));
                }
                this.c.A(null);
                this.c.B(null);
                c(100);
                return ol0.d();
            } catch (IOException e11) {
                e = e11;
                yk0VarH = null;
            } catch (IllegalArgumentException e12) {
                e = e12;
                yk0VarH = null;
            }
        } catch (IOException | IllegalArgumentException e13) {
            e = e13;
            i = 1;
        }
        yk0VarH = null;
        if (yk0VarH == null) {
            yk0VarH = yk0.h(12, e);
        }
        if (yk0VarH != null) {
            this.c.A(yk0VarH.c());
            this.c.B(yk0VarH.d());
            c(200);
            return ol0.c(yk0VarH);
        }
        if (this.o) {
            c(80);
            return ol0.c(yk0.f(i));
        }
        this.c.A(null);
        this.c.B(null);
        c(100);
        return ol0.d();
    }

    public final void c(int i) {
        int iQ = this.c.q();
        this.c.Q(i);
        this.n.b(this.c, iQ, i);
    }
}
