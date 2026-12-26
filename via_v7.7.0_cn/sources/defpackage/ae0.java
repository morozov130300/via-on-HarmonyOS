package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tuyafeng.scanner.BarcodeView;
import com.tuyafeng.scanner.camera.CameraSettings;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ae0 extends FrameLayout {
    public BarcodeView c;
    public tn3 e;
    public TextView m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements za {
        public za a;

        public b(za zaVar) {
            this.a = zaVar;
        }

        @Override // defpackage.za
        public void a(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ae0.this.e.a(((db) it.next()).a());
            }
            this.a.a(list);
        }

        @Override // defpackage.za
        public void b(cb cbVar) {
            this.a.b(cbVar);
        }
    }

    public ae0(Context context) {
        super(context);
        c();
    }

    public void b(za zaVar) {
        this.c.G(new b(zaVar));
    }

    public final void c() {
        d(null);
    }

    public final void d(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, jc2.l);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(jc2.m, zb2.a);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(tb2.a);
        this.c = barcodeView;
        if (barcodeView == null) {
            py1.a("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
            return;
        }
        barcodeView.q(attributeSet);
        tn3 tn3Var = (tn3) findViewById(tb2.k);
        this.e = tn3Var;
        if (tn3Var == null) {
            py1.a("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        } else {
            tn3Var.setCameraPreview(this.c);
            this.m = (TextView) findViewById(tb2.j);
        }
    }

    public void e() {
        this.c.t();
    }

    public void f() {
        this.c.w();
    }

    public void g() {
        this.c.setTorch(false);
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) findViewById(tb2.a);
    }

    public CameraSettings getCameraSettings() {
        return this.c.getCameraSettings();
    }

    public wd0 getDecoderFactory() {
        return this.c.getDecoderFactory();
    }

    public TextView getStatusView() {
        return this.m;
    }

    public tn3 getViewFinder() {
        return this.e;
    }

    public void h() {
        this.c.setTorch(true);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 24) {
            h();
            return true;
        }
        if (i == 25) {
            g();
            return true;
        }
        if (i == 27 || i == 80) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.c.setCameraSettings(cameraSettings);
    }

    public void setDecoderFactory(wd0 wd0Var) {
        this.c.setDecoderFactory(wd0Var);
    }

    public void setStatusText(String str) {
        TextView textView = this.m;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTorchListener(a aVar) {
    }
}
