package defpackage;

import com.tuyafeng.wormhole.BookmarkConflictChanged;
import com.tuyafeng.wormhole.BookmarkSync;
import com.tuyafeng.wormhole.BookmarkSyncMode;
import com.tuyafeng.wormhole.SyncData;
import com.tuyafeng.wormhole.SyncMode;
import com.tuyafeng.wormhole.WebDavException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mo3 {
    public static final mo3 a = new mo3();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SyncData.values().length];
            try {
                iArr[SyncData.BOOKMARKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SyncData.FAVORITES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SyncData.SETTINGS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static String a(String str, String str2) {
        str.getClass();
        str2.getClass();
        return zn3.c(str, str2, true);
    }

    public static uh3 b(String str, no3 no3Var, yn3 yn3Var, nj njVar, SyncMode syncMode, po3 po3Var, i01 i01Var, ix2 ix2Var, SyncData syncData) {
        syncData.getClass();
        String str2 = str + syncData.getFileName();
        String strB = no3Var.b(str2);
        String strA = no3Var.a(str2);
        int i = a.a[syncData.ordinal()];
        if (i == 1) {
            lj ljVarA = w3.a(strA, strB);
            if (njVar == null) {
                xu.a("Required value was null.");
                return null;
            }
            new BookmarkSync(yn3Var, str2, ljVarA, njVar).j(BookmarkSyncMode.valueOf(syncMode.name()), po3Var != null ? po3Var.b() : null);
        } else if (i == 2) {
            d01 d01Var = d01.a;
            if (i01Var == null) {
                xu.a("Required value was null.");
                return null;
            }
            d01Var.i(yn3Var, str2, strA, strB, i01Var, syncMode);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            hx2 hx2Var = hx2.a;
            if (ix2Var == null) {
                xu.a("Required value was null.");
                return null;
            }
            hx2Var.b(yn3Var, str2, strA, strB, ix2Var, syncMode);
        }
        return uh3.a;
    }

    public final String c(String str) {
        str.getClass();
        int iY = w53.Y(str, new char[]{'?', '#'}, 0, false, 6, null);
        if (iY < 0) {
            iY = str.length();
        }
        if (iY == 0 || str.charAt(iY - 1) == '/') {
            return str;
        }
        return str.substring(0, iY) + '/' + str.substring(iY);
    }

    public final boolean d(long j, long j2, boolean z) {
        if (z) {
            return false;
        }
        if (j2 == 0) {
            return true;
        }
        long j3 = j - j2;
        return 0 > j3 || j3 >= 900000;
    }

    public final yn3 e(String str, String str2, String str3, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new yn3(str, str2, str3, z, z2, new m71() { // from class: ko3
            @Override // defpackage.m71
            public final Object invoke(Object obj, Object obj2) {
                return mo3.a((String) obj, (String) obj2);
            }
        });
    }

    public final String f(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        for (String str2 : w53.x0(str, new char[]{'/'}, false, 0, 6, null)) {
            if (str2.length() > 0) {
                sb.append(str2);
                sb.append('/');
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    public final po3 g(List list, po3 po3Var, y61 y61Var) {
        int size;
        List listH;
        list.getClass();
        y61Var.getClass();
        List listH2 = po3Var != null ? po3Var.h() : null;
        if (listH2 == null) {
            listH2 = lz.h();
        }
        List listD0 = tz.d0(listH2);
        Map mapC = po3Var != null ? po3Var.c() : null;
        if (mapC == null) {
            mapC = kotlin.collections.a.h();
        }
        Map mapU = kotlin.collections.a.u(mapC);
        for (SyncData syncData : po3Var == null ? list : kz.e(SyncData.BOOKMARKS)) {
            if (po3Var != null) {
                try {
                    if (po3Var.b() == null || !list.contains(syncData)) {
                        throw new BookmarkConflictChanged();
                    }
                } catch (Exception e) {
                    mapU.put(syncData, e);
                    if (!(e instanceof WebDavException)) {
                        continue;
                    } else if (zn3.f((WebDavException) e)) {
                        if (po3Var != null) {
                            size = 0;
                        } else {
                            size = 0;
                        }
                        return new po3(listD0, mapU, size);
                    }
                }
            }
            y61Var.invoke(syncData);
            mapU.remove(syncData);
            listD0.add(syncData);
        }
        if (po3Var != null || (listH = po3Var.h()) == null) {
            size = 0;
        } else {
            size = listH.size();
        }
        return new po3(listD0, mapU, size);
    }

    public final String h(String str) throws IOException {
        if (str == null) {
            str = "";
        }
        String string = w53.M0(str).toString();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < string.length(); i++) {
            char cCharAt = string.charAt(i);
            if (!w53.K("\\:*\"?<>|", cCharAt, false, 2, null)) {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        if (string2.length() == 0) {
            return "/Via";
        }
        return "/" + w53.r0(f(string2), "/");
    }

    public final po3 i(final yn3 yn3Var, String str, final SyncMode syncMode, final po3 po3Var, final no3 no3Var, final nj njVar, final i01 i01Var, final ix2 ix2Var) {
        yn3Var.getClass();
        str.getClass();
        syncMode.getClass();
        no3Var.getClass();
        final String strF = f(str);
        List listC = kz.c();
        if (njVar != null) {
            listC.add(SyncData.BOOKMARKS);
        }
        if (i01Var != null) {
            listC.add(SyncData.FAVORITES);
        }
        if (ix2Var != null) {
            listC.add(SyncData.SETTINGS);
        }
        return g(kz.a(listC), po3Var, new y61() { // from class: lo3
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return mo3.b(strF, no3Var, yn3Var, njVar, syncMode, po3Var, i01Var, ix2Var, (SyncData) obj);
            }
        });
    }

    public final boolean j(String str, String str2, String str3, String str4, String str5, String str6) {
        if (!ai1.a(str, str4) || !ai1.a(str2, str5)) {
            return false;
        }
        if (str3 == null) {
            str3 = "";
        }
        String strF = f(str3);
        if (str6 == null) {
            str6 = "";
        }
        return ai1.a(strF, f(str6));
    }

    public final boolean k(boolean z, boolean z2, int i) {
        return z || z2 || i > 1;
    }
}
