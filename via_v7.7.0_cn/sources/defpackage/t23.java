package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class t23 {
    public static String a(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return str.trim().toLowerCase(Locale.ROOT);
    }
}
