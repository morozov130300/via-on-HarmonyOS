package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sh2 {
    public final String a;
    public final byte[] b;
    public final int c;
    public th2[] d;
    public final BarcodeFormat e;
    public Map f;
    public final long g;

    public sh2(String str, byte[] bArr, th2[] th2VarArr, BarcodeFormat barcodeFormat, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, th2VarArr, barcodeFormat, j);
    }

    public void a(th2[] th2VarArr) {
        th2[] th2VarArr2 = this.d;
        if (th2VarArr2 == null) {
            this.d = th2VarArr;
            return;
        }
        if (th2VarArr == null || th2VarArr.length <= 0) {
            return;
        }
        th2[] th2VarArr3 = new th2[th2VarArr2.length + th2VarArr.length];
        System.arraycopy(th2VarArr2, 0, th2VarArr3, 0, th2VarArr2.length);
        System.arraycopy(th2VarArr, 0, th2VarArr3, th2VarArr2.length, th2VarArr.length);
        this.d = th2VarArr3;
    }

    public BarcodeFormat b() {
        return this.e;
    }

    public byte[] c() {
        return this.b;
    }

    public Map d() {
        return this.f;
    }

    public th2[] e() {
        return this.d;
    }

    public String f() {
        return this.a;
    }

    public void g(Map map) {
        if (map != null) {
            Map map2 = this.f;
            if (map2 == null) {
                this.f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void h(ResultMetadataType resultMetadataType, Object obj) {
        Map enumMap = this.f;
        if (enumMap == null) {
            enumMap = new EnumMap(ResultMetadataType.class);
            this.f = enumMap;
        }
        enumMap.put(resultMetadataType, obj);
    }

    public String toString() {
        return this.a;
    }

    public sh2(String str, byte[] bArr, th2[] th2VarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, th2VarArr, barcodeFormat, System.currentTimeMillis());
    }

    public sh2(String str, byte[] bArr, int i, th2[] th2VarArr, BarcodeFormat barcodeFormat, long j) {
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = th2VarArr;
        this.e = barcodeFormat;
        this.f = null;
        this.g = j;
    }
}
