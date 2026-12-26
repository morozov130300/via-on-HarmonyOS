package defpackage;

import com.tuyafeng.wormhole.WebDavException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sc0 {
    public final String a;
    public final List b;
    public final List c;
    public final List d;
    public boolean e;
    public final List f;
    public StringBuilder g;
    public String h;
    public boolean i;
    public boolean j;
    public Long k;
    public Long l;
    public Long m;
    public Long n;

    public sc0(String str, List list, List list2) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = new ArrayList();
        this.f = new ArrayList();
        this.i = true;
        this.j = true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a() {
        String str;
        List listG;
        List list = this.f;
        String str2 = (String) list.remove(lz.j(list));
        boolean z = false;
        switch (str2.hashCode()) {
            case -992722889:
                if (str2.equals("propstat") && this.j) {
                    Long l = this.m;
                    if (l != null) {
                        this.k = l;
                    }
                    Long l2 = this.n;
                    if (l2 != null) {
                        this.l = l2;
                    }
                }
                break;
            case -938418763:
                if (str2.equals("getlastmodified")) {
                    this.n = ro3.f(d());
                    break;
                }
                break;
            case -892481550:
                if (str2.equals("status")) {
                    Integer numK = r53.k(w53.K0(w53.O0(w53.D0(d(), ' ', "")).toString(), ' ', null, 2, null));
                    if (numK != null && new qh1(200, 299).n(numK.intValue())) {
                        z = true;
                    }
                    if (!ai1.a(tz.R(this.f), "response")) {
                        this.j = z;
                    } else {
                        this.i = z;
                    }
                    break;
                }
                break;
            case -340323263:
                if (str2.equals("response") && this.i && (str = this.h) != null) {
                    String str3 = str.length() > 0 ? str : null;
                    if (str3 != null && (listG = ro3.g(this.a, str3)) != null) {
                        List list2 = this.c;
                        if ((list2 == null || ai1.a(listG, list2)) && listG.size() >= this.b.size() && ai1.a(listG.subList(0, this.b.size()), this.b)) {
                            String strP = tz.P(tz.F(listG, this.b.size()), "/", null, null, 0, null, null, 62, null);
                            List list3 = this.d;
                            Long l3 = this.l;
                            long jLongValue = (l3 == null && (l3 = this.k) == null) ? 0L : l3.longValue();
                            Long l4 = this.k;
                            list3.add(new ho3(strP, jLongValue, (l4 == null && (l4 = this.l) == null) ? 0L : l4.longValue()));
                        }
                        break;
                    }
                }
                break;
            case 3211051:
                if (str2.equals("href")) {
                    this.h = d();
                    break;
                }
                break;
            case 1586485005:
                if (str2.equals("creationdate")) {
                    this.m = ro3.f(d());
                    break;
                }
                break;
        }
    }

    public final List b() throws WebDavException {
        if (this.e) {
            return this.d;
        }
        throw new WebDavException("Expected DAV multistatus", 0, 2, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c(String str, String str2) {
        boolean zA;
        str.getClass();
        str2.getClass();
        String str3 = (String) tz.S(this.f);
        boolean z = false;
        if (ai1.a(str, "DAV:")) {
            if (str3 != null) {
                switch (str3.hashCode()) {
                    case -992722889:
                        if (str3.equals("propstat") && (ai1.a(str2, "prop") || ai1.a(str2, "status"))) {
                            zA = true;
                        } else {
                            zA = false;
                        }
                        break;
                    case -340323263:
                        if (str3.equals("response") && (ai1.a(str2, "href") || ai1.a(str2, "propstat") || ai1.a(str2, "status"))) {
                            zA = true;
                        } else {
                            zA = false;
                        }
                        break;
                    case 3449699:
                        if (str3.equals("prop") && (ai1.a(str2, "creationdate") || ai1.a(str2, "getlastmodified"))) {
                            zA = true;
                        } else {
                            zA = false;
                        }
                        break;
                    case 655627883:
                        if (!str3.equals("multistatus")) {
                            zA = false;
                        } else {
                            zA = ai1.a(str2, "response");
                        }
                        break;
                    default:
                        zA = false;
                        break;
                }
            } else {
                zA = ai1.a(str2, "multistatus");
            }
            if (zA) {
                z = true;
            }
        }
        if (str3 == null) {
            this.e = z;
        }
        this.f.add(z ? str2 : "");
        if (z) {
            switch (str2.hashCode()) {
                case -992722889:
                    if (str2.equals("propstat")) {
                        this.m = null;
                        this.n = null;
                        this.j = true;
                        return;
                    }
                    return;
                case -938418763:
                    if (!str2.equals("getlastmodified")) {
                        return;
                    }
                    break;
                case -892481550:
                    if (!str2.equals("status")) {
                        return;
                    }
                    break;
                case -340323263:
                    if (str2.equals("response")) {
                        this.h = null;
                        this.k = null;
                        this.l = null;
                        this.i = true;
                        return;
                    }
                    return;
                case 3211051:
                    if (!str2.equals("href")) {
                        return;
                    }
                    break;
                case 1586485005:
                    if (!str2.equals("creationdate")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            this.g = new StringBuilder();
        }
    }

    public final String d() {
        String string = w53.M0(String.valueOf(this.g)).toString();
        this.g = null;
        return string;
    }

    public final void e(String str) {
        str.getClass();
        StringBuilder sb = this.g;
        if (sb != null) {
            sb.append(str);
        }
    }
}
