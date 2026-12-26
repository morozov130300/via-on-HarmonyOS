package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.proto.b;
import defpackage.aw1;
import defpackage.bw1;
import defpackage.fl1;
import defpackage.k92;
import defpackage.m01;
import defpackage.o92;
import defpackage.tl3;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b implements bw1 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final m01 g = m01.a("key").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
    public static final m01 h = m01.a("value").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();
    public static final aw1 i = new aw1() { // from class: l92
        @Override // defpackage.wv0
        public final void a(Object obj, Object obj2) {
            b.b((Map.Entry) obj, (bw1) obj2);
        }
    };
    public OutputStream a;
    public final Map b;
    public final Map c;
    public final aw1 d;
    public final o92 e = new o92(this);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public b(OutputStream outputStream, Map map, Map map2, aw1 aw1Var) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = aw1Var;
    }

    public static /* synthetic */ void b(Map.Entry entry, bw1 bw1Var) {
        bw1Var.a(g, entry.getKey());
        bw1Var.a(h, entry.getValue());
    }

    public static ByteBuffer o(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static Protobuf t(m01 m01Var) {
        Protobuf protobuf = (Protobuf) m01Var.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public static int u(m01 m01Var) {
        Protobuf protobuf = (Protobuf) m01Var.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // defpackage.bw1
    public bw1 a(m01 m01Var, Object obj) {
        return h(m01Var, obj, true);
    }

    public bw1 c(m01 m01Var, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        v((u(m01Var) << 3) | 1);
        this.a.write(o(8).putDouble(d).array());
        return this;
    }

    public bw1 g(m01 m01Var, float f2, boolean z) throws IOException {
        if (z && f2 == 0.0f) {
            return this;
        }
        v((u(m01Var) << 3) | 5);
        this.a.write(o(4).putFloat(f2).array());
        return this;
    }

    public bw1 h(m01 m01Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    v((u(m01Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    v(bytes.length);
                    this.a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(m01Var, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    q(i, m01Var, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return c(m01Var, ((Double) obj).doubleValue(), z);
                }
                if (obj instanceof Float) {
                    return g(m01Var, ((Float) obj).floatValue(), z);
                }
                if (obj instanceof Number) {
                    return l(m01Var, ((Number) obj).longValue(), z);
                }
                if (obj instanceof Boolean) {
                    return n(m01Var, ((Boolean) obj).booleanValue(), z);
                }
                if (!(obj instanceof byte[])) {
                    aw1 aw1Var = (aw1) this.b.get(obj.getClass());
                    if (aw1Var != null) {
                        return q(aw1Var, m01Var, obj, z);
                    }
                    tl3 tl3Var = (tl3) this.c.get(obj.getClass());
                    if (tl3Var != null) {
                        return r(tl3Var, m01Var, obj, z);
                    }
                    if (obj instanceof k92) {
                        return e(m01Var, ((k92) obj).getNumber());
                    }
                    return obj instanceof Enum ? e(m01Var, ((Enum) obj).ordinal()) : q(this.d, m01Var, obj, z);
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    v((u(m01Var) << 3) | 2);
                    v(bArr.length);
                    this.a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // defpackage.bw1
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public b e(m01 m01Var, int i2) {
        return j(m01Var, i2, true);
    }

    public b j(m01 m01Var, int i2, boolean z) throws IOException {
        if (!z || i2 != 0) {
            Protobuf protobufT = t(m01Var);
            int i3 = a.a[protobufT.intEncoding().ordinal()];
            if (i3 == 1) {
                v(protobufT.tag() << 3);
                v(i2);
                return this;
            }
            if (i3 == 2) {
                v(protobufT.tag() << 3);
                v((i2 << 1) ^ (i2 >> 31));
                return this;
            }
            if (i3 == 3) {
                v((protobufT.tag() << 3) | 5);
                this.a.write(o(4).putInt(i2).array());
                return this;
            }
        }
        return this;
    }

    @Override // defpackage.bw1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public b f(m01 m01Var, long j) {
        return l(m01Var, j, true);
    }

    public b l(m01 m01Var, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            Protobuf protobufT = t(m01Var);
            int i2 = a.a[protobufT.intEncoding().ordinal()];
            if (i2 == 1) {
                v(protobufT.tag() << 3);
                w(j);
                return this;
            }
            if (i2 == 2) {
                v(protobufT.tag() << 3);
                w((j >> 63) ^ (j << 1));
                return this;
            }
            if (i2 == 3) {
                v((protobufT.tag() << 3) | 1);
                this.a.write(o(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    @Override // defpackage.bw1
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public b d(m01 m01Var, boolean z) {
        return n(m01Var, z, true);
    }

    public b n(m01 m01Var, boolean z, boolean z2) {
        return j(m01Var, z ? 1 : 0, z2);
    }

    public final long p(aw1 aw1Var, Object obj) throws IOException {
        fl1 fl1Var = new fl1();
        try {
            OutputStream outputStream = this.a;
            this.a = fl1Var;
            try {
                aw1Var.a(obj, this);
                this.a = outputStream;
                long jA = fl1Var.a();
                fl1Var.close();
                return jA;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                fl1Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final b q(aw1 aw1Var, m01 m01Var, Object obj, boolean z) throws IOException {
        long jP = p(aw1Var, obj);
        if (z && jP == 0) {
            return this;
        }
        v((u(m01Var) << 3) | 2);
        w(jP);
        aw1Var.a(obj, this);
        return this;
    }

    public final b r(tl3 tl3Var, m01 m01Var, Object obj, boolean z) {
        this.e.d(m01Var, z);
        tl3Var.a(obj, this.e);
        return this;
    }

    public b s(Object obj) {
        if (obj == null) {
            return this;
        }
        aw1 aw1Var = (aw1) this.b.get(obj.getClass());
        if (aw1Var != null) {
            aw1Var.a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    public final void v(int i2) throws IOException {
        while (true) {
            long j = i2 & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i2 & 127);
                return;
            } else {
                outputStream.write((i2 & 127) | 128);
                i2 >>>= 7;
            }
        }
    }

    public final void w(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}
