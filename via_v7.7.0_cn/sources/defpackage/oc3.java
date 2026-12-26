package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class oc3 extends sb {
    public b m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(int i);
    }

    public static /* synthetic */ void s(oc3 oc3Var, mc3 mc3Var, View view, boolean z) {
        if (z) {
            oc3Var.getClass();
        } else if (oc3Var.m != null) {
            oc3Var.m.a((((SeekBar) view).getProgress() * mc3Var.p()) + mc3Var.l());
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public long a(mc3 mc3Var) {
        return mc3Var.d();
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, final mc3 mc3Var) {
        super.e(mz2Var, mc3Var);
        int i = pc3.c;
        mz2Var.Y(i, mc3Var.a());
        int i2 = pc3.m;
        TextView textView = (TextView) mz2Var.Q(i2);
        int i3 = pc3.n;
        TextView textView2 = (TextView) mz2Var.Q(i3);
        textView2.setText(mc3Var.m());
        int i4 = pc3.e;
        SeekBar seekBar = (SeekBar) mz2Var.Q(i4);
        seekBar.setOnSeekBarChangeListener(null);
        seekBar.setMax(mc3Var.n());
        if (mc3Var.o() == 0) {
            seekBar.setProgress(1);
        }
        seekBar.setOnSeekBarChangeListener(new a(mc3Var, textView2, textView));
        seekBar.setOnFocusChangeListener(null);
        seekBar.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: nc3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                oc3.s(this.a, mc3Var, view, z);
            }
        });
        seekBar.setProgress(mc3Var.o());
        mz2Var.Q(i).setAlpha(mc3Var.f() ? 0.5f : 1.0f);
        mz2Var.Q(i2).setAlpha(mc3Var.f() ? 0.5f : 1.0f);
        mz2Var.Q(i4).setAlpha(mc3Var.f() ? 0.5f : 1.0f);
        mz2Var.Q(i3).setAlpha(mc3Var.f() ? 0.5f : 1.0f);
        mz2Var.a.setEnabled(!mc3Var.f());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        pc3 pc3Var = new pc3(context);
        pc3Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new mz2(pc3Var);
    }

    public void x(b bVar) {
        this.m = bVar;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ mc3 a;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ TextView c;

        public a(mc3 mc3Var, TextView textView, TextView textView2) {
            this.a = mc3Var;
            this.b = textView;
            this.c = textView2;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            int iL = this.a.l() + (i * this.a.p());
            this.b.setTextSize(0, this.a.j() > 0 ? (int) ((((double) sn3.U(seekBar.getContext(), 14.0f)) * ((double) iL)) / ((double) this.a.j())) : iL);
            this.c.setText(String.format(Locale.ROOT, this.a.k(), Integer.valueOf(iL)));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (oc3.this.m != null) {
                oc3.this.m.a((seekBar.getProgress() * this.a.p()) + this.a.l());
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
