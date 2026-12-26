package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.util.Collections;
import java.util.concurrent.Callable;
import mark.via.Shell;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ou0 extends ob {
    public EditText E0;
    public EditText F0;
    public ImageView G0;
    public Bitmap H0;
    public Bitmap I0;
    public final x1 J0 = t2(new p73(), new o1() { // from class: lu0
        @Override // defpackage.o1
        public final void a(Object obj) {
            ou0.k3(this.a, (Uri) obj);
        }
    });

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            try {
                ou0.this.J0.a(null);
            } catch (ActivityNotFoundException e) {
                he3.e(e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends xc0 {
        public b() {
        }

        public static /* synthetic */ void b(b bVar, String str, String str2, Bitmap bitmap) {
            ou0.this.T2();
            ou0.this.w3(str, str2, bitmap);
        }

        public static /* synthetic */ Bitmap c(b bVar, String str, String str2) {
            if (ou0.this.I0 == null) {
                ou0 ou0Var = ou0.this;
                Context contextF = ou0Var.F();
                if (TextUtils.isEmpty(str)) {
                    str = "https://viayoo.com/";
                }
                ou0Var.H0 = if3.q(contextF, str, str2);
            }
            ou0 ou0Var2 = ou0.this;
            Bitmap bitmap = ou0Var2.I0;
            ou0 ou0Var3 = ou0.this;
            return ou0Var2.u3(bitmap != null ? ou0Var3.I0 : ou0Var3.H0, 0.32f);
        }

        @Override // defpackage.xc0
        public void a(View view) {
            final String strTrim = ou0.this.F0.getText().toString().trim();
            boolean zIsEmpty = strTrim.isEmpty();
            ou0 ou0Var = ou0.this;
            if (zIsEmpty) {
                sn3.T(ou0Var.F0);
                ab2.i(ou0.this.F0);
                return;
            }
            final String string = ou0Var.E0.getText().toString();
            boolean zIsEmpty2 = string.isEmpty();
            ou0 ou0Var2 = ou0.this;
            if (zIsEmpty2) {
                sn3.T(ou0Var2.E0);
                ab2.i(ou0.this.E0);
            } else {
                ou0Var2.x3(strTrim, string);
                ((c03) nz2.k(new Callable() { // from class: pu0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return ou0.b.c(this.c, strTrim, string);
                    }
                }).r(tk2.c()).n(j4.b()).t(ji2.a(ou0.this.Y0()))).a(new l20() { // from class: qu0
                    @Override // defpackage.l20
                    public final void accept(Object obj) {
                        ou0.b.b(this.c, strTrim, string, (Bitmap) obj);
                    }
                }, new qx2());
            }
        }
    }

    public static /* synthetic */ Boolean h3(ou0 ou0Var, Uri uri) {
        String strJ = t11.j(ou0Var.F(), "icons", "cache.png");
        if (strJ == null) {
            return Boolean.FALSE;
        }
        File file = new File(strJ);
        if (file.exists() && !file.delete()) {
            return Boolean.FALSE;
        }
        String strB = t11.b(ou0Var.F(), uri, file);
        if (strB != null && !strB.isEmpty() && if3.c(file)) {
            ou0Var.I0 = BitmapFactory.decodeFile(strB);
        }
        return Boolean.TRUE;
    }

    public static /* synthetic */ void j3(ou0 ou0Var, Boolean bool) {
        Bitmap bitmap;
        ou0Var.getClass();
        if (!bool.booleanValue() || (bitmap = ou0Var.I0) == null) {
            return;
        }
        ou0Var.G0.setImageBitmap(bitmap);
    }

    public static /* synthetic */ void k3(final ou0 ou0Var, Uri uri) {
        ou0Var.getClass();
        if (uri == null) {
            return;
        }
        ((c03) nz2.l(uri).m(new n71() { // from class: mu0
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return ou0.h3(this.c, (Uri) obj);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(ou0Var.Y0()))).a(new l20() { // from class: nu0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ou0.j3(this.c, (Boolean) obj);
            }
        }, new c73());
    }

    public static ou0 v3(String str, String str2) {
        Bundle bundle = new Bundle();
        ou0 ou0Var = new ou0();
        bundle.putString("title", str2);
        bundle.putString("url", str);
        ou0Var.D2(bundle);
        return ou0Var;
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        ((TextView) view.findViewById(ub2.w2)).setText(dc2.o);
        this.E0 = (EditText) view.findViewById(ub2.B);
        this.F0 = (EditText) view.findViewById(ub2.C);
        ImageView imageView = (ImageView) view.findViewById(ub2.o0);
        this.G0 = imageView;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iF = sn3.f(F(), 48.0f);
        layoutParams.height = iF;
        layoutParams.width = iF;
        this.G0.setLayoutParams(layoutParams);
        TextView textView = (TextView) view.findViewById(ub2.X1);
        TextView textView2 = (TextView) view.findViewById(ub2.T1);
        String string = t0() == null ? "" : t0().getString("title", "");
        this.E0.setText(string);
        String string2 = t0() != null ? t0().getString("url", "") : "";
        this.F0.setText(string2);
        Context contextF = F();
        if (TextUtils.isEmpty(string2)) {
            string2 = "https://viayoo.com/";
        }
        Bitmap bitmapQ = if3.q(contextF, string2, string);
        this.H0 = bitmapQ;
        this.G0.setImageBitmap(bitmapQ);
        this.G0.setOnClickListener(new a());
        textView.setOnClickListener(new b());
        textView2.setOnClickListener(new View.OnClickListener() { // from class: ku0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.T2();
            }
        });
    }

    public final Bitmap u3(Bitmap bitmap, float f) {
        if (bitmap == null || f <= 0.0f || f > 1.0f || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return bitmap;
        }
        int pixel = bitmap.getPixel(0, 0);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int i = (int) (width * f);
        int i2 = (int) (height * f);
        he3.a("padding: %dx%d", Integer.valueOf(i), Integer.valueOf(i2));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(pixel);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i3 = i / 2;
        int i4 = i2 / 2;
        Bitmap bitmapB = xc.b(bitmap, width - i, height - i2);
        if (bitmapB == null) {
            bitmapCreateBitmap.recycle();
            return bitmap;
        }
        he3.a("position: %dx%d", Integer.valueOf(i3), Integer.valueOf(i4));
        canvas.drawBitmap(bitmapB, i3, i4, (Paint) null);
        return bitmapCreateBitmap;
    }

    public final void w3(String str, String str2, Bitmap bitmap) {
        if (str2 == null || str2.isEmpty() || str == null || str.isEmpty()) {
            return;
        }
        Intent intent = new Intent(F(), (Class<?>) Shell.class);
        intent.setPackage("mark.via");
        intent.setData(Uri.parse(str));
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        String strG = sj3.a.g(str);
        if (strG.isEmpty()) {
            strG = f53.j(str, 32);
        }
        ky2 ky2VarA = new ky2.a(F(), "sc_" + yv0.f(str)).b(bitmap == null ? IconCompat.f(F(), ac2.a) : IconCompat.d(bitmap)).e(str2).c(intent).a();
        if (wy2.i(F(), ky2VarA.c())) {
            sy2.h(F(), Collections.singletonList(ky2VarA));
            ab2.s(F(), V0(dc2.yf, strG), mb2.p);
        } else {
            sy2.g(F(), ky2VarA, null);
            ab2.s(F(), V0(dc2.K2, strG), mb2.p);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(yb2.c, viewGroup, false);
    }

    public final void x3(String str, String str2) {
        Context contextF = F();
        if (TextUtils.isEmpty(str)) {
            str = "https://viayoo.com/";
        }
        Bitmap bitmapQ = if3.q(contextF, str, str2);
        this.H0 = bitmapQ;
        this.G0.setImageBitmap(bitmapQ);
    }
}
