package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class g50 implements js1 {
    public String a;
    public CharSequence b;

    public g50(String str, CharSequence charSequence) {
        this.a = str;
        this.b = charSequence;
    }

    @Override // defpackage.js1
    public CharSequence a() {
        return this.b;
    }

    public void b(CharSequence charSequence) {
        this.b = charSequence;
    }

    @Override // defpackage.js1
    public String getId() {
        return this.a;
    }
}
