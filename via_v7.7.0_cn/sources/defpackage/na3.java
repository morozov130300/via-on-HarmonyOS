package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableCell;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class na3 extends n {
    public final ma3 a;
    public final List b;
    public final List c;
    public final List d;
    public boolean e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b extends o {
        @Override // defpackage.sd
        public yd a(r22 r22Var, hr1 hr1Var) {
            List listM;
            CharSequence charSequenceC = r22Var.c();
            CharSequence charSequenceB = hr1Var.b();
            if (charSequenceB != null && charSequenceB.toString().contains("|") && !charSequenceB.toString().contains("\n") && (listM = na3.m(charSequenceC.subSequence(r22Var.getIndex(), charSequenceC.length()))) != null && !listM.isEmpty()) {
                List listN = na3.n(charSequenceB);
                if (listM.size() >= listN.size()) {
                    return yd.d(new na3(listM, listN)).b(r22Var.getIndex()).e();
                }
            }
            return yd.c();
        }
    }

    public na3(List list, List list2) {
        this.a = new ma3();
        this.b = new ArrayList();
        this.e = true;
        this.c = list;
        this.d = list2;
    }

    public static TableCell.Alignment k(boolean z, boolean z2) {
        if (z && z2) {
            return TableCell.Alignment.CENTER;
        }
        if (z) {
            return TableCell.Alignment.LEFT;
        }
        if (z2) {
            return TableCell.Alignment.RIGHT;
        }
        return null;
    }

    public static List m(CharSequence charSequence) {
        char cCharAt;
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z3 = false;
        while (true) {
            int i2 = 0;
            while (true) {
                if (i >= charSequence.length()) {
                    if (z3) {
                        return arrayList;
                    }
                    return null;
                }
                cCharAt = charSequence.charAt(i);
                if (cCharAt == '\t' || cCharAt == ' ') {
                    i++;
                } else {
                    z = true;
                    if (cCharAt == '-' || cCharAt == ':') {
                        break;
                    }
                    if (cCharAt != '|') {
                        return null;
                    }
                    i++;
                    i2++;
                    if (i2 > 1) {
                        return null;
                    }
                    z3 = true;
                }
            }
            if (i2 == 0 && !arrayList.isEmpty()) {
                return null;
            }
            if (cCharAt == ':') {
                i++;
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z4 = false;
            while (i < charSequence.length() && charSequence.charAt(i) == '-') {
                i++;
                z4 = true;
            }
            if (!z4) {
                return null;
            }
            if (i >= charSequence.length() || charSequence.charAt(i) != ':') {
                z = false;
            } else {
                i++;
            }
            arrayList.add(k(z2, z));
        }
    }

    public static List n(CharSequence charSequence) {
        String strTrim = charSequence.toString().trim();
        if (strTrim.startsWith("|")) {
            strTrim = strTrim.substring(1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < strTrim.length()) {
            char cCharAt = strTrim.charAt(i);
            if (cCharAt == '\\') {
                int i2 = i + 1;
                if (i2 >= strTrim.length() || strTrim.charAt(i2) != '|') {
                    sb.append('\\');
                } else {
                    sb.append('|');
                    i = i2;
                }
            } else if (cCharAt != '|') {
                sb.append(cCharAt);
            } else {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
            i++;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    @Override // defpackage.rd
    public md b(r22 r22Var) {
        return r22Var.c().toString().contains("|") ? md.b(r22Var.getIndex()) : md.d();
    }

    @Override // defpackage.n, defpackage.rd
    public void d(vg1 vg1Var) {
        int size = this.d.size();
        pa3 pa3Var = new pa3();
        this.a.b(pa3Var);
        ra3 ra3Var = new ra3();
        pa3Var.b(ra3Var);
        for (int i = 0; i < size; i++) {
            TableCell tableCellL = l((String) this.d.get(i), i, vg1Var);
            tableCellL.p(true);
            ra3Var.b(tableCellL);
        }
        Iterator it = this.b.iterator();
        oa3 oa3Var = null;
        while (it.hasNext()) {
            List listN = n((CharSequence) it.next());
            ra3 ra3Var2 = new ra3();
            int i2 = 0;
            while (i2 < size) {
                ra3Var2.b(l(i2 < listN.size() ? (String) listN.get(i2) : "", i2, vg1Var));
                i2++;
            }
            if (oa3Var == null) {
                oa3Var = new oa3();
                this.a.b(oa3Var);
            }
            oa3Var.b(ra3Var2);
        }
    }

    @Override // defpackage.n, defpackage.rd
    public boolean e() {
        return true;
    }

    @Override // defpackage.rd
    public kd g() {
        return this.a;
    }

    @Override // defpackage.n, defpackage.rd
    public void h(CharSequence charSequence) {
        if (this.e) {
            this.e = false;
        } else {
            this.b.add(charSequence);
        }
    }

    public final TableCell l(String str, int i, vg1 vg1Var) {
        TableCell tableCell = new TableCell();
        if (i < this.c.size()) {
            tableCell.o((TableCell.Alignment) this.c.get(i));
        }
        vg1Var.a(str.trim(), tableCell);
        return tableCell;
    }
}
