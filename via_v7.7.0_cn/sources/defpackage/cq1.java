package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cq1 implements h82 {
    public final bq1 a = new bq1(32);

    @Override // defpackage.h82
    public void a() {
        this.a.c();
    }

    @Override // defpackage.h82
    public boolean contains(String str) {
        return (str == null || str.isEmpty() || this.a.d(str) == null) ? false : true;
    }

    @Override // defpackage.h82
    public boolean getBoolean(String str, boolean z) {
        if (str != null && !str.isEmpty()) {
            Object objD = this.a.d(str);
            if (objD instanceof Boolean) {
                return ((Boolean) objD).booleanValue();
            }
        }
        return z;
    }

    @Override // defpackage.h82
    public int getInt(String str, int i) {
        if (str != null && !str.isEmpty()) {
            Object objD = this.a.d(str);
            if (objD instanceof Integer) {
                return ((Integer) objD).intValue();
            }
        }
        return i;
    }

    @Override // defpackage.h82
    public long getLong(String str, long j) {
        if (str != null && !str.isEmpty()) {
            Object objD = this.a.d(str);
            if (objD instanceof Long) {
                return ((Long) objD).longValue();
            }
        }
        return j;
    }

    @Override // defpackage.h82
    public String getString(String str, String str2) {
        if (str != null && !str.isEmpty()) {
            Object objD = this.a.d(str);
            if (objD instanceof String) {
                return (String) objD;
            }
            if (objD instanceof yv1) {
                return null;
            }
        }
        return str2;
    }

    @Override // defpackage.h82
    public void putBoolean(String str, boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.a.e(str, Boolean.valueOf(z));
    }

    @Override // defpackage.h82
    public void putInt(String str, int i) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.a.e(str, Integer.valueOf(i));
    }

    @Override // defpackage.h82
    public void putLong(String str, long j) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.a.e(str, Long.valueOf(j));
    }

    @Override // defpackage.h82
    public void putString(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        bq1 bq1Var = this.a;
        if (str2 == null) {
            bq1Var.e(str, yv1.a);
        } else {
            bq1Var.e(str, str2);
        }
    }
}
