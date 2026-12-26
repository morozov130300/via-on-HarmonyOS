package com.tuyafeng.scanner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import defpackage.th2;
import defpackage.tn3;
import defpackage.v23;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class MyViewfinderView extends tn3 {
    public int A;
    public int B;
    public float C;
    public float D;
    public LinearGradient E;
    public float[] F;
    public int[] G;
    public float y;
    public float z;

    public MyViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.y = 0.06f;
        this.z = TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics());
        this.A = -1;
        this.B = 0;
        this.C = TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics());
        this.D = TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics());
        this.F = new float[]{0.0f, 0.5f, 1.0f};
        this.G = new int[]{16777215, -1, 16777215};
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        v23 v23Var;
        b();
        Rect rect = this.v;
        if (rect == null || (v23Var = this.w) == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        this.c.setColor(this.A);
        this.c.setStyle(Paint.Style.STROKE);
        canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, this.c);
        this.c.setStyle(Paint.Style.FILL);
        int i = rect.left;
        canvas.drawRect(i, rect.top, (rect.width() * this.y) + i, this.z + rect.top, this.c);
        int i2 = rect.left;
        int i3 = rect.top;
        canvas.drawRect(i2, i3, i2 + this.z, (rect.height() * this.y) + i3, this.c);
        float fWidth = rect.right - (rect.width() * this.y);
        int i4 = rect.top;
        canvas.drawRect(fWidth, i4, rect.right, this.z + i4, this.c);
        int i5 = rect.right;
        float f = i5 - this.z;
        int i6 = rect.top;
        canvas.drawRect(f, i6, i5, (rect.height() * this.y) + i6, this.c);
        int i7 = rect.left;
        canvas.drawRect(i7, rect.bottom - this.z, (rect.width() * this.y) + i7, rect.bottom, this.c);
        canvas.drawRect(rect.left, rect.bottom - (rect.height() * this.y), this.z + rect.left, rect.bottom, this.c);
        float fWidth2 = rect.right - (rect.width() * this.y);
        int i8 = rect.bottom;
        canvas.drawRect(fWidth2, i8 - this.z, rect.right, i8, this.c);
        canvas.drawRect(rect.right - this.z, rect.bottom - (rect.height() * this.y), rect.right, rect.bottom, this.c);
        this.c.setColor(this.e != null ? this.n : this.m);
        float f2 = width;
        canvas.drawRect(0.0f, 0.0f, f2, rect.top, this.c);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.c);
        canvas.drawRect(rect.right + 1, rect.top, f2, rect.bottom + 1, this.c);
        canvas.drawRect(0.0f, rect.bottom + 1, f2, height, this.c);
        if (this.e != null) {
            this.c.setAlpha(160);
            canvas.drawBitmap(this.e, (Rect) null, rect, this.c);
        } else {
            int i9 = (int) (this.B + this.D);
            this.B = i9;
            if (i9 > rect.height()) {
                this.B = 0;
            }
            float f3 = rect.left;
            int i10 = rect.top;
            int i11 = this.B;
            LinearGradient linearGradient = new LinearGradient(f3, i10 + i11, rect.right, i10 + i11, this.G, this.F, Shader.TileMode.CLAMP);
            this.E = linearGradient;
            this.c.setShader(linearGradient);
            float f4 = rect.left;
            int i12 = rect.top;
            int i13 = this.B;
            canvas.drawRect(f4, i12 + i13, rect.right, i12 + i13 + this.C, this.c);
            this.c.setShader(null);
            float fWidth3 = rect.width() / v23Var.c;
            float fHeight = rect.height() / v23Var.e;
            List<th2> list = this.s;
            List<th2> list2 = this.t;
            int i14 = rect.left;
            int i15 = rect.top;
            if (list.isEmpty()) {
                this.t = null;
            } else {
                this.s = new ArrayList(5);
                this.t = list;
                this.c.setAlpha(160);
                this.c.setColor(this.p);
                for (th2 th2Var : list) {
                    canvas.drawCircle(((int) (th2Var.c() * fWidth3)) + i14, ((int) (th2Var.d() * fHeight)) + i15, 6.0f, this.c);
                }
            }
            if (list2 != null) {
                this.c.setAlpha(80);
                this.c.setColor(this.p);
                for (th2 th2Var2 : list2) {
                    canvas.drawCircle(((int) (th2Var2.c() * fWidth3)) + i14, ((int) (th2Var2.d() * fHeight)) + i15, 3.0f, this.c);
                }
            }
        }
        postInvalidateDelayed(16L, rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }
}
