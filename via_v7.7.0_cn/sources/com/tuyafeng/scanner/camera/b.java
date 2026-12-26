package com.tuyafeng.scanner.camera;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import defpackage.a8;
import defpackage.j3;
import defpackage.k02;
import defpackage.rw;
import defpackage.t82;
import defpackage.tj0;
import defpackage.v23;
import defpackage.x33;
import defpackage.xu;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final String n = "b";
    public Camera a;
    public Camera.CameraInfo b;
    public a8 c;
    public j3 d;
    public boolean e;
    public String f;
    public tj0 h;
    public v23 i;
    public v23 j;
    public Context l;
    public CameraSettings g = new CameraSettings();
    public int k = -1;
    public final a m = new a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class a implements Camera.PreviewCallback {
        public t82 a;
        public v23 b;

        public a() {
        }

        public void a(t82 t82Var) {
            this.a = t82Var;
        }

        public void b(v23 v23Var) {
            this.b = v23Var;
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            v23 v23Var = this.b;
            t82 t82Var = this.a;
            if (v23Var == null || t82Var == null) {
                Log.d(b.n, "Got preview callback, but no handler or resolution available");
                if (t82Var != null) {
                    t82Var.a(new Exception("No resolution available"));
                    return;
                }
                return;
            }
            try {
                if (bArr == null) {
                    throw new NullPointerException("No preview data received");
                }
                x33 x33Var = new x33(bArr, v23Var.c, v23Var.e, camera.getParameters().getPreviewFormat(), b.this.f());
                if (b.this.b.facing == 1) {
                    x33Var.c(true);
                }
                t82Var.b(x33Var);
            } catch (RuntimeException e) {
                Log.e(b.n, "Camera preview failed", e);
                t82Var.a(e);
            }
        }
    }

    public b(Context context) {
        this.l = context;
    }

    public static List i(Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                new v23(previewSize.width, previewSize.height);
                arrayList.add(new v23(previewSize.width, previewSize.height));
                return arrayList;
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new v23(size.width, size.height));
            }
        }
        return arrayList;
    }

    public final int c() {
        int iC = this.h.c();
        int i = 0;
        if (iC != 0) {
            if (iC == 1) {
                i = 90;
            } else if (iC == 2) {
                i = 180;
            } else if (iC == 3) {
                i = 270;
            }
        }
        Camera.CameraInfo cameraInfo = this.b;
        int i2 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i) % 360)) % 360 : ((cameraInfo.orientation - i) + 360) % 360;
        Log.i(n, "Camera Display Orientation: " + i2);
        return i2;
    }

    public void d() {
        Camera camera = this.a;
        if (camera != null) {
            camera.release();
            this.a = null;
        }
    }

    public void e() {
        if (this.a == null) {
            throw new RuntimeException("Camera not open");
        }
        r();
    }

    public int f() {
        return this.k;
    }

    public final Camera.Parameters g() {
        Camera.Parameters parameters = this.a.getParameters();
        String str = this.f;
        if (str == null) {
            this.f = parameters.flatten();
            return parameters;
        }
        parameters.unflatten(str);
        return parameters;
    }

    public v23 h() {
        if (this.j == null) {
            return null;
        }
        boolean zJ = j();
        v23 v23Var = this.j;
        return zJ ? v23Var.d() : v23Var;
    }

    public boolean j() {
        int i = this.k;
        if (i != -1) {
            return i % 180 != 0;
        }
        xu.a("Rotation not calculated yet. Call configure() first.");
        return false;
    }

    public boolean k() {
        String flashMode;
        Camera.Parameters parameters = this.a.getParameters();
        return (parameters == null || (flashMode = parameters.getFlashMode()) == null || (!"on".equals(flashMode) && !"torch".equals(flashMode))) ? false : true;
    }

    public void l() {
        Camera cameraB = k02.b(this.g.b());
        this.a = cameraB;
        if (cameraB == null) {
            throw new RuntimeException("Failed to open camera");
        }
        int iA = k02.a(this.g.b());
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.b = cameraInfo;
        Camera.getCameraInfo(iA, cameraInfo);
    }

    public void m(t82 t82Var) {
        Camera camera = this.a;
        if (camera == null || !this.e) {
            return;
        }
        this.m.a(t82Var);
        camera.setOneShotPreviewCallback(this.m);
    }

    public final void n(int i) {
        this.a.setDisplayOrientation(i);
    }

    public void o(CameraSettings cameraSettings) {
        this.g = cameraSettings;
    }

    public final void p(boolean z) {
        Camera.Parameters parametersG = g();
        if (parametersG == null) {
            Log.w(n, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        String str = n;
        Log.i(str, "Initial camera parameters: " + parametersG.flatten());
        if (z) {
            Log.w(str, "In camera config safe mode -- most settings will not be honored");
        }
        com.tuyafeng.scanner.camera.a.g(parametersG, this.g.a(), z);
        if (!z) {
            com.tuyafeng.scanner.camera.a.k(parametersG, false);
            if (this.g.h()) {
                com.tuyafeng.scanner.camera.a.i(parametersG);
            }
            if (this.g.e()) {
                com.tuyafeng.scanner.camera.a.c(parametersG);
            }
            if (this.g.g()) {
                com.tuyafeng.scanner.camera.a.l(parametersG);
                com.tuyafeng.scanner.camera.a.h(parametersG);
                com.tuyafeng.scanner.camera.a.j(parametersG);
            }
        }
        List listI = i(parametersG);
        if (listI.size() == 0) {
            this.i = null;
        } else {
            v23 v23VarA = this.h.a(listI, j());
            this.i = v23VarA;
            parametersG.setPreviewSize(v23VarA.c, v23VarA.e);
        }
        if (Build.DEVICE.equals("glass-1")) {
            com.tuyafeng.scanner.camera.a.e(parametersG);
        }
        Log.i(str, "Final camera parameters: " + parametersG.flatten());
        this.a.setParameters(parametersG);
    }

    public void q(tj0 tj0Var) {
        this.h = tj0Var;
    }

    public final void r() {
        v23 v23Var;
        try {
            int iC = c();
            this.k = iC;
            n(iC);
        } catch (Exception unused) {
            Log.w(n, "Failed to set rotation.");
        }
        try {
            p(false);
        } catch (Exception unused2) {
            try {
                p(true);
            } catch (Exception unused3) {
                Log.w(n, "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.a.getParameters().getPreviewSize();
        if (previewSize == null) {
            v23Var = this.i;
            this.j = v23Var;
        } else {
            v23 v23Var2 = new v23(previewSize.width, previewSize.height);
            this.j = v23Var2;
            v23Var = v23Var2;
        }
        this.m.b(v23Var);
    }

    public void s(rw rwVar) throws IOException {
        rwVar.a(this.a);
    }

    public void t(boolean z) {
        if (this.a != null) {
            try {
                if (z != k()) {
                    a8 a8Var = this.c;
                    if (a8Var != null) {
                        a8Var.j();
                    }
                    Camera.Parameters parameters = this.a.getParameters();
                    com.tuyafeng.scanner.camera.a.k(parameters, z);
                    if (this.g.f()) {
                        com.tuyafeng.scanner.camera.a.d(parameters, z);
                    }
                    this.a.setParameters(parameters);
                    a8 a8Var2 = this.c;
                    if (a8Var2 != null) {
                        a8Var2.i();
                    }
                }
            } catch (RuntimeException e) {
                Log.e(n, "Failed to set torch", e);
            }
        }
    }

    public void u() {
        Camera camera = this.a;
        if (camera == null || this.e) {
            return;
        }
        camera.startPreview();
        this.e = true;
        this.c = new a8(this.a, this.g);
        j3 j3Var = new j3(this.l, this, this.g);
        this.d = j3Var;
        j3Var.c();
    }

    public void v() {
        a8 a8Var = this.c;
        if (a8Var != null) {
            a8Var.j();
            this.c = null;
        }
        j3 j3Var = this.d;
        if (j3Var != null) {
            j3Var.d();
            this.d = null;
        }
        Camera camera = this.a;
        if (camera == null || !this.e) {
            return;
        }
        camera.stopPreview();
        this.m.a(null);
        this.e = false;
    }
}
