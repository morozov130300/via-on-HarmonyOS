package defpackage;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xj1 implements xv0 {
    public static final aw1 e = new aw1() { // from class: uj1
        @Override // defpackage.wv0
        public final void a(Object obj, Object obj2) {
            xj1.c(obj, (bw1) obj2);
        }
    };
    public static final tl3 f = new tl3() { // from class: vj1
        @Override // defpackage.wv0
        public final void a(Object obj, Object obj2) {
            ((ul3) obj2).b((String) obj);
        }
    };
    public static final tl3 g = new tl3() { // from class: wj1
        @Override // defpackage.wv0
        public final void a(Object obj, Object obj2) {
            ((ul3) obj2).c(((Boolean) obj).booleanValue());
        }
    };
    public static final b h = new b(null);
    public final Map a = new HashMap();
    public final Map b = new HashMap();
    public aw1 c = e;
    public boolean d = false;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements ac0 {
        public a() {
        }

        @Override // defpackage.ac0
        public void a(Object obj, Writer writer) {
            yj1 yj1Var = new yj1(writer, xj1.this.a, xj1.this.b, xj1.this.c, xj1.this.d);
            yj1Var.i(obj, false);
            yj1Var.r();
        }

        @Override // defpackage.ac0
        public String b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    public xj1() {
        m(String.class, f);
        m(Boolean.class, g);
        m(Date.class, h);
    }

    public static /* synthetic */ void c(Object obj, bw1 bw1Var) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public ac0 i() {
        return new a();
    }

    public xj1 j(y10 y10Var) {
        y10Var.a(this);
        return this;
    }

    public xj1 k(boolean z) {
        this.d = z;
        return this;
    }

    @Override // defpackage.xv0
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public xj1 a(Class cls, aw1 aw1Var) {
        this.a.put(cls, aw1Var);
        this.b.remove(cls);
        return this;
    }

    public xj1 m(Class cls, tl3 tl3Var) {
        this.b.put(cls, tl3Var);
        this.a.remove(cls);
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements tl3 {
        public static final DateFormat a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        public b() {
        }

        @Override // defpackage.wv0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, ul3 ul3Var) {
            ul3Var.b(a.format(date));
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }
}
