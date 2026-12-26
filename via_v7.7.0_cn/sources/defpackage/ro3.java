package defpackage;

import com.tuyafeng.wormhole.WebDavException;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.ProtocolException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.xml.parsers.SAXParserFactory;
import okio.ByteString;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ro3 {
    public static final a a = new a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List initialValue() {
            List listE = zn3.e();
            ArrayList arrayList = new ArrayList(mz.o(listE, 10));
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat((String) it.next(), Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                simpleDateFormat.setLenient(false);
                arrayList.add(simpleDateFormat);
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends DefaultHandler2 {
        public final /* synthetic */ sc0 a;

        public b(sc0 sc0Var) {
            this.a = sc0Var;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i, int i2) {
            cArr.getClass();
            this.a.e(new String(cArr, i, i2));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            this.a.a();
        }

        @Override // org.xml.sax.ext.DefaultHandler2, org.xml.sax.ext.LexicalHandler
        public void startDTD(String str, String str2, String str3) throws SAXException {
            throw new SAXException("Unexpected DTD");
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            attributes.getClass();
            this.a.c(str, str2);
        }
    }

    public static final Long f(String str) {
        char cCharAt;
        str.getClass();
        Character chV0 = a63.V0(str, 10);
        if (chV0 != null && chV0.charValue() == 'T') {
            if (w53.O(str, 'Z', false, 2, null)) {
                str = a63.T0(str, 1) + "+0000";
            }
            int length = str.length() - 6;
            if (length > 0 && w53.K("+-", str.charAt(length), false, 2, null) && str.charAt(str.length() - 3) == ':') {
                str = w53.q0(str, str.length() - 3, str.length() - 2).toString();
            }
            Character chV1 = a63.V0(str, 19);
            if (chV1 != null && chV1.charValue() == '.') {
                int i = 20;
                while (i < str.length() && '0' <= (cCharAt = str.charAt(i)) && cCharAt < ':') {
                    i++;
                }
                if (i == 20) {
                    return null;
                }
                str = w53.t0(str, 20, i, w53.i0(a63.Y0(str.substring(20, i), 3), 3, '0')).toString();
            }
        }
        Object obj = a.get();
        obj.getClass();
        for (SimpleDateFormat simpleDateFormat : (List) obj) {
            ParsePosition parsePosition = new ParsePosition(0);
            Date date = simpleDateFormat.parse(str, parsePosition);
            if (date != null && parsePosition.getIndex() == str.length()) {
                return Long.valueOf(date.getTime());
            }
        }
        return null;
    }

    public static final List g(String str, String str2) {
        te1 te1VarB;
        str.getClass();
        str2.getClass();
        te1 te1VarQ = te1.q(str);
        if (te1VarQ == null || (te1VarB = te1VarQ.B(str2)) == null) {
            return null;
        }
        return te1VarB.r();
    }

    public static final String h(String str, String str2) throws WebDavException {
        str.getClass();
        str2.getClass();
        te1 te1VarK = k(str);
        te1.a aVarO = te1VarK.o();
        StringBuilder sb = new StringBuilder();
        String strG = te1VarK.g();
        strG.getClass();
        sb.append(w53.r0(strG, "/"));
        sb.append('/');
        sb.append(str2);
        String string = aVarO.e(sb.toString()).b().toString();
        string.getClass();
        return string;
    }

    public static final void i(oh2 oh2Var, File file) throws IOException {
        ph2 ph2VarA = oh2Var.a();
        ph2VarA.getClass();
        File fileCreateTempFile = File.createTempFile("dav", ".tmp", file.getParentFile());
        try {
            try {
                fileCreateTempFile.getClass();
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    InputStream inputStreamA = ph2VarA.a();
                    inputStreamA.getClass();
                    rv.b(inputStreamA, fileOutputStream, 0, 2, null);
                    vy.a(fileOutputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vy.a(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (ProtocolException e) {
                long jE = ph2VarA.e();
                if (ai1.a(e.getMessage(), "unexpected end of stream")) {
                    Throwable[] suppressed = e.getSuppressed();
                    suppressed.getClass();
                    if ((suppressed.length == 0) && zn3.a(oh2Var.d(), oh2Var.f("Content-Encoding"), jE, fileCreateTempFile.length())) {
                        m(fileCreateTempFile, jE, e);
                    }
                }
                throw e;
            }
            if (!fileCreateTempFile.renameTo(file)) {
                throw new IOException("Cannot replace download");
            }
            fileCreateTempFile.delete();
        } catch (Throwable th3) {
            fileCreateTempFile.delete();
            throw th3;
        }
    }

    public static final boolean j(te1 te1Var, te1 te1Var2) {
        return ai1.a(te1Var.C(), te1Var2.C()) && ai1.a(te1Var.l(), te1Var2.l()) && te1Var.y() == te1Var2.y();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    public static final te1 k(String str) throws WebDavException {
        te1 te1VarQ = te1.q(str);
        xe0 xe0Var = null;
        if (te1VarQ != null) {
            String strJ = te1VarQ.j();
            strJ.getClass();
            if (strJ.length() == 0) {
                String strF = te1VarQ.f();
                strF.getClass();
                if (strF.length() != 0) {
                    te1VarQ = null;
                }
            } else {
                te1VarQ = null;
            }
            if (te1VarQ != null) {
                return te1VarQ;
            }
        }
        throw new WebDavException("Invalid WebDAV base URL", 0, 2, xe0Var);
    }

    public static final void l(byte[] bArr, sc0 sc0Var) throws WebDavException {
        String str;
        bArr.getClass();
        sc0Var.getClass();
        b bVar = new b(sc0Var);
        xe0 xe0Var = null;
        int i = 0;
        int i2 = 2;
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setNamespaceAware(true);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", bVar);
            xMLReader.setContentHandler(bVar);
            xMLReader.setErrorHandler(bVar);
            InputSource inputSource = new InputSource(new ByteArrayInputStream(bArr));
            if (bArr.length >= 2) {
                int i3 = (bArr[1] & 255) | ((bArr[0] & 255) << 8);
                if (i3 == 60) {
                    str = "UTF-16BE";
                } else if (i3 != 15360) {
                    str = (i3 == 65279 || i3 == 65534) ? "UTF-16" : null;
                } else {
                    str = "UTF-16LE";
                }
                inputSource.setEncoding(str);
            }
            xMLReader.parse(inputSource);
        } catch (WebDavException e) {
            throw e;
        } catch (Exception unused) {
            throw new WebDavException("Invalid WebDAV XML", i, i2, xe0Var);
        }
    }

    public static final void m(File file, long j, ProtocolException protocolException) throws IllegalAccessException, IOException, InvocationTargetException {
        ev evVarC = ry1.c(ry1.i(file));
        try {
            if (!evVarC.K(0L, ByteString.decodeHex("1f8b"))) {
                throw protocolException;
            }
            File fileCreateTempFile = File.createTempFile("dav", ".tmp", file.getParentFile());
            try {
                ev evVarC2 = ry1.c(new ua1(evVarC));
                try {
                    dv dvVarB = ry1.b(ry1.e(fileCreateTempFile));
                    try {
                        dvVarB.O(evVarC2, j);
                        vy.a(dvVarB, null);
                        if (!evVarC2.D()) {
                            throw protocolException;
                        }
                        uh3 uh3Var = uh3.a;
                        vy.a(evVarC2, null);
                        if (!fileCreateTempFile.renameTo(file)) {
                            throw new IOException("Cannot replace download");
                        }
                        fileCreateTempFile.delete();
                        vy.a(evVarC, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vy.a(dvVarB, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        vy.a(evVarC2, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                fileCreateTempFile.delete();
                throw th5;
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                vy.a(evVarC, th6);
                throw th7;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:88:0x0115 A[ORIG_RETURN, RETURN] */
    public static final String n(String str) {
        switch (str) {
            case "Not Acceptable":
                return str;
            case "Length Required":
                return str;
            case "Gateway Timeout":
                return str;
            case "Unprocessable Content":
                return str;
            case "Request Header Fields Too Large":
                return str;
            case "Moved Permanently":
                return str;
            case "Range Not Satisfiable":
                return str;
            case "Failed Dependency":
                return str;
            case "Temporary Redirect":
                return str;
            case "Conflict":
                return str;
            case "Precondition Failed":
                return str;
            case "Internal Server Error":
                return str;
            case "Gone":
                return str;
            case "Not Modified":
                return str;
            case "Found":
                return str;
            case "Unprocessable Entity":
                return str;
            case "Precondition Required":
                return str;
            case "Permanent Redirect":
                return str;
            case "Not Implemented":
                return str;
            case "See Other":
                return str;
            case "Bad Gateway":
                return str;
            case "Unsupported Media Type":
                return str;
            case "Upgrade Required":
                return str;
            case "URI Too Long":
                return str;
            case "HTTP Version Not Supported":
                return str;
            case "Loop Detected":
                return str;
            case "Request Timeout":
                return str;
            case "Bad Request":
                return str;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036 A[RETURN] */
    public static final String o(String str) {
        if (str == null) {
            return "";
        }
        switch (str) {
            case "unexpected end of stream":
            case "Cannot replace download":
            case "stream was reset":
            case "Required SETTINGS preface not received":
            case "Too many follow-up requests":
                return str;
            default:
                return "";
        }
    }
}
