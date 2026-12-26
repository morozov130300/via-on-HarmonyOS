package defpackage;

import android.content.Context;
import com.tuyafeng.wormhole.BookmarkConflictChanged;
import com.tuyafeng.wormhole.BookmarkLocked;
import com.tuyafeng.wormhole.SyncMode;
import com.tuyafeng.wormhole.WebDavException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a83 {
    public final SyncMode a;
    public final Throwable b;

    public a83(SyncMode syncMode, Throwable th) {
        this.a = syncMode;
        this.b = th;
    }

    public String a(Context context) {
        Throwable th = this.b;
        if (th instanceof BookmarkConflictChanged) {
            return context.getString(dc2.G0);
        }
        if (th instanceof BookmarkLocked) {
            return context.getString(((BookmarkLocked) th).getUnknownAge() ? dc2.kg : dc2.lg);
        }
        if (th instanceof WebDavException) {
            return co3.b(context, (WebDavException) th);
        }
        String strC = c();
        if (strC == null) {
            strC = "No message";
        }
        SyncMode syncMode = this.a;
        if (syncMode == SyncMode.PUSH) {
            return "Cannot push: ".concat(strC);
        }
        if (syncMode == SyncMode.PULL) {
            return "Cannot pull: ".concat(strC);
        }
        return syncMode == SyncMode.SYNC ? "Cannot merge: ".concat(strC) : strC;
    }

    public Throwable b() {
        return this.b;
    }

    public String c() {
        return this.b.getMessage();
    }

    public boolean d() {
        Throwable th = this.b;
        return (th instanceof WebDavException) && zn3.f((WebDavException) th);
    }
}
