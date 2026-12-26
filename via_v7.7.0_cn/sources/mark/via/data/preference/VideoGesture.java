package mark.via.data.preference;

import defpackage.dc2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public enum VideoGesture {
    SEEK(1, dc2.Tf),
    HOLD(2, dc2.Vf),
    VOLUME(4, dc2.Wf),
    BRIGHTNESS(8, dc2.Sf);

    public final int flag;
    public final int label;

    VideoGesture(int i, int i2) {
        this.flag = i;
        this.label = i2;
    }
}
