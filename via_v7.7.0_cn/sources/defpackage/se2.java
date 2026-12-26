package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class se2 extends hi1 {
    public static final int e = sn3.j();
    public static final int m = sn3.j();
    public static final int n = sn3.j();
    public b c = null;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(int i);
    }

    public static /* synthetic */ void p(se2 se2Var, SeekBar seekBar, View view) {
        se2Var.getClass();
        seekBar.setProgress(seekBar.getProgress() + (e == view.getId() ? 1 : -1));
        b bVar = se2Var.c;
        if (bVar != null) {
            bVar.a(seekBar.getProgress() + 10);
        }
    }

    public final TextView r(Context context, int i, String str, int i2, int i3) {
        TextView textView = new TextView(context);
        textView.setId(i);
        textView.setBackgroundResource(mb2.c);
        textView.setPadding(i3, textView.getPaddingTop(), i3, textView.getPaddingBottom());
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextSize(2, i2);
        textView.setTextColor(xd3.u(context));
        od3.d(textView);
        return textView;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, qe2 qe2Var) {
        final SeekBar seekBar = (SeekBar) mz2Var.Q(n);
        seekBar.setOnSeekBarChangeListener(null);
        seekBar.setMax(20);
        seekBar.setProgress(Math.min(20, Math.max(0, qe2Var.a() - 10)));
        seekBar.setOnSeekBarChangeListener(new a());
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: re2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                se2.p(this.a, seekBar, view);
            }
        };
        mz2Var.Q(e).setOnClickListener(onClickListener);
        mz2Var.Q(m).setOnClickListener(onClickListener);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, sn3.f(context, 48.0f)));
        linearLayout.setGravity(16);
        int iF = sn3.f(context, 8.0f);
        int iF2 = sn3.f(context, 4.0f);
        linearLayout.setPadding(iF, iF2, iF, iF2);
        linearLayout.addView(r(context, m, "A-", 15, iF), -2, -1);
        SeekBar seekBar = new SeekBar(new ContextThemeWrapper(context, fc2.j));
        seekBar.setId(n);
        ce3.h(seekBar);
        linearLayout.addView(seekBar, new LinearLayout.LayoutParams(-1, -2, 1.0f));
        linearLayout.addView(r(context, e, "A+", 18, iF), -2, -1);
        return new mz2(linearLayout);
    }

    public void u(b bVar) {
        this.c = bVar;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements SeekBar.OnSeekBarChangeListener {
        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (se2.this.c != null) {
                se2.this.c.a(seekBar.getProgress() + 10);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        }
    }
}
