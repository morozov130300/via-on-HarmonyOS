package defpackage;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class do2 implements co2 {
    public final ScriptHandlerBoundaryInterface a;

    public do2(ScriptHandlerBoundaryInterface scriptHandlerBoundaryInterface) {
        this.a = scriptHandlerBoundaryInterface;
    }

    public static do2 a(InvocationHandler invocationHandler) {
        return new do2((ScriptHandlerBoundaryInterface) uj.a(ScriptHandlerBoundaryInterface.class, invocationHandler));
    }

    @Override // defpackage.co2
    public void remove() {
        this.a.remove();
    }
}
