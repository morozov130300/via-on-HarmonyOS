package defpackage;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mz3 extends k14 {
    public final Map b;
    public final Map c;
    public long d;

    public mz3(p54 p54Var) {
        super(p54Var);
        this.c = new w6();
        this.b = new w6();
    }

    public static /* synthetic */ void i(mz3 mz3Var, String str, long j) {
        mz3Var.h();
        c82.d(str);
        if (mz3Var.c.isEmpty()) {
            mz3Var.d = j;
        }
        Integer num = (Integer) mz3Var.c.get(str);
        Map map = mz3Var.c;
        if (num != null) {
            map.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (map.size() >= 100) {
            mz3Var.a.d().w().a("Too many ads visible");
        } else {
            mz3Var.c.put(str, 1);
            mz3Var.b.put(str, Long.valueOf(j));
        }
    }

    public static /* synthetic */ void j(mz3 mz3Var, String str, long j) {
        mz3Var.h();
        c82.d(str);
        Integer num = (Integer) mz3Var.c.get(str);
        p54 p54Var = mz3Var.a;
        if (num == null) {
            p54Var.d().r().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        oa4 oa4VarS = p54Var.K().s(false);
        int iIntValue = num.intValue() - 1;
        Map map = mz3Var.c;
        if (iIntValue != 0) {
            map.put(str, Integer.valueOf(iIntValue));
            return;
        }
        map.remove(str);
        Long l = (Long) mz3Var.b.get(str);
        if (l == null) {
            mz3Var.a.d().r().a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j - l.longValue();
            mz3Var.b.remove(str);
            mz3Var.p(str, jLongValue, oa4VarS);
        }
        if (mz3Var.c.isEmpty()) {
            long j2 = mz3Var.d;
            if (j2 == 0) {
                mz3Var.a.d().r().a("First ad exposure time was never set");
            } else {
                mz3Var.o(j - j2, oa4VarS);
                mz3Var.d = 0L;
            }
        }
    }

    public final void l(String str, long j) {
        if (str == null || str.length() == 0) {
            this.a.d().r().a("Ad unit id must be a non-empty string");
        } else {
            this.a.f().z(new tr3(this, str, j));
        }
    }

    public final void m(String str, long j) {
        if (str == null || str.length() == 0) {
            this.a.d().r().a("Ad unit id must be a non-empty string");
        } else {
            this.a.f().z(new ru3(this, str, j));
        }
    }

    public final void n(long j) {
        oa4 oa4VarS = this.a.K().s(false);
        for (String str : this.b.keySet()) {
            p(str, j - ((Long) this.b.get(str)).longValue(), oa4VarS);
        }
        if (!this.b.isEmpty()) {
            o(j - this.d, oa4VarS);
        }
        q(j);
    }

    public final void o(long j, oa4 oa4Var) {
        if (oa4Var == null) {
            this.a.d().v().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.d().v().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        sf4.y(oa4Var, bundle, true);
        this.a.I().u("am", "_xa", bundle);
    }

    public final void p(String str, long j, oa4 oa4Var) {
        if (oa4Var == null) {
            this.a.d().v().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.d().v().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        sf4.y(oa4Var, bundle, true);
        this.a.I().u("am", "_xu", bundle);
    }

    public final void q(long j) {
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            this.b.put((String) it.next(), Long.valueOf(j));
        }
        if (this.b.isEmpty()) {
            return;
        }
        this.d = j;
    }
}
