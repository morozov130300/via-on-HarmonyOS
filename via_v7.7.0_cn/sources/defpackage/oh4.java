package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class oh4 extends qh4 {
    public oh4(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // defpackage.qh4
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // defpackage.qh4
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    /* JADX WARN: Failed to inline method: rh4.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: rh4.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: rh4.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: rh4.n(java.lang.Object, long, boolean):void */
    @Override // defpackage.qh4
    public final void c(Object obj, long j, boolean z) {
        if (rh4.h) {
            rh4.n(obj, j, z);
        } else {
            rh4.o(obj, j, z);
        }
    }

    @Override // defpackage.qh4
    public final void d(Object obj, long j, byte b) {
        if (rh4.h) {
            rh4.d(obj, j, b);
        } else {
            rh4.e(obj, j, b);
        }
    }

    @Override // defpackage.qh4
    public final void e(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.qh4
    public final void f(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.qh4
    public final boolean g(Object obj, long j) {
        return rh4.h ? rh4.y(obj, j) : rh4.z(obj, j);
    }
}
