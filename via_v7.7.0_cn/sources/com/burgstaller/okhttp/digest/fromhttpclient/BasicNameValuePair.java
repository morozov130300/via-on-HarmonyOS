package com.burgstaller.okhttp.digest.fromhttpclient;

import defpackage.pk1;
import defpackage.py1;
import defpackage.yt1;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class BasicNameValuePair implements yt1, Cloneable, Serializable {
    private static final long serialVersionUID = -6437800749411518984L;
    private final String name;
    private final String value;

    public BasicNameValuePair(String str, String str2) {
        if (str == null) {
            py1.a("Name may not be null");
            throw null;
        }
        this.name = str;
        this.value = str2;
    }

    public Object clone() {
        return super.clone();
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt1)) {
            return false;
        }
        BasicNameValuePair basicNameValuePair = (BasicNameValuePair) obj;
        return (this.name.equals(basicNameValuePair.name) && this.value == basicNameValuePair.value) || ((str = this.value) != null && str.equals(basicNameValuePair.value));
    }

    @Override // defpackage.yt1
    public String getName() {
        return this.name;
    }

    @Override // defpackage.yt1
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return pk1.d(pk1.d(17, this.name), this.value);
    }

    public String toString() {
        String str = this.value;
        String str2 = this.name;
        if (str == null) {
            return str2;
        }
        StringBuilder sb = new StringBuilder(str2.length() + 1 + this.value.length());
        sb.append(this.name);
        sb.append("=");
        sb.append(this.value);
        return sb.toString();
    }
}
