package org.commonmark.ext.gfm.tables;

import defpackage.bb0;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class TableCell extends bb0 {
    public boolean f;
    public Alignment g;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum Alignment {
        LEFT,
        CENTER,
        RIGHT
    }

    public Alignment m() {
        return this.g;
    }

    public boolean n() {
        return this.f;
    }

    public void o(Alignment alignment) {
        this.g = alignment;
    }

    public void p(boolean z) {
        this.f = z;
    }
}
