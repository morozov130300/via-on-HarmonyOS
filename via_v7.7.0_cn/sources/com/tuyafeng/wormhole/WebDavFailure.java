package com.tuyafeng.wormhole;

import defpackage.iw0;
import defpackage.xe0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'METHOD_NOT_ALLOWED' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class WebDavFailure {
    public static final WebDavFailure EOF;
    public static final WebDavFailure LOCKED;
    public static final WebDavFailure METHOD_NOT_ALLOWED;
    public static final WebDavFailure NO_SPACE;
    public static final WebDavFailure SOCKET;
    public static final WebDavFailure TIMEOUT;
    public static final /* synthetic */ WebDavFailure[] c;
    public static final /* synthetic */ iw0 e;
    private final boolean fatal;
    public static final WebDavFailure UNAUTHORIZED = new WebDavFailure("UNAUTHORIZED", 0, true);
    public static final WebDavFailure FORBIDDEN = new WebDavFailure("FORBIDDEN", 1, false, 1, null);
    public static final WebDavFailure NOT_FOUND = new WebDavFailure("NOT_FOUND", 2, false, 1, null);
    public static final WebDavFailure PROXY_AUTH = new WebDavFailure("PROXY_AUTH", 4, true);
    public static final WebDavFailure TOO_LARGE = new WebDavFailure("TOO_LARGE", 5, false, 1, null);
    public static final WebDavFailure RATE_LIMITED = new WebDavFailure("RATE_LIMITED", 7, true);
    public static final WebDavFailure UNAVAILABLE = new WebDavFailure("UNAVAILABLE", 8, true);
    public static final WebDavFailure CERTIFICATE = new WebDavFailure("CERTIFICATE", 10, true);
    public static final WebDavFailure TLS = new WebDavFailure("TLS", 11, true);
    public static final WebDavFailure UNKNOWN_HOST = new WebDavFailure("UNKNOWN_HOST", 12, true);
    public static final WebDavFailure CONNECTION = new WebDavFailure("CONNECTION", 13, true);
    public static final WebDavFailure NO_ROUTE = new WebDavFailure("NO_ROUTE", 14, true);
    public static final WebDavFailure REQUEST = new WebDavFailure("REQUEST", 18, false, 1, null);
    public static final WebDavFailure SYNC = new WebDavFailure("SYNC", 19, false, 1, null);

    static {
        xe0 xe0Var = null;
        METHOD_NOT_ALLOWED = new WebDavFailure("METHOD_NOT_ALLOWED", 3, false, 1, xe0Var);
        xe0 xe0Var2 = null;
        LOCKED = new WebDavFailure("LOCKED", 6, false, 1, xe0Var2);
        int i = 1;
        xe0 xe0Var3 = null;
        boolean z = false;
        NO_SPACE = new WebDavFailure("NO_SPACE", 9, z, i, xe0Var3);
        TIMEOUT = new WebDavFailure("TIMEOUT", 15, z, i, xe0Var3);
        SOCKET = new WebDavFailure("SOCKET", 16, false, 1, xe0Var2);
        EOF = new WebDavFailure("EOF", 17, false, 1, xe0Var);
        WebDavFailure[] webDavFailureArrA = a();
        c = webDavFailureArrA;
        e = kotlin.enums.a.a(webDavFailureArrA);
    }

    public /* synthetic */ WebDavFailure(String str, int i, boolean z, int i2, xe0 xe0Var) {
        this(str, i, (i2 & 1) != 0 ? false : z);
    }

    public static final /* synthetic */ WebDavFailure[] a() {
        return new WebDavFailure[]{UNAUTHORIZED, FORBIDDEN, NOT_FOUND, METHOD_NOT_ALLOWED, PROXY_AUTH, TOO_LARGE, LOCKED, RATE_LIMITED, UNAVAILABLE, NO_SPACE, CERTIFICATE, TLS, UNKNOWN_HOST, CONNECTION, NO_ROUTE, TIMEOUT, SOCKET, EOF, REQUEST, SYNC};
    }

    public static iw0 getEntries() {
        return e;
    }

    public static WebDavFailure valueOf(String str) {
        return (WebDavFailure) Enum.valueOf(WebDavFailure.class, str);
    }

    public static WebDavFailure[] values() {
        return (WebDavFailure[]) c.clone();
    }

    public final boolean getFatal() {
        return this.fatal;
    }

    public WebDavFailure(String str, int i, boolean z) {
        super(str, i);
        this.fatal = z;
    }
}
