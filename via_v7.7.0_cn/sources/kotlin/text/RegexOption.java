package kotlin.text;

import defpackage.iw0;
import defpackage.w31;
import defpackage.xe0;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public enum RegexOption implements w31 {
    IGNORE_CASE(2, 0, 2, null),
    MULTILINE(8, 0, 2, null),
    LITERAL(16, 0, 2, null),
    UNIX_LINES(1, 0, 2, null),
    COMMENTS(4, 0, 2, null),
    DOT_MATCHES_ALL(32, 0, 2, null),
    CANON_EQ(128, 0, 2, null);

    public static final /* synthetic */ iw0 e = kotlin.enums.a.a(a());
    private final int mask;
    private final int value;

    /* synthetic */ RegexOption(int i, int i2, int i3, xe0 xe0Var) {
        this(i, (i3 & 2) != 0 ? i : i2);
    }

    public static iw0 getEntries() {
        return e;
    }

    @Override // defpackage.w31
    public int getMask() {
        return this.mask;
    }

    @Override // defpackage.w31
    public int getValue() {
        return this.value;
    }

    RegexOption(int i, int i2) {
        this.value = i;
        this.mask = i2;
    }
}
