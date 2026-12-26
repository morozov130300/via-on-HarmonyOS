package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class CurrentParsingState {
    public int a = 0;
    public State b = State.NUMERIC;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    public int a() {
        return this.a;
    }

    public void b(int i) {
        this.a += i;
    }

    public boolean c() {
        return this.b == State.ALPHA;
    }

    public boolean d() {
        return this.b == State.ISO_IEC_646;
    }

    public void e() {
        this.b = State.ALPHA;
    }

    public void f() {
        this.b = State.ISO_IEC_646;
    }

    public void g() {
        this.b = State.NUMERIC;
    }

    public void h(int i) {
        this.a = i;
    }
}
