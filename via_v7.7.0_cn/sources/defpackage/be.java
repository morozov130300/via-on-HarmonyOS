package defpackage;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class be extends g5 {
    public final fu1 a;
    public final a b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        WebResourceResponse O(WebResourceRequest webResourceRequest, String str, String str2);

        void z(boolean z);
    }

    public be(fu1 fu1Var, a aVar) {
        this.a = fu1Var;
        this.b = aVar;
    }

    @Override // defpackage.g5
    public void G(f5 f5Var, int i) {
        if (f5Var == null) {
            return;
        }
        boolean z = (i & 1) == 1;
        this.a.h(f5Var.getTabId(), f5Var.getId());
        if (z) {
            this.b.z(this.a.g(f5Var.getTabId()));
        }
    }

    @Override // defpackage.g5
    public WebResourceResponse H(f5 f5Var, WebResourceRequest webResourceRequest, String str, String str2) {
        String str3;
        WebResourceResponse webResourceResponseO = this.b.O(webResourceRequest, str, str2);
        if (!to3.k(f5Var.getContext(), str) && !str.endsWith("via_inject_blocker.css")) {
            boolean zA = this.a.a(f5Var.getTabId(), f5Var.getId(), str, webResourceResponseO != null, (webResourceRequest.getRequestHeaders() == null || (str3 = webResourceRequest.getRequestHeaders().get("Range")) == null || !str3.startsWith("bytes=0-")) ? false : true);
            if (f5Var.isShown()) {
                this.b.z(zA);
            }
        }
        return webResourceResponseO;
    }

    @Override // defpackage.g5
    public void p(f5 f5Var, String str, Bitmap bitmap) {
        this.a.i(f5Var.getTabId(), f5Var.getId(), str);
    }
}
