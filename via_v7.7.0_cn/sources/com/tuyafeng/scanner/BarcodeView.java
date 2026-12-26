package com.tuyafeng.scanner;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import com.google.zxing.DecodeHintType;
import defpackage.cb;
import defpackage.db;
import defpackage.df0;
import defpackage.fw;
import defpackage.gl3;
import defpackage.tb2;
import defpackage.th2;
import defpackage.ud0;
import defpackage.wd0;
import defpackage.yd0;
import defpackage.za;
import defpackage.zd0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class BarcodeView extends fw {
    public DecodeMode L;
    public za M;
    public zd0 N;
    public wd0 O;
    public Handler P;
    public final Handler.Callback Q;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum DecodeMode {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == tb2.f) {
                cb cbVar = (cb) message.obj;
                if (cbVar != null && BarcodeView.this.M != null && BarcodeView.this.L != DecodeMode.NONE) {
                    BarcodeView.this.M.b(cbVar);
                    if (BarcodeView.this.L == DecodeMode.SINGLE) {
                        BarcodeView.this.K();
                    }
                }
                return true;
            }
            if (i == tb2.e) {
                return true;
            }
            if (i != tb2.g) {
                return false;
            }
            List list = (List) message.obj;
            if (BarcodeView.this.M != null && BarcodeView.this.L != DecodeMode.NONE) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new db((th2) it.next()));
                }
                BarcodeView.this.M.a(arrayList);
            }
            return true;
        }
    }

    public BarcodeView(Context context) {
        super(context);
        this.L = DecodeMode.NONE;
        this.M = null;
        this.Q = new a();
        H();
    }

    public final ud0 E() {
        if (this.O == null) {
            this.O = F();
        }
        yd0 yd0Var = new yd0();
        HashMap map = new HashMap();
        map.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, yd0Var);
        ud0 ud0VarA = this.O.a(map);
        yd0Var.b(ud0VarA);
        return ud0VarA;
    }

    public wd0 F() {
        return new df0();
    }

    public void G(za zaVar) {
        this.L = DecodeMode.CONTINUOUS;
        this.M = zaVar;
        I();
    }

    public final void H() {
        this.O = new df0();
        this.P = new Handler(this.Q);
    }

    public final void I() {
        J();
        if (this.L == DecodeMode.NONE || !s()) {
            return;
        }
        zd0 zd0Var = new zd0(getCameraInstance(), E(), this.P);
        this.N = zd0Var;
        zd0Var.i(getPreviewFramingRect());
        this.N.k();
    }

    public final void J() {
        zd0 zd0Var = this.N;
        if (zd0Var != null) {
            zd0Var.l();
            this.N = null;
        }
    }

    public void K() {
        this.L = DecodeMode.NONE;
        this.M = null;
        J();
    }

    public wd0 getDecoderFactory() {
        return this.O;
    }

    public void setDecoderFactory(wd0 wd0Var) {
        gl3.a();
        this.O = wd0Var;
        zd0 zd0Var = this.N;
        if (zd0Var != null) {
            zd0Var.j(E());
        }
    }

    @Override // defpackage.fw
    public void t() {
        J();
        super.t();
    }

    @Override // defpackage.fw
    public void v() {
        super.v();
        I();
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = DecodeMode.NONE;
        this.M = null;
        this.Q = new a();
        H();
    }
}
