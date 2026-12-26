package defpackage;

import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hg2 {
    public static final gr1 f(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new ir1(matcher, charSequence);
        }
        return null;
    }

    public static final gr1 g(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new ir1(matcher, charSequence);
        }
        return null;
    }

    public static final qh1 h(MatchResult matchResult) {
        return tc2.e(matchResult.start(), matchResult.end());
    }

    public static final qh1 i(MatchResult matchResult, int i) {
        return tc2.e(matchResult.start(i), matchResult.end(i));
    }

    public static final int j(Iterable iterable) {
        Iterator it = iterable.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= ((w31) it.next()).getValue();
        }
        return value;
    }
}
