package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tuyafeng.support.dialog.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class r23 {
    public static com.tuyafeng.support.dialog.a b(Context context, int i, int i2, final m20 m20Var) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        int iF = sn3.f(context, 12.0f);
        int iF2 = sn3.f(context, 16.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, sn3.f(context, 76.0f));
        layoutParams.setMargins(iF, iF2, iF, iF2);
        textView.setText(m6.a());
        textView.setGravity(17);
        textView.setTextSize(0, xd3.x(context));
        textView.setTextColor(e00.a(context, fb2.m));
        final cc1 cc1Var = new cc1(new ContextThemeWrapper(context, fc2.j));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = iF2;
        sn3.P(cc1Var, iF2, 0);
        cc1Var.setMax(30);
        cc1Var.setHighlightProgress((i - 50) / 5);
        ce3.h(cc1Var);
        cc1Var.setMinimumHeight(sn3.f(context, 2.0f));
        cc1Var.setOnSeekBarChangeListener(new a(textView));
        cc1Var.setProgress((i2 - 50) / 5);
        linearLayout.addView(textView, layoutParams);
        linearLayout.addView(cc1Var, layoutParams2);
        return com.tuyafeng.support.dialog.a.m(context).B(linearLayout).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: q23
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                m20Var.accept(Integer.valueOf((cc1Var.getProgress() * 5) + 50));
            }
        }).V(dc2.U0, null);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ TextView a;

        public a(TextView textView) {
            this.a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            this.a.setTextSize(0, (int) ((((double) sn3.U(seekBar.getContext(), 14.0f)) * ((double) ((i * 5) + 50))) / 100.0d));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
