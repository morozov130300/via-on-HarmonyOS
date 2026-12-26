package com.tuyafeng.wormhole;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class BookmarkLocked extends IllegalStateException {
    private final boolean unknownAge;

    public BookmarkLocked(boolean z) {
        super(z ? "Cannot determine the age of bookmarks.html.lock. Remove it only after confirming no device is syncing." : "Remote bookmarks are locked");
        this.unknownAge = z;
    }

    public final boolean getUnknownAge() {
        return this.unknownAge;
    }
}
