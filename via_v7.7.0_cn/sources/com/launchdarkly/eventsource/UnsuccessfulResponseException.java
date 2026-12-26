package com.launchdarkly.eventsource;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class UnsuccessfulResponseException extends Exception {
    private final int code;
    private final String response;

    public UnsuccessfulResponseException(int i, String str) {
        super("Unsuccessful response code received from stream: " + i + ", response: " + str);
        this.code = i;
        this.response = str;
    }

    public int getCode() {
        return this.code;
    }

    public String getResponse() {
        return this.response;
    }

    public UnsuccessfulResponseException(int i) {
        this(i, null);
    }
}
