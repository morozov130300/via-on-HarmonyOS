package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class r74 implements a84 {
    public static final Map h = new w6();
    public static final String[] i = {"key", "value"};
    public final ContentResolver a;
    public final Uri b;
    public final Runnable c;
    public final ContentObserver d;
    public final Object e;
    public volatile Map f;
    public final List g;

    public r74(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        p74 p74Var = new p74(this, null);
        this.d = p74Var;
        this.e = new Object();
        this.g = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.a = contentResolver;
        this.b = uri;
        this.c = runnable;
        contentResolver.registerContentObserver(uri, false, p74Var);
    }

    public static r74 b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        r74 r74Var;
        synchronized (r74.class) {
            Map map = h;
            r74Var = (r74) map.get(uri);
            if (r74Var == null) {
                try {
                    r74 r74Var2 = new r74(contentResolver, uri, runnable);
                    try {
                        map.put(uri, r74Var2);
                    } catch (SecurityException unused) {
                    }
                    r74Var = r74Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return r74Var;
    }

    public static synchronized void e() {
        try {
            for (r74 r74Var : h.values()) {
                r74Var.a.unregisterContentObserver(r74Var.d);
            }
            h.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.a84
    public final /* bridge */ /* synthetic */ Object a(String str) {
        return (String) c().get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map c() {
        Map map;
        ?? r0;
        Map map2 = this.f;
        ?? r1 = map2;
        if (map2 == null) {
            synchronized (this.e) {
                Map map3 = this.f;
                if (map3 != null) {
                    r0 = map3;
                } else {
                    ?? AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) w74.a(new y74() { // from class: n74
                                @Override // defpackage.y74
                                public final Object zza() {
                                    return this.a.d();
                                }
                            });
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            map = null;
                        }
                        this.f = map;
                        AllowThreadDiskReads = map;
                        r0 = AllowThreadDiskReads;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        throw th;
                    }
                }
            }
            r1 = r0;
        }
        return r1 != 0 ? r1 : Collections.EMPTY_MAP;
    }

    public final /* synthetic */ Map d() {
        Cursor cursorQuery = this.a.query(this.b, i, null, null, null);
        if (cursorQuery == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.EMPTY_MAP;
            }
            Map w6Var = count <= 256 ? new w6(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                w6Var.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return w6Var;
        } finally {
            cursorQuery.close();
        }
    }

    public final void f() {
        synchronized (this.e) {
            this.f = null;
            this.c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.g.iterator();
                if (it.hasNext()) {
                    su1.a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
