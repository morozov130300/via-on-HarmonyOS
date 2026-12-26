package defpackage;

import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class f9 extends mw0 {
    public final Integer a;
    public final Object b;
    public final Priority c;

    public f9(Integer num, Object obj, Priority priority) {
        this.a = num;
        if (obj == null) {
            di2.a("Null payload");
            throw null;
        }
        this.b = obj;
        if (priority != null) {
            this.c = priority;
        } else {
            di2.a("Null priority");
            throw null;
        }
    }

    @Override // defpackage.mw0
    public Integer a() {
        return this.a;
    }

    @Override // defpackage.mw0
    public Object b() {
        return this.b;
    }

    @Override // defpackage.mw0
    public Priority c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mw0) {
            mw0 mw0Var = (mw0) obj;
            Integer num = this.a;
            if (num != null ? num.equals(mw0Var.a()) : mw0Var.a() == null) {
                if (this.b.equals(mw0Var.b()) && this.c.equals(mw0Var.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + "}";
    }
}
