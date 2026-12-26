package defpackage;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.proto.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class n92 {
    public final Map a;
    public final Map b;
    public final aw1 c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements xv0 {
        public static final aw1 d = new aw1() { // from class: m92
            @Override // defpackage.wv0
            public final void a(Object obj, Object obj2) {
                n92.a.b(obj, (bw1) obj2);
            }
        };
        public final Map a = new HashMap();
        public final Map b = new HashMap();
        public aw1 c = d;

        public static /* synthetic */ void b(Object obj, bw1 bw1Var) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public n92 c() {
            return new n92(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        public a d(y10 y10Var) {
            y10Var.a(this);
            return this;
        }

        @Override // defpackage.xv0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a a(Class cls, aw1 aw1Var) {
            this.a.put(cls, aw1Var);
            this.b.remove(cls);
            return this;
        }
    }

    public n92(Map map, Map map2, aw1 aw1Var) {
        this.a = map;
        this.b = map2;
        this.c = aw1Var;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new b(outputStream, this.a, this.b, this.c).s(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
