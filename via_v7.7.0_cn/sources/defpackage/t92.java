package defpackage;

import java.lang.reflect.Array;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class t92 extends s92 {
    public ProxyControllerBoundaryInterface a;

    public static String[][] e(List list) {
        String[][] strArr = (String[][]) Array.newInstance((Class<?>) String.class, list.size(), 2);
        for (int i = 0; i < list.size(); i++) {
            strArr[i][0] = ((r92.b) list.get(i)).a();
            strArr[i][1] = ((r92.b) list.get(i)).b();
        }
        return strArr;
    }

    @Override // defpackage.s92
    public void a(Executor executor, Runnable runnable) {
        if (!op3.R.d()) {
            throw op3.a();
        }
        d().clearProxyOverride(runnable, executor);
    }

    @Override // defpackage.s92
    public void c(r92 r92Var, Executor executor, Runnable runnable) {
        v4.d dVar = op3.R;
        v4.d dVar2 = op3.X;
        String[][] strArrE = e(r92Var.b());
        String[] strArr = (String[]) r92Var.a().toArray(new String[0]);
        if (dVar.d() && !r92Var.c()) {
            d().setProxyOverride(strArrE, strArr, runnable, executor);
        } else {
            if (!dVar.d() || !dVar2.d()) {
                throw op3.a();
            }
            d().setProxyOverride(strArrE, strArr, runnable, executor, r92Var.c());
        }
    }

    public final ProxyControllerBoundaryInterface d() {
        ProxyControllerBoundaryInterface proxyControllerBoundaryInterface = this.a;
        if (proxyControllerBoundaryInterface != null) {
            return proxyControllerBoundaryInterface;
        }
        ProxyControllerBoundaryInterface proxyController = pp3.d().getProxyController();
        this.a = proxyController;
        return proxyController;
    }
}
