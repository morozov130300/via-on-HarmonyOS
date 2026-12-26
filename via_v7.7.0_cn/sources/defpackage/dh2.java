package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class dh2 extends g5 {
    public static final Set b = new HashSet(Arrays.asList("html", "htm", "css", "png", "js", "mht", "pdf", "jpg", "jpeg", "ttf", "otf", "woff", "woff2"));
    public String a = null;

    @Override // defpackage.g5
    public WebResourceResponse H(f5 f5Var, WebResourceRequest webResourceRequest, String str, String str2) {
        sj3 sj3Var = sj3.a;
        if (!sj3Var.m(str)) {
            return super.H(f5Var, webResourceRequest, str, str2);
        }
        String strD = sj3Var.d(str);
        if (strD != null && !strD.isEmpty() && b.contains(strD)) {
            return null;
        }
        L(f5Var.getContext());
        if (K(new File((webResourceRequest != null ? webResourceRequest.getUrl() : Uri.parse(str)).getPath()))) {
            return null;
        }
        return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
    }

    public final String J(File file) {
        try {
            return file.getCanonicalPath();
        } catch (Exception unused) {
            return file.getAbsolutePath();
        }
    }

    public final boolean K(File file) {
        if (file == null) {
            return true;
        }
        return !J(file).startsWith(this.a);
    }

    public final void L(Context context) {
        File filesDir;
        if (this.a != null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            filesDir = context.getDataDir();
        } else {
            File parentFile = context.getFilesDir().getParentFile();
            filesDir = parentFile == null ? context.getFilesDir() : parentFile;
        }
        this.a = J(filesDir);
    }
}
