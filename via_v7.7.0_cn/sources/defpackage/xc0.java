package defpackage;

import android.os.SystemClock;
import android.view.View;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class xc0 implements View.OnClickListener {
    public final long a;
    public final Map b;

    public xc0(long j) {
        this.a = j;
        this.b = new WeakHashMap();
    }

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Long l = (Long) this.b.get(view);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (l == null || Math.abs(jElapsedRealtime - l.longValue()) > this.a) {
            this.b.put(view, Long.valueOf(jElapsedRealtime));
            a(view);
        }
    }

    public xc0() {
        this(300L);
    }
}
