package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ve4 extends fb4 {
    public static final WeakReference f = new WeakReference(null);
    public WeakReference e;

    public ve4(byte[] bArr) {
        super(bArr);
        this.e = f;
    }

    @Override // defpackage.fb4
    public final byte[] Z() {
        byte[] bArrA0;
        synchronized (this) {
            try {
                bArrA0 = (byte[]) this.e.get();
                if (bArrA0 == null) {
                    bArrA0 = a0();
                    this.e = new WeakReference(bArrA0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrA0;
    }

    public abstract byte[] a0();
}
