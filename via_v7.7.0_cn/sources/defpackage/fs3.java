package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.internal.measurement.b;
import com.google.android.gms.internal.measurement.e;
import com.google.android.gms.internal.measurement.m;
import com.google.android.gms.internal.measurement.n;
import com.google.android.gms.internal.measurement.o;
import com.google.android.gms.internal.measurement.v;
import com.google.android.gms.internal.measurement.w;
import com.google.android.gms.internal.measurement.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class fs3 extends he4 {
    public String d;
    public Set e;
    public Map f;
    public Long g;
    public Long h;

    public fs3(if4 if4Var) {
        super(if4Var);
    }

    @Override // defpackage.he4
    public final boolean l() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0249  */
    /* JADX WARN: Code duplicated, block: B:105:0x0259  */
    /* JADX WARN: Code duplicated, block: B:107:0x0264  */
    /* JADX WARN: Code duplicated, block: B:111:0x0290 A[Catch: all -> 0x02ab, SQLiteException -> 0x02ad, LOOP:11: B:111:0x0290->B:506:?, LOOP_START, TryCatch #7 {all -> 0x02ab, blocks: (B:109:0x028a, B:111:0x0290, B:113:0x02a1, B:119:0x02af, B:122:0x02c4, B:131:0x02d2), top: B:433:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a1 A[Catch: all -> 0x02ab, SQLiteException -> 0x02ad, TryCatch #7 {all -> 0x02ab, blocks: (B:109:0x028a, B:111:0x0290, B:113:0x02a1, B:119:0x02af, B:122:0x02c4, B:131:0x02d2), top: B:433:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02c4 A[Catch: all -> 0x02ab, SQLiteException -> 0x02ad, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x02ab, blocks: (B:109:0x028a, B:111:0x0290, B:113:0x02a1, B:119:0x02af, B:122:0x02c4, B:131:0x02d2), top: B:433:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:140:0x030d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0324  */
    /* JADX WARN: Code duplicated, block: B:166:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:168:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:172:0x0406  */
    /* JADX WARN: Code duplicated, block: B:174:0x0426  */
    /* JADX WARN: Code duplicated, block: B:180:0x043d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0459  */
    /* JADX WARN: Code duplicated, block: B:185:0x0462  */
    /* JADX WARN: Code duplicated, block: B:189:0x0470  */
    /* JADX WARN: Code duplicated, block: B:195:0x0487  */
    /* JADX WARN: Code duplicated, block: B:201:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:204:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:206:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:208:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:209:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:214:0x050f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:242:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:246:0x05df  */
    /* JADX WARN: Code duplicated, block: B:247:0x0620  */
    /* JADX WARN: Code duplicated, block: B:250:0x066e  */
    /* JADX WARN: Code duplicated, block: B:256:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:263:0x06d3 A[Catch: all -> 0x06dc, SQLiteException -> 0x06de, TryCatch #11 {SQLiteException -> 0x06de, blocks: (B:258:0x06ae, B:259:0x06b2, B:261:0x06c3, B:263:0x06d3, B:268:0x06e0, B:271:0x06f6, B:270:0x06e5, B:275:0x0703), top: B:440:0x06ae }] */
    /* JADX WARN: Code duplicated, block: B:274:0x0701  */
    /* JADX WARN: Code duplicated, block: B:276:0x0705 A[PHI: r0 r5 r20 r22
  0x0705: PHI (r0v167 java.util.Map) = (r0v169 java.util.Map), (r0v175 java.util.Map) binds: [B:288:0x072d, B:275:0x0703] A[DONT_GENERATE, DONT_INLINE]
  0x0705: PHI (r5v37 android.database.Cursor) = (r5v38 android.database.Cursor), (r5v39 android.database.Cursor) binds: [B:288:0x072d, B:275:0x0703] A[DONT_GENERATE, DONT_INLINE]
  0x0705: PHI (r20v9 long) = (r20v10 long), (r20v13 long) binds: [B:288:0x072d, B:275:0x0703] A[DONT_GENERATE, DONT_INLINE]
  0x0705: PHI (r22v17 yt3) = (r22v18 yt3), (r22v20 yt3) binds: [B:288:0x072d, B:275:0x0703] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:294:0x073a  */
    /* JADX WARN: Code duplicated, block: B:298:0x074e  */
    /* JADX WARN: Code duplicated, block: B:304:0x077f  */
    /* JADX WARN: Code duplicated, block: B:306:0x07a8 A[LOOP:5: B:302:0x0779->B:306:0x07a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:310:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:316:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:319:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:321:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:325:0x082d A[Catch: all -> 0x085e, SQLiteException -> 0x086e, LOOP:7: B:325:0x082d->B:347:0x0895, LOOP_START, PHI: r4 r8
  0x082d: PHI (r4v40 java.util.Iterator) = (r4v32 java.util.Iterator), (r4v44 java.util.Iterator) binds: [B:324:0x082b, B:347:0x0895] A[DONT_GENERATE, DONT_INLINE]
  0x082d: PHI (r8v44 java.lang.String) = (r8v41 java.lang.String), (r8v46 java.lang.String) binds: [B:324:0x082b, B:347:0x0895] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #18 {SQLiteException -> 0x086e, blocks: (B:323:0x0827, B:325:0x082d, B:326:0x0832, B:328:0x0843), top: B:449:0x0827 }] */
    /* JADX WARN: Code duplicated, block: B:330:0x0853  */
    /* JADX WARN: Code duplicated, block: B:336:0x0864  */
    /* JADX WARN: Code duplicated, block: B:347:0x0895 A[LOOP:7: B:325:0x082d->B:347:0x0895, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:350:0x089c  */
    /* JADX WARN: Code duplicated, block: B:352:0x08a2 A[PHI: r0 r13 r41
  0x08a2: PHI (r0v123 java.util.Map) = (r0v125 java.util.Map), (r0v131 java.util.Map) binds: [B:361:0x08c6, B:351:0x08a0] A[DONT_GENERATE, DONT_INLINE]
  0x08a2: PHI (r13v12 android.database.Cursor) = (r13v13 android.database.Cursor), (r13v14 android.database.Cursor) binds: [B:361:0x08c6, B:351:0x08a0] A[DONT_GENERATE, DONT_INLINE]
  0x08a2: PHI (r41v4 java.util.Iterator) = (r41v5 java.util.Iterator), (r41v9 java.util.Iterator) binds: [B:361:0x08c6, B:351:0x08a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:367:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:371:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:375:0x0906  */
    /* JADX WARN: Code duplicated, block: B:378:0x0917  */
    /* JADX WARN: Code duplicated, block: B:380:0x092e  */
    /* JADX WARN: Code duplicated, block: B:382:0x093e  */
    /* JADX WARN: Code duplicated, block: B:384:0x0949  */
    /* JADX WARN: Code duplicated, block: B:386:0x097a  */
    /* JADX WARN: Code duplicated, block: B:389:0x0984  */
    /* JADX WARN: Code duplicated, block: B:398:0x09cf  */
    /* JADX WARN: Code duplicated, block: B:399:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:403:0x09e9 A[PHI: r16 r42
  0x09e9: PHI (r16v8 java.lang.String) = (r16v9 java.lang.String), (r2v29 java.lang.String) binds: [B:402:0x09e7, B:400:0x09d9] A[DONT_GENERATE, DONT_INLINE]
  0x09e9: PHI (r42v3 java.util.Map) = (r42v4 java.util.Map), (r0v102 java.util.Map) binds: [B:402:0x09e7, B:400:0x09d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:408:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:474:0x05c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x05b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x076e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x0760 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:486:0x07b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x07b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x0890 A[EDGE_INSN: B:491:0x0890->B:346:0x0890 BREAK  A[LOOP:7: B:325:0x082d->B:347:0x0895], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x08f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x09ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x09b9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x09e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:500:0x0a68 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x0a08 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x0571 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:515:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x0437 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:520:0x0493 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:523:0x0481 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x032a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:547:0x020f A[EDGE_INSN: B:547:0x020f->B:83:0x020f BREAK  A[LOOP:20: B:70:0x01c3->B:84:0x0214], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x016f  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a4 A[Catch: all -> 0x01b2, SQLiteException -> 0x01b5, TRY_LEAVE, TryCatch #15 {all -> 0x01b2, blocks: (B:59:0x019e, B:61:0x01a4, B:69:0x01be, B:70:0x01c3, B:71:0x01cd, B:72:0x01dd, B:81:0x0209, B:74:0x01ec, B:78:0x01fc, B:80:0x0202, B:98:0x0232), top: B:446:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01be A[Catch: all -> 0x01b2, SQLiteException -> 0x01b5, TRY_ENTER, TryCatch #15 {all -> 0x01b2, blocks: (B:59:0x019e, B:61:0x01a4, B:69:0x01be, B:70:0x01c3, B:71:0x01cd, B:72:0x01dd, B:81:0x0209, B:74:0x01ec, B:78:0x01fc, B:80:0x0202, B:98:0x0232), top: B:446:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0214 A[LOOP:20: B:70:0x01c3->B:84:0x0214, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v44, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final List m(String str, List list, List list2, Long l, Long l2) throws Throwable {
        int i;
        int i2;
        boolean z;
        Object obj;
        Map map;
        Cursor cursor;
        boolean z2;
        String str2;
        Cursor cursorQuery;
        Map map2;
        HashSet hashSet;
        HashSet<Integer> hashSet2;
        Map map3;
        v vVar;
        BitSet bitSet;
        BitSet bitSet2;
        w6 w6Var;
        v vVar2;
        List list3;
        int i3;
        boolean z3;
        Iterator it;
        w wVar;
        Long lValueOf;
        String str3;
        Map w6Var2;
        SQLiteDatabase sQLiteDatabaseP;
        ?? r5;
        Cursor cursorRawQuery;
        w6 w6Var3;
        Iterator it2;
        Integer num;
        v vVar3;
        List list4;
        Map map4;
        Iterator it3;
        Integer numValueOf;
        List arrayList;
        String str4;
        String str5;
        String str6;
        ArrayList arrayList2;
        mt3 mt3VarV;
        String str7;
        ContentValues contentValues;
        w6 w6Var4;
        Iterator it4;
        String strI;
        Map map5;
        Iterator it5;
        Iterator it6;
        boolean zK;
        e eVar;
        Integer numValueOf2;
        in4 in4Var;
        Integer numValueOf3;
        mt3 mt3VarV2;
        String str8;
        w6 w6Var5;
        Cursor cursor2;
        String str9;
        Cursor cursorQuery2;
        Integer numValueOf4;
        List list5;
        List arrayList3;
        wm4 wm4Var;
        w6 w6Var6;
        Iterator it7;
        o oVar;
        o oVarA;
        mt3 mt3VarV3;
        String str10;
        String strK;
        yt3 yt3VarV;
        yt3 yt3Var;
        long j;
        String strK2;
        Map map6;
        yt3 yt3Var2;
        long j2;
        int iIntValue;
        Iterator it8;
        boolean zK2;
        Map map7;
        bn4 bn4Var;
        mt3 mt3VarV4;
        String str11;
        w6 w6Var7;
        Cursor cursorQuery3;
        Integer numValueOf5;
        List arrayList4;
        w6 w6Var8;
        int i4;
        ?? r6;
        Cursor cursorQuery4;
        List arrayList5;
        c82.d(str);
        c82.h(list);
        c82.h(list2);
        this.d = str;
        this.e = new HashSet();
        this.f = new w6();
        this.g = l;
        this.h = l2;
        Iterator it9 = list.iterator();
        while (true) {
            i = 0;
            i2 = 1;
            if (!it9.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(((o) it9.next()).K())) {
                z = true;
                break;
            }
        }
        wi4.b();
        boolean zB = this.a.z().B(this.d, a24.a0);
        wi4.b();
        boolean zB2 = this.a.z().B(this.d, a24.Z);
        if (z) {
            mt3 mt3VarV5 = this.b.V();
            String str12 = this.d;
            mt3VarV5.i();
            mt3VarV5.h();
            c82.d(str12);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                SQLiteDatabase sQLiteDatabaseP2 = mt3VarV5.P();
                sQLiteDatabaseP2.update("events", contentValues2, "app_id = ?", new String[]{str12});
                obj = sQLiteDatabaseP2;
            } catch (SQLiteException e) {
                mt3VarV5.a.d().r().c("Error resetting session-scoped event counts. appId", w24.z(str12), e);
                obj = "Error resetting session-scoped event counts. appId";
            }
        }
        Map map8 = Collections.EMPTY_MAP;
        String str13 = "data";
        String str14 = "audience_id";
        if (zB2 && zB) {
            mt3 mt3VarV6 = this.b.V();
            String str15 = this.d;
            c82.d(str15);
            w6 w6Var9 = new w6();
            try {
                try {
                    cursorQuery4 = mt3VarV6.P().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str15}, null, null, null);
                    try {
                        if (cursorQuery4.moveToFirst()) {
                            while (true) {
                                try {
                                    b bVar = (b) ((g24) mf4.E(b.F(), cursorQuery4.getBlob(i2))).o();
                                    if (bVar.Q()) {
                                        Integer numValueOf6 = Integer.valueOf(cursorQuery4.getInt(i));
                                        List list6 = (List) w6Var9.get(numValueOf6);
                                        if (list6 == null) {
                                            arrayList5 = new ArrayList();
                                            w6Var9.put(numValueOf6, arrayList5);
                                        } else {
                                            arrayList5 = list6;
                                        }
                                        arrayList5.add(bVar);
                                    }
                                } catch (IOException e2) {
                                    mt3VarV6.a.d().r().c("Failed to merge filter. appId", w24.z(str15), e2);
                                }
                                if (!cursorQuery4.moveToNext()) {
                                    break;
                                }
                                i = 0;
                                i2 = 1;
                            }
                            cursorQuery4.close();
                            map = w6Var9;
                        } else {
                            cursorQuery4.close();
                            map = map8;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        mt3VarV6.a.d().r().c("Database error querying filters. appId", w24.z(str15), e);
                        map8 = Collections.EMPTY_MAP;
                        if (cursorQuery4 != null) {
                        }
                        map = map8;
                        mt3 mt3VarV7 = this.b.V();
                        String str16 = this.d;
                        mt3VarV7.i();
                        mt3VarV7.h();
                        c82.d(str16);
                        cursorQuery = mt3VarV7.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str16}, null, null, null);
                        try {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    w6Var8 = new w6();
                                    while (true) {
                                        i4 = cursorQuery.getInt(0);
                                        try {
                                            w6Var8.put(Integer.valueOf(i4), (v) ((w54) mf4.E(v.H(), cursorQuery.getBlob(1))).o());
                                            z2 = z;
                                            str2 = str13;
                                        } catch (IOException e4) {
                                            z2 = z;
                                            str2 = str13;
                                            try {
                                                mt3VarV7.a.d().r().d("Failed to merge filter results. appId, audienceId, error", w24.z(str16), Integer.valueOf(i4), e4);
                                            } catch (SQLiteException e5) {
                                                e = e5;
                                                str14 = str14;
                                                mt3VarV7.a.d().r().c("Database error querying filter results. appId", w24.z(str16), e);
                                                Map map9 = Collections.EMPTY_MAP;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                map2 = map9;
                                                if (!map2.isEmpty()) {
                                                    hashSet = new HashSet(map2.keySet());
                                                    if (z2) {
                                                        String str17 = this.d;
                                                        mt3 mt3VarV8 = this.b.V();
                                                        str3 = this.d;
                                                        mt3VarV8.i();
                                                        mt3VarV8.h();
                                                        c82.d(str3);
                                                        w6Var2 = new w6();
                                                        sQLiteDatabaseP = mt3VarV8.P();
                                                        try {
                                                            try {
                                                                cursorRawQuery = sQLiteDatabaseP.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                                                                try {
                                                                    if (cursorRawQuery.moveToFirst()) {
                                                                        do {
                                                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                            arrayList = (List) w6Var2.get(numValueOf);
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                                w6Var2.put(numValueOf, arrayList);
                                                                            }
                                                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                        } while (cursorRawQuery.moveToNext());
                                                                    } else {
                                                                        w6Var2 = Collections.EMPTY_MAP;
                                                                    }
                                                                } catch (SQLiteException e6) {
                                                                    e = e6;
                                                                    mt3VarV8.a.d().r().c("Database error querying scoped filters. appId", w24.z(str3), e);
                                                                    w6Var2 = Collections.EMPTY_MAP;
                                                                    if (cursorRawQuery != null) {
                                                                    }
                                                                    c82.d(str17);
                                                                    c82.h(map2);
                                                                    w6Var3 = new w6();
                                                                    if (!map2.isEmpty()) {
                                                                        it2 = map2.keySet().iterator();
                                                                        while (it2.hasNext()) {
                                                                            num = (Integer) it2.next();
                                                                            num.intValue();
                                                                            vVar3 = (v) map2.get(num);
                                                                            list4 = (List) w6Var2.get(num);
                                                                            if (list4 != null) {
                                                                            }
                                                                            map4 = w6Var2;
                                                                            it3 = it2;
                                                                            w6Var3.put(num, vVar3);
                                                                            w6Var2 = map4;
                                                                            hashSet = hashSet;
                                                                            it2 = it3;
                                                                        }
                                                                    }
                                                                    hashSet2 = hashSet;
                                                                    map3 = w6Var3;
                                                                    for (Integer num2 : hashSet2) {
                                                                        num2.intValue();
                                                                        vVar = (v) map3.get(num2);
                                                                        bitSet = new BitSet();
                                                                        bitSet2 = new BitSet();
                                                                        w6Var = new w6();
                                                                        if (vVar != null) {
                                                                            for (n nVar : vVar.K()) {
                                                                                if (nVar.K()) {
                                                                                    Map map10 = map3;
                                                                                    Integer numValueOf7 = Integer.valueOf(nVar.D());
                                                                                    if (nVar.J()) {
                                                                                        lValueOf = Long.valueOf(nVar.E());
                                                                                    } else {
                                                                                        lValueOf = null;
                                                                                    }
                                                                                    w6Var.put(numValueOf7, lValueOf);
                                                                                    map3 = map10;
                                                                                }
                                                                            }
                                                                        }
                                                                        Map map11 = map3;
                                                                        w6 w6Var10 = new w6();
                                                                        if (vVar != null) {
                                                                            it = vVar.M().iterator();
                                                                            while (it.hasNext()) {
                                                                                wVar = (w) it.next();
                                                                                if (!wVar.L()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        vVar2 = vVar;
                                                                        if (vVar2 != null) {
                                                                            i3 = 0;
                                                                            while (i3 < vVar2.G() * 64) {
                                                                                if (mf4.N(vVar2.N(), i3)) {
                                                                                    z3 = zB;
                                                                                    this.a.d().v().c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i3));
                                                                                    bitSet2.set(i3);
                                                                                    if (mf4.N(vVar2.L(), i3)) {
                                                                                        bitSet.set(i3);
                                                                                    }
                                                                                    i3++;
                                                                                    zB = z3;
                                                                                } else {
                                                                                    z3 = zB;
                                                                                }
                                                                                w6Var.remove(Integer.valueOf(i3));
                                                                                i3++;
                                                                                zB = z3;
                                                                            }
                                                                        }
                                                                        boolean z4 = zB;
                                                                        v vVar4 = (v) map2.get(num2);
                                                                        if (!zB2) {
                                                                        }
                                                                        this.f.put(num2, new pm4(this, this.d, vVar4, bitSet, bitSet2, w6Var, w6Var10, null));
                                                                        str2 = str2;
                                                                        map = map;
                                                                        str14 = str14;
                                                                        map2 = map2;
                                                                        zB = z4;
                                                                        map3 = map11;
                                                                    }
                                                                    str4 = str2;
                                                                    str5 = str14;
                                                                    str6 = "Skipping failed audience ID";
                                                                    if (!list.isEmpty()) {
                                                                        wm4Var = new wm4(this, null);
                                                                        w6Var6 = new w6();
                                                                        it7 = list.iterator();
                                                                        while (it7.hasNext()) {
                                                                            oVar = (o) it7.next();
                                                                            oVarA = wm4Var.a(this.d, oVar);
                                                                            if (oVarA != null) {
                                                                                mt3VarV3 = this.b.V();
                                                                                str10 = this.d;
                                                                                strK = oVarA.K();
                                                                                yt3VarV = mt3VarV3.V(str10, oVar.K());
                                                                                if (yt3VarV == null) {
                                                                                    mt3VarV3.a.d().w().c("Event aggregate wasn't created during raw event logging. appId, event", w24.z(str10), mt3VarV3.a.D().d(strK));
                                                                                    yt3Var = new yt3(str10, oVar.K(), 1L, 1L, 1L, oVar.G(), 0L, null, null, null, null);
                                                                                } else {
                                                                                    yt3Var = new yt3(yt3VarV.a, yt3VarV.b, yt3VarV.c + 1, yt3VarV.d + 1, yt3VarV.e + 1, yt3VarV.f, yt3VarV.g, yt3VarV.h, yt3VarV.i, yt3VarV.j, yt3VarV.k);
                                                                                }
                                                                                this.b.V().q(yt3Var);
                                                                                j = yt3Var.c;
                                                                                strK2 = oVarA.K();
                                                                                map6 = (Map) w6Var6.get(strK2);
                                                                                if (map6 == null) {
                                                                                    mt3VarV4 = this.b.V();
                                                                                    str11 = this.d;
                                                                                    mt3VarV4.i();
                                                                                    mt3VarV4.h();
                                                                                    c82.d(str11);
                                                                                    c82.d(strK2);
                                                                                    w6Var7 = new w6();
                                                                                    try {
                                                                                        try {
                                                                                            yt3Var2 = yt3Var;
                                                                                            try {
                                                                                                cursorQuery3 = mt3VarV4.P().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str11, strK2}, null, null, null);
                                                                                                try {
                                                                                                    try {
                                                                                                        if (cursorQuery3.moveToFirst()) {
                                                                                                            j2 = j;
                                                                                                            do {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        b bVar2 = (b) ((g24) mf4.E(b.F(), cursorQuery3.getBlob(1))).o();
                                                                                                                        numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                                                        arrayList4 = (List) w6Var7.get(numValueOf5);
                                                                                                                        if (arrayList4 == null) {
                                                                                                                            arrayList4 = new ArrayList();
                                                                                                                            w6Var7.put(numValueOf5, arrayList4);
                                                                                                                        }
                                                                                                                        arrayList4.add(bVar2);
                                                                                                                    } catch (IOException e7) {
                                                                                                                        mt3VarV4.a.d().r().c("Failed to merge filter. appId", w24.z(str11), e7);
                                                                                                                    }
                                                                                                                } catch (SQLiteException e8) {
                                                                                                                    e = e8;
                                                                                                                    mt3VarV4.a.d().r().c("Database error querying filters. appId", w24.z(str11), e);
                                                                                                                    map6 = Collections.EMPTY_MAP;
                                                                                                                    if (cursorQuery3 != null) {
                                                                                                                        cursorQuery3.close();
                                                                                                                    }
                                                                                                                }
                                                                                                            } while (cursorQuery3.moveToNext());
                                                                                                            cursorQuery3.close();
                                                                                                            map6 = w6Var7;
                                                                                                        } else {
                                                                                                            j2 = j;
                                                                                                            map6 = Collections.EMPTY_MAP;
                                                                                                            cursorQuery3.close();
                                                                                                        }
                                                                                                    } catch (SQLiteException e9) {
                                                                                                        e = e9;
                                                                                                        j2 = j;
                                                                                                    }
                                                                                                    w6Var6.put(strK2, map6);
                                                                                                } catch (Throwable th) {
                                                                                                    th = th;
                                                                                                    if (cursorQuery3 != null) {
                                                                                                        cursorQuery3.close();
                                                                                                    }
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (SQLiteException e10) {
                                                                                                e = e10;
                                                                                                j2 = j;
                                                                                                cursorQuery3 = null;
                                                                                                mt3VarV4.a.d().r().c("Database error querying filters. appId", w24.z(str11), e);
                                                                                                map6 = Collections.EMPTY_MAP;
                                                                                                if (cursorQuery3 != null) {
                                                                                                    cursorQuery3.close();
                                                                                                }
                                                                                                w6Var6.put(strK2, map6);
                                                                                                for (Integer num3 : map6.keySet()) {
                                                                                                    iIntValue = num3.intValue();
                                                                                                    if (this.e.contains(num3)) {
                                                                                                        this.a.d().v().b("Skipping failed audience ID", num3);
                                                                                                    } else {
                                                                                                        it8 = ((List) map6.get(num3)).iterator();
                                                                                                        zK2 = true;
                                                                                                        while (true) {
                                                                                                            if (!it8.hasNext()) {
                                                                                                                map7 = map6;
                                                                                                                break;
                                                                                                            }
                                                                                                            b bVar3 = (b) it8.next();
                                                                                                            bn4Var = new bn4(this, this.d, iIntValue, bVar3);
                                                                                                            map7 = map6;
                                                                                                            zK2 = bn4Var.k(this.g, this.h, oVarA, j2, yt3Var2, o(iIntValue, bVar3.E()));
                                                                                                            if (!zK2) {
                                                                                                                this.e.add(num3);
                                                                                                                break;
                                                                                                            }
                                                                                                            n(num3).c(bn4Var);
                                                                                                            map6 = map7;
                                                                                                        }
                                                                                                        if (!zK2) {
                                                                                                            this.e.add(num3);
                                                                                                        }
                                                                                                        map6 = map7;
                                                                                                    }
                                                                                                }
                                                                                                it7 = it7;
                                                                                                wm4Var = wm4Var;
                                                                                            }
                                                                                        } catch (SQLiteException e11) {
                                                                                            e = e11;
                                                                                            yt3Var2 = yt3Var;
                                                                                        }
                                                                                    } catch (Throwable th2) {
                                                                                        th = th2;
                                                                                        cursorQuery3 = null;
                                                                                    }
                                                                                } else {
                                                                                    yt3Var2 = yt3Var;
                                                                                    j2 = j;
                                                                                }
                                                                                while (r3.hasNext()) {
                                                                                    iIntValue = num3.intValue();
                                                                                    if (this.e.contains(num3)) {
                                                                                        this.a.d().v().b("Skipping failed audience ID", num3);
                                                                                    } else {
                                                                                        it8 = ((List) map6.get(num3)).iterator();
                                                                                        zK2 = true;
                                                                                        while (true) {
                                                                                            if (!it8.hasNext()) {
                                                                                                map7 = map6;
                                                                                                break;
                                                                                            }
                                                                                            b bVar4 = (b) it8.next();
                                                                                            bn4Var = new bn4(this, this.d, iIntValue, bVar4);
                                                                                            map7 = map6;
                                                                                            zK2 = bn4Var.k(this.g, this.h, oVarA, j2, yt3Var2, o(iIntValue, bVar4.E()));
                                                                                            if (!zK2) {
                                                                                                this.e.add(num3);
                                                                                                break;
                                                                                            }
                                                                                            n(num3).c(bn4Var);
                                                                                            map6 = map7;
                                                                                        }
                                                                                        if (!zK2) {
                                                                                            this.e.add(num3);
                                                                                        }
                                                                                        map6 = map7;
                                                                                    }
                                                                                }
                                                                                it7 = it7;
                                                                                wm4Var = wm4Var;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (!list2.isEmpty()) {
                                                                        w6Var4 = new w6();
                                                                        it4 = list2.iterator();
                                                                        while (it4.hasNext()) {
                                                                            x xVar = (x) it4.next();
                                                                            strI = xVar.I();
                                                                            map5 = (Map) w6Var4.get(strI);
                                                                            if (map5 == null) {
                                                                                mt3VarV2 = this.b.V();
                                                                                str8 = this.d;
                                                                                mt3VarV2.i();
                                                                                mt3VarV2.h();
                                                                                c82.d(str8);
                                                                                c82.d(strI);
                                                                                w6Var5 = new w6();
                                                                                try {
                                                                                    cursorQuery2 = mt3VarV2.P().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strI}, null, null, null);
                                                                                    try {
                                                                                        try {
                                                                                            if (cursorQuery2.moveToFirst()) {
                                                                                                while (true) {
                                                                                                    try {
                                                                                                        e eVar2 = (e) ((v24) mf4.E(e.F(), cursorQuery2.getBlob(1))).o();
                                                                                                        numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                        list5 = (List) w6Var5.get(numValueOf4);
                                                                                                        if (list5 == null) {
                                                                                                            it5 = it4;
                                                                                                            try {
                                                                                                                arrayList3 = new ArrayList();
                                                                                                                w6Var5.put(numValueOf4, arrayList3);
                                                                                                            } catch (SQLiteException e12) {
                                                                                                                e = e12;
                                                                                                                str9 = str8;
                                                                                                                mt3VarV2.a.d().r().c("Database error querying filters. appId", w24.z(str9), e);
                                                                                                                map5 = Collections.EMPTY_MAP;
                                                                                                                if (cursorQuery2 != null) {
                                                                                                                    cursorQuery2.close();
                                                                                                                }
                                                                                                                w6Var4.put(strI, map5);
                                                                                                                for (Integer num4 : map5.keySet()) {
                                                                                                                    int iIntValue2 = num4.intValue();
                                                                                                                    if (this.e.contains(num4)) {
                                                                                                                        this.a.d().v().b(str6, num4);
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    it6 = ((List) map5.get(num4)).iterator();
                                                                                                                    zK = true;
                                                                                                                    while (true) {
                                                                                                                        if (it6.hasNext()) {
                                                                                                                            eVar = (e) it6.next();
                                                                                                                            if (Log.isLoggable(this.a.d().D(), 2)) {
                                                                                                                                t24 t24VarV = this.a.d().v();
                                                                                                                                if (eVar.M()) {
                                                                                                                                    numValueOf3 = Integer.valueOf(eVar.D());
                                                                                                                                } else {
                                                                                                                                    numValueOf3 = null;
                                                                                                                                }
                                                                                                                                t24VarV.d("Evaluating filter. audience, filter, property", num4, numValueOf3, this.a.D().f(eVar.H()));
                                                                                                                                this.a.d().v().b("Filter definition", this.b.g0().H(eVar));
                                                                                                                            }
                                                                                                                            if (eVar.M()) {
                                                                                                                            }
                                                                                                                            t24 t24VarW = this.a.d().w();
                                                                                                                            Object objZ = w24.z(this.d);
                                                                                                                            if (eVar.M()) {
                                                                                                                                numValueOf2 = Integer.valueOf(eVar.D());
                                                                                                                            } else {
                                                                                                                                numValueOf2 = null;
                                                                                                                            }
                                                                                                                            t24VarW.c("Invalid property filter ID. appId, id", objZ, String.valueOf(numValueOf2));
                                                                                                                            this.e.add(num4);
                                                                                                                            map5 = map5;
                                                                                                                            str6 = str6;
                                                                                                                        } else {
                                                                                                                            map5 = map5;
                                                                                                                            str6 = str6;
                                                                                                                        }
                                                                                                                        if (!zK) {
                                                                                                                            this.e.add(num4);
                                                                                                                        }
                                                                                                                        map5 = map5;
                                                                                                                        str6 = str6;
                                                                                                                        n(num4).c(in4Var);
                                                                                                                        map5 = map5;
                                                                                                                        str6 = str6;
                                                                                                                    }
                                                                                                                }
                                                                                                                it4 = it5;
                                                                                                            }
                                                                                                        } else {
                                                                                                            it5 = it4;
                                                                                                            arrayList3 = list5;
                                                                                                        }
                                                                                                        arrayList3.add(eVar2);
                                                                                                        str9 = str8;
                                                                                                    } catch (IOException e13) {
                                                                                                        it5 = it4;
                                                                                                        str9 = str8;
                                                                                                        mt3VarV2.a.d().r().c("Failed to merge filter", w24.z(str9), e13);
                                                                                                    }
                                                                                                    try {
                                                                                                        if (!cursorQuery2.moveToNext()) {
                                                                                                            break;
                                                                                                        }
                                                                                                        it4 = it5;
                                                                                                        str8 = str9;
                                                                                                    } catch (SQLiteException e14) {
                                                                                                        e = e14;
                                                                                                        mt3VarV2.a.d().r().c("Database error querying filters. appId", w24.z(str9), e);
                                                                                                        map5 = Collections.EMPTY_MAP;
                                                                                                        if (cursorQuery2 != null) {
                                                                                                            cursorQuery2.close();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                cursorQuery2.close();
                                                                                                map5 = w6Var5;
                                                                                            } else {
                                                                                                it5 = it4;
                                                                                                map5 = Collections.EMPTY_MAP;
                                                                                                cursorQuery2.close();
                                                                                            }
                                                                                        } catch (SQLiteException e15) {
                                                                                            e = e15;
                                                                                            it5 = it4;
                                                                                        }
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                        cursor2 = cursorQuery2;
                                                                                        if (cursor2 != null) {
                                                                                            cursor2.close();
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                } catch (SQLiteException e16) {
                                                                                    e = e16;
                                                                                    it5 = it4;
                                                                                    str9 = str8;
                                                                                    cursorQuery2 = null;
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    cursor2 = null;
                                                                                }
                                                                                w6Var4.put(strI, map5);
                                                                            } else {
                                                                                it5 = it4;
                                                                            }
                                                                            while (r4.hasNext()) {
                                                                                int iIntValue3 = num4.intValue();
                                                                                if (this.e.contains(num4)) {
                                                                                    this.a.d().v().b(str6, num4);
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                it6 = ((List) map5.get(num4)).iterator();
                                                                                zK = true;
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        eVar = (e) it6.next();
                                                                                        if (Log.isLoggable(this.a.d().D(), 2)) {
                                                                                            t24 t24VarV2 = this.a.d().v();
                                                                                            if (eVar.M()) {
                                                                                                numValueOf3 = Integer.valueOf(eVar.D());
                                                                                            } else {
                                                                                                numValueOf3 = null;
                                                                                            }
                                                                                            t24VarV2.d("Evaluating filter. audience, filter, property", num4, numValueOf3, this.a.D().f(eVar.H()));
                                                                                            this.a.d().v().b("Filter definition", this.b.g0().H(eVar));
                                                                                        }
                                                                                        if (eVar.M()) {
                                                                                        }
                                                                                        t24 t24VarW2 = this.a.d().w();
                                                                                        Object objZ2 = w24.z(this.d);
                                                                                        if (eVar.M()) {
                                                                                            numValueOf2 = Integer.valueOf(eVar.D());
                                                                                        } else {
                                                                                            numValueOf2 = null;
                                                                                        }
                                                                                        t24VarW2.c("Invalid property filter ID. appId, id", objZ2, String.valueOf(numValueOf2));
                                                                                        this.e.add(num4);
                                                                                        map5 = map5;
                                                                                        str6 = str6;
                                                                                    } else {
                                                                                        map5 = map5;
                                                                                        str6 = str6;
                                                                                    }
                                                                                    if (!zK) {
                                                                                        this.e.add(num4);
                                                                                    }
                                                                                    map5 = map5;
                                                                                    str6 = str6;
                                                                                    n(num4).c(in4Var);
                                                                                    map5 = map5;
                                                                                    str6 = str6;
                                                                                }
                                                                            }
                                                                            it4 = it5;
                                                                        }
                                                                    }
                                                                    arrayList2 = new ArrayList();
                                                                    Set<Integer> setKeySet = this.f.keySet();
                                                                    setKeySet.removeAll(this.e);
                                                                    for (Integer num5 : setKeySet) {
                                                                        int iIntValue4 = num5.intValue();
                                                                        pm4 pm4Var = (pm4) this.f.get(num5);
                                                                        c82.h(pm4Var);
                                                                        m mVarA = pm4Var.a(iIntValue4);
                                                                        arrayList2.add(mVarA);
                                                                        mt3VarV = this.b.V();
                                                                        str7 = this.d;
                                                                        v vVarG = mVarA.G();
                                                                        mt3VarV.i();
                                                                        mt3VarV.h();
                                                                        c82.d(str7);
                                                                        c82.h(vVarG);
                                                                        byte[] bArrJ = vVarG.j();
                                                                        contentValues = new ContentValues();
                                                                        contentValues.put("app_id", str7);
                                                                        contentValues.put(str5, num5);
                                                                        contentValues.put("current_results", bArrJ);
                                                                        try {
                                                                            try {
                                                                                if (mt3VarV.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                    mt3VarV.a.d().r().b("Failed to insert filter results (got -1). appId", w24.z(str7));
                                                                                }
                                                                            } catch (SQLiteException e17) {
                                                                                e = e17;
                                                                                mt3VarV.a.d().r().c("Error storing filter results. appId", w24.z(str7), e);
                                                                            }
                                                                        } catch (SQLiteException e18) {
                                                                            e = e18;
                                                                        }
                                                                    }
                                                                    return arrayList2;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                r5 = sQLiteDatabaseP;
                                                                if (r5 != 0) {
                                                                    r5.close();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (SQLiteException e19) {
                                                            e = e19;
                                                            cursorRawQuery = null;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            r5 = 0;
                                                            if (r5 != 0) {
                                                                r5.close();
                                                            }
                                                            throw th;
                                                        }
                                                        cursorRawQuery.close();
                                                        c82.d(str17);
                                                        c82.h(map2);
                                                        w6Var3 = new w6();
                                                        if (!map2.isEmpty()) {
                                                            it2 = map2.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                num = (Integer) it2.next();
                                                                num.intValue();
                                                                vVar3 = (v) map2.get(num);
                                                                list4 = (List) w6Var2.get(num);
                                                                if (list4 != null) {
                                                                }
                                                                map4 = w6Var2;
                                                                it3 = it2;
                                                                w6Var3.put(num, vVar3);
                                                                w6Var2 = map4;
                                                                hashSet = hashSet;
                                                                it2 = it3;
                                                            }
                                                        }
                                                        hashSet2 = hashSet;
                                                        map3 = w6Var3;
                                                    } else {
                                                        hashSet2 = hashSet;
                                                        map3 = map2;
                                                    }
                                                    while (r16.hasNext()) {
                                                        num2.intValue();
                                                        vVar = (v) map3.get(num2);
                                                        bitSet = new BitSet();
                                                        bitSet2 = new BitSet();
                                                        w6Var = new w6();
                                                        if (vVar != null) {
                                                            while (r7.hasNext()) {
                                                                if (nVar.K()) {
                                                                    Map map12 = map3;
                                                                    Integer numValueOf8 = Integer.valueOf(nVar.D());
                                                                    if (nVar.J()) {
                                                                        lValueOf = Long.valueOf(nVar.E());
                                                                    } else {
                                                                        lValueOf = null;
                                                                    }
                                                                    w6Var.put(numValueOf8, lValueOf);
                                                                    map3 = map12;
                                                                }
                                                            }
                                                        }
                                                        Map map13 = map3;
                                                        w6 w6Var11 = new w6();
                                                        if (vVar != null) {
                                                            it = vVar.M().iterator();
                                                            while (it.hasNext()) {
                                                                wVar = (w) it.next();
                                                                if (!wVar.L()) {
                                                                }
                                                            }
                                                        }
                                                        vVar2 = vVar;
                                                        if (vVar2 != null) {
                                                            i3 = 0;
                                                            while (i3 < vVar2.G() * 64) {
                                                                if (mf4.N(vVar2.N(), i3)) {
                                                                    z3 = zB;
                                                                    this.a.d().v().c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i3));
                                                                    bitSet2.set(i3);
                                                                    if (mf4.N(vVar2.L(), i3)) {
                                                                        bitSet.set(i3);
                                                                    }
                                                                    i3++;
                                                                    zB = z3;
                                                                } else {
                                                                    z3 = zB;
                                                                }
                                                                w6Var.remove(Integer.valueOf(i3));
                                                                i3++;
                                                                zB = z3;
                                                            }
                                                        }
                                                        boolean z5 = zB;
                                                        v vVar5 = (v) map2.get(num2);
                                                        if (!zB2) {
                                                        }
                                                        this.f.put(num2, new pm4(this, this.d, vVar5, bitSet, bitSet2, w6Var, w6Var11, null));
                                                        str2 = str2;
                                                        map = map;
                                                        str14 = str14;
                                                        map2 = map2;
                                                        zB = z5;
                                                        map3 = map13;
                                                    }
                                                }
                                                str4 = str2;
                                                str5 = str14;
                                                str6 = "Skipping failed audience ID";
                                                if (!list.isEmpty()) {
                                                    wm4Var = new wm4(this, null);
                                                    w6Var6 = new w6();
                                                    it7 = list.iterator();
                                                    while (it7.hasNext()) {
                                                        oVar = (o) it7.next();
                                                        oVarA = wm4Var.a(this.d, oVar);
                                                        if (oVarA != null) {
                                                            mt3VarV3 = this.b.V();
                                                            str10 = this.d;
                                                            strK = oVarA.K();
                                                            yt3VarV = mt3VarV3.V(str10, oVar.K());
                                                            if (yt3VarV == null) {
                                                                mt3VarV3.a.d().w().c("Event aggregate wasn't created during raw event logging. appId, event", w24.z(str10), mt3VarV3.a.D().d(strK));
                                                                yt3Var = new yt3(str10, oVar.K(), 1L, 1L, 1L, oVar.G(), 0L, null, null, null, null);
                                                            } else {
                                                                yt3Var = new yt3(yt3VarV.a, yt3VarV.b, yt3VarV.c + 1, yt3VarV.d + 1, yt3VarV.e + 1, yt3VarV.f, yt3VarV.g, yt3VarV.h, yt3VarV.i, yt3VarV.j, yt3VarV.k);
                                                            }
                                                            this.b.V().q(yt3Var);
                                                            j = yt3Var.c;
                                                            strK2 = oVarA.K();
                                                            map6 = (Map) w6Var6.get(strK2);
                                                            if (map6 == null) {
                                                                mt3VarV4 = this.b.V();
                                                                str11 = this.d;
                                                                mt3VarV4.i();
                                                                mt3VarV4.h();
                                                                c82.d(str11);
                                                                c82.d(strK2);
                                                                w6Var7 = new w6();
                                                                yt3Var2 = yt3Var;
                                                                cursorQuery3 = mt3VarV4.P().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str11, strK2}, null, null, null);
                                                                if (cursorQuery3.moveToFirst()) {
                                                                    j2 = j;
                                                                    do {
                                                                        b bVar5 = (b) ((g24) mf4.E(b.F(), cursorQuery3.getBlob(1))).o();
                                                                        numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                        arrayList4 = (List) w6Var7.get(numValueOf5);
                                                                        if (arrayList4 == null) {
                                                                            arrayList4 = new ArrayList();
                                                                            w6Var7.put(numValueOf5, arrayList4);
                                                                        }
                                                                        arrayList4.add(bVar5);
                                                                    } while (cursorQuery3.moveToNext());
                                                                    cursorQuery3.close();
                                                                    map6 = w6Var7;
                                                                } else {
                                                                    j2 = j;
                                                                    map6 = Collections.EMPTY_MAP;
                                                                    cursorQuery3.close();
                                                                }
                                                                w6Var6.put(strK2, map6);
                                                            } else {
                                                                yt3Var2 = yt3Var;
                                                                j2 = j;
                                                            }
                                                            while (r3.hasNext()) {
                                                                iIntValue = num3.intValue();
                                                                if (this.e.contains(num3)) {
                                                                    this.a.d().v().b("Skipping failed audience ID", num3);
                                                                } else {
                                                                    it8 = ((List) map6.get(num3)).iterator();
                                                                    zK2 = true;
                                                                    while (true) {
                                                                        if (!it8.hasNext()) {
                                                                            map7 = map6;
                                                                            break;
                                                                        }
                                                                        b bVar6 = (b) it8.next();
                                                                        bn4Var = new bn4(this, this.d, iIntValue, bVar6);
                                                                        map7 = map6;
                                                                        zK2 = bn4Var.k(this.g, this.h, oVarA, j2, yt3Var2, o(iIntValue, bVar6.E()));
                                                                        if (!zK2) {
                                                                            this.e.add(num3);
                                                                            break;
                                                                        }
                                                                        n(num3).c(bn4Var);
                                                                        map6 = map7;
                                                                    }
                                                                    if (!zK2) {
                                                                        this.e.add(num3);
                                                                    }
                                                                    map6 = map7;
                                                                }
                                                            }
                                                            it7 = it7;
                                                            wm4Var = wm4Var;
                                                        }
                                                    }
                                                }
                                                if (!list2.isEmpty()) {
                                                    w6Var4 = new w6();
                                                    it4 = list2.iterator();
                                                    while (it4.hasNext()) {
                                                        x xVar2 = (x) it4.next();
                                                        strI = xVar2.I();
                                                        map5 = (Map) w6Var4.get(strI);
                                                        if (map5 == null) {
                                                            mt3VarV2 = this.b.V();
                                                            str8 = this.d;
                                                            mt3VarV2.i();
                                                            mt3VarV2.h();
                                                            c82.d(str8);
                                                            c82.d(strI);
                                                            w6Var5 = new w6();
                                                            cursorQuery2 = mt3VarV2.P().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strI}, null, null, null);
                                                            if (cursorQuery2.moveToFirst()) {
                                                                while (true) {
                                                                    e eVar3 = (e) ((v24) mf4.E(e.F(), cursorQuery2.getBlob(1))).o();
                                                                    numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                    list5 = (List) w6Var5.get(numValueOf4);
                                                                    if (list5 == null) {
                                                                        it5 = it4;
                                                                        arrayList3 = new ArrayList();
                                                                        w6Var5.put(numValueOf4, arrayList3);
                                                                    } else {
                                                                        it5 = it4;
                                                                        arrayList3 = list5;
                                                                    }
                                                                    arrayList3.add(eVar3);
                                                                    str9 = str8;
                                                                    if (!cursorQuery2.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    it4 = it5;
                                                                    str8 = str9;
                                                                }
                                                                cursorQuery2.close();
                                                                map5 = w6Var5;
                                                            } else {
                                                                it5 = it4;
                                                                map5 = Collections.EMPTY_MAP;
                                                                cursorQuery2.close();
                                                            }
                                                            w6Var4.put(strI, map5);
                                                        } else {
                                                            it5 = it4;
                                                        }
                                                        while (r4.hasNext()) {
                                                            int iIntValue5 = num4.intValue();
                                                            if (this.e.contains(num4)) {
                                                                this.a.d().v().b(str6, num4);
                                                                break;
                                                                break;
                                                            }
                                                            it6 = ((List) map5.get(num4)).iterator();
                                                            zK = true;
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    eVar = (e) it6.next();
                                                                    if (Log.isLoggable(this.a.d().D(), 2)) {
                                                                        t24 t24VarV3 = this.a.d().v();
                                                                        if (eVar.M()) {
                                                                            numValueOf3 = Integer.valueOf(eVar.D());
                                                                        } else {
                                                                            numValueOf3 = null;
                                                                        }
                                                                        t24VarV3.d("Evaluating filter. audience, filter, property", num4, numValueOf3, this.a.D().f(eVar.H()));
                                                                        this.a.d().v().b("Filter definition", this.b.g0().H(eVar));
                                                                    }
                                                                    if (eVar.M()) {
                                                                    }
                                                                    t24 t24VarW3 = this.a.d().w();
                                                                    Object objZ3 = w24.z(this.d);
                                                                    if (eVar.M()) {
                                                                        numValueOf2 = Integer.valueOf(eVar.D());
                                                                    } else {
                                                                        numValueOf2 = null;
                                                                    }
                                                                    t24VarW3.c("Invalid property filter ID. appId, id", objZ3, String.valueOf(numValueOf2));
                                                                    this.e.add(num4);
                                                                    map5 = map5;
                                                                    str6 = str6;
                                                                } else {
                                                                    map5 = map5;
                                                                    str6 = str6;
                                                                }
                                                                if (!zK) {
                                                                    this.e.add(num4);
                                                                }
                                                                map5 = map5;
                                                                str6 = str6;
                                                                n(num4).c(in4Var);
                                                                map5 = map5;
                                                                str6 = str6;
                                                            }
                                                        }
                                                        it4 = it5;
                                                    }
                                                }
                                                arrayList2 = new ArrayList();
                                                Set<Integer> setKeySet2 = this.f.keySet();
                                                setKeySet2.removeAll(this.e);
                                                while (r3.hasNext()) {
                                                    int iIntValue6 = num5.intValue();
                                                    pm4 pm4Var2 = (pm4) this.f.get(num5);
                                                    c82.h(pm4Var2);
                                                    m mVarA2 = pm4Var2.a(iIntValue6);
                                                    arrayList2.add(mVarA2);
                                                    mt3VarV = this.b.V();
                                                    str7 = this.d;
                                                    v vVarG2 = mVarA2.G();
                                                    mt3VarV.i();
                                                    mt3VarV.h();
                                                    c82.d(str7);
                                                    c82.h(vVarG2);
                                                    byte[] bArrJ2 = vVarG2.j();
                                                    contentValues = new ContentValues();
                                                    contentValues.put("app_id", str7);
                                                    contentValues.put(str5, num5);
                                                    contentValues.put("current_results", bArrJ2);
                                                    if (mt3VarV.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                        mt3VarV.a.d().r().b("Failed to insert filter results (got -1). appId", w24.z(str7));
                                                    }
                                                }
                                                return arrayList2;
                                            }
                                        }
                                        try {
                                            if (!cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            z = z2;
                                            str13 = str2;
                                            str14 = str14;
                                        } catch (SQLiteException e20) {
                                            e = e20;
                                            mt3VarV7.a.d().r().c("Database error querying filter results. appId", w24.z(str16), e);
                                            Map map14 = Collections.EMPTY_MAP;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map2 = map14;
                                        }
                                    }
                                    cursorQuery.close();
                                    map2 = w6Var8;
                                } else {
                                    Map map15 = Collections.EMPTY_MAP;
                                    cursorQuery.close();
                                    map2 = map15;
                                    z2 = z;
                                    str2 = "data";
                                    str14 = "audience_id";
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e21) {
                            e = e21;
                            z2 = z;
                            str2 = "data";
                        }
                        if (!map2.isEmpty()) {
                            hashSet = new HashSet(map2.keySet());
                            if (z2) {
                                String str18 = this.d;
                                mt3 mt3VarV9 = this.b.V();
                                str3 = this.d;
                                mt3VarV9.i();
                                mt3VarV9.h();
                                c82.d(str3);
                                w6Var2 = new w6();
                                sQLiteDatabaseP = mt3VarV9.P();
                                cursorRawQuery = sQLiteDatabaseP.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                        arrayList = (List) w6Var2.get(numValueOf);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            w6Var2.put(numValueOf, arrayList);
                                        }
                                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    w6Var2 = Collections.EMPTY_MAP;
                                }
                                cursorRawQuery.close();
                                c82.d(str18);
                                c82.h(map2);
                                w6Var3 = new w6();
                                if (!map2.isEmpty()) {
                                    it2 = map2.keySet().iterator();
                                    while (it2.hasNext()) {
                                        num = (Integer) it2.next();
                                        num.intValue();
                                        vVar3 = (v) map2.get(num);
                                        list4 = (List) w6Var2.get(num);
                                        if (list4 != null) {
                                        }
                                        map4 = w6Var2;
                                        it3 = it2;
                                        w6Var3.put(num, vVar3);
                                        w6Var2 = map4;
                                        hashSet = hashSet;
                                        it2 = it3;
                                    }
                                }
                                hashSet2 = hashSet;
                                map3 = w6Var3;
                            } else {
                                hashSet2 = hashSet;
                                map3 = map2;
                            }
                            while (r16.hasNext()) {
                                num2.intValue();
                                vVar = (v) map3.get(num2);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                w6Var = new w6();
                                if (vVar != null) {
                                    while (r7.hasNext()) {
                                        if (nVar.K()) {
                                            Map map16 = map3;
                                            Integer numValueOf9 = Integer.valueOf(nVar.D());
                                            if (nVar.J()) {
                                                lValueOf = Long.valueOf(nVar.E());
                                            } else {
                                                lValueOf = null;
                                            }
                                            w6Var.put(numValueOf9, lValueOf);
                                            map3 = map16;
                                        }
                                    }
                                }
                                Map map17 = map3;
                                w6 w6Var12 = new w6();
                                if (vVar != null) {
                                    it = vVar.M().iterator();
                                    while (it.hasNext()) {
                                        wVar = (w) it.next();
                                        if (!wVar.L()) {
                                        }
                                    }
                                }
                                vVar2 = vVar;
                                if (vVar2 != null) {
                                    i3 = 0;
                                    while (i3 < vVar2.G() * 64) {
                                        if (mf4.N(vVar2.N(), i3)) {
                                            z3 = zB;
                                            this.a.d().v().c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i3));
                                            bitSet2.set(i3);
                                            if (mf4.N(vVar2.L(), i3)) {
                                                bitSet.set(i3);
                                            }
                                            i3++;
                                            zB = z3;
                                        } else {
                                            z3 = zB;
                                        }
                                        w6Var.remove(Integer.valueOf(i3));
                                        i3++;
                                        zB = z3;
                                    }
                                }
                                boolean z6 = zB;
                                v vVar6 = (v) map2.get(num2);
                                if (!zB2) {
                                }
                                this.f.put(num2, new pm4(this, this.d, vVar6, bitSet, bitSet2, w6Var, w6Var12, null));
                                str2 = str2;
                                map = map;
                                str14 = str14;
                                map2 = map2;
                                zB = z6;
                                map3 = map17;
                            }
                        }
                        str4 = str2;
                        str5 = str14;
                        str6 = "Skipping failed audience ID";
                        if (!list.isEmpty()) {
                            wm4Var = new wm4(this, null);
                            w6Var6 = new w6();
                            it7 = list.iterator();
                            while (it7.hasNext()) {
                                oVar = (o) it7.next();
                                oVarA = wm4Var.a(this.d, oVar);
                                if (oVarA != null) {
                                    mt3VarV3 = this.b.V();
                                    str10 = this.d;
                                    strK = oVarA.K();
                                    yt3VarV = mt3VarV3.V(str10, oVar.K());
                                    if (yt3VarV == null) {
                                        mt3VarV3.a.d().w().c("Event aggregate wasn't created during raw event logging. appId, event", w24.z(str10), mt3VarV3.a.D().d(strK));
                                        yt3Var = new yt3(str10, oVar.K(), 1L, 1L, 1L, oVar.G(), 0L, null, null, null, null);
                                    } else {
                                        yt3Var = new yt3(yt3VarV.a, yt3VarV.b, yt3VarV.c + 1, yt3VarV.d + 1, yt3VarV.e + 1, yt3VarV.f, yt3VarV.g, yt3VarV.h, yt3VarV.i, yt3VarV.j, yt3VarV.k);
                                    }
                                    this.b.V().q(yt3Var);
                                    j = yt3Var.c;
                                    strK2 = oVarA.K();
                                    map6 = (Map) w6Var6.get(strK2);
                                    if (map6 == null) {
                                        mt3VarV4 = this.b.V();
                                        str11 = this.d;
                                        mt3VarV4.i();
                                        mt3VarV4.h();
                                        c82.d(str11);
                                        c82.d(strK2);
                                        w6Var7 = new w6();
                                        yt3Var2 = yt3Var;
                                        cursorQuery3 = mt3VarV4.P().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str11, strK2}, null, null, null);
                                        if (cursorQuery3.moveToFirst()) {
                                            j2 = j;
                                            do {
                                                b bVar7 = (b) ((g24) mf4.E(b.F(), cursorQuery3.getBlob(1))).o();
                                                numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                arrayList4 = (List) w6Var7.get(numValueOf5);
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                    w6Var7.put(numValueOf5, arrayList4);
                                                }
                                                arrayList4.add(bVar7);
                                            } while (cursorQuery3.moveToNext());
                                            cursorQuery3.close();
                                            map6 = w6Var7;
                                        } else {
                                            j2 = j;
                                            map6 = Collections.EMPTY_MAP;
                                            cursorQuery3.close();
                                        }
                                        w6Var6.put(strK2, map6);
                                    } else {
                                        yt3Var2 = yt3Var;
                                        j2 = j;
                                    }
                                    while (r3.hasNext()) {
                                        iIntValue = num3.intValue();
                                        if (this.e.contains(num3)) {
                                            this.a.d().v().b("Skipping failed audience ID", num3);
                                        } else {
                                            it8 = ((List) map6.get(num3)).iterator();
                                            zK2 = true;
                                            while (true) {
                                                if (!it8.hasNext()) {
                                                    map7 = map6;
                                                    break;
                                                }
                                                b bVar8 = (b) it8.next();
                                                bn4Var = new bn4(this, this.d, iIntValue, bVar8);
                                                map7 = map6;
                                                zK2 = bn4Var.k(this.g, this.h, oVarA, j2, yt3Var2, o(iIntValue, bVar8.E()));
                                                if (!zK2) {
                                                    this.e.add(num3);
                                                    break;
                                                }
                                                n(num3).c(bn4Var);
                                                map6 = map7;
                                            }
                                            if (!zK2) {
                                                this.e.add(num3);
                                            }
                                            map6 = map7;
                                        }
                                    }
                                    it7 = it7;
                                    wm4Var = wm4Var;
                                }
                            }
                        }
                        if (!list2.isEmpty()) {
                            w6Var4 = new w6();
                            it4 = list2.iterator();
                            while (it4.hasNext()) {
                                x xVar3 = (x) it4.next();
                                strI = xVar3.I();
                                map5 = (Map) w6Var4.get(strI);
                                if (map5 == null) {
                                    mt3VarV2 = this.b.V();
                                    str8 = this.d;
                                    mt3VarV2.i();
                                    mt3VarV2.h();
                                    c82.d(str8);
                                    c82.d(strI);
                                    w6Var5 = new w6();
                                    cursorQuery2 = mt3VarV2.P().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strI}, null, null, null);
                                    if (cursorQuery2.moveToFirst()) {
                                        while (true) {
                                            e eVar4 = (e) ((v24) mf4.E(e.F(), cursorQuery2.getBlob(1))).o();
                                            numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                                            list5 = (List) w6Var5.get(numValueOf4);
                                            if (list5 == null) {
                                                it5 = it4;
                                                arrayList3 = new ArrayList();
                                                w6Var5.put(numValueOf4, arrayList3);
                                            } else {
                                                it5 = it4;
                                                arrayList3 = list5;
                                            }
                                            arrayList3.add(eVar4);
                                            str9 = str8;
                                            if (!cursorQuery2.moveToNext()) {
                                                break;
                                                break;
                                            }
                                            it4 = it5;
                                            str8 = str9;
                                        }
                                        cursorQuery2.close();
                                        map5 = w6Var5;
                                    } else {
                                        it5 = it4;
                                        map5 = Collections.EMPTY_MAP;
                                        cursorQuery2.close();
                                    }
                                    w6Var4.put(strI, map5);
                                } else {
                                    it5 = it4;
                                }
                                while (r4.hasNext()) {
                                    int iIntValue7 = num4.intValue();
                                    if (this.e.contains(num4)) {
                                        this.a.d().v().b(str6, num4);
                                        break;
                                        break;
                                    }
                                    it6 = ((List) map5.get(num4)).iterator();
                                    zK = true;
                                    while (true) {
                                        if (it6.hasNext()) {
                                            eVar = (e) it6.next();
                                            if (Log.isLoggable(this.a.d().D(), 2)) {
                                                t24 t24VarV4 = this.a.d().v();
                                                if (eVar.M()) {
                                                    numValueOf3 = Integer.valueOf(eVar.D());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                t24VarV4.d("Evaluating filter. audience, filter, property", num4, numValueOf3, this.a.D().f(eVar.H()));
                                                this.a.d().v().b("Filter definition", this.b.g0().H(eVar));
                                            }
                                            if (eVar.M()) {
                                            }
                                            t24 t24VarW4 = this.a.d().w();
                                            Object objZ4 = w24.z(this.d);
                                            if (eVar.M()) {
                                                numValueOf2 = Integer.valueOf(eVar.D());
                                            } else {
                                                numValueOf2 = null;
                                            }
                                            t24VarW4.c("Invalid property filter ID. appId, id", objZ4, String.valueOf(numValueOf2));
                                            this.e.add(num4);
                                            map5 = map5;
                                            str6 = str6;
                                        } else {
                                            map5 = map5;
                                            str6 = str6;
                                        }
                                        if (!zK) {
                                            this.e.add(num4);
                                        }
                                        map5 = map5;
                                        str6 = str6;
                                        n(num4).c(in4Var);
                                        map5 = map5;
                                        str6 = str6;
                                    }
                                }
                                it4 = it5;
                            }
                        }
                        arrayList2 = new ArrayList();
                        Set<Integer> setKeySet3 = this.f.keySet();
                        setKeySet3.removeAll(this.e);
                        while (r3.hasNext()) {
                            int iIntValue8 = num5.intValue();
                            pm4 pm4Var3 = (pm4) this.f.get(num5);
                            c82.h(pm4Var3);
                            m mVarA3 = pm4Var3.a(iIntValue8);
                            arrayList2.add(mVarA3);
                            mt3VarV = this.b.V();
                            str7 = this.d;
                            v vVarG3 = mVarA3.G();
                            mt3VarV.i();
                            mt3VarV.h();
                            c82.d(str7);
                            c82.h(vVarG3);
                            byte[] bArrJ3 = vVarG3.j();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str7);
                            contentValues.put(str5, num5);
                            contentValues.put("current_results", bArrJ3);
                            if (mt3VarV.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                mt3VarV.a.d().r().b("Failed to insert filter results (got -1). appId", w24.z(str7));
                            }
                        }
                        return arrayList2;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    r6 = obj;
                    if (r6 != 0) {
                        r6.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e22) {
                e = e22;
                cursorQuery4 = null;
            } catch (Throwable th9) {
                th = th9;
                r6 = 0;
                if (r6 != 0) {
                    r6.close();
                }
                throw th;
            }
        } else {
            map = map8;
        }
        mt3 mt3VarV10 = this.b.V();
        String str19 = this.d;
        mt3VarV10.i();
        mt3VarV10.h();
        c82.d(str19);
        try {
            cursorQuery = mt3VarV10.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str19}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                Map map18 = Collections.EMPTY_MAP;
                cursorQuery.close();
                map2 = map18;
                z2 = z;
                str2 = "data";
                str14 = "audience_id";
            } else {
                w6Var8 = new w6();
                while (true) {
                    i4 = cursorQuery.getInt(0);
                    w6Var8.put(Integer.valueOf(i4), (v) ((w54) mf4.E(v.H(), cursorQuery.getBlob(1))).o());
                    z2 = z;
                    str2 = str13;
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    z = z2;
                    str13 = str2;
                    str14 = str14;
                }
                cursorQuery.close();
                map2 = w6Var8;
            }
        } catch (SQLiteException e23) {
            e = e23;
            z2 = z;
            str2 = "data";
            str14 = "audience_id";
            cursorQuery = null;
        } catch (Throwable th10) {
            th = th10;
            cursor = null;
        }
        if (!map2.isEmpty()) {
            hashSet = new HashSet(map2.keySet());
            if (z2) {
                String str110 = this.d;
                mt3 mt3VarV11 = this.b.V();
                str3 = this.d;
                mt3VarV11.i();
                mt3VarV11.h();
                c82.d(str3);
                w6Var2 = new w6();
                sQLiteDatabaseP = mt3VarV11.P();
                cursorRawQuery = sQLiteDatabaseP.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                        arrayList = (List) w6Var2.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            w6Var2.put(numValueOf, arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                } else {
                    w6Var2 = Collections.EMPTY_MAP;
                }
                cursorRawQuery.close();
                c82.d(str110);
                c82.h(map2);
                w6Var3 = new w6();
                if (!map2.isEmpty()) {
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.intValue();
                        vVar3 = (v) map2.get(num);
                        list4 = (List) w6Var2.get(num);
                        if (list4 != null || list4.isEmpty()) {
                            map4 = w6Var2;
                            it3 = it2;
                            w6Var3.put(num, vVar3);
                            w6Var2 = map4;
                            hashSet = hashSet;
                            it2 = it3;
                        } else {
                            map4 = w6Var2;
                            List listI = this.b.g0().I(vVar3.L(), list4);
                            if (listI.isEmpty()) {
                                w6Var2 = map4;
                            } else {
                                w54 w54Var = (w54) vVar3.m();
                                w54Var.x();
                                w54Var.t(listI);
                                List listI2 = this.b.g0().I(vVar3.N(), list4);
                                w54Var.z();
                                w54Var.v(listI2);
                                ArrayList arrayList6 = new ArrayList();
                                Iterator it10 = vVar3.K().iterator();
                                while (it10.hasNext()) {
                                    Iterator it11 = it10;
                                    n nVar2 = (n) it10.next();
                                    Iterator it12 = it2;
                                    if (!list4.contains(Integer.valueOf(nVar2.D()))) {
                                        arrayList6.add(nVar2);
                                    }
                                    it10 = it11;
                                    it2 = it12;
                                }
                                it3 = it2;
                                w54Var.w();
                                w54Var.s(arrayList6);
                                ArrayList arrayList7 = new ArrayList();
                                for (w wVar2 : vVar3.M()) {
                                    if (!list4.contains(Integer.valueOf(wVar2.E()))) {
                                        arrayList7.add(wVar2);
                                    }
                                }
                                w54Var.y();
                                w54Var.u(arrayList7);
                                w6Var3.put(num, (v) w54Var.o());
                                w6Var2 = map4;
                                hashSet = hashSet;
                                it2 = it3;
                            }
                        }
                    }
                }
                hashSet2 = hashSet;
                map3 = w6Var3;
            } else {
                hashSet2 = hashSet;
                map3 = map2;
            }
            while (r16.hasNext()) {
                num2.intValue();
                vVar = (v) map3.get(num2);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                w6Var = new w6();
                if (vVar != null && vVar.D() != 0) {
                    while (r7.hasNext()) {
                        if (nVar.K()) {
                            Map map19 = map3;
                            Integer numValueOf10 = Integer.valueOf(nVar.D());
                            if (nVar.J()) {
                                lValueOf = Long.valueOf(nVar.E());
                            } else {
                                lValueOf = null;
                            }
                            w6Var.put(numValueOf10, lValueOf);
                            map3 = map19;
                        }
                    }
                }
                Map map110 = map3;
                w6 w6Var13 = new w6();
                if (vVar != null && vVar.F() != 0) {
                    it = vVar.M().iterator();
                    while (it.hasNext()) {
                        wVar = (w) it.next();
                        if (!wVar.L() && wVar.D() > 0) {
                            w6Var13.put(Integer.valueOf(wVar.E()), Long.valueOf(wVar.F(wVar.D() - 1)));
                            it = it;
                            vVar = vVar;
                        }
                    }
                }
                vVar2 = vVar;
                if (vVar2 != null) {
                    i3 = 0;
                    while (i3 < vVar2.G() * 64) {
                        if (mf4.N(vVar2.N(), i3)) {
                            z3 = zB;
                            this.a.d().v().c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (mf4.N(vVar2.L(), i3)) {
                                bitSet.set(i3);
                            }
                            i3++;
                            zB = z3;
                        } else {
                            z3 = zB;
                        }
                        w6Var.remove(Integer.valueOf(i3));
                        i3++;
                        zB = z3;
                    }
                }
                boolean z7 = zB;
                v vVar7 = (v) map2.get(num2);
                if (!zB2 && z7 && (list3 = (List) map.get(num2)) != null && this.h != null && this.g != null) {
                    Iterator it13 = list3.iterator();
                    while (it13.hasNext()) {
                        b bVar9 = (b) it13.next();
                        int iE = bVar9.E();
                        Iterator it14 = it13;
                        long jLongValue = this.h.longValue() / 1000;
                        if (bVar9.O()) {
                            jLongValue = this.g.longValue() / 1000;
                        }
                        Integer numValueOf11 = Integer.valueOf(iE);
                        if (w6Var.containsKey(numValueOf11)) {
                            w6Var.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                        if (w6Var13.containsKey(numValueOf11)) {
                            w6Var13.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                        it13 = it14;
                    }
                }
                this.f.put(num2, new pm4(this, this.d, vVar7, bitSet, bitSet2, w6Var, w6Var13, null));
                str2 = str2;
                map = map;
                str14 = str14;
                map2 = map2;
                zB = z7;
                map3 = map110;
            }
        }
        str4 = str2;
        str5 = str14;
        str6 = "Skipping failed audience ID";
        if (!list.isEmpty()) {
            wm4Var = new wm4(this, null);
            w6Var6 = new w6();
            it7 = list.iterator();
            while (it7.hasNext()) {
                oVar = (o) it7.next();
                oVarA = wm4Var.a(this.d, oVar);
                if (oVarA != null) {
                    mt3VarV3 = this.b.V();
                    str10 = this.d;
                    strK = oVarA.K();
                    yt3VarV = mt3VarV3.V(str10, oVar.K());
                    if (yt3VarV == null) {
                        mt3VarV3.a.d().w().c("Event aggregate wasn't created during raw event logging. appId, event", w24.z(str10), mt3VarV3.a.D().d(strK));
                        yt3Var = new yt3(str10, oVar.K(), 1L, 1L, 1L, oVar.G(), 0L, null, null, null, null);
                    } else {
                        yt3Var = new yt3(yt3VarV.a, yt3VarV.b, yt3VarV.c + 1, yt3VarV.d + 1, yt3VarV.e + 1, yt3VarV.f, yt3VarV.g, yt3VarV.h, yt3VarV.i, yt3VarV.j, yt3VarV.k);
                    }
                    this.b.V().q(yt3Var);
                    j = yt3Var.c;
                    strK2 = oVarA.K();
                    map6 = (Map) w6Var6.get(strK2);
                    if (map6 == null) {
                        mt3VarV4 = this.b.V();
                        str11 = this.d;
                        mt3VarV4.i();
                        mt3VarV4.h();
                        c82.d(str11);
                        c82.d(strK2);
                        w6Var7 = new w6();
                        yt3Var2 = yt3Var;
                        cursorQuery3 = mt3VarV4.P().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str11, strK2}, null, null, null);
                        if (cursorQuery3.moveToFirst()) {
                            j2 = j;
                            do {
                                b bVar10 = (b) ((g24) mf4.E(b.F(), cursorQuery3.getBlob(1))).o();
                                numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                arrayList4 = (List) w6Var7.get(numValueOf5);
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                    w6Var7.put(numValueOf5, arrayList4);
                                }
                                arrayList4.add(bVar10);
                            } while (cursorQuery3.moveToNext());
                            cursorQuery3.close();
                            map6 = w6Var7;
                        } else {
                            j2 = j;
                            map6 = Collections.EMPTY_MAP;
                            cursorQuery3.close();
                        }
                        w6Var6.put(strK2, map6);
                    } else {
                        yt3Var2 = yt3Var;
                        j2 = j;
                    }
                    while (r3.hasNext()) {
                        iIntValue = num3.intValue();
                        if (this.e.contains(num3)) {
                            this.a.d().v().b("Skipping failed audience ID", num3);
                        } else {
                            it8 = ((List) map6.get(num3)).iterator();
                            zK2 = true;
                            while (true) {
                                if (!it8.hasNext()) {
                                    map7 = map6;
                                    break;
                                }
                                b bVar11 = (b) it8.next();
                                bn4Var = new bn4(this, this.d, iIntValue, bVar11);
                                map7 = map6;
                                zK2 = bn4Var.k(this.g, this.h, oVarA, j2, yt3Var2, o(iIntValue, bVar11.E()));
                                if (!zK2) {
                                    this.e.add(num3);
                                    break;
                                }
                                n(num3).c(bn4Var);
                                map6 = map7;
                            }
                            if (!zK2) {
                                this.e.add(num3);
                            }
                            map6 = map7;
                        }
                    }
                    it7 = it7;
                    wm4Var = wm4Var;
                }
            }
        }
        if (!list2.isEmpty()) {
            w6Var4 = new w6();
            it4 = list2.iterator();
            while (it4.hasNext()) {
                x xVar4 = (x) it4.next();
                strI = xVar4.I();
                map5 = (Map) w6Var4.get(strI);
                if (map5 == null) {
                    mt3VarV2 = this.b.V();
                    str8 = this.d;
                    mt3VarV2.i();
                    mt3VarV2.h();
                    c82.d(str8);
                    c82.d(strI);
                    w6Var5 = new w6();
                    cursorQuery2 = mt3VarV2.P().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strI}, null, null, null);
                    if (cursorQuery2.moveToFirst()) {
                        while (true) {
                            e eVar5 = (e) ((v24) mf4.E(e.F(), cursorQuery2.getBlob(1))).o();
                            numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                            list5 = (List) w6Var5.get(numValueOf4);
                            if (list5 == null) {
                                it5 = it4;
                                arrayList3 = new ArrayList();
                                w6Var5.put(numValueOf4, arrayList3);
                            } else {
                                it5 = it4;
                                arrayList3 = list5;
                            }
                            arrayList3.add(eVar5);
                            str9 = str8;
                            if (!cursorQuery2.moveToNext()) {
                                break;
                                break;
                            }
                            it4 = it5;
                            str8 = str9;
                        }
                        cursorQuery2.close();
                        map5 = w6Var5;
                    } else {
                        it5 = it4;
                        map5 = Collections.EMPTY_MAP;
                        cursorQuery2.close();
                    }
                    w6Var4.put(strI, map5);
                } else {
                    it5 = it4;
                }
                while (r4.hasNext()) {
                    int iIntValue9 = num4.intValue();
                    if (this.e.contains(num4)) {
                        this.a.d().v().b(str6, num4);
                        break;
                        break;
                    }
                    it6 = ((List) map5.get(num4)).iterator();
                    zK = true;
                    while (true) {
                        if (it6.hasNext()) {
                            eVar = (e) it6.next();
                            if (Log.isLoggable(this.a.d().D(), 2)) {
                                t24 t24VarV5 = this.a.d().v();
                                if (eVar.M()) {
                                    numValueOf3 = Integer.valueOf(eVar.D());
                                } else {
                                    numValueOf3 = null;
                                }
                                t24VarV5.d("Evaluating filter. audience, filter, property", num4, numValueOf3, this.a.D().f(eVar.H()));
                                this.a.d().v().b("Filter definition", this.b.g0().H(eVar));
                            }
                            if (eVar.M() || eVar.D() > 256) {
                                t24 t24VarW5 = this.a.d().w();
                                Object objZ5 = w24.z(this.d);
                                if (eVar.M()) {
                                    numValueOf2 = Integer.valueOf(eVar.D());
                                } else {
                                    numValueOf2 = null;
                                }
                                t24VarW5.c("Invalid property filter ID. appId, id", objZ5, String.valueOf(numValueOf2));
                                this.e.add(num4);
                                map5 = map5;
                                str6 = str6;
                            } else {
                                in4Var = new in4(this, this.d, iIntValue9, eVar);
                                zK = in4Var.k(this.g, this.h, xVar4, o(iIntValue9, eVar.D()));
                                if (zK) {
                                    n(num4).c(in4Var);
                                    map5 = map5;
                                    str6 = str6;
                                } else {
                                    this.e.add(num4);
                                }
                            }
                        } else {
                            map5 = map5;
                            str6 = str6;
                        }
                        if (!zK) {
                            this.e.add(num4);
                        }
                        map5 = map5;
                        str6 = str6;
                    }
                }
                it4 = it5;
            }
        }
        arrayList2 = new ArrayList();
        Set<Integer> setKeySet4 = this.f.keySet();
        setKeySet4.removeAll(this.e);
        while (r3.hasNext()) {
            int iIntValue10 = num5.intValue();
            pm4 pm4Var4 = (pm4) this.f.get(num5);
            c82.h(pm4Var4);
            m mVarA4 = pm4Var4.a(iIntValue10);
            arrayList2.add(mVarA4);
            mt3VarV = this.b.V();
            str7 = this.d;
            v vVarG4 = mVarA4.G();
            mt3VarV.i();
            mt3VarV.h();
            c82.d(str7);
            c82.h(vVarG4);
            byte[] bArrJ4 = vVarG4.j();
            contentValues = new ContentValues();
            contentValues.put("app_id", str7);
            contentValues.put(str5, num5);
            contentValues.put("current_results", bArrJ4);
            if (mt3VarV.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                mt3VarV.a.d().r().b("Failed to insert filter results (got -1). appId", w24.z(str7));
            }
        }
        return arrayList2;
    }

    public final pm4 n(Integer num) {
        if (this.f.containsKey(num)) {
            return (pm4) this.f.get(num);
        }
        pm4 pm4Var = new pm4(this, this.d, null);
        this.f.put(num, pm4Var);
        return pm4Var;
    }

    public final boolean o(int i, int i2) {
        pm4 pm4Var = (pm4) this.f.get(Integer.valueOf(i));
        if (pm4Var == null) {
            return false;
        }
        return pm4Var.d.get(i2);
    }
}
