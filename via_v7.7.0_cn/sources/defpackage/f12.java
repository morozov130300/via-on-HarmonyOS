package defpackage;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class f12 {
    public static final f12 b = new f12();
    public final Object a;

    public f12(Object obj) {
        Objects.requireNonNull(obj);
        this.a = obj;
    }

    public static f12 a() {
        return b;
    }

    public static f12 e(Object obj) {
        return new f12(obj);
    }

    public static f12 f(Object obj) {
        return obj == null ? a() : e(obj);
    }

    public Object b() {
        Object obj = this.a;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException("No value present");
    }

    public Object c() {
        return this.a;
    }

    public boolean d() {
        return this.a != null;
    }

    public f12() {
        this.a = null;
    }
}
