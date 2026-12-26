package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.o;
import com.google.android.gms.internal.measurement.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wm4 {
    public o a;
    public Long b;
    public long c;
    public final /* synthetic */ fs3 d;

    public /* synthetic */ wm4(fs3 fs3Var, tm4 tm4Var) {
        this.d = fs3Var;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d8  */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00e4: MOVE (r5 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:229), block:B:35:0x00e4 */
    public final o a(String str, o oVar) {
        Cursor cursorRawQuery;
        Cursor cursor;
        Pair pairCreate;
        Object obj;
        String strK = oVar.K();
        List listL = oVar.L();
        this.d.b.g0();
        Long l = (Long) mf4.p(oVar, "_eid");
        if (l != null) {
            if (strK.equals("_ep")) {
                c82.h(l);
                this.d.b.g0();
                String str2 = (String) mf4.p(oVar, "_en");
                Cursor cursor2 = null;
                if (TextUtils.isEmpty(str2)) {
                    this.d.a.d().t().b("Extra parameter without an event name. eventId", l);
                    return null;
                }
                if (this.a == null || this.b == null || l.longValue() != this.b.longValue()) {
                    mt3 mt3VarV = this.d.b.V();
                    mt3VarV.h();
                    mt3VarV.i();
                    try {
                        try {
                            cursorRawQuery = mt3VarV.P().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        pairCreate = Pair.create((o) ((t44) mf4.E(o.H(), cursorRawQuery.getBlob(0))).o(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                    } catch (IOException e) {
                                        mt3VarV.a.d().r().d("Failed to merge main event. appId, eventId", w24.z(str), l, e);
                                        cursorRawQuery.close();
                                        pairCreate = null;
                                    }
                                    if (pairCreate != null || (obj = pairCreate.first) == null) {
                                        this.d.a.d().t().c("Extra parameter without existing main event. eventName, eventId", str2, l);
                                        return null;
                                    }
                                    this.a = (o) obj;
                                    this.c = ((Long) pairCreate.second).longValue();
                                    this.d.b.g0();
                                    this.b = (Long) mf4.p(this.a, "_eid");
                                } else {
                                    mt3VarV.a.d().v().a("Main event not found");
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                mt3VarV.a.d().r().b("Error selecting main event", e);
                                if (cursorRawQuery != null) {
                                }
                                pairCreate = null;
                                if (pairCreate != null) {
                                }
                                this.d.a.d().t().c("Extra parameter without existing main event. eventName, eventId", str2, l);
                                return null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        cursorRawQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                    cursorRawQuery.close();
                    pairCreate = null;
                    if (pairCreate != null) {
                    }
                    this.d.a.d().t().c("Extra parameter without existing main event. eventName, eventId", str2, l);
                    return null;
                }
                long j = this.c - 1;
                this.c = j;
                fs3 fs3Var = this.d;
                if (j <= 0) {
                    mt3 mt3VarV2 = fs3Var.b.V();
                    mt3VarV2.h();
                    mt3VarV2.a.d().v().b("Clearing complex main event info. appId", str);
                    try {
                        mt3VarV2.P().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e4) {
                        mt3VarV2.a.d().r().b("Error clearing complex main event", e4);
                    }
                } else {
                    fs3Var.b.V().v(str, l, this.c, this.a);
                }
                ArrayList arrayList = new ArrayList();
                for (q qVar : this.a.L()) {
                    this.d.b.g0();
                    if (mf4.o(oVar, qVar.J()) == null) {
                        arrayList.add(qVar);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.d.a.d().t().b("No unique parameters in main event. eventName", str2);
                } else {
                    arrayList.addAll(listL);
                    listL = arrayList;
                }
                strK = str2;
            } else {
                this.b = l;
                this.a = oVar;
                this.d.b.g0();
                Object objP = mf4.p(oVar, "_epc");
                long jLongValue = ((Long) (objP != null ? objP : 0L)).longValue();
                this.c = jLongValue;
                fs3 fs3Var2 = this.d;
                if (jLongValue <= 0) {
                    fs3Var2.a.d().t().b("Complex event with zero extra param count. eventName", strK);
                } else {
                    fs3Var2.b.V().v(str, (Long) c82.h(l), this.c, oVar);
                }
            }
        }
        t44 t44Var = (t44) oVar.m();
        t44Var.A(strK);
        t44Var.y();
        t44Var.v(listL);
        return (o) t44Var.o();
    }
}
