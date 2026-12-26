package com.tuyafeng.wormhole;

import defpackage.iw0;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public enum SyncData {
    BOOKMARKS("bookmarks.html"),
    FAVORITES("favorites.txt"),
    SETTINGS("settings.txt");

    public static final /* synthetic */ iw0 e = kotlin.enums.a.a(a());
    private final String fileName;

    SyncData(String str) {
        this.fileName = str;
    }

    public static iw0 getEntries() {
        return e;
    }

    public final String getFileName() {
        return this.fileName;
    }
}
