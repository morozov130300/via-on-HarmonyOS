package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import com.tuyafeng.support.dialog.a;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ep3 extends g5 {
    public final Context a;
    public final o03 b;
    public final r82 c;
    public final b d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(String[] strArr, boolean z);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(String[] strArr, a aVar);
    }

    public ep3(Context context, o03 o03Var, r82 r82Var, b bVar) {
        this.a = context;
        this.b = o03Var;
        this.c = r82Var;
        this.d = bVar;
    }

    public static /* synthetic */ void J(ep3 ep3Var, String str, Set set, Set set2, PermissionRequest permissionRequest, String[] strArr, boolean z) {
        if (z) {
            xt1 xt1VarJ = ep3Var.b.j(str);
            xt1VarJ.P(true);
            HashSet hashSet = new HashSet(Arrays.asList(strArr));
            if (set.contains("android.webkit.resource.AUDIO_CAPTURE")) {
                xt1VarJ.X(hashSet.contains("android.webkit.resource.AUDIO_CAPTURE") ? 1 : 2);
            }
            if (set.contains("android.webkit.resource.VIDEO_CAPTURE")) {
                xt1VarJ.K(hashSet.contains("android.webkit.resource.VIDEO_CAPTURE") ? 1 : 2);
            }
            if (!xt1VarJ.r()) {
                ep3Var.b.e(str, xt1VarJ);
            }
        } else {
            ep3Var.getClass();
        }
        set2.addAll(Arrays.asList(strArr));
        ep3Var.Z(permissionRequest, set2);
    }

    public static /* synthetic */ void K(ep3 ep3Var, GeolocationPermissions.Callback callback, String str, String str2, View view, com.tuyafeng.support.dialog.a.d dVar) {
        ep3Var.getClass();
        callback.invoke(str, false, dVar.b);
        if (dVar.b) {
            ep3Var.b0(str2, 2);
        }
    }

    public static /* synthetic */ void L(ep3 ep3Var, GeolocationPermissions.Callback callback, String str, String str2, View view, com.tuyafeng.support.dialog.a.d dVar) {
        ep3Var.getClass();
        callback.invoke(str, true, dVar.b);
        if (dVar.b) {
            ep3Var.b0(str2, 1);
        }
        ep3Var.Y(str2);
    }

    public static /* synthetic */ void N(ep3 ep3Var, String str, StringBuilder sb, final a aVar, final String[] strArr) {
        com.tuyafeng.support.dialog.a aVarM = com.tuyafeng.support.dialog.a.m(ep3Var.a);
        Context context = ep3Var.a;
        aVarM.l0(context.getString(dc2.wa, f53.n(str, context.getString(dc2.lf)))).P(sb.toString()).z(dc2.hb, false).d0(dc2.P, new com.tuyafeng.support.dialog.a.c() { // from class: bp3
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                aVar.a(strArr, dVar.b);
            }
        }).X(dc2.eb, new com.tuyafeng.support.dialog.a.c() { // from class: cp3
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                aVar.a(new String[0], dVar.b);
            }
        }).b0(new DialogInterface.OnCancelListener() { // from class: dp3
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                aVar.a(new String[0], false);
            }
        }).m0();
    }

    public static /* synthetic */ void P(ep3 ep3Var, String str, String[] strArr, boolean z) {
        ep3Var.getClass();
        int length = strArr.length;
        Context context = ep3Var.a;
        if (length > 0) {
            ab2.r(context, context.getString(dc2.md, str));
        } else {
            q52.f(context, dc2.I7);
        }
    }

    public static /* synthetic */ void S(ep3 ep3Var, Set set, PermissionRequest permissionRequest, String[] strArr, boolean z) {
        int i;
        ep3Var.getClass();
        HashSet hashSet = new HashSet(Arrays.asList(strArr));
        boolean z2 = !hashSet.contains("android.permission.RECORD_AUDIO") && set.remove("android.webkit.resource.AUDIO_CAPTURE");
        boolean z3 = !hashSet.contains("android.permission.CAMERA") && set.remove("android.webkit.resource.VIDEO_CAPTURE");
        if (z3 || z2) {
            if (z3 && z2) {
                i = dc2.ra;
            } else {
                i = z3 ? dc2.Q0 : dc2.c8;
            }
            q52.f(ep3Var.a, i);
        }
        if (set.isEmpty()) {
            permissionRequest.deny();
        } else {
            permissionRequest.grant((String[]) set.toArray(new String[0]));
        }
    }

    public final int T(String str) {
        boolean zI = this.c.f2().i();
        g03 g03VarG = this.b.g(str);
        if (str == null || str.isEmpty() || g03VarG == null || !g03VarG.s() || g03VarG.a() == 0) {
            return zI ? 3 : 2;
        }
        return g03VarG.a();
    }

    public final int U(String str) {
        boolean zU = this.c.f2().u();
        g03 g03VarG = this.b.g(str);
        if (str == null || str.isEmpty() || g03VarG == null || !g03VarG.s() || g03VarG.f() == 0) {
            return zU ? 3 : 2;
        }
        return g03VarG.f();
    }

    public final int V(String str) {
        boolean zV = this.c.f2().v();
        g03 g03VarG = this.b.g(str);
        if (str == null || str.isEmpty() || g03VarG == null || !g03VarG.s() || g03VarG.g() == 0) {
            return zV ? 3 : 2;
        }
        return g03VarG.g();
    }

    public final String W(String str) {
        if ("android.webkit.resource.AUDIO_CAPTURE".equals(str)) {
            Context context = this.a;
            return context.getString(dc2.ya, context.getString(dc2.c8), this.a.getString(dc2.va));
        }
        if (!"android.webkit.resource.VIDEO_CAPTURE".equals(str)) {
            return str;
        }
        Context context2 = this.a;
        return context2.getString(dc2.ya, context2.getString(dc2.Q0), this.a.getString(dc2.sa));
    }

    public final Set X(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(str)) {
                hashSet.add("android.permission.RECORD_AUDIO");
            } else if ("android.webkit.resource.VIDEO_CAPTURE".equals(str)) {
                hashSet.add("android.permission.CAMERA");
            }
        }
        return hashSet;
    }

    public final void Y(final String str) {
        this.d.a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, new a() { // from class: ap3
            @Override // ep3.a
            public final void a(String[] strArr, boolean z) {
                ep3.P(this.a, str, strArr, z);
            }
        });
    }

    public final void Z(final PermissionRequest permissionRequest, final Set set) {
        if (permissionRequest == null) {
            return;
        }
        if (set == null || set.isEmpty()) {
            permissionRequest.deny();
            return;
        }
        String[] strArr = (String[]) X((String[]) set.toArray(new String[0])).toArray(new String[0]);
        if (strArr.length == 0) {
            permissionRequest.grant((String[]) set.toArray(new String[0]));
        } else {
            this.d.a(strArr, new a() { // from class: yo3
                @Override // ep3.a
                public final void a(String[] strArr2, boolean z) {
                    ep3.S(this.a, set, permissionRequest, strArr2, z);
                }
            });
        }
    }

    public final void a0(final String str, final String[] strArr, final a aVar) {
        final StringBuilder sb = new StringBuilder();
        for (String str2 : strArr) {
            if (sb.length() > 0) {
                sb.append("\n");
            }
            sb.append(this.a.getString(dc2.E7, W(str2)));
        }
        s20.a(this.a).runOnUiThread(new Runnable() { // from class: zo3
            @Override // java.lang.Runnable
            public final void run() {
                ep3.N(this.c, str, sb, aVar, strArr);
            }
        });
    }

    public final void b0(String str, int i) {
        String strA = t23.a(str);
        if (strA == null || strA.isEmpty()) {
            return;
        }
        xt1 xt1VarJ = this.b.j(strA);
        if (xt1VarJ.s() && xt1VarJ.f() == i) {
            return;
        }
        xt1VarJ.P(true);
        xt1VarJ.W(i);
        this.b.e(strA, xt1VarJ);
    }

    @Override // defpackage.g5
    public boolean h(final String str, final GeolocationPermissions.Callback callback) {
        int iU;
        final String strF = sj3.a.f(str);
        if (strF == null || strF.isEmpty() || (iU = U(strF)) == 2) {
            callback.invoke(str, false, false);
            return true;
        }
        if (iU != 1) {
            com.tuyafeng.support.dialog.a.m(this.a).k0(dc2.H7).P(this.a.getString(dc2.nd, strF)).z(dc2.hb, false).b0(new DialogInterface.OnCancelListener() { // from class: uo3
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    callback.invoke(str, false, false);
                }
            }).d0(dc2.P, new com.tuyafeng.support.dialog.a.c() { // from class: vo3
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    ep3.L(this.a, callback, str, strF, view, dVar);
                }
            }).X(dc2.eb, new com.tuyafeng.support.dialog.a.c() { // from class: wo3
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    ep3.K(this.a, callback, str, strF, view, dVar);
                }
            }).m0();
            return true;
        }
        callback.invoke(str, true, true);
        Y(strF);
        return true;
    }

    @Override // defpackage.g5
    public boolean q(final PermissionRequest permissionRequest) {
        String host;
        if (permissionRequest == null) {
            return false;
        }
        String[] resources = permissionRequest.getResources();
        if (resources == null || resources.length == 0) {
            permissionRequest.deny();
            return true;
        }
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        Uri origin = permissionRequest.getOrigin();
        if (origin == null || origin.getHost() == null || origin.getHost().isEmpty()) {
            host = "";
        } else if (origin.getPort() == -1) {
            host = origin.getHost();
        } else {
            host = origin.getHost() + ":" + origin.getPort();
        }
        final String str = host;
        for (String str2 : resources) {
            if ("android.webkit.resource.PROTECTED_MEDIA_ID".equals(str2)) {
                hashSet.add(str2);
            } else if ("android.webkit.resource.AUDIO_CAPTURE".equals(str2)) {
                int iV = V(str);
                if (iV == 1) {
                    hashSet.add(str2);
                } else if (iV == 3) {
                    hashSet2.add(str2);
                }
            } else if ("android.webkit.resource.VIDEO_CAPTURE".equals(str2)) {
                int iT = T(str);
                if (iT == 1) {
                    hashSet.add(str2);
                } else if (iT == 3) {
                    hashSet2.add(str2);
                }
            }
        }
        if (hashSet.isEmpty() && hashSet2.isEmpty()) {
            permissionRequest.deny();
            return true;
        }
        if (hashSet2.isEmpty()) {
            Z(permissionRequest, hashSet);
            return true;
        }
        a0(str, (String[]) hashSet2.toArray(new String[0]), new a() { // from class: xo3
            @Override // ep3.a
            public final void a(String[] strArr, boolean z) {
                ep3.J(this.a, str, hashSet2, hashSet, permissionRequest, strArr, z);
            }
        });
        return true;
    }
}
