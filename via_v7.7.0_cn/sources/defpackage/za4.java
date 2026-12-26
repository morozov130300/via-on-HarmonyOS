package defpackage;

import com.google.android.gms.internal.measurement.zzja;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class za4 extends ua4 {
    public za4() {
        super(4);
    }

    public final za4 a(Object... objArr) {
        kb4.b(objArr, 15);
        int i = this.b;
        int i2 = i + 15;
        Object[] objArrCopyOf = this.a;
        int length = objArrCopyOf.length;
        if (length < i2) {
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                int iHighestOneBit = Integer.highestOneBit(i + 14);
                i3 = iHighestOneBit + iHighestOneBit;
            }
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            this.a = objArrCopyOf;
            this.c = false;
        } else if (this.c) {
            objArrCopyOf = (Object[]) objArrCopyOf.clone();
            this.a = objArrCopyOf;
            this.c = false;
        }
        System.arraycopy(objArr, 0, objArrCopyOf, this.b, 15);
        this.b += 15;
        return this;
    }

    public final zzja b() {
        this.c = true;
        return zzja.zzg(this.a, this.b);
    }
}
