package com.tuyafeng.wormhole;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class BookmarkSyncConflict extends Exception {
    private final String digest;
    private final a local;
    private final long modifiedMillis;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookmarkSyncConflict(long j, String str, a aVar, Exception exc) {
        super(exc.getMessage(), exc);
        str.getClass();
        aVar.getClass();
        exc.getClass();
        this.modifiedMillis = j;
        this.digest = str;
        this.local = aVar;
    }

    public final String getDigest$shared_release() {
        return this.digest;
    }

    public final a getLocal$shared_release() {
        return this.local;
    }

    public final long getModifiedMillis() {
        return this.modifiedMillis;
    }
}
