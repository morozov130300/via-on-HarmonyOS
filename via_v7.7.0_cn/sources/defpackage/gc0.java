package defpackage;

import android.content.ActivityNotFoundException;
import android.net.Uri;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gc0 {
    public final Fragment a;
    public final x1 b;
    public a c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(Uri uri);
    }

    public gc0(Fragment fragment) {
        this.a = fragment;
        this.b = fragment.t2(new n73(), new o1() { // from class: fc0
            @Override // defpackage.o1
            public final void a(Object obj) {
                this.a.c((Uri) obj);
            }
        });
    }

    public void b(String[] strArr, a aVar) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        this.c = aVar;
        try {
            this.b.a(strArr);
        } catch (ActivityNotFoundException e) {
            he3.j(e);
            ab2.p(this.a.F(), dc2.x9, mb2.r2);
        }
    }

    public final void c(Uri uri) {
        a aVar = this.c;
        if (aVar == null) {
            return;
        }
        aVar.a(uri);
        this.c = null;
    }
}
