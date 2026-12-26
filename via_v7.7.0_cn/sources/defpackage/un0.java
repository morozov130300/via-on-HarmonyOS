package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class un0 {
    public static void c(rl0 rl0Var) {
        te1 te1VarQ = te1.q(rl0Var.t());
        if (te1VarQ == null) {
            return;
        }
        if ("dl.dropboxusercontent.com".equals(te1VarQ.l()) || te1VarQ.l().endsWith(".dl.dropboxusercontent.com")) {
            if (rl0Var.o() == null) {
                return;
            } else {
                te1VarQ = te1.q(rl0Var.o());
            }
        }
        if (te1VarQ != null) {
            if ("www.dropbox.com".equals(te1VarQ.l()) || "dropbox.com".equals(te1VarQ.l())) {
                if (te1VarQ.g().startsWith("/scl/fi/") || te1VarQ.g().startsWith("/s/")) {
                    rl0Var.T(te1VarQ.o().s("raw").w("dl", "1").g(null).b().toString());
                    rl0Var.I(true);
                    rl0Var.x(1);
                }
            }
        }
    }

    public static String d(String str, String str2) {
        int iLastIndexOf;
        int iIndexOf;
        String strD = nc0.d(str);
        if (strD != null) {
            return strD;
        }
        String strDecode = Uri.decode(str);
        if (strDecode != null && !strDecode.isEmpty()) {
            int iIndexOf2 = strDecode.indexOf(63);
            if (iIndexOf2 > 0) {
                strDecode = strDecode.substring(0, iIndexOf2);
            }
            if (!strDecode.endsWith("/") && (iLastIndexOf = strDecode.lastIndexOf(47) + 1) > 0 && (iIndexOf = strDecode.indexOf(46, iLastIndexOf)) > 0) {
                return et1.c(strDecode.substring(iIndexOf + 1), str2);
            }
        }
        return str2;
    }

    public static boolean e(String str) {
        return str == null || str.isEmpty();
    }

    public static void f(rl0 rl0Var) {
        if (rl0Var == null || rl0Var.t() == null || !ql0.b(rl0Var.q())) {
            return;
        }
        he3.i("Failed to download: %s, referer: %s", rl0Var.t(), rl0Var.t().equals(rl0Var.o()) ? null : rl0Var.o());
        if (rl0Var.e() == null) {
            return;
        }
        he3.j(rl0Var.e());
    }

    public static void g(Context context, final Uri uri) {
        if (context == null || uri == null) {
            return;
        }
        if (ej0.l()) {
            final Context applicationContext = context.getApplicationContext();
            g00.g(new h1() { // from class: sn0
                @Override // defpackage.h1
                public final void run() {
                    un0.h(applicationContext, uri);
                }
            }).j(tk2.c()).b(new h1() { // from class: tn0
                @Override // defpackage.h1
                public final void run() {
                    un0.a();
                }
            }, new qx2());
        }
        if (!q01.q(uri) || uri.getPath() == null) {
            return;
        }
        MediaScannerConnection.scanFile(context, new String[]{uri.getPath()}, null, null);
    }

    public static void h(Context context, Uri uri) {
        if (context == null || uri == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Uri contentUri = MediaStore.Downloads.getContentUri("external");
        if (contentUri.getScheme().equals(uri.getScheme()) && contentUri.getAuthority().equals(uri.getAuthority()) && uri.getPath() != null) {
            if (uri.getPath().startsWith(contentUri.getPath() + "/")) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                            ContentValues contentValues = new ContentValues();
                            int i = options.outWidth;
                            if (i > 0 && options.outHeight > 0) {
                                contentValues.put("width", Integer.valueOf(i));
                                contentValues.put("height", Integer.valueOf(options.outHeight));
                            }
                            long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                            if (statSize >= 0) {
                                contentValues.put("_size", Long.valueOf(statSize));
                            }
                            if (contentValues.size() > 0) {
                                context.getContentResolver().update(uri, contentValues, null, null);
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } else if (parcelFileDescriptorOpenFileDescriptor == null) {
                        return;
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Exception e) {
                    he3.k(e, "Failed to update image metadata for uri: %s", uri);
                }
            }
        }
    }

    public static int i(Context context, rl0 rl0Var, String str) {
        String strConcat;
        if (rl0Var == null || e(rl0Var.m()) || e(rl0Var.l())) {
            return 2;
        }
        if (q01.p(context, rl0Var.f())) {
            return 0;
        }
        Uri uriC = q01.c(context, rl0Var.m(), rl0Var.l(), rl0Var.k());
        if (uriC == null) {
            String strL = rl0Var.l();
            int iIndexOf = strL.indexOf(46);
            String str2 = "_" + Long.toHexString(System.currentTimeMillis());
            if (iIndexOf > 0) {
                strConcat = strL.substring(0, iIndexOf) + str2 + strL.substring(iIndexOf);
            } else {
                strConcat = strL.concat(str2);
            }
            Uri uriC2 = q01.c(context, rl0Var.m(), strConcat, rl0Var.k());
            if (uriC2 != null || str == null || str.equals(rl0Var.m())) {
                uriC = uriC2;
            } else {
                uriC = q01.c(context, str, strL, rl0Var.k());
                if (uriC == null) {
                    uriC = q01.c(context, str, strConcat, rl0Var.k());
                }
                if (uriC != null) {
                    rl0Var.L(str);
                }
            }
        }
        if (uriC == null) {
            return 3;
        }
        q01.d(context, uriC);
        rl0Var.C(uriC);
        String strK = q01.k(context, uriC);
        if (strK == null) {
            strK = rl0Var.l();
        }
        if (strK == null) {
            strK = "Unknown";
        }
        rl0Var.K(strK);
        return 1;
    }

    public static /* synthetic */ void a() {
    }
}
