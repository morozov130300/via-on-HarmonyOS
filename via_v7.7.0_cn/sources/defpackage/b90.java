package defpackage;

import android.util.Base64;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class b90 {
    public static final ac0 a = new xj1().j(o7.a).k(true).i();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        Object a(JsonReader jsonReader);
    }

    public static s80.d A(JsonReader jsonReader) throws IOException {
        s80.d.a aVarA = s80.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("files")) {
                aVarA.b(l(jsonReader, new a() { // from class: x80
                    @Override // b90.a
                    public final Object a(JsonReader jsonReader2) {
                        return b90.z(jsonReader2);
                    }
                }));
            } else if (strNextName.equals("orgId")) {
                aVarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public static s80.e.AbstractC0065e B(JsonReader jsonReader) throws IOException {
        s80.e.AbstractC0065e.a aVarA = s80.e.AbstractC0065e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildVersion":
                    aVarA.b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    aVarA.c(jsonReader.nextBoolean());
                    break;
                case "version":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "platform":
                    aVarA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public static s80 C(JsonReader jsonReader) throws IOException {
        s80.b bVarB = s80.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    bVarB.g(A(jsonReader));
                    break;
                case "sdkVersion":
                    bVarB.i(jsonReader.nextString());
                    break;
                case "appExitInfo":
                    bVarB.b(k(jsonReader));
                    break;
                case "buildVersion":
                    bVarB.c(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    bVarB.e(jsonReader.nextString());
                    break;
                case "installationUuid":
                    bVarB.f(jsonReader.nextString());
                    break;
                case "platform":
                    bVarB.h(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    bVarB.d(jsonReader.nextString());
                    break;
                case "session":
                    bVarB.j(D(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarB.a();
    }

    public static s80.e D(JsonReader jsonReader) throws IOException {
        s80.e.b bVarA = s80.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "startedAt":
                    bVarA.l(jsonReader.nextLong());
                    break;
                case "identifier":
                    bVarA.j(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    bVarA.e(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    bVarA.d(o(jsonReader));
                    break;
                case "events":
                    bVarA.f(l(jsonReader, new a() { // from class: w80
                        @Override // b90.a
                        public final Object a(JsonReader jsonReader2) {
                            return b90.p(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    bVarA.k(B(jsonReader));
                    break;
                case "app":
                    bVarA.b(j(jsonReader));
                    break;
                case "user":
                    bVarA.m(E(jsonReader));
                    break;
                case "generator":
                    bVarA.g(jsonReader.nextString());
                    break;
                case "crashed":
                    bVarA.c(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    bVarA.h(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    public static s80.e.f E(JsonReader jsonReader) throws IOException {
        s80.e.f.a aVarA = s80.e.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("identifier")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public static s80.e.a j(JsonReader jsonReader) throws IOException {
        s80.e.a.AbstractC0052a abstractC0052aA = s80.e.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "identifier":
                    abstractC0052aA.e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0052aA.b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0052aA.c(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0052aA.g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0052aA.f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0052aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0052aA.a();
    }

    public static s80.a k(JsonReader jsonReader) throws IOException {
        s80.a.b bVarA = s80.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    bVarA.b(l(jsonReader, new a() { // from class: u80
                        @Override // b90.a
                        public final Object a(JsonReader jsonReader2) {
                            return b90.m(jsonReader2);
                        }
                    }));
                    break;
                case "pid":
                    bVarA.d(jsonReader.nextInt());
                    break;
                case "pss":
                    bVarA.f(jsonReader.nextLong());
                    break;
                case "rss":
                    bVarA.h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    bVarA.i(jsonReader.nextLong());
                    break;
                case "processName":
                    bVarA.e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    bVarA.g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    bVarA.j(jsonReader.nextString());
                    break;
                case "importance":
                    bVarA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    public static jg1 l(JsonReader jsonReader, a aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.a(jsonReader));
        }
        jsonReader.endArray();
        return jg1.c(arrayList);
    }

    public static s80.a.AbstractC0050a m(JsonReader jsonReader) throws IOException {
        s80.a.AbstractC0050a.AbstractC0051a abstractC0051aA = s80.a.AbstractC0050a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "libraryName":
                    abstractC0051aA.d(jsonReader.nextString());
                    break;
                case "arch":
                    abstractC0051aA.b(jsonReader.nextString());
                    break;
                case "buildId":
                    abstractC0051aA.c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0051aA.a();
    }

    public static s80.c n(JsonReader jsonReader) throws IOException {
        s80.c.a aVarA = s80.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                aVarA.b(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                aVarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public static s80.e.c o(JsonReader jsonReader) throws IOException {
        s80.e.c.a aVarA = s80.e.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "simulator":
                    aVarA.i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "ram":
                    aVarA.h(jsonReader.nextLong());
                    break;
                case "arch":
                    aVarA.b(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "cores":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "model":
                    aVarA.f(jsonReader.nextString());
                    break;
                case "state":
                    aVarA.j(jsonReader.nextInt());
                    break;
                case "modelClass":
                    aVarA.g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public static s80.e.d p(JsonReader jsonReader) throws IOException {
        s80.e.d.b bVarA = s80.e.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    bVarA.c(s(jsonReader));
                    break;
                case "app":
                    bVarA.b(q(jsonReader));
                    break;
                case "log":
                    bVarA.d(w(jsonReader));
                    break;
                case "type":
                    bVarA.f(jsonReader.nextString());
                    break;
                case "timestamp":
                    bVarA.e(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    public static s80.e.d.a q(JsonReader jsonReader) throws IOException {
        s80.e.d.a.AbstractC0053a abstractC0053aA = s80.e.d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "background":
                    abstractC0053aA.b(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0053aA.d(t(jsonReader));
                    break;
                case "internalKeys":
                    abstractC0053aA.e(l(jsonReader, new a() { // from class: v80
                        @Override // b90.a
                        public final Object a(JsonReader jsonReader2) {
                            return b90.n(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC0053aA.c(l(jsonReader, new a() { // from class: v80
                        @Override // b90.a
                        public final Object a(JsonReader jsonReader2) {
                            return b90.n(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC0053aA.f(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0053aA.a();
    }

    public static s80.e.d.a.b.AbstractC0054a r(JsonReader jsonReader) throws IOException {
        s80.e.d.a.b.AbstractC0054a.AbstractC0055a abstractC0055aA = s80.e.d.a.b.AbstractC0054a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    abstractC0055aA.c(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0055aA.d(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0055aA.f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0055aA.b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0055aA.a();
    }

    public static s80.e.d.c s(JsonReader jsonReader) throws IOException {
        s80.e.d.c.a aVarA = s80.e.d.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "batteryLevel":
                    aVarA.b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "orientation":
                    aVarA.e(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    aVarA.g(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    aVarA.f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public static s80.e.d.a.b t(JsonReader jsonReader) throws IOException {
        s80.e.d.a.b.AbstractC0056b abstractC0056bA = s80.e.d.a.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC0056bA.b(k(jsonReader));
                    break;
                case "threads":
                    abstractC0056bA.f(l(jsonReader, new a() { // from class: y80
                        @Override // b90.a
                        public final Object a(JsonReader jsonReader2) {
                            return b90.y(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC0056bA.e(x(jsonReader));
                    break;
                case "binaries":
                    abstractC0056bA.c(l(jsonReader, new a() { // from class: z80
                        @Override // b90.a
                        public final Object a(JsonReader jsonReader2) {
                            return b90.r(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC0056bA.d(u(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0056bA.a();
    }

    public static s80.e.d.a.b.c u(JsonReader jsonReader) throws IOException {
        s80.e.d.a.b.c.AbstractC0057a abstractC0057aA = s80.e.d.a.b.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0057aA.c(l(jsonReader, new a90()));
                    break;
                case "reason":
                    abstractC0057aA.e(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0057aA.f(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0057aA.b(u(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0057aA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0057aA.a();
    }

    public static s80.e.d.a.b.AbstractC0060e.AbstractC0062b v(JsonReader jsonReader) throws IOException {
        s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a abstractC0063aA = s80.e.d.a.b.AbstractC0060e.AbstractC0062b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    abstractC0063aA.d(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0063aA.f(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0063aA.e(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0063aA.b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0063aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0063aA.a();
    }

    public static s80.e.d.AbstractC0064d w(JsonReader jsonReader) throws IOException {
        s80.e.d.AbstractC0064d.a aVarA = s80.e.d.AbstractC0064d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("content")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public static s80.e.d.a.b.AbstractC0058d x(JsonReader jsonReader) throws IOException {
        s80.e.d.a.b.AbstractC0058d.AbstractC0059a abstractC0059aA = s80.e.d.a.b.AbstractC0058d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "address":
                    abstractC0059aA.b(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0059aA.c(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0059aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0059aA.a();
    }

    public static s80.e.d.a.b.AbstractC0060e y(JsonReader jsonReader) throws IOException {
        s80.e.d.a.b.AbstractC0060e.AbstractC0061a abstractC0061aA = s80.e.d.a.b.AbstractC0060e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0061aA.b(l(jsonReader, new a90()));
                    break;
                case "name":
                    abstractC0061aA.d(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0061aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0061aA.a();
    }

    public static s80.d.b z(JsonReader jsonReader) throws IOException {
        s80.d.b.a aVarA = s80.d.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("filename")) {
                aVarA.c(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                aVarA.b(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public s80 F(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                s80 s80VarC = C(jsonReader);
                jsonReader.close();
                return s80VarC;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public String G(s80 s80Var) {
        return a.b(s80Var);
    }

    public s80.e.d h(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                s80.e.d dVarP = p(jsonReader);
                jsonReader.close();
                return dVarP;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public String i(s80.e.d dVar) {
        return a.b(dVar);
    }
}
