package defpackage;

import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class sp3 {
    public final WebViewProviderBoundaryInterface a;

    public sp3(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.a = webViewProviderBoundaryInterface;
    }

    public do2 a(String str, String[] strArr) {
        return do2.a(this.a.addDocumentStartJavaScript(str, strArr));
    }
}
