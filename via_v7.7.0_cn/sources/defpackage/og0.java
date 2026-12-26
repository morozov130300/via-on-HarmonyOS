package defpackage;

import android.content.Context;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class og0 implements nt2.a {
    public final Context a;
    public final DateFormat b;
    public final DateFormat c;

    public og0(Context context) {
        this.a = context;
        this.b = new SimpleDateFormat(context.getString(dc2.Pb), Locale.getDefault());
        this.c = new SimpleDateFormat(context.getString(dc2.Z2), Locale.getDefault());
    }

    @Override // nt2.a
    public String a(long j, int i, boolean z) {
        if (i == 0) {
            return this.a.getString(dc2.Ce);
        }
        if (i == -1) {
            return this.a.getString(dc2.Qg);
        }
        return z ? this.b.format(new Date(j)) : this.c.format(new Date(j));
    }
}
