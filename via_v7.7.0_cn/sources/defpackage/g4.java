package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class g4 {
    public static final g4 a = new g4();

    public final String a() {
        return m42.a.a("[command.user,command.pass,command.form]");
    }

    public final String b() {
        return m42.a.b("passwordMessage", "null");
    }

    public final String c(String str) {
        str.getClass();
        return m42.a.b("(function(send,encode){return function(message){\n            if(window.__viaDocument)message.page=window.__viaDocument.id;\n            send(encode(message));\n        }})(window.via.send.bind(window.via," + dl3.a.o(str) + "),JSON.stringify)", "null");
    }
}
