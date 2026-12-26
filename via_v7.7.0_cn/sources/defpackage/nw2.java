package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nw2 implements xa {
    public final Context a;
    public final r82 b;
    public final lk c;
    public final ae d;
    public final tl2 e;
    public final o03 f;

    public nw2(Context context, r82 r82Var, lk lkVar, ae aeVar, tl2 tl2Var, o03 o03Var) {
        this.a = context;
        this.b = r82Var;
        this.c = lkVar;
        this.d = aeVar;
        this.e = tl2Var;
        this.f = o03Var;
    }

    @Override // defpackage.xa
    public List a(ya yaVar) {
        File fileA = yaVar.a("settings.txt");
        if (fileA == null) {
            return Collections.EMPTY_LIST;
        }
        List arrayList = new ArrayList();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileA), j20.a));
            try {
                arrayList.add(new ra(fileA));
                e(bufferedWriter);
                c(bufferedWriter, arrayList, yaVar.c());
                g(bufferedWriter);
                h(bufferedWriter);
                f(bufferedWriter, arrayList, yaVar);
                d(bufferedWriter, arrayList, yaVar.c());
                bufferedWriter.flush();
                bufferedWriter.close();
                return arrayList;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            he3.j(e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.xa
    public void b(ya yaVar, int i) {
        File fileA = yaVar.a("settings.txt");
        if (fileA == null || !fileA.isFile()) {
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(fileA);
            try {
                l(fileInputStream, yaVar);
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            he3.j(e);
        }
    }

    public final void c(Writer writer, List list, boolean z) throws IOException {
        int iIndexOf;
        int iIndexOf2;
        try {
            JSONObject jSONObjectR0 = this.b.r0();
            r82 r82Var = this.b;
            if (z) {
                if (r82Var.I1() == 1) {
                    jSONObjectR0.remove("logochioce");
                    jSONObjectR0.remove("taghome");
                }
                r(writer, "settings", jSONObjectR0);
                return;
            }
            String strD = r82Var.d();
            if (strD != null) {
                File file = new File(strD);
                if (file.isFile()) {
                    jSONObjectR0.put("backgroundPath", file.getName());
                    list.add(new ra(file));
                }
            }
            String strW = this.b.W();
            if (this.b.I1() == 1 && strW != null && (iIndexOf2 = strW.indexOf(34, (iIndexOf = strW.indexOf("file://")))) > iIndexOf && iIndexOf > 0) {
                File file2 = new File(strW.substring(iIndexOf + 7, iIndexOf2));
                if (file2.isFile()) {
                    jSONObjectR0.put("logoPath", file2.getName());
                    list.add(new ra(file2));
                }
            }
            r(writer, "settings", jSONObjectR0);
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }

    public final void d(BufferedWriter bufferedWriter, List list, boolean z) throws IOException {
        for (c21 c21Var : this.d.g()) {
            if (!TextUtils.isEmpty(c21Var.g())) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", c21Var.g());
                    if (!TextUtils.isEmpty(c21Var.f())) {
                        jSONObject.put("title", c21Var.f());
                    }
                    if (c21Var.h()) {
                        jSONObject.put("enabled", true);
                    }
                    File file = TextUtils.isEmpty(c21Var.c()) ? null : new File(c21Var.c());
                    if (!z && file != null && file.isFile() && file.length() > 0) {
                        String str = "filters-" + i(c21Var.f()) + yv0.f(c21Var.g()) + ".txt";
                        jSONObject.put("path", str);
                        list.add(new ra(file, str));
                        jSONObject.put("size", c21Var.e());
                        jSONObject.put("lastUpdated", c21Var.d());
                    }
                    r(bufferedWriter, "filters", jSONObject);
                } catch (JSONException e) {
                    throw new IOException(e);
                }
            }
        }
        if (z) {
            return;
        }
        File file2 = new File(this.d.e());
        if (file2.exists()) {
            list.add(new ra(file2, "filters-custom.txt"));
        }
    }

    public final void e(Writer writer) throws IOException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dataVersion", 1);
            jSONObject.put("appVersion", 20261222);
            r(writer, "meta", jSONObject);
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }

    public final void f(Writer writer, List list, ya yaVar) throws Throwable {
        List<tq2> listP = this.e.p();
        Collections.reverse(listP);
        for (tq2 tq2Var : listP) {
            String strA = this.e.A(tq2Var.e());
            if (strA != null && !strA.isEmpty()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("scriptId", strA);
                    if (!TextUtils.isEmpty(tq2Var.b())) {
                        jSONObject.put("url", tq2Var.b());
                    }
                    if (!TextUtils.isEmpty(tq2Var.g())) {
                        jSONObject.put("name", tq2Var.g());
                    }
                    if (tq2Var.j()) {
                        jSONObject.put("enabled", true);
                    }
                    ir2 ir2VarO = this.e.o(tq2Var.e());
                    if (ir2VarO != null) {
                        jSONObject.put("userOverrides", ir2.l(ir2VarO));
                    }
                    File fileA = yaVar.a("script-" + i(tq2Var.g()) + tq2Var.e() + ".txt");
                    if (fileA == null) {
                        if (yaVar.c() && TextUtils.isEmpty(tq2Var.b())) {
                            String strE = this.e.e(tq2Var.e());
                            if (!TextUtils.isEmpty(strE)) {
                                jSONObject.put("code", va1.a(strE));
                                jSONObject.put("lastUpdated", tq2Var.f());
                            }
                        }
                        r(writer, "script", jSONObject);
                    } else {
                        String strE2 = this.e.e(tq2Var.e());
                        if (TextUtils.isEmpty(strE2)) {
                            r(writer, "script", jSONObject);
                        } else {
                            t11.O(fileA, strE2);
                            jSONObject.put("path", fileA.getName());
                            jSONObject.put("lastUpdated", tq2Var.f());
                            list.add(new ra(fileA));
                            r(writer, "script", jSONObject);
                        }
                    }
                } catch (JSONException e) {
                    throw new IOException(e);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047 A[Catch: JSONException -> 0x0038, TryCatch #0 {JSONException -> 0x0038, blocks: (B:6:0x0026, B:8:0x0031, B:17:0x0047, B:18:0x004c, B:13:0x003a, B:15:0x0041), top: B:23:0x0026 }] */
    public final void g(Writer writer) throws IOException {
        List<rw2> listE = this.c.v().e();
        int iH0 = this.b.h0();
        int iC1 = this.b.C1();
        for (rw2 rw2Var : listE) {
            try {
                JSONObject jSONObjectW = rw2Var.w();
                if (rw2Var.h() == 1 && iH0 == rw2Var.d()) {
                    jSONObjectW.put("selected", true);
                } else if (rw2Var.h() == 2 && iC1 == rw2Var.d()) {
                    jSONObjectW.put("selected", true);
                }
                r(writer, "settingsData", jSONObjectW);
            } catch (JSONException e) {
                throw new IOException(e);
            }
        }
    }

    public final void h(Writer writer) throws IOException {
        for (Map.Entry entry : this.f.i().entrySet()) {
            if (entry.getKey() != null && !((String) entry.getKey()).isEmpty() && !((g03) entry.getValue()).r()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObjectL = q03.l((g03) entry.getValue());
                    if (((g03) entry.getValue()).j() > 0) {
                        jSONObjectL.put("uafallback", oh0.d().c(((g03) entry.getValue()).j()));
                    }
                    jSONObject.put((String) entry.getKey(), jSONObjectL);
                    r(writer, "siteConf", jSONObject);
                } catch (JSONException e) {
                    throw new IOException(e);
                }
            }
        }
    }

    public final String i(String str) {
        String strJ;
        return (str == null || str.isEmpty() || (strJ = f53.j(str.trim().replaceAll("[\\\\/:*?\"<>|\\s]", "-").replaceAll("\\-{2,}", "-").toLowerCase(Locale.ROOT), 128)) == null || strJ.isEmpty()) ? "" : strJ.concat("-");
    }

    public final void j(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            rw2 rw2VarF = this.c.v().f((String) entry.getValue(), 2);
            if (rw2VarF != null) {
                map2.put((Integer) entry.getKey(), Integer.valueOf(rw2VarF.d()));
            }
        }
        r82 r82Var = this.b;
        r82Var.d1(xr2.c(r82Var.a1(), map2));
        r82 r82Var2 = this.b;
        r82Var2.X1(xr2.b(r82Var2.y1(), map2));
        r82 r82Var3 = this.b;
        r82Var3.K0(xr2.b(r82Var3.x(), map2));
    }

    public void k(String str, String str2) throws IOException {
        str.getClass();
        switch (str) {
            case "script":
                tq2 tq2VarG = this.e.g(str2, null);
                if (tq2VarG != null && !this.e.s(tq2VarG.e())) {
                    qy1.a("Cannot remove synced script");
                    break;
                }
                break;
            case "filters":
                List listG = this.d.g();
                Iterator it = listG.iterator();
                while (it.hasNext()) {
                    if (str2.equals(((c21) it.next()).g())) {
                        it.remove();
                        this.d.s(listG);
                        break;
                    }
                }
                break;
            case "settingsData":
                rw2 rw2VarF = this.c.v().f(str2.substring(2), Integer.parseInt(str2.substring(0, 1)));
                if (rw2VarF != null && !this.c.v().a(rw2VarF.d())) {
                    qy1.a("Cannot remove synced settings item");
                    break;
                } else {
                    oh0.d().a();
                    break;
                }
                break;
            case "siteConf":
                this.f.b(str2);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void l(InputStream inputStream, ya yaVar) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, j20.a));
        int i = 0;
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    if (i > 0) {
                        xh3.e().j(true).k(true);
                    }
                    if (arrayList.size() > 0) {
                        he3.a("restore settings data", new Object[0]);
                        p(arrayList);
                    }
                    if (arrayList2.size() > 0) {
                        he3.a("restore site confs", new Object[0]);
                        q(arrayList2);
                    }
                    if (this.a != null && (i > 0 || !arrayList2.isEmpty())) {
                        new Handler(this.a.getMainLooper()).post(new Runnable() { // from class: mw2
                            @Override // java.lang.Runnable
                            public final void run() {
                                uu.T();
                            }
                        });
                    }
                    if (arrayList3.size() > 0) {
                        he3.a("restore scripts", new Object[0]);
                        o(arrayList3, yaVar);
                    }
                    File fileA = yaVar.a("filters-custom.txt");
                    if (!arrayList4.isEmpty() || (fileA != null && fileA.isFile())) {
                        he3.a("restore filters", new Object[0]);
                        n(arrayList4, yaVar);
                        return;
                    }
                    return;
                }
                wa waVarH = ua.h(line);
                if (waVarH != null) {
                    String strB = waVarH.b();
                    switch (strB.hashCode()) {
                        case -907685685:
                            if (strB.equals("script")) {
                                arrayList3.add((JSONObject) waVarH.a());
                            }
                            break;
                        case -854547461:
                            if (strB.equals("filters")) {
                                arrayList4.add((JSONObject) waVarH.a());
                            }
                            break;
                        case 533878381:
                            if (strB.equals("settingsData")) {
                                arrayList.add((JSONObject) waVarH.a());
                            }
                            break;
                        case 674694923:
                            if (strB.equals("siteConf")) {
                                arrayList2.add((JSONObject) waVarH.a());
                            }
                            break;
                        case 1434631203:
                            if (strB.equals("settings")) {
                                m((JSONObject) waVarH.a(), yaVar);
                                i++;
                            }
                            break;
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public final void m(JSONObject jSONObject, ya yaVar) {
        File fileA;
        String strK;
        File fileA2;
        String strK2;
        if (jSONObject.has("backgroundPath")) {
            jSONObject.remove("bghome");
        }
        if (jSONObject.has("logoPath")) {
            jSONObject.remove("taghome");
            jSONObject.remove("logochioce");
        }
        j82.d(this.b, jSONObject);
        String strOptString = jSONObject.optString("backgroundPath");
        if (!strOptString.isEmpty() && (fileA2 = yaVar.a(strOptString)) != null && fileA2.isFile() && (strK2 = t11.k(this.a)) != null) {
            File file = new File(strK2, "backup-background");
            if (t11.a(fileA2, file)) {
                ma.a(this.a);
                this.b.x1(file.getAbsolutePath());
                xh3.e().m(true).l(true);
            }
        }
        String strOptString2 = jSONObject.optString("logoPath");
        if (strOptString2.isEmpty() || (fileA = yaVar.a(strOptString2)) == null || !fileA.isFile() || (strK = t11.k(this.a)) == null) {
            return;
        }
        File file2 = new File(strK, "backup-logo");
        if (t11.a(fileA, file2)) {
            this.b.k(1);
            this.b.v0("<img class=\"smaller\" src=\"file://" + file2 + "\" />");
            xh3.e().m(true).l(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0178 A[EDGE_INSN: B:105:0x0178->B:68:0x0178 BREAK  A[LOOP:3: B:89:0x016c->B:106:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0172 A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #1 {all -> 0x0176, blocks: (B:62:0x016c, B:64:0x0172), top: B:89:0x016c, outer: #5 }] */
    public final void n(List list, ya yaVar) throws Throwable {
        BufferedReader bufferedReader;
        String line;
        BufferedReader bufferedReader2;
        HashMap map = new HashMap();
        List<c21> listG = this.d.g();
        for (c21 c21Var : listG) {
            map.put(c21Var.g(), c21Var);
        }
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            JSONObject jSONObject = (JSONObject) it.next();
            String strOptString = jSONObject.optString("url");
            if (!strOptString.isEmpty()) {
                c21 c21Var2 = (c21) map.get(strOptString);
                String strOptString2 = jSONObject.optString("title");
                c21 c21Var3 = new c21();
                c21Var3.p(strOptString);
                if (!TextUtils.isEmpty(strOptString2)) {
                    c21Var3.o(strOptString2);
                }
                c21Var3.j(jSONObject.optBoolean("enabled", false));
                c21Var3.n(jSONObject.optInt("size", 0));
                File fileA = yaVar.a(jSONObject.optString("path", UUID.randomUUID().toString()));
                if (c21Var2 == null) {
                    c21Var3.k(t11.y(this.a, UUID.randomUUID() + ".txt"));
                    if (fileA == null || !fileA.isFile()) {
                        c21Var3.n(0);
                    } else {
                        t11.a(fileA, new File(c21Var3.c()));
                    }
                    map.put(strOptString, c21Var3);
                    listG.add(c21Var3);
                } else {
                    c21Var2.j(c21Var3.h());
                    if (((fileA == null || !fileA.isFile()) ? 0L : jSONObject.optLong("lastUpdated", 1L)) > c21Var2.d()) {
                        c21Var2.n(c21Var3.e());
                        t11.a(fileA, new File(c21Var2.c()));
                    }
                }
                z = true;
            }
        }
        he3.a("filter data changed: %s", Boolean.valueOf(z));
        if (z) {
            this.d.s(listG);
        }
        File file = new File(this.d.e());
        File fileA2 = yaVar.a("filters-custom.txt");
        if (fileA2 == null || !fileA2.exists() || !file.exists()) {
            if (fileA2 == null || !fileA2.exists()) {
                return;
            }
            he3.a("restore filters, copy custom filters", new Object[0]);
            String strM = t11.M(fileA2);
            if (strM != null) {
                this.d.r(strM);
                return;
            }
            return;
        }
        he3.a("restore filters, combine custom filters", new Object[0]);
        HashSet hashSet = new HashSet();
        try {
            bufferedReader2 = new BufferedReader(new FileReader(fileA2));
            bufferedReader2.close();
        } catch (IOException e) {
            he3.j(e);
        }
        try {
            while (true) {
                try {
                    String line2 = bufferedReader2.readLine();
                    if (line2 == null) {
                        break;
                    } else {
                        hashSet.add(line2);
                    }
                    bufferedReader = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            line = bufferedReader.readLine();
                            if (line != null) {
                                break;
                            } else {
                                hashSet.add(line);
                            }
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    bufferedReader.close();
                    this.d.r(TextUtils.join("\n", hashSet));
                } catch (Throwable th3) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
                he3.j(e);
            }
            bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                line = bufferedReader.readLine();
                if (line != null) {
                    break;
                    break;
                }
                hashSet.add(line);
                he3.j(e);
                this.d.r(TextUtils.join("\n", hashSet));
            }
            bufferedReader.close();
        } catch (IOException e2) {
            he3.j(e2);
        }
        this.d.r(TextUtils.join("\n", hashSet));
    }

    public final void o(List list, ya yaVar) throws Throwable {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            JSONObject jSONObject = (JSONObject) it.next();
            String strOptString = jSONObject.optString("scriptId");
            String strOptString2 = jSONObject.optString("url");
            tq2 tq2VarG = this.e.g(strOptString, null);
            if (tq2VarG == null && !strOptString2.isEmpty()) {
                tq2VarG = this.e.g(null, strOptString2);
            }
            long jOptLong = jSONObject.optLong("lastUpdated", 1L);
            boolean zOptBoolean = jSONObject.optBoolean("enabled", false);
            if (tq2VarG == null || jOptLong > tq2VarG.f()) {
                String strOptString3 = jSONObject.optString("code");
                if (strOptString3.isEmpty()) {
                    File fileA = yaVar.a(jSONObject.optString("path", UUID.randomUUID().toString()));
                    if (fileA != null && fileA.isFile()) {
                        strOptString3 = t11.M(fileA);
                    }
                } else {
                    try {
                        strOptString3 = va1.b(strOptString3);
                    } catch (IOException unused) {
                    }
                }
                String strOptString4 = jSONObject.optString("name");
                il2 il2VarE = il2.e(strOptString3, strOptString2);
                if (il2VarE != null) {
                    il2VarE.c().s(jOptLong);
                } else if (!TextUtils.isEmpty(strOptString2) && tq2VarG == null) {
                    il2VarE = new il2(new tq2(), new jl2());
                    il2VarE.a().A(strOptString);
                    tq2 tq2VarC = il2VarE.c();
                    if (strOptString4.isEmpty()) {
                        strOptString4 = strOptString2;
                    }
                    tq2VarC.t(strOptString4);
                    il2VarE.c().m(strOptString2);
                }
                String strOptString5 = jSONObject.optString("userOverrides");
                if (!strOptString5.isEmpty()) {
                    il2VarE.a().B(strOptString5);
                }
                i++;
                il2VarE.f(zOptBoolean);
                tl2 tl2Var = this.e;
                if (tq2VarG == null) {
                    tl2Var.b(il2VarE);
                } else {
                    tl2Var.k(tq2VarG.e(), il2VarE);
                }
            } else if (zOptBoolean != tq2VarG.j()) {
                this.e.l(tq2VarG.e(), zOptBoolean);
            }
        }
        if (i > 0) {
            he3.a("download all scripts dependencies", new Object[0]);
            tl2 tl2Var2 = this.e;
            Objects.requireNonNull(tl2Var2);
            l7.b(new ul2(tl2Var2));
        }
    }

    public final void p(List list) {
        int i;
        rw2 rw2VarF;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iQ = this.b.Q();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        String strA = null;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            JSONObject jSONObject = (JSONObject) it.next();
            rw2 rw2VarN = rw2.n(jSONObject);
            if (rw2VarN != null) {
                arrayList.add(rw2VarN);
                if (rw2VarN.h() == 1 && rw2VarN.d() == iQ) {
                    strA = rw2VarN.a();
                }
                if (rw2VarN.h() == 2 && rw2VarN.d() > 0) {
                    map.put(Integer.valueOf(rw2VarN.d()), rw2VarN.a());
                }
                if (jSONObject.optBoolean("selected", false)) {
                    arrayList2.add(rw2VarN);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.c.v().h(arrayList);
        }
        oh0.d().a();
        if (strA != null && (rw2VarF = this.c.v().f(strA, 1)) != null) {
            this.b.w2(rw2VarF.d());
        }
        j(map);
        if (arrayList2.isEmpty()) {
            return;
        }
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            rw2 rw2Var = (rw2) obj;
            rw2 rw2VarF2 = this.c.v().f(rw2Var.a(), rw2Var.h());
            if (rw2VarF2 != null) {
                if (rw2VarF2.h() == 1) {
                    this.b.Y1(rw2VarF2.a());
                    this.b.D(rw2VarF2.d());
                } else if (rw2VarF2.h() == 2) {
                    this.b.g1(rw2VarF2.a());
                    this.b.r(rw2VarF2.d());
                }
            }
        }
    }

    public final void q(List list) {
        String next;
        JSONObject jSONObjectOptJSONObject;
        g03 g03VarJ;
        HashMap map = new HashMap();
        for (rw2 rw2Var : this.c.v().c(1)) {
            map.put(rw2Var.a(), rw2Var);
        }
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = (JSONObject) it.next();
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys.hasNext() && (g03VarJ = q03.j((jSONObjectOptJSONObject = jSONObject.optJSONObject((next = itKeys.next()))))) != null && next != null && !next.isEmpty()) {
                if (g03VarJ.j() > 0 && (g03VarJ instanceof xt1)) {
                    String strOptString = jSONObjectOptJSONObject.optString("uafallback");
                    rw2 rw2Var2 = (rw2) map.get(strOptString);
                    if (rw2Var2 != null) {
                        ((xt1) g03VarJ).a0(rw2Var2.d());
                    } else if (strOptString.isEmpty()) {
                        ((xt1) g03VarJ).a0(-1000);
                    } else {
                        xt1 xt1Var = (xt1) g03VarJ;
                        xt1Var.a0(-999);
                        xt1Var.N(strOptString);
                    }
                }
                if (jSONObjectOptJSONObject.optBoolean("sharedSite") && (g03VarJ instanceof xt1)) {
                    next = q03.f(next.toLowerCase(Locale.ROOT));
                    if (next != null && !next.isEmpty()) {
                        g03 g03VarF = this.f.f(next, true);
                        if (g03VarF != null) {
                            xt1 xt1VarC = q03.c(g03VarF);
                            sa saVar = sa.a;
                            int iF = saVar.f(g03VarJ.d(), true);
                            xt1VarC.Q(saVar.b(g03VarF.d(), g03VarJ.d(), iF));
                            xt1VarC.S(saVar.b(g03VarF.e(), g03VarJ.e(), iF));
                            if (jSONObjectOptJSONObject.has("textsize")) {
                                xt1VarC.Z(g03VarJ.i(0));
                            }
                            if (g03VarJ.j() != -1000) {
                                xt1VarC.a0(g03VarJ.j());
                                xt1VarC.N(g03VarJ.c(null));
                            }
                            g03VarJ = xt1VarC;
                        }
                    }
                }
                map2.put(next, g03VarJ);
            }
        }
        if (map2.size() > 0) {
            this.f.a(map2);
        }
    }

    public final void r(Writer writer, String str, JSONObject jSONObject) throws IOException {
        if (str == null || str.isEmpty() || jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        writer.write(ua.j(str, jSONObject));
        writer.write("\n");
    }
}
