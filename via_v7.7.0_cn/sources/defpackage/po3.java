package defpackage;

import com.tuyafeng.wormhole.BookmarkSyncConflict;
import com.tuyafeng.wormhole.SyncData;
import com.tuyafeng.wormhole.WebDavException;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class po3 {
    public final List a;
    public final Map b;
    public final List c;

    public po3(List list, Map map, int i) {
        list.getClass();
        map.getClass();
        this.a = list;
        this.b = map;
        this.c = tz.F(list, i);
    }

    public final boolean a() {
        return e() && this.b.isEmpty();
    }

    public final BookmarkSyncConflict b() {
        Object obj = this.b.get(SyncData.BOOKMARKS);
        if (obj instanceof BookmarkSyncConflict) {
            return (BookmarkSyncConflict) obj;
        }
        return null;
    }

    public final Map c() {
        return this.b;
    }

    public final boolean d() {
        Collection<Exception> collectionValues = this.b.values();
        if (vy1.a(collectionValues) && collectionValues.isEmpty()) {
            return false;
        }
        for (Exception exc : collectionValues) {
            if ((exc instanceof WebDavException) && zn3.f((WebDavException) exc)) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        return !this.a.isEmpty();
    }

    public final boolean f() {
        return e() && !this.b.isEmpty();
    }

    public final boolean g() {
        return b() != null || d();
    }

    public final List h() {
        return this.a;
    }

    public final List i() {
        return this.c;
    }
}
