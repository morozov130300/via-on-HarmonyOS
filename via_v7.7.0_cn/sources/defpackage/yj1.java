package defpackage;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yj1 implements bw1, ul3 {
    public yj1 a = null;
    public boolean b = true;
    public final JsonWriter c;
    public final Map d;
    public final Map e;
    public final aw1 f;
    public final boolean g;

    public yj1(Writer writer, Map map, Map map2, aw1 aw1Var, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = aw1Var;
        this.g = z;
    }

    @Override // defpackage.bw1
    public bw1 a(m01 m01Var, Object obj) {
        return m(m01Var.b(), obj);
    }

    @Override // defpackage.bw1
    public bw1 d(m01 m01Var, boolean z) {
        return n(m01Var.b(), z);
    }

    @Override // defpackage.bw1
    public bw1 e(m01 m01Var, int i) {
        return k(m01Var.b(), i);
    }

    @Override // defpackage.bw1
    public bw1 f(m01 m01Var, long j) {
        return l(m01Var.b(), j);
    }

    public yj1 g(int i) throws IOException {
        v();
        this.c.value(i);
        return this;
    }

    public yj1 h(long j) throws IOException {
        v();
        this.c.value(j);
        return this;
    }

    public yj1 i(Object obj, boolean z) {
        int i = 0;
        if (z && q(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.c.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(it.next(), false);
                }
                this.c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.c.endObject();
                return this;
            }
            aw1 aw1Var = (aw1) this.d.get(obj.getClass());
            if (aw1Var != null) {
                return s(aw1Var, obj, z);
            }
            tl3 tl3Var = (tl3) this.e.get(obj.getClass());
            if (tl3Var != null) {
                tl3Var.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return s(this.f, obj, z);
            }
            b(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return p((byte[]) obj);
        }
        this.c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                this.c.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                h(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.c.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                i(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                i(obj2, false);
            }
        }
        this.c.endArray();
        return this;
    }

    @Override // defpackage.ul3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public yj1 b(String str) throws IOException {
        v();
        this.c.value(str);
        return this;
    }

    public yj1 k(String str, int i) throws IOException {
        v();
        this.c.name(str);
        return g(i);
    }

    public yj1 l(String str, long j) throws IOException {
        v();
        this.c.name(str);
        return h(j);
    }

    public yj1 m(String str, Object obj) {
        return this.g ? u(str, obj) : t(str, obj);
    }

    public yj1 n(String str, boolean z) throws IOException {
        v();
        this.c.name(str);
        return c(z);
    }

    @Override // defpackage.ul3
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public yj1 c(boolean z) throws IOException {
        v();
        this.c.value(z);
        return this;
    }

    public yj1 p(byte[] bArr) throws IOException {
        v();
        JsonWriter jsonWriter = this.c;
        if (bArr == null) {
            jsonWriter.nullValue();
            return this;
        }
        jsonWriter.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    public final boolean q(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    public void r() {
        v();
        this.c.flush();
    }

    public yj1 s(aw1 aw1Var, Object obj, boolean z) throws IOException {
        if (!z) {
            this.c.beginObject();
        }
        aw1Var.a(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }

    public final yj1 t(String str, Object obj) throws IOException {
        v();
        this.c.name(str);
        if (obj != null) {
            return i(obj, false);
        }
        this.c.nullValue();
        return this;
    }

    public final yj1 u(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        v();
        this.c.name(str);
        return i(obj, false);
    }

    public final void v() throws IOException {
        if (!this.b) {
            xu.a("Parent context used since this context was created. Cannot use this context anymore.");
            return;
        }
        yj1 yj1Var = this.a;
        if (yj1Var != null) {
            yj1Var.v();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }
}
