package kotlin.text;

import defpackage.fv2;
import defpackage.gr1;
import defpackage.hg2;
import defpackage.hv2;
import defpackage.ir1;
import defpackage.iv2;
import defpackage.kz;
import defpackage.lv2;
import defpackage.m71;
import defpackage.qz;
import defpackage.t20;
import defpackage.tc2;
import defpackage.uh3;
import defpackage.w31;
import defpackage.w53;
import defpackage.w61;
import defpackage.xe0;
import defpackage.y61;
import defpackage.zc0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class Regex implements Serializable {
    public static final a Companion = new a(null);
    private Set<? extends RegexOption> _options;
    private final Pattern nativePattern;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements y61 {
        public final /* synthetic */ int c;

        public b(int i) {
            this.c = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.y61
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Enum r3) {
            w31 w31Var = (w31) r3;
            return Boolean.valueOf((this.c & w31Var.getMask()) == w31Var.getValue());
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$findAll$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements y61 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, gr1.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // defpackage.y61
        public final gr1 invoke(gr1 gr1Var) {
            gr1Var.getClass();
            return gr1Var.next();
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$splitToSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    @zc0(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", l = {279, 287, 291}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements m71 {
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $limit;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CharSequence charSequence, int i, t20 t20Var) {
            super(2, t20Var);
            this.$input = charSequence;
            this.$limit = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final t20 create(Object obj, t20 t20Var) {
            AnonymousClass1 anonymousClass1 = Regex.this.new AnonymousClass1(this.$input, this.$limit, t20Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.m71
        public final Object invoke(hv2 hv2Var, t20 t20Var) {
            return ((AnonymousClass1) create(hv2Var, t20Var)).invokeSuspend(uh3.a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0070 A[PHI: r1 r7 r11
  0x0070: PHI (r1v8 int) = (r1v7 int), (r1v11 int) binds: [B:19:0x006d, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]
  0x0070: PHI (r7v2 hv2) = (r7v1 hv2), (r7v4 hv2) binds: [B:19:0x006d, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]
  0x0070: PHI (r11v7 java.util.regex.Matcher) = (r11v6 java.util.regex.Matcher), (r11v13 java.util.regex.Matcher) binds: [B:19:0x006d, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:23:0x007a  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
        
            if (r7.a(r11, r10) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00aa, code lost:
        
            if (r11.a(r1, r10) == r0) goto L32;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006d -> B:21:0x0070). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                java.lang.Object r0 = defpackage.bi1.b()
                int r1 = r10.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L31
                if (r1 == r5) goto L2c
                if (r1 == r4) goto L1d
                if (r1 != r3) goto L17
                kotlin.b.b(r11)
                goto L9b
            L17:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.xu.a(r11)
                return r2
            L1d:
                int r1 = r10.I$0
                java.lang.Object r6 = r10.L$1
                java.util.regex.Matcher r6 = (java.util.regex.Matcher) r6
                java.lang.Object r7 = r10.L$0
                hv2 r7 = (defpackage.hv2) r7
                kotlin.b.b(r11)
                r11 = r6
                goto L70
            L2c:
                kotlin.b.b(r11)
                goto Lad
            L31:
                kotlin.b.b(r11)
                java.lang.Object r11 = r10.L$0
                hv2 r11 = (defpackage.hv2) r11
                kotlin.text.Regex r1 = kotlin.text.Regex.this
                java.util.regex.Pattern r1 = kotlin.text.Regex.access$getNativePattern$p(r1)
                java.lang.CharSequence r6 = r10.$input
                java.util.regex.Matcher r1 = r1.matcher(r6)
                int r6 = r10.$limit
                if (r6 == r5) goto L9e
                boolean r6 = r1.find()
                if (r6 != 0) goto L4f
                goto L9e
            L4f:
                r6 = 0
                r7 = r11
                r11 = r1
                r1 = 0
            L53:
                java.lang.CharSequence r8 = r10.$input
                int r9 = r11.start()
                java.lang.CharSequence r6 = r8.subSequence(r6, r9)
                java.lang.String r6 = r6.toString()
                r10.L$0 = r7
                r10.L$1 = r11
                r10.I$0 = r1
                r10.label = r4
                java.lang.Object r6 = r7.a(r6, r10)
                if (r6 != r0) goto L70
                goto Lac
            L70:
                int r6 = r11.end()
                int r1 = r1 + r5
                int r8 = r10.$limit
                int r8 = r8 - r5
                if (r1 == r8) goto L80
                boolean r8 = r11.find()
                if (r8 != 0) goto L53
            L80:
                java.lang.CharSequence r11 = r10.$input
                int r1 = r11.length()
                java.lang.CharSequence r11 = r11.subSequence(r6, r1)
                java.lang.String r11 = r11.toString()
                r10.L$0 = r2
                r10.L$1 = r2
                r10.label = r3
                java.lang.Object r11 = r7.a(r11, r10)
                if (r11 != r0) goto L9b
                goto Lac
            L9b:
                uh3 r11 = defpackage.uh3.a
                return r11
            L9e:
                java.lang.CharSequence r1 = r10.$input
                java.lang.String r1 = r1.toString()
                r10.label = r5
                java.lang.Object r11 = r11.a(r1, r10)
                if (r11 != r0) goto Lad
            Lac:
                return r0
            Lad:
                uh3 r11 = defpackage.uh3.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str, RegexOption regexOption) {
        str.getClass();
        regexOption.getClass();
        Pattern patternCompile = Pattern.compile(str, Companion.b(regexOption.getValue()));
        patternCompile.getClass();
        this(patternCompile);
    }

    public static gr1 a(Regex regex, CharSequence charSequence, int i) {
        return regex.find(charSequence, i);
    }

    public static /* synthetic */ gr1 find$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.find(charSequence, i);
    }

    public static /* synthetic */ fv2 findAll$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.findAll(charSequence, i);
    }

    public static /* synthetic */ List split$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.split(charSequence, i);
    }

    public static /* synthetic */ fv2 splitToSequence$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.splitToSequence(charSequence, i);
    }

    private final Object writeReplace() {
        String strPattern = this.nativePattern.pattern();
        strPattern.getClass();
        return new Serialized(strPattern, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(CharSequence charSequence) {
        charSequence.getClass();
        return this.nativePattern.matcher(charSequence).find();
    }

    public final gr1 find(CharSequence charSequence, int i) {
        charSequence.getClass();
        Matcher matcher = this.nativePattern.matcher(charSequence);
        matcher.getClass();
        return hg2.f(matcher, i, charSequence);
    }

    public final fv2 findAll(final CharSequence charSequence, final int i) {
        charSequence.getClass();
        if (i >= 0 && i <= charSequence.length()) {
            return lv2.g(new w61() { // from class: gg2
                @Override // defpackage.w61
                public final Object invoke() {
                    return Regex.a(this.c, charSequence, i);
                }
            }, AnonymousClass2.INSTANCE);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + i + ", input length: " + charSequence.length());
    }

    public final Set<RegexOption> getOptions() {
        Set set = this._options;
        if (set != null) {
            return set;
        }
        int iFlags = this.nativePattern.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(RegexOption.class);
        enumSetAllOf.getClass();
        qz.v(enumSetAllOf, new b(iFlags));
        Set<RegexOption> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        setUnmodifiableSet.getClass();
        this._options = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    public final String getPattern() {
        String strPattern = this.nativePattern.pattern();
        strPattern.getClass();
        return strPattern;
    }

    public final gr1 matchAt(CharSequence charSequence, int i) {
        charSequence.getClass();
        Matcher matcherRegion = this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length());
        if (matcherRegion.lookingAt()) {
            return new ir1(matcherRegion, charSequence);
        }
        return null;
    }

    public final gr1 matchEntire(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.nativePattern.matcher(charSequence);
        matcher.getClass();
        return hg2.g(matcher, charSequence);
    }

    public final boolean matches(CharSequence charSequence) {
        charSequence.getClass();
        return this.nativePattern.matcher(charSequence).matches();
    }

    public final boolean matchesAt(CharSequence charSequence, int i) {
        charSequence.getClass();
        return this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length()).lookingAt();
    }

    public final String replace(CharSequence charSequence, y61 y61Var) {
        charSequence.getClass();
        y61Var.getClass();
        int iIntValue = 0;
        gr1 gr1VarFind$default = find$default(this, charSequence, 0, 2, null);
        if (gr1VarFind$default == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, iIntValue, gr1VarFind$default.b().p().intValue());
            sb.append((CharSequence) y61Var.invoke(gr1VarFind$default));
            iIntValue = gr1VarFind$default.b().o().intValue() + 1;
            gr1VarFind$default = gr1VarFind$default.next();
            if (iIntValue >= length) {
                break;
            }
        } while (gr1VarFind$default != null);
        if (iIntValue < length) {
            sb.append(charSequence, iIntValue, length);
        }
        return sb.toString();
    }

    public final String replaceFirst(CharSequence charSequence, String str) {
        charSequence.getClass();
        str.getClass();
        String strReplaceFirst = this.nativePattern.matcher(charSequence).replaceFirst(str);
        strReplaceFirst.getClass();
        return strReplaceFirst;
    }

    public final List<String> split(CharSequence charSequence, int i) {
        charSequence.getClass();
        w53.u0(i);
        Matcher matcher = this.nativePattern.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return kz.e(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? tc2.b(i, 10) : 10);
        int i2 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final fv2 splitToSequence(CharSequence charSequence, int i) {
        charSequence.getClass();
        w53.u0(i);
        return iv2.b(new AnonymousClass1(charSequence, i, null));
    }

    public final Pattern toPattern() {
        return this.nativePattern;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class Serialized implements Serializable {
        public static final a Companion = new a(null);
        private static final long serialVersionUID = 0;
        private final int flags;
        private final String pattern;

        public Serialized(String str, int i) {
            str.getClass();
            this.pattern = str;
            this.flags = i;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.pattern, this.flags);
            patternCompile.getClass();
            return new Regex(patternCompile);
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getPattern() {
            return this.pattern;
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class a {
            public /* synthetic */ a(xe0 xe0Var) {
                this();
            }

            public a() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final int b(int i) {
            return (i & 2) != 0 ? i | 64 : i;
        }

        public a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this(patternCompile);
    }

    public Regex(Pattern pattern) {
        pattern.getClass();
        this.nativePattern = pattern;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str, Set<? extends RegexOption> set) {
        str.getClass();
        set.getClass();
        Pattern patternCompile = Pattern.compile(str, Companion.b(hg2.j(set)));
        patternCompile.getClass();
        this(patternCompile);
    }

    public final String replace(CharSequence charSequence, String str) {
        charSequence.getClass();
        str.getClass();
        String strReplaceAll = this.nativePattern.matcher(charSequence).replaceAll(str);
        strReplaceAll.getClass();
        return strReplaceAll;
    }
}
