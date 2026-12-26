package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class io1 implements co1 {
    public final LocaleList a;

    public io1(Object obj) {
        this.a = ho1.a(obj);
    }

    @Override // defpackage.co1
    public Object a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return this.a.equals(((co1) obj).a());
    }

    @Override // defpackage.co1
    public Locale get(int i) {
        return this.a.get(i);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
