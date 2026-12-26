package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vi {
    public static final vi a = new vi();

    public static Comparable a(Long l, li liVar) {
        liVar.getClass();
        return Boolean.valueOf(l == null && liVar.i() != null);
    }

    public static Comparable b(li liVar) {
        liVar.getClass();
        return Integer.valueOf(liVar.c());
    }

    public static /* synthetic */ int i(vi viVar, List list, Long l, y61 y61Var, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        return viVar.h(list, l, y61Var);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:76:0x0100  */
    /* JADX WARN: Code duplicated, block: B:78:0x0118  */
    /* JADX WARN: Code duplicated, block: B:87:0x0122 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Map e(CharSequence charSequence, int i) {
        Character chV0;
        int i2;
        int i3;
        char cCharValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (i < charSequence.length()) {
            while (i < charSequence.length() && kotlin.text.a.d(charSequence.charAt(i))) {
                i++;
            }
            int i4 = i;
            while (i4 < charSequence.length() && !kotlin.text.a.d(charSequence.charAt(i4)) && charSequence.charAt(i4) != '=') {
                i4++;
            }
            String lowerCase = charSequence.subSequence(i, i4).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            while (i4 < charSequence.length() && kotlin.text.a.d(charSequence.charAt(i4))) {
                i4++;
            }
            if (i4 == charSequence.length() || charSequence.charAt(i4) != '=') {
                i = i4;
            } else {
                do {
                    i4++;
                    if (i4 < charSequence.length()) {
                    }
                    chV0 = a63.V0(charSequence, i4);
                    if (chV0 != null || ((cCharValue = chV0.charValue()) != '\"' && cCharValue != '\'')) {
                        chV0 = null;
                    }
                    if (chV0 != null) {
                        i4++;
                    }
                    i2 = i4;
                    while (i2 < charSequence.length()) {
                        if (chV0 != null) {
                            if (kotlin.text.a.d(charSequence.charAt(i2))) {
                                switch (lowerCase.hashCode()) {
                                    case -1236308852:
                                        if (lowerCase.equals("add_date")) {
                                            linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                        }
                                        break;
                                    case -28366254:
                                        if (lowerCase.equals("last_modified")) {
                                            linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                        }
                                        break;
                                    case 3355:
                                        if (lowerCase.equals("id")) {
                                            linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                        }
                                        break;
                                    case 3211051:
                                        if (lowerCase.equals("href")) {
                                            linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                        }
                                        break;
                                    case 3552281:
                                        if (lowerCase.equals("tags")) {
                                            linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                        }
                                        break;
                                }
                                i = (chV0 != null || i2 >= charSequence.length()) ? i2 : i2 + 1;
                            } else {
                                i2++;
                            }
                        } else if (charSequence.charAt(i2) != chV0.charValue() || ((i3 = i2 + 1) < charSequence.length() && !kotlin.text.a.d(charSequence.charAt(i3)))) {
                            i2++;
                        } else {
                            switch (lowerCase.hashCode()) {
                                case -1236308852:
                                    if (lowerCase.equals("add_date")) {
                                        linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                    }
                                    break;
                                case -28366254:
                                    if (lowerCase.equals("last_modified")) {
                                        linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                    }
                                    break;
                                case 3355:
                                    if (lowerCase.equals("id")) {
                                        linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                    }
                                    break;
                                case 3211051:
                                    if (lowerCase.equals("href")) {
                                        linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                    }
                                    break;
                                case 3552281:
                                    if (lowerCase.equals("tags")) {
                                        linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                    }
                                    break;
                            }
                            if (chV0 != null) {
                            }
                        }
                    }
                    switch (lowerCase.hashCode()) {
                        case -1236308852:
                            if (lowerCase.equals("add_date")) {
                                linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                            }
                            break;
                        case -28366254:
                            if (lowerCase.equals("last_modified")) {
                                linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                            }
                            break;
                        case 3355:
                            if (lowerCase.equals("id")) {
                                linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                            }
                            break;
                        case 3211051:
                            if (lowerCase.equals("href")) {
                                linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                            }
                            break;
                        case 3552281:
                            if (lowerCase.equals("tags")) {
                                linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                            }
                            break;
                    }
                    if (chV0 != null) {
                    }
                } while (kotlin.text.a.d(charSequence.charAt(i4)));
                chV0 = a63.V0(charSequence, i4);
                if (chV0 != null) {
                    chV0 = null;
                } else {
                    chV0 = null;
                }
                if (chV0 != null) {
                    i4++;
                }
                i2 = i4;
                while (i2 < charSequence.length()) {
                    if (chV0 != null) {
                        if (charSequence.charAt(i2) != chV0.charValue()) {
                            continue;
                        }
                        i2++;
                    } else if (kotlin.text.a.d(charSequence.charAt(i2))) {
                        i2++;
                    } else {
                        switch (lowerCase.hashCode()) {
                            case -1236308852:
                                if (lowerCase.equals("add_date")) {
                                    linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                }
                                break;
                            case -28366254:
                                if (lowerCase.equals("last_modified")) {
                                    linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                }
                                break;
                            case 3355:
                                if (lowerCase.equals("id")) {
                                    linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                }
                                break;
                            case 3211051:
                                if (lowerCase.equals("href")) {
                                    linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                }
                                break;
                            case 3552281:
                                if (lowerCase.equals("tags")) {
                                    linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                                }
                                break;
                        }
                        if (chV0 != null) {
                        }
                    }
                }
                switch (lowerCase.hashCode()) {
                    case -1236308852:
                        if (lowerCase.equals("add_date")) {
                            linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                        }
                        break;
                    case -28366254:
                        if (lowerCase.equals("last_modified")) {
                            linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                        }
                        break;
                    case 3355:
                        if (lowerCase.equals("id")) {
                            linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                        }
                        break;
                    case 3211051:
                        if (lowerCase.equals("href")) {
                            linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                        }
                        break;
                    case 3552281:
                        if (lowerCase.equals("tags")) {
                            linkedHashMap.put(lowerCase, s53.C(charSequence.subSequence(i4, i2).toString(), "\\\"", "\"", false, 4, null));
                        }
                        break;
                }
                if (chV0 != null) {
                }
            }
        }
        return linkedHashMap;
    }

    public final String f(String str) {
        String strB = cw0.a.b(w53.M0(str).toString());
        StringBuilder sb = new StringBuilder();
        int length = strB.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strB.charAt(i);
            if (cCharAt != '\r') {
                if (kotlin.text.a.d(cCharAt)) {
                    cCharAt = ' ';
                }
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public final boolean g(String str) {
        return (str == null || str.length() == 0 || str.length() > 1048576) ? false : true;
    }

    public final int h(List list, final Long l, y61 y61Var) {
        list.getClass();
        y61Var.getClass();
        int i = 0;
        if (list.isEmpty() && l == null) {
            return 0;
        }
        List listX = tz.X(list, d00.b(new y61() { // from class: ti
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return vi.a(l, (li) obj);
            }
        }, new y61() { // from class: ui
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return vi.b((li) obj);
            }
        }));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listX) {
            String strD = ((li) obj).d();
            Object arrayList = linkedHashMap.get(strD);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strD, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        t6 t6Var = new t6();
        List listH = (List) linkedHashMap.remove("");
        if (listH == null) {
            listH = lz.h();
        }
        t6Var.addLast(listH.iterator());
        y61Var.invoke("<!DOCTYPE NETSCAPE-Bookmark-file-1>\n<!-- This is an automatically generated file.\n     It will be read and overwritten.\n     DO NOT EDIT! -->\n<META HTTP-EQUIV=\"Content-Type\" CONTENT=\"text/html; charset=UTF-8\">\n<TITLE>Bookmarks</TITLE>\n<H1>Bookmarks</H1>\n<DL><p>\n");
        if (l != null) {
            y61Var.invoke("<!--- highestId :" + l + ": for Floccus bookmark sync browser extension -->\n");
        }
        while (!t6Var.isEmpty()) {
            Iterator it = (Iterator) t6Var.last();
            if (it.hasNext()) {
                li liVar = (li) it.next();
                String strY = s53.y("  ", t6Var.size());
                StringBuilder sb = new StringBuilder(" ADD_DATE=\"");
                sb.append(liVar.a());
                sb.append('\"');
                sb.append(liVar.a() == liVar.h() ? "" : " LAST_MODIFIED=\"" + liVar.h() + '\"');
                String string = sb.toString();
                String str = l == null ? "" : " ID=\"" + cw0.a.c(liVar.e()) + '\"';
                String str2 = (l == null || liVar.f().length() == 0) ? "" : " TAGS=\"" + cw0.a.c(liVar.f()) + '\"';
                String strC = s53.C(s53.C(s53.C(s53.C(s53.C(liVar.g(), "&", "&amp;", false, 4, null), "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null), "\"", "&quot;", false, 4, null), "'", "&apos;", false, 4, null);
                if (liVar.i() == null) {
                    y61Var.invoke(strY + "<DT><H3" + str + string + '>' + strC + "</H3>\n" + strY + "<DL><p>\n");
                    List listH2 = (List) linkedHashMap.remove(liVar.b());
                    if (listH2 == null) {
                        listH2 = lz.h();
                    }
                    t6Var.addLast(listH2.iterator());
                } else {
                    y61Var.invoke(strY + "<DT><A HREF=\"" + cw0.a.c(liVar.i()) + '\"' + str + str2 + string + '>' + strC + "</A>\n");
                }
                i++;
            } else {
                t6Var.removeLast();
                y61Var.invoke(s53.y("  ", t6Var.size()) + "</DL><p>\n");
            }
        }
        return i;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final String a;
        public int b;

        public a(String str, int i) {
            str.getClass();
            this.a = str;
            this.b = i;
        }

        public final String a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final void c(int i) {
            this.b = i;
        }

        public /* synthetic */ a(String str, int i, int i2, xe0 xe0Var) {
            this(str, (i2 & 2) != 0 ? 0 : i);
        }
    }
}
