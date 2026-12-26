package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ld1 extends n {
    public static final Pattern[][] e = {new Pattern[]{null, null}, new Pattern[]{Pattern.compile("^<(?:script|pre|style)(?:\\s|>|$)", 2), Pattern.compile("</(?:script|pre|style)>", 2)}, new Pattern[]{Pattern.compile("^<!--"), Pattern.compile("-->")}, new Pattern[]{Pattern.compile("^<[?]"), Pattern.compile("\\?>")}, new Pattern[]{Pattern.compile("^<![A-Z]"), Pattern.compile(">")}, new Pattern[]{Pattern.compile("^<!\\[CDATA\\["), Pattern.compile("\\]\\]>")}, new Pattern[]{Pattern.compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|section|source|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2), null}, new Pattern[]{Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>])\\s*$", 2), null}};
    public final kd1 a;
    public final Pattern b;
    public boolean c;
    public ld d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b extends o {
        @Override // defpackage.sd
        public yd a(r22 r22Var, hr1 hr1Var) {
            int iD = r22Var.d();
            CharSequence charSequenceC = r22Var.c();
            if (r22Var.b() < 4 && charSequenceC.charAt(iD) == '<') {
                for (int i = 1; i <= 7; i++) {
                    if (i != 7 || !(hr1Var.a().g() instanceof n22)) {
                        Pattern pattern = ld1.e[i][0];
                        Pattern pattern2 = ld1.e[i][1];
                        if (pattern.matcher(charSequenceC.subSequence(iD, charSequenceC.length())).find()) {
                            return yd.d(new ld1(pattern2)).b(r22Var.getIndex());
                        }
                    }
                }
            }
            return yd.c();
        }
    }

    public ld1(Pattern pattern) {
        this.a = new kd1();
        this.c = false;
        this.d = new ld();
        this.b = pattern;
    }

    @Override // defpackage.rd
    public md b(r22 r22Var) {
        if (this.c) {
            return md.d();
        }
        return (r22Var.a() && this.b == null) ? md.d() : md.b(r22Var.getIndex());
    }

    @Override // defpackage.n, defpackage.rd
    public void c() {
        this.a.n(this.d.b());
        this.d = null;
    }

    @Override // defpackage.rd
    public kd g() {
        return this.a;
    }

    @Override // defpackage.n, defpackage.rd
    public void h(CharSequence charSequence) {
        this.d.a(charSequence);
        Pattern pattern = this.b;
        if (pattern == null || !pattern.matcher(charSequence).find()) {
            return;
        }
        this.c = true;
    }
}
