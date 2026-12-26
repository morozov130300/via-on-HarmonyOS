package defpackage;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class bi2 {
    public int a;
    public WindowManager b;
    public OrientationEventListener c;
    public ai2 d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends OrientationEventListener {
        public a(Context context, int i) {
            super(context, i);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            int rotation;
            WindowManager windowManager = bi2.this.b;
            ai2 ai2Var = bi2.this.d;
            if (bi2.this.b == null || ai2Var == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == bi2.this.a) {
                return;
            }
            bi2.this.a = rotation;
            ai2Var.a(rotation);
        }
    }

    public void e(Context context, ai2 ai2Var) {
        f();
        Context applicationContext = context.getApplicationContext();
        this.d = ai2Var;
        this.b = (WindowManager) applicationContext.getSystemService("window");
        a aVar = new a(applicationContext, 3);
        this.c = aVar;
        aVar.enable();
        this.a = this.b.getDefaultDisplay().getRotation();
    }

    public void f() {
        OrientationEventListener orientationEventListener = this.c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.c = null;
        this.b = null;
        this.d = null;
    }
}
