package com.google.android.gms.internal.measurement;

import defpackage.f44;
import defpackage.h44;
import defpackage.hf4;
import defpackage.lf4;
import defpackage.o54;
import defpackage.rg4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class t extends g0 implements rg4 {
    public static final /* synthetic */ int zza = 0;
    private static final t zzd;
    private long zzB;
    private int zzC;
    private boolean zzF;
    private int zzI;
    private int zzJ;
    private int zzK;
    private long zzM;
    private long zzN;
    private int zzQ;
    private u zzS;
    private long zzU;
    private long zzV;
    private int zzY;
    private boolean zzZ;
    private boolean zzab;
    private r zzac;
    private long zzag;
    private int zze;
    private int zzf;
    private int zzg;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private int zzs;
    private long zzw;
    private long zzx;
    private boolean zzz;
    private lf4 zzh = g0.s();
    private lf4 zzi = g0.s();
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";
    private String zzt = "";
    private String zzu = "";
    private String zzv = "";
    private String zzy = "";
    private String zzA = "";
    private String zzD = "";
    private String zzE = "";
    private lf4 zzG = g0.s();
    private String zzH = "";
    private String zzL = "";
    private String zzO = "";
    private String zzP = "";
    private String zzR = "";
    private hf4 zzT = g0.p();
    private String zzW = "";
    private String zzX = "";
    private String zzaa = "";
    private String zzad = "";
    private lf4 zzae = g0.s();
    private String zzaf = "";

    static {
        t tVar = new t();
        zzd = tVar;
        g0.y(t.class, tVar);
    }

    public static /* synthetic */ void A0(t tVar) {
        tVar.zze &= -268435457;
        tVar.zzL = zzd.zzL;
    }

    public static /* synthetic */ void B0(t tVar, long j) {
        tVar.zze |= 536870912;
        tVar.zzM = j;
    }

    public static /* synthetic */ void E0(t tVar, Iterable iterable) {
        tVar.f1();
        d0.i(iterable, tVar.zzh);
    }

    public static /* synthetic */ void F0(t tVar, String str) {
        str.getClass();
        tVar.zzf |= 8192;
        tVar.zzad = str;
    }

    public static /* synthetic */ void G0(t tVar) {
        tVar.zzf &= -8193;
        tVar.zzad = zzd.zzad;
    }

    public static /* synthetic */ void H0(t tVar, Iterable iterable) {
        lf4 lf4Var = tVar.zzae;
        if (!lf4Var.b()) {
            tVar.zzae = g0.t(lf4Var);
        }
        d0.i(iterable, tVar.zzae);
    }

    public static /* synthetic */ void J0(t tVar, String str) {
        str.getClass();
        tVar.zzf |= 16384;
        tVar.zzaf = str;
    }

    public static /* synthetic */ void K0(t tVar, long j) {
        tVar.zzf |= 32768;
        tVar.zzag = j;
    }

    public static /* synthetic */ void L0(t tVar, int i) {
        tVar.f1();
        tVar.zzh.remove(i);
    }

    public static /* synthetic */ void M0(t tVar, int i, x xVar) {
        xVar.getClass();
        tVar.g1();
        tVar.zzi.set(i, xVar);
    }

    public static /* synthetic */ void N0(t tVar, x xVar) {
        xVar.getClass();
        tVar.g1();
        tVar.zzi.add(xVar);
    }

    public static /* synthetic */ void O0(t tVar, Iterable iterable) {
        tVar.g1();
        d0.i(iterable, tVar.zzi);
    }

    public static /* synthetic */ void P0(t tVar, int i) {
        tVar.g1();
        tVar.zzi.remove(i);
    }

    public static /* synthetic */ void Q0(t tVar, long j) {
        tVar.zze |= 2;
        tVar.zzj = j;
    }

    public static /* synthetic */ void R0(t tVar, long j) {
        tVar.zze |= 4;
        tVar.zzk = j;
    }

    public static /* synthetic */ void S0(t tVar, long j) {
        tVar.zze |= 8;
        tVar.zzl = j;
    }

    public static o54 S1() {
        return (o54) zzd.l();
    }

    public static /* synthetic */ void T(t tVar) {
        tVar.zze &= Integer.MAX_VALUE;
        tVar.zzO = zzd.zzO;
    }

    public static /* synthetic */ void T0(t tVar, long j) {
        tVar.zze |= 16;
        tVar.zzm = j;
    }

    public static /* synthetic */ void U(t tVar, int i) {
        tVar.zzf |= 2;
        tVar.zzQ = i;
    }

    public static /* synthetic */ void U0(t tVar) {
        tVar.zze &= -17;
        tVar.zzm = 0L;
    }

    public static /* synthetic */ void V(t tVar, int i, o oVar) {
        oVar.getClass();
        tVar.f1();
        tVar.zzh.set(i, oVar);
    }

    public static /* synthetic */ void V0(t tVar, long j) {
        tVar.zze |= 32;
        tVar.zzn = j;
    }

    public static /* synthetic */ void W(t tVar, String str) {
        str.getClass();
        tVar.zzf |= 4;
        tVar.zzR = str;
    }

    public static /* synthetic */ void W0(t tVar) {
        tVar.zze &= -33;
        tVar.zzn = 0L;
    }

    public static /* synthetic */ void X(t tVar, u uVar) {
        uVar.getClass();
        tVar.zzS = uVar;
        tVar.zzf |= 8;
    }

    public static /* synthetic */ void X0(t tVar, String str) {
        tVar.zze |= 64;
        tVar.zzo = "android";
    }

    public static /* synthetic */ void Y(t tVar, Iterable iterable) {
        hf4 hf4Var = tVar.zzT;
        if (!hf4Var.b()) {
            int size = hf4Var.size();
            tVar.zzT = hf4Var.j(size == 0 ? 10 : size + size);
        }
        d0.i(iterable, tVar.zzT);
    }

    public static /* synthetic */ void Y0(t tVar, String str) {
        str.getClass();
        tVar.zze |= 128;
        tVar.zzp = str;
    }

    public static /* synthetic */ void Z(t tVar, o oVar) {
        oVar.getClass();
        tVar.f1();
        tVar.zzh.add(oVar);
    }

    public static /* synthetic */ void Z0(t tVar) {
        tVar.zze &= -129;
        tVar.zzp = zzd.zzp;
    }

    public static /* synthetic */ void a0(t tVar, long j) {
        tVar.zzf |= 16;
        tVar.zzU = j;
    }

    public static /* synthetic */ void a1(t tVar, String str) {
        str.getClass();
        tVar.zze |= 256;
        tVar.zzq = str;
    }

    public static /* synthetic */ void b0(t tVar, long j) {
        tVar.zzf |= 32;
        tVar.zzV = j;
    }

    public static /* synthetic */ void b1(t tVar) {
        tVar.zze &= -257;
        tVar.zzq = zzd.zzq;
    }

    public static /* synthetic */ void c0(t tVar, String str) {
        tVar.zzf |= 128;
        tVar.zzX = str;
    }

    public static /* synthetic */ void c1(t tVar, String str) {
        str.getClass();
        tVar.zze |= 512;
        tVar.zzr = str;
    }

    public static /* synthetic */ void d1(t tVar, int i) {
        tVar.zze |= 1024;
        tVar.zzs = i;
    }

    public static /* synthetic */ void e0(t tVar, String str) {
        str.getClass();
        tVar.zze |= 2048;
        tVar.zzt = str;
    }

    public static /* synthetic */ void f0(t tVar, String str) {
        str.getClass();
        tVar.zze |= 4096;
        tVar.zzu = str;
    }

    public static /* synthetic */ void g0(t tVar, String str) {
        str.getClass();
        tVar.zze |= 8192;
        tVar.zzv = str;
    }

    public static /* synthetic */ void h0(t tVar, long j) {
        tVar.zze |= 16384;
        tVar.zzw = j;
    }

    public static /* synthetic */ void i0(t tVar, long j) {
        tVar.zze |= 32768;
        tVar.zzx = 79000L;
    }

    public static /* synthetic */ void j0(t tVar, String str) {
        str.getClass();
        tVar.zze |= 65536;
        tVar.zzy = str;
    }

    public static /* synthetic */ void k0(t tVar) {
        tVar.zze &= -65537;
        tVar.zzy = zzd.zzy;
    }

    public static /* synthetic */ void l0(t tVar, boolean z) {
        tVar.zze |= 131072;
        tVar.zzz = z;
    }

    public static /* synthetic */ void m0(t tVar) {
        tVar.zze &= -131073;
        tVar.zzz = false;
    }

    public static /* synthetic */ void n0(t tVar, String str) {
        str.getClass();
        tVar.zze |= 262144;
        tVar.zzA = str;
    }

    public static /* synthetic */ void o0(t tVar) {
        tVar.zze &= -262145;
        tVar.zzA = zzd.zzA;
    }

    public static /* synthetic */ void p0(t tVar, long j) {
        tVar.zze |= 524288;
        tVar.zzB = j;
    }

    public static /* synthetic */ void q0(t tVar, int i) {
        tVar.zze |= 1048576;
        tVar.zzC = i;
    }

    public static /* synthetic */ void r0(t tVar, String str) {
        tVar.zze |= 2097152;
        tVar.zzD = str;
    }

    public static /* synthetic */ void s0(t tVar) {
        tVar.zze &= -2097153;
        tVar.zzD = zzd.zzD;
    }

    public static /* synthetic */ void t0(t tVar, String str) {
        str.getClass();
        tVar.zze |= 4194304;
        tVar.zzE = str;
    }

    public static /* synthetic */ void u0(t tVar, boolean z) {
        tVar.zze |= 8388608;
        tVar.zzF = z;
    }

    public static /* synthetic */ void v0(t tVar, Iterable iterable) {
        lf4 lf4Var = tVar.zzG;
        if (!lf4Var.b()) {
            tVar.zzG = g0.t(lf4Var);
        }
        d0.i(iterable, tVar.zzG);
    }

    public static /* synthetic */ void x0(t tVar, String str) {
        str.getClass();
        tVar.zze |= 16777216;
        tVar.zzH = str;
    }

    public static /* synthetic */ void y0(t tVar, int i) {
        tVar.zze |= 33554432;
        tVar.zzI = i;
    }

    public static /* synthetic */ void z0(t tVar, int i) {
        tVar.zze |= 1;
        tVar.zzg = 1;
    }

    public final boolean A1() {
        return (this.zze & 32768) != 0;
    }

    public final int B1() {
        return this.zzh.size();
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zzd, "\u00015\u0000\u0002\u0001C5\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/", new Object[]{"zze", "zzf", "zzg", "zzh", o.class, "zzi", x.class, "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzm", "zzF", "zzG", m.class, "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", h44.a, "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag"});
        }
        if (i2 == 3) {
            return new t();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new o54(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    public final boolean C0() {
        return this.zzz;
    }

    public final int C1() {
        return this.zzg;
    }

    public final String D() {
        return this.zzt;
    }

    public final boolean D0() {
        return this.zzF;
    }

    public final int D1() {
        return this.zzQ;
    }

    public final String E() {
        return this.zzv;
    }

    public final int E1() {
        return this.zzs;
    }

    public final String F() {
        return this.zzX;
    }

    public final int F1() {
        return this.zzi.size();
    }

    public final String G() {
        return this.zzq;
    }

    public final long G1() {
        return this.zzM;
    }

    public final String H() {
        return this.zzO;
    }

    public final long H1() {
        return this.zzB;
    }

    public final String I() {
        return this.zzH;
    }

    public final long I1() {
        return this.zzU;
    }

    public final String J() {
        return this.zzE;
    }

    public final long J1() {
        return this.zzl;
    }

    public final String K() {
        return this.zzD;
    }

    public final long K1() {
        return this.zzw;
    }

    public final String L() {
        return this.zzp;
    }

    public final long L1() {
        return this.zzn;
    }

    public final String M() {
        return this.zzo;
    }

    public final long M1() {
        return this.zzm;
    }

    public final String N() {
        return this.zzy;
    }

    public final long N1() {
        return this.zzk;
    }

    public final String O() {
        return this.zzad;
    }

    public final long O1() {
        return this.zzag;
    }

    public final String P() {
        return this.zzr;
    }

    public final long P1() {
        return this.zzj;
    }

    public final List Q() {
        return this.zzG;
    }

    public final long Q1() {
        return this.zzx;
    }

    public final List R() {
        return this.zzh;
    }

    public final o R1(int i) {
        return (o) this.zzh.get(i);
    }

    public final List S() {
        return this.zzi;
    }

    public final x U1(int i) {
        return (x) this.zzi.get(i);
    }

    public final String V1() {
        return this.zzR;
    }

    public final String W1() {
        return this.zzu;
    }

    public final String X1() {
        return this.zzA;
    }

    public final int d0() {
        return this.zzI;
    }

    public final int e1() {
        return this.zzC;
    }

    public final void f1() {
        lf4 lf4Var = this.zzh;
        if (lf4Var.b()) {
            return;
        }
        this.zzh = g0.t(lf4Var);
    }

    public final void g1() {
        lf4 lf4Var = this.zzi;
        if (lf4Var.b()) {
            return;
        }
        this.zzi = g0.t(lf4Var);
    }

    public final boolean h1() {
        return (this.zze & 33554432) != 0;
    }

    public final boolean i1() {
        return (this.zze & 1048576) != 0;
    }

    public final boolean j1() {
        return (this.zze & 536870912) != 0;
    }

    public final boolean k1() {
        return (this.zzf & 128) != 0;
    }

    public final boolean l1() {
        return (this.zze & 524288) != 0;
    }

    public final boolean m1() {
        return (this.zzf & 16) != 0;
    }

    public final boolean n1() {
        return (this.zze & 8) != 0;
    }

    public final boolean o1() {
        return (this.zze & 16384) != 0;
    }

    public final boolean p1() {
        return (this.zze & 131072) != 0;
    }

    public final boolean q1() {
        return (this.zze & 32) != 0;
    }

    public final boolean r1() {
        return (this.zze & 16) != 0;
    }

    public final boolean s1() {
        return (this.zze & 1) != 0;
    }

    public final boolean t1() {
        return (this.zzf & 2) != 0;
    }

    public final boolean u1() {
        return (this.zze & 8388608) != 0;
    }

    public final boolean v1() {
        return (this.zzf & 8192) != 0;
    }

    public final boolean w1() {
        return (this.zze & 4) != 0;
    }

    public final boolean x1() {
        return (this.zzf & 32768) != 0;
    }

    public final boolean y1() {
        return (this.zze & 1024) != 0;
    }

    public final boolean z1() {
        return (this.zze & 2) != 0;
    }
}
