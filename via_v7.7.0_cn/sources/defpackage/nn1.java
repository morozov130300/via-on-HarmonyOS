package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nn1 implements s82 {
    public final SharedPreferences a;

    public nn1(Context context, String str) {
        this.a = context.getApplicationContext().getSharedPreferences(str, 0);
    }

    @Override // defpackage.s82
    public boolean a(String str, String str2) {
        return (str == null || str.isEmpty() || !this.a.edit().putString(str, str2).commit()) ? false : true;
    }

    @Override // defpackage.s82
    public boolean contains(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return this.a.contains(str);
    }

    @Override // defpackage.s82
    public boolean getBoolean(String str, boolean z) {
        return (str == null || str.isEmpty()) ? z : this.a.getBoolean(str, z);
    }

    @Override // defpackage.s82
    public int getInt(String str, int i) {
        return (str == null || str.isEmpty()) ? i : this.a.getInt(str, i);
    }

    @Override // defpackage.s82
    public long getLong(String str, long j) {
        return (str == null || str.isEmpty()) ? j : this.a.getLong(str, j);
    }

    @Override // defpackage.s82
    public String getString(String str, String str2) {
        return (str == null || str.isEmpty()) ? str2 : this.a.getString(str, str2);
    }

    @Override // defpackage.s82
    public void putBoolean(String str, boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.a.edit().putBoolean(str, z).apply();
    }

    @Override // defpackage.s82
    public void putInt(String str, int i) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.a.edit().putInt(str, i).apply();
    }

    @Override // defpackage.s82
    public void putLong(String str, long j) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.a.edit().putLong(str, j).apply();
    }

    @Override // defpackage.s82
    public void putString(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.a.edit().putString(str, str2).apply();
    }
}
