package defpackage;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class kz2 implements nt2.a {
    public final DateFormat a;

    public kz2(String str) {
        this.a = new SimpleDateFormat(str, Locale.getDefault());
    }

    @Override // nt2.a
    public String a(long j, int i, boolean z) {
        return this.a.format(new Date(j));
    }

    public kz2() {
        this("EEE, MMM dd, yyyy");
    }
}
