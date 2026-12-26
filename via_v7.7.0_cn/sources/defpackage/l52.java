package defpackage;

import android.print.PrintAttributes;
import android.print.a;
import android.webkit.WebView;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class l52 {
    public static void a(WebView webView, String str, String str2) {
        if (webView == null || str2 == null || str == null) {
            return;
        }
        new a(new PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).setResolution(new PrintAttributes.Resolution("pdf", "pdf", 600, 600)).setMinMargins(PrintAttributes.Margins.NO_MARGINS).build()).c(webView.createPrintDocumentAdapter("Via Document"), new File(str), str2);
    }
}
