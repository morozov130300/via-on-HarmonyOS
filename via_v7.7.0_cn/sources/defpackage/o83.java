package defpackage;

import android.content.Context;
import com.tuyafeng.wormhole.BookmarkSyncConflict;
import com.tuyafeng.wormhole.SyncData;
import com.tuyafeng.wormhole.SyncMode;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class o83 {
    public final Map a = new LinkedHashMap();
    public boolean b;
    public boolean c;
    public qo3 d;
    public po3 e;

    public o83(qo3 qo3Var, po3 po3Var, SyncMode syncMode, boolean z) {
        this.d = qo3Var;
        this.e = po3Var;
        this.c = z;
        this.b = po3Var.f();
        for (Map.Entry entry : po3Var.c().entrySet()) {
            SyncData syncData = (SyncData) entry.getKey();
            a(e(syncData), new a83((!z || syncData == SyncData.BOOKMARKS) ? syncMode : SyncMode.SYNC, (Throwable) entry.getValue()));
        }
    }

    public static int d(int i) {
        if (i == 16) {
            return dc2.L0;
        }
        if (i == 32) {
            return dc2.Mc;
        }
        if (i == 64) {
            return dc2.f5;
        }
        wu.a("Unknown sync type ", i);
        return 0;
    }

    public static int e(SyncData syncData) {
        if (syncData == SyncData.BOOKMARKS) {
            return 16;
        }
        return syncData == SyncData.FAVORITES ? 64 : 32;
    }

    public void a(int i, a83 a83Var) {
        if (a83Var == null) {
            this.b = true;
        } else {
            this.a.put(Integer.valueOf(i), a83Var);
        }
    }

    public boolean b() {
        po3 po3Var = this.e;
        return po3Var != null && po3Var.a();
    }

    public BookmarkSyncConflict c() {
        po3 po3Var = this.e;
        if (po3Var == null) {
            return null;
        }
        return po3Var.b();
    }

    public Collection f() {
        return this.a.values();
    }

    public String g(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            a83 a83Var = (a83) entry.getValue();
            if (!(a83Var.b() instanceof BookmarkSyncConflict)) {
                String strA = a83Var.a(context);
                if (((Integer) entry.getKey()).intValue() == 0 || a83Var.d()) {
                    linkedHashMap.put(strA, null);
                } else {
                    String string = context.getString(d(((Integer) entry.getKey()).intValue()));
                    String str = (String) linkedHashMap.get(strA);
                    if (str != null) {
                        string = str + context.getString(dc2.ie) + string;
                    }
                    linkedHashMap.put(strA, string);
                }
            }
        }
        boolean zK = mo3.a.k(this.b, i(), linkedHashMap.size());
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append((!zK || entry2.getValue() == null) ? (String) entry2.getKey() : context.getString(dc2.he, entry2.getValue(), entry2.getKey()));
        }
        return sb.toString();
    }

    public int h() {
        return this.b ? dc2.ce : dc2.ae;
    }

    public boolean i() {
        return c() != null;
    }

    public boolean j() {
        return this.c;
    }

    public o83 k(SyncMode syncMode) {
        return this.d.a(syncMode, this.e);
    }

    public boolean l() {
        po3 po3Var = this.e;
        if (po3Var != null) {
            return po3Var.g();
        }
        a83 a83Var = (a83) this.a.get(0);
        return a83Var != null && a83Var.d();
    }

    public o83(Exception exc, SyncMode syncMode, boolean z) {
        this.c = z;
        a(0, new a83(syncMode, exc));
    }
}
