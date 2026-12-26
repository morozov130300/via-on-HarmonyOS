package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import androidx.activity.result.ActivityResult;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class r11 extends g5 {
    public final Context a;
    public final a b;
    public b c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(Intent intent, a03 a03Var);

        void b(a03 a03Var);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class b {
        public final a03 a;
        public final File b;
        public final Uri c;

        public b(a03 a03Var, File file, Uri uri) {
            this.a = a03Var;
            this.b = file;
            this.c = uri;
        }

        public static /* synthetic */ void a(b bVar) {
            r11.this.a.revokeUriPermission(bVar.c, 3);
            r11.b0(bVar.b);
        }

        public void b(ActivityResult activityResult) {
            if (this.b != null && activityResult.b() != -1) {
                c();
            }
            this.a.a(activityResult);
        }

        public void c() {
            tk2.c().d(new Runnable() { // from class: s11
                @Override // java.lang.Runnable
                public final void run() {
                    r11.b.a(this.c);
                }
            });
        }

        public ActivityResult d(ActivityResult activityResult) {
            r11.this.a.revokeUriPermission(this.c, 3);
            if (this.b.isFile() && this.b.canRead() && this.b.length() > 0) {
                return new ActivityResult(-1, new Intent().setData(this.c));
            }
            r11.b0(this.b);
            Intent intentA = activityResult.a();
            if (intentA != null) {
                if (this.c.equals(intentA.getData())) {
                    return new ActivityResult(0, null);
                }
                ClipData clipData = intentA.getClipData();
                if (clipData != null) {
                    for (int i = 0; i < clipData.getItemCount(); i++) {
                        if (this.c.equals(clipData.getItemAt(i).getUri())) {
                            return new ActivityResult(0, null);
                        }
                    }
                }
            }
            return activityResult;
        }
    }

    public r11(Context context, a aVar) {
        this.a = context;
        this.b = aVar;
    }

    public static /* synthetic */ void J(r11 r11Var, b bVar, Intent intent, Intent intent2, b bVar2) {
        if (r11Var.c != bVar) {
            bVar2.c();
            return;
        }
        r11Var.c = bVar2;
        intent.putExtra("output", bVar2.c);
        intent.setClipData(ClipData.newRawUri("photo", bVar2.c));
        intent.addFlags(3);
        r11Var.c0(intent, intent2, bVar2);
    }

    public static /* synthetic */ void M(r11 r11Var, b bVar, Intent intent, Throwable th) {
        r11Var.getClass();
        he3.j(th);
        if (r11Var.c == bVar) {
            r11Var.c0(intent, null, bVar);
        }
    }

    public static /* synthetic */ void N(final r11 r11Var, final b bVar, final ActivityResult activityResult) {
        if (r11Var.c != bVar) {
            return;
        }
        if (bVar.b == null || activityResult.b() != -1) {
            r11Var.a0(bVar, activityResult);
        } else {
            nz2.k(new Callable() { // from class: p11
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return bVar.d(activityResult);
                }
            }).r(tk2.c()).n(j4.b()).a(new l20() { // from class: q11
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    this.c.a0(bVar, (ActivityResult) obj);
                }
            }, new l20() { // from class: h11
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    r11.P(this.c, bVar, (Throwable) obj);
                }
            });
        }
    }

    public static /* synthetic */ b O(r11 r11Var, b bVar) throws Exception {
        r11Var.getClass();
        File file = new File(r11Var.a.getCacheDir(), "uploads");
        if (!file.isDirectory() && !file.mkdirs() && !file.isDirectory()) {
            qy1.a("Cannot create upload directory");
            return null;
        }
        File fileCreateTempFile = File.createTempFile("photo-", ".jpg", file);
        try {
            return r11Var.new b(bVar.a, fileCreateTempFile, FileProvider.f(r11Var.a, r11Var.a.getPackageName() + ".provider", fileCreateTempFile));
        } catch (Exception e) {
            b0(fileCreateTempFile);
            throw e;
        }
    }

    public static /* synthetic */ void P(r11 r11Var, b bVar, Throwable th) {
        r11Var.getClass();
        he3.j(th);
        r11Var.a0(bVar, new ActivityResult(0, null));
    }

    public static /* synthetic */ void T(r11 r11Var, b bVar, Intent intent, Intent intent2, Boolean bool) {
        if (r11Var.c != bVar) {
            return;
        }
        if (bool.booleanValue()) {
            r11Var.f0(intent, intent2, bVar);
        } else {
            r11Var.c0(intent, null, bVar);
        }
    }

    public static void b0(File file) {
        if (file.delete() || !file.exists()) {
            return;
        }
        he3.i("Cannot delete upload photo", new Object[0]);
    }

    public static List d0(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        if (strArr != null) {
            for (String str : strArr) {
                if (str != null) {
                    String strTrim = str.trim();
                    if (!strTrim.isEmpty()) {
                        if (strTrim.charAt(0) == '.') {
                            strTrim = et1.c(strTrim.substring(1), null);
                        }
                        if (strTrim != null && !arrayList.contains(strTrim)) {
                            arrayList.add(strTrim);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.g5
    public boolean B(f5 f5Var, final ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        b bVarW = W(new a03() { // from class: g11
            @Override // defpackage.a03
            public final void a(Object obj) {
                valueCallback.onReceiveValue(this.a.e0((ActivityResult) obj));
            }
        });
        if (bVarW == null) {
            return true;
        }
        try {
            Intent intentCreateIntent = fileChooserParams.createIntent();
            List listD0 = d0(fileChooserParams.getAcceptTypes());
            he3.a("upload file, mime types: %s", listD0);
            if (listD0.isEmpty()) {
                intentCreateIntent.setType("*/*");
            } else if (listD0.size() == 1) {
                intentCreateIntent.setType((String) listD0.get(0));
            } else {
                intentCreateIntent.setType("*/*");
                intentCreateIntent.putExtra("android.intent.extra.MIME_TYPES", (String[]) listD0.toArray(new String[0]));
            }
            CharSequence title = fileChooserParams.getTitle();
            if (TextUtils.isEmpty(title)) {
                title = this.a.getString(dc2.m5);
            }
            int mode = fileChooserParams.getMode();
            Y(intentCreateIntent, title, (mode == 0 || mode == 1) && (listD0.contains("image/*") || listD0.contains("image/jpeg")) && fileChooserParams.isCaptureEnabled(), bVarW);
        } catch (Exception e) {
            he3.j(e);
            a0(bVarW, new ActivityResult(0, null));
        }
        return true;
    }

    @Override // defpackage.g5
    public boolean C(final ValueCallback valueCallback, String str, String str2) {
        b bVarW = W(new a03() { // from class: i11
            @Override // defpackage.a03
            public final void a(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                valueCallback.onReceiveValue((activityResult.b() != -1 || activityResult.a() == null) ? null : activityResult.a().getData());
            }
        });
        if (bVarW == null) {
            return true;
        }
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            List listD0 = d0(str == null ? null : str.split(","));
            Y(intent, this.a.getString(dc2.m5), (!(listD0.contains("image/*") || listD0.contains("image/jpeg")) || TextUtils.isEmpty(str2) || "filesystem".equals(str2)) ? false : true, bVarW);
        } catch (Exception e) {
            he3.j(e);
            a0(bVarW, new ActivityResult(0, null));
        }
        return true;
    }

    public final b W(a03 a03Var) {
        b bVar = new b(a03Var, null, null);
        b bVar2 = this.c;
        this.c = bVar;
        if (bVar2 != null) {
            bVar2.b(new ActivityResult(0, null));
        }
        if (this.c == bVar) {
            return bVar;
        }
        return null;
    }

    public void X() {
        b bVar = this.c;
        if (bVar != null) {
            a0(bVar, new ActivityResult(0, null));
        }
    }

    public final void Y(Intent intent, CharSequence charSequence, boolean z, final b bVar) {
        tk2.c().d(new Runnable() { // from class: j11
            @Override // java.lang.Runnable
            public final void run() {
                this.c.Z();
            }
        });
        final Intent intentCreateChooser = Intent.createChooser(intent, charSequence);
        final Intent intent2 = new Intent("android.media.action.IMAGE_CAPTURE");
        if (!z || intent2.resolveActivity(this.a.getPackageManager()) == null) {
            c0(intentCreateChooser, null, bVar);
        } else if (Build.VERSION.SDK_INT < 23 || s20.g(this.a, "android.permission.CAMERA")) {
            f0(intentCreateChooser, intent2, bVar);
        } else {
            this.b.b(new a03() { // from class: k11
                @Override // defpackage.a03
                public final void a(Object obj) {
                    r11.T(this.a, bVar, intentCreateChooser, intent2, (Boolean) obj);
                }
            });
        }
    }

    public final void Z() {
        File[] fileArrListFiles = new File(this.a.getCacheDir(), "uploads").listFiles();
        if (fileArrListFiles != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
            for (File file : fileArrListFiles) {
                if (file.lastModified() < jCurrentTimeMillis) {
                    b0(file);
                }
            }
        }
    }

    public final void a0(b bVar, ActivityResult activityResult) {
        if (this.c != bVar) {
            return;
        }
        this.c = null;
        bVar.b(activityResult);
    }

    public final void c0(Intent intent, Intent intent2, final b bVar) {
        try {
            this.b.a(intent, new a03() { // from class: o11
                @Override // defpackage.a03
                public final void a(Object obj) {
                    r11.N(this.a, bVar, (ActivityResult) obj);
                }
            });
        } catch (Exception e) {
            he3.j(e);
            if (intent2 != null) {
                c0(intent2, null, bVar);
            } else {
                a0(bVar, new ActivityResult(0, null));
            }
        }
    }

    public final Uri[] e0(ActivityResult activityResult) {
        int iB = activityResult.b();
        Intent intentA = activityResult.a();
        if (iB == -1 && intentA != null) {
            try {
                ClipData clipData = intentA.getClipData();
                if (clipData != null && clipData.getItemCount() > 0) {
                    int itemCount = clipData.getItemCount();
                    Uri[] uriArr = new Uri[itemCount];
                    for (int i = 0; i < itemCount; i++) {
                        uriArr[i] = clipData.getItemAt(i).getUri();
                    }
                    return uriArr;
                }
            } catch (Exception e) {
                he3.j(e);
                return null;
            }
        }
        return WebChromeClient.FileChooserParams.parseResult(iB, intentA);
    }

    public final void f0(final Intent intent, final Intent intent2, final b bVar) {
        nz2.k(new Callable() { // from class: l11
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r11.O(this.c, bVar);
            }
        }).r(tk2.c()).n(j4.b()).a(new l20() { // from class: m11
            @Override // defpackage.l20
            public final void accept(Object obj) {
                r11.J(this.c, bVar, intent2, intent, (r11.b) obj);
            }
        }, new l20() { // from class: n11
            @Override // defpackage.l20
            public final void accept(Object obj) {
                r11.M(this.c, bVar, intent, (Throwable) obj);
            }
        });
    }
}
