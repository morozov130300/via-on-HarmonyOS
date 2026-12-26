package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.o;
import com.google.android.gms.internal.measurement.p;
import com.google.android.gms.internal.measurement.q;
import com.google.android.gms.internal.measurement.s;
import com.google.android.gms.internal.measurement.t;
import com.google.android.gms.internal.measurement.u;
import com.google.android.gms.internal.measurement.x;
import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzha;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j64 implements Callable {
    public final /* synthetic */ zzau c;
    public final /* synthetic */ String e;
    public final /* synthetic */ r64 m;

    public j64(r64 r64Var, zzau zzauVar, String str) {
        this.m = r64Var;
        this.c = zzauVar;
        this.e = str;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x037b  */
    /* JADX WARN: Code duplicated, block: B:116:0x038c A[Catch: all -> 0x00a9, LOOP:2: B:114:0x0386->B:116:0x038c, LOOP_END, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0429 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x044b A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x046e A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x04bb A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0523 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0539 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0544 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0548 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x054a A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0562 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x059f A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x02be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x04ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x04b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0218  */
    /* JADX WARN: Code duplicated, block: B:83:0x0286 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02ab A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02c7 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x030f A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:13:0x0082, B:15:0x008e, B:20:0x00ac, B:22:0x00b2, B:25:0x00cd, B:27:0x00e4, B:28:0x00eb, B:30:0x00f5, B:31:0x0102, B:33:0x010c, B:34:0x0119, B:36:0x0124, B:37:0x012c, B:39:0x0148, B:43:0x0155, B:45:0x0166, B:46:0x016d, B:48:0x0182, B:50:0x0192, B:52:0x019a, B:54:0x01a0, B:55:0x01a3, B:57:0x01b2, B:59:0x01b8, B:61:0x01cc, B:63:0x01d6, B:64:0x01e9, B:66:0x01ed, B:72:0x021a, B:73:0x0251, B:75:0x025b, B:77:0x0261, B:81:0x027c, B:83:0x0286, B:84:0x0293, B:85:0x02a5, B:87:0x02ab, B:94:0x02c3, B:97:0x02ee, B:99:0x030f, B:101:0x031d, B:103:0x0329, B:104:0x033c, B:106:0x0342, B:108:0x0352, B:109:0x0355, B:113:0x0380, B:114:0x0386, B:116:0x038c, B:117:0x03c2, B:119:0x0429, B:120:0x043d, B:122:0x044b, B:125:0x047d, B:126:0x04b5, B:128:0x04bb, B:130:0x04ce, B:131:0x04db, B:133:0x0523, B:134:0x0531, B:136:0x0539, B:137:0x053c, B:139:0x0544, B:142:0x054d, B:145:0x0564, B:146:0x0567, B:148:0x059f, B:149:0x05a8, B:141:0x054a, B:124:0x046e, B:96:0x02c7, B:155:0x0601, B:68:0x01f8, B:40:0x014c, B:42:0x0152), top: B:164:0x0082, inners: #0, #1 }] */
    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        i74 i74Var;
        byte[] bArr;
        if4 if4Var;
        String strL0;
        List listC0;
        Iterator it;
        pf4 pf4Var;
        mf4 mf4VarG0;
        d74 d74Var;
        boolean z;
        x[] xVarArr;
        Bundle bundle;
        yt3 yt3VarV;
        String str;
        yt3 yt3VarC;
        long j;
        wt3 wt3Var;
        t44 t44VarH;
        au3 au3Var;
        long jD0;
        long jF0;
        String strD;
        y44 y44VarH;
        Object objN;
        this.m.d.e();
        la4 la4VarD0 = this.m.d.d0();
        zzau zzauVar = this.c;
        String str2 = this.e;
        la4VarD0.h();
        p54.t();
        c82.h(zzauVar);
        c82.d(str2);
        if (!la4VarD0.a.z().B(str2, a24.W)) {
            la4VarD0.a.d().q().b("Generating ScionPayload disabled. packageName", str2);
            return new byte[0];
        }
        if (!"_iap".equals(zzauVar.c) && !"_iapx".equals(zzauVar.c)) {
            la4VarD0.a.d().q().c("Generating a payload for this event is not available. package_name, event_name", str2, zzauVar.c);
            return null;
        }
        l54 l54VarD = s.D();
        la4VarD0.b.V().e0();
        try {
            d74 d74VarR = la4VarD0.b.V().R(str2);
            if (d74VarR == null) {
                la4VarD0.a.d().q().b("Log and bundle not available. package_name", str2);
                byte[] bArr2 = new byte[0];
                la4VarD0.b.V().f0();
                return bArr2;
            }
            if (!d74VarR.O()) {
                la4VarD0.a.d().q().b("Log and bundle disabled. package_name", str2);
                byte[] bArr3 = new byte[0];
                la4VarD0.b.V().f0();
                return bArr3;
            }
            o54 o54VarS1 = t.S1();
            o54VarS1.W(1);
            o54VarS1.R("android");
            if (!TextUtils.isEmpty(d74VarR.l0())) {
                o54VarS1.v(d74VarR.l0());
            }
            if (!TextUtils.isEmpty(d74VarR.n0())) {
                o54VarS1.x((String) c82.h(d74VarR.n0()));
            }
            if (!TextUtils.isEmpty(d74VarR.o0())) {
                o54VarS1.y((String) c82.h(d74VarR.o0()));
            }
            if (d74VarR.R() != -2147483648L) {
                o54VarS1.z((int) d74VarR.R());
            }
            o54VarS1.N(d74VarR.c0());
            o54VarS1.H(d74VarR.a0());
            String strA = d74VarR.a();
            String strJ0 = d74VarR.j0();
            if (!TextUtils.isEmpty(strA)) {
                o54VarS1.M(strA);
            } else if (!TextUtils.isEmpty(strJ0)) {
                o54VarS1.u(strJ0);
            }
            dk4.b();
            if (la4VarD0.a.z().B(null, a24.G0)) {
                o54VarS1.c0(d74VarR.h0());
            }
            i74 i74VarC0 = la4VarD0.b.c0(str2);
            o54VarS1.E(d74VarR.Z());
            if (la4VarD0.a.o() && la4VarD0.a.z().C(o54VarS1.j0()) && i74VarC0.j(zzha.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                o54VarS1.G(null);
            }
            o54VarS1.D(i74VarC0.i());
            if (i74VarC0.j(zzha.AD_STORAGE) && d74VarR.N()) {
                Pair pairN = la4VarD0.b.e0().n(d74VarR.l0(), i74VarC0);
                if (!d74VarR.N() || TextUtils.isEmpty((CharSequence) pairN.first)) {
                    i74Var = i74VarC0;
                } else {
                    try {
                        i74Var = i74VarC0;
                        o54VarS1.X(la4.e((String) pairN.first, Long.toString(zzauVar.n)));
                        Object obj = pairN.second;
                        if (obj != null) {
                            o54VarS1.P(((Boolean) obj).booleanValue());
                        }
                    } catch (SecurityException e) {
                        la4VarD0.a.d().q().b("Resettable device id encryption failed", e.getMessage());
                        bArr = new byte[0];
                        if4Var = la4VarD0.b;
                    }
                }
                la4VarD0.a.A().k();
                o54VarS1.F(Build.MODEL);
                la4VarD0.a.A().k();
                o54VarS1.Q(Build.VERSION.RELEASE);
                o54VarS1.d0((int) la4VarD0.a.A().p());
                o54VarS1.h0(la4VarD0.a.A().q());
                if (i74Var.j(zzha.ANALYTICS_STORAGE)) {
                    o54VarS1.w(la4.e((String) c82.h(d74VarR.m0()), Long.toString(zzauVar.n)));
                }
                if (!TextUtils.isEmpty(d74VarR.p0())) {
                    o54VarS1.L((String) c82.h(d74VarR.p0()));
                }
                strL0 = d74VarR.l0();
                listC0 = la4VarD0.b.V().c0(strL0);
                it = listC0.iterator();
                do {
                    if (it.hasNext()) {
                        pf4Var = null;
                        break;
                    }
                    pf4Var = (pf4) it.next();
                } while (!"_lte".equals(pf4Var.c));
                if (pf4Var != null) {
                    pf4 pf4Var2 = new pf4(strL0, "auto", "_lte", la4VarD0.a.a().a(), 0L);
                    listC0.add(pf4Var2);
                    la4VarD0.b.V().x(pf4Var2);
                } else {
                    pf4 pf4Var3 = new pf4(strL0, "auto", "_lte", la4VarD0.a.a().a(), 0L);
                    listC0.add(pf4Var3);
                    la4VarD0.b.V().x(pf4Var3);
                }
                mf4VarG0 = la4VarD0.b.g0();
                mf4VarG0.a.d().v().a("Checking account type status for ad personalization signals");
                if (mf4VarG0.a.A().s()) {
                    String strL1 = d74VarR.l0();
                    c82.h(strL1);
                    if (d74VarR.N()) {
                    }
                    d74Var = d74VarR;
                } else {
                    d74Var = d74VarR;
                }
                z = true;
                xVarArr = new x[listC0.size()];
                for (int i = 0; i < listC0.size(); i++) {
                    c64 c64VarG = x.G();
                    c64VarG.x(((pf4) listC0.get(i)).c);
                    c64VarG.y(((pf4) listC0.get(i)).d);
                    la4VarD0.b.g0().M(c64VarG, ((pf4) listC0.get(i)).e);
                    xVarArr[i] = (x) c64VarG.o();
                }
                o54VarS1.w0(Arrays.asList(xVarArr));
                x24 x24VarB = x24.b(zzauVar);
                la4VarD0.a.N().z(x24VarB.d, la4VarD0.b.V().Q(str2));
                la4VarD0.a.N().B(x24VarB, la4VarD0.a.z().n(str2));
                bundle = x24VarB.d;
                bundle.putLong("_c", 1L);
                la4VarD0.a.d().q().a("Marking in-app purchase as real-time");
                bundle.putLong("_r", 1L);
                bundle.putString("_o", zzauVar.m);
                if (la4VarD0.a.N().U(o54VarS1.j0())) {
                    la4VarD0.a.N().D(bundle, "_dbg", 1L);
                    la4VarD0.a.N().D(bundle, "_r", 1L);
                }
                yt3VarV = la4VarD0.b.V().V(str2, zzauVar.c);
                if (yt3VarV == null) {
                    str = null;
                    yt3VarC = new yt3(str2, zzauVar.c, 0L, 0L, 0L, zzauVar.n, 0L, null, null, null, null);
                    j = 0;
                } else {
                    str = null;
                    long j2 = yt3VarV.f;
                    yt3VarC = yt3VarV.c(zzauVar.n);
                    j = j2;
                }
                yt3 yt3Var = yt3VarC;
                la4VarD0.b.V().q(yt3Var);
                wt3Var = new wt3(la4VarD0.a, zzauVar.m, str2, zzauVar.c, zzauVar.n, j, bundle);
                t44VarH = o.H();
                t44VarH.E(wt3Var.d);
                t44VarH.A(wt3Var.b);
                t44VarH.D(wt3Var.e);
                au3Var = new au3(wt3Var.f);
                while (au3Var.hasNext()) {
                    String next = au3Var.next();
                    y44VarH = q.H();
                    y44VarH.B(next);
                    objN = wt3Var.f.n(next);
                    if (objN != null) {
                        la4VarD0.b.g0().L(y44VarH, objN);
                        t44VarH.w(y44VarH);
                    }
                }
                o54VarS1.x0(t44VarH);
                r54 r54VarD = u.D();
                w44 w44VarD = p.D();
                w44VarD.s(yt3Var.c);
                w44VarD.t(zzauVar.c);
                r54VarD.s(w44VarD);
                o54VarS1.T(r54VarD);
                o54VarS1.s0(la4VarD0.b.T().m(d74Var.l0(), Collections.EMPTY_LIST, o54VarS1.n0(), Long.valueOf(t44VarH.u()), Long.valueOf(t44VarH.u())));
                if (t44VarH.I()) {
                    o54VarS1.b0(t44VarH.u());
                    o54VarS1.I(t44VarH.u());
                }
                jD0 = d74Var.d0();
                if (jD0 != 0) {
                    o54VarS1.U(jD0);
                }
                jF0 = d74Var.f0();
                if (jF0 != 0) {
                    o54VarS1.V(jF0);
                } else if (jD0 != 0) {
                    o54VarS1.V(jD0);
                }
                strD = d74Var.d();
                cl4.b();
                if (la4VarD0.a.z().B(str2, a24.q0)) {
                    o54VarS1.a0(strD);
                }
                d74Var.g();
                o54VarS1.A((int) d74Var.e0());
                la4VarD0.a.z().q();
                o54VarS1.f0(79000L);
                o54VarS1.e0(la4VarD0.a.a().a());
                o54VarS1.Z(z);
                if (la4VarD0.a.z().B(str, a24.u0)) {
                    la4VarD0.b.h(o54VarS1.j0(), o54VarS1);
                }
                l54 l54Var = l54VarD;
                l54Var.s(o54VarS1);
                d74Var.E(o54VarS1.q0());
                d74Var.C(o54VarS1.p0());
                la4VarD0.b.V().p(d74Var);
                la4VarD0.b.V().o();
                la4VarD0.b.V().f0();
                return la4VarD0.b.g0().Q(((s) l54Var.o()).j());
            }
            i74Var = i74VarC0;
            la4VarD0.a.A().k();
            o54VarS1.F(Build.MODEL);
            la4VarD0.a.A().k();
            o54VarS1.Q(Build.VERSION.RELEASE);
            o54VarS1.d0((int) la4VarD0.a.A().p());
            o54VarS1.h0(la4VarD0.a.A().q());
            try {
                if (i74Var.j(zzha.ANALYTICS_STORAGE) && d74VarR.m0() != null) {
                    o54VarS1.w(la4.e((String) c82.h(d74VarR.m0()), Long.toString(zzauVar.n)));
                }
                if (!TextUtils.isEmpty(d74VarR.p0())) {
                    o54VarS1.L((String) c82.h(d74VarR.p0()));
                }
                strL0 = d74VarR.l0();
                listC0 = la4VarD0.b.V().c0(strL0);
                it = listC0.iterator();
                do {
                    if (it.hasNext()) {
                        pf4Var = null;
                        break;
                    }
                    pf4Var = (pf4) it.next();
                } while (!"_lte".equals(pf4Var.c));
                if (pf4Var != null || pf4Var.e == null) {
                    pf4 pf4Var4 = new pf4(strL0, "auto", "_lte", la4VarD0.a.a().a(), 0L);
                    listC0.add(pf4Var4);
                    la4VarD0.b.V().x(pf4Var4);
                }
                mf4VarG0 = la4VarD0.b.g0();
                mf4VarG0.a.d().v().a("Checking account type status for ad personalization signals");
                try {
                    if (mf4VarG0.a.A().s()) {
                        String strL2 = d74VarR.l0();
                        c82.h(strL2);
                        if (d74VarR.N() || !mf4VarG0.b.Z().B(strL2)) {
                            d74Var = d74VarR;
                        } else {
                            mf4VarG0.a.d().q().a("Turning off ad personalization due to account type");
                            Iterator it2 = listC0.iterator();
                            while (it2.hasNext()) {
                                if ("_npa".equals(((pf4) it2.next()).c)) {
                                    it2.remove();
                                    break;
                                }
                            }
                            d74Var = d74VarR;
                            long jA = mf4VarG0.a.a().a();
                            l54VarD = l54VarD;
                            o54VarS1 = o54VarS1;
                            z = true;
                            listC0.add(new pf4(strL2, "auto", "_npa", jA, 1L));
                        }
                        xVarArr = new x[listC0.size()];
                        while (i < listC0.size()) {
                            c64 c64VarG2 = x.G();
                            c64VarG2.x(((pf4) listC0.get(i)).c);
                            c64VarG2.y(((pf4) listC0.get(i)).d);
                            la4VarD0.b.g0().M(c64VarG2, ((pf4) listC0.get(i)).e);
                            xVarArr[i] = (x) c64VarG2.o();
                        }
                        o54VarS1.w0(Arrays.asList(xVarArr));
                        x24 x24VarB2 = x24.b(zzauVar);
                        la4VarD0.a.N().z(x24VarB2.d, la4VarD0.b.V().Q(str2));
                        la4VarD0.a.N().B(x24VarB2, la4VarD0.a.z().n(str2));
                        bundle = x24VarB2.d;
                        bundle.putLong("_c", 1L);
                        la4VarD0.a.d().q().a("Marking in-app purchase as real-time");
                        bundle.putLong("_r", 1L);
                        bundle.putString("_o", zzauVar.m);
                        if (la4VarD0.a.N().U(o54VarS1.j0())) {
                            la4VarD0.a.N().D(bundle, "_dbg", 1L);
                            la4VarD0.a.N().D(bundle, "_r", 1L);
                        }
                        yt3VarV = la4VarD0.b.V().V(str2, zzauVar.c);
                        if (yt3VarV == null) {
                            str = null;
                            yt3VarC = new yt3(str2, zzauVar.c, 0L, 0L, 0L, zzauVar.n, 0L, null, null, null, null);
                            j = 0;
                        } else {
                            str = null;
                            long j3 = yt3VarV.f;
                            yt3VarC = yt3VarV.c(zzauVar.n);
                            j = j3;
                        }
                        yt3 yt3Var2 = yt3VarC;
                        la4VarD0.b.V().q(yt3Var2);
                        wt3Var = new wt3(la4VarD0.a, zzauVar.m, str2, zzauVar.c, zzauVar.n, j, bundle);
                        t44VarH = o.H();
                        t44VarH.E(wt3Var.d);
                        t44VarH.A(wt3Var.b);
                        t44VarH.D(wt3Var.e);
                        au3Var = new au3(wt3Var.f);
                        while (au3Var.hasNext()) {
                            String next2 = au3Var.next();
                            y44VarH = q.H();
                            y44VarH.B(next2);
                            objN = wt3Var.f.n(next2);
                            if (objN != null) {
                                la4VarD0.b.g0().L(y44VarH, objN);
                                t44VarH.w(y44VarH);
                            }
                        }
                        o54VarS1.x0(t44VarH);
                        r54 r54VarD2 = u.D();
                        w44 w44VarD2 = p.D();
                        w44VarD2.s(yt3Var2.c);
                        w44VarD2.t(zzauVar.c);
                        r54VarD2.s(w44VarD2);
                        o54VarS1.T(r54VarD2);
                        o54VarS1.s0(la4VarD0.b.T().m(d74Var.l0(), Collections.EMPTY_LIST, o54VarS1.n0(), Long.valueOf(t44VarH.u()), Long.valueOf(t44VarH.u())));
                        if (t44VarH.I()) {
                            o54VarS1.b0(t44VarH.u());
                            o54VarS1.I(t44VarH.u());
                        }
                        jD0 = d74Var.d0();
                        if (jD0 != 0) {
                            o54VarS1.U(jD0);
                        }
                        jF0 = d74Var.f0();
                        if (jF0 != 0) {
                            o54VarS1.V(jF0);
                        } else if (jD0 != 0) {
                            o54VarS1.V(jD0);
                        }
                        strD = d74Var.d();
                        cl4.b();
                        if (la4VarD0.a.z().B(str2, a24.q0) && strD != null) {
                            o54VarS1.a0(strD);
                        }
                        d74Var.g();
                        o54VarS1.A((int) d74Var.e0());
                        la4VarD0.a.z().q();
                        o54VarS1.f0(79000L);
                        o54VarS1.e0(la4VarD0.a.a().a());
                        o54VarS1.Z(z);
                        if (la4VarD0.a.z().B(str, a24.u0)) {
                            la4VarD0.b.h(o54VarS1.j0(), o54VarS1);
                        }
                        l54 l54Var2 = l54VarD;
                        l54Var2.s(o54VarS1);
                        d74Var.E(o54VarS1.q0());
                        d74Var.C(o54VarS1.p0());
                        la4VarD0.b.V().p(d74Var);
                        la4VarD0.b.V().o();
                        la4VarD0.b.V().f0();
                        return la4VarD0.b.g0().Q(((s) l54Var2.o()).j());
                    }
                    d74Var = d74VarR;
                    return la4VarD0.b.g0().Q(((s) l54Var2.o()).j());
                } catch (IOException e2) {
                    la4VarD0.a.d().r().c("Data loss. Failed to bundle and serialize. appId", w24.z(str2), e2);
                    return str;
                }
                z = true;
                xVarArr = new x[listC0.size()];
                while (i < listC0.size()) {
                    c64 c64VarG3 = x.G();
                    c64VarG3.x(((pf4) listC0.get(i)).c);
                    c64VarG3.y(((pf4) listC0.get(i)).d);
                    la4VarD0.b.g0().M(c64VarG3, ((pf4) listC0.get(i)).e);
                    xVarArr[i] = (x) c64VarG3.o();
                }
                o54VarS1.w0(Arrays.asList(xVarArr));
                x24 x24VarB3 = x24.b(zzauVar);
                la4VarD0.a.N().z(x24VarB3.d, la4VarD0.b.V().Q(str2));
                la4VarD0.a.N().B(x24VarB3, la4VarD0.a.z().n(str2));
                bundle = x24VarB3.d;
                bundle.putLong("_c", 1L);
                la4VarD0.a.d().q().a("Marking in-app purchase as real-time");
                bundle.putLong("_r", 1L);
                bundle.putString("_o", zzauVar.m);
                if (la4VarD0.a.N().U(o54VarS1.j0())) {
                    la4VarD0.a.N().D(bundle, "_dbg", 1L);
                    la4VarD0.a.N().D(bundle, "_r", 1L);
                }
                yt3VarV = la4VarD0.b.V().V(str2, zzauVar.c);
                if (yt3VarV == null) {
                    str = null;
                    yt3VarC = new yt3(str2, zzauVar.c, 0L, 0L, 0L, zzauVar.n, 0L, null, null, null, null);
                    j = 0;
                } else {
                    str = null;
                    long j4 = yt3VarV.f;
                    yt3VarC = yt3VarV.c(zzauVar.n);
                    j = j4;
                }
                yt3 yt3Var3 = yt3VarC;
                la4VarD0.b.V().q(yt3Var3);
                wt3Var = new wt3(la4VarD0.a, zzauVar.m, str2, zzauVar.c, zzauVar.n, j, bundle);
                t44VarH = o.H();
                t44VarH.E(wt3Var.d);
                t44VarH.A(wt3Var.b);
                t44VarH.D(wt3Var.e);
                au3Var = new au3(wt3Var.f);
                while (au3Var.hasNext()) {
                    String next3 = au3Var.next();
                    y44VarH = q.H();
                    y44VarH.B(next3);
                    objN = wt3Var.f.n(next3);
                    if (objN != null) {
                        la4VarD0.b.g0().L(y44VarH, objN);
                        t44VarH.w(y44VarH);
                    }
                }
                o54VarS1.x0(t44VarH);
                r54 r54VarD3 = u.D();
                w44 w44VarD3 = p.D();
                w44VarD3.s(yt3Var3.c);
                w44VarD3.t(zzauVar.c);
                r54VarD3.s(w44VarD3);
                o54VarS1.T(r54VarD3);
                o54VarS1.s0(la4VarD0.b.T().m(d74Var.l0(), Collections.EMPTY_LIST, o54VarS1.n0(), Long.valueOf(t44VarH.u()), Long.valueOf(t44VarH.u())));
                if (t44VarH.I()) {
                    o54VarS1.b0(t44VarH.u());
                    o54VarS1.I(t44VarH.u());
                }
                jD0 = d74Var.d0();
                if (jD0 != 0) {
                    o54VarS1.U(jD0);
                }
                jF0 = d74Var.f0();
                if (jF0 != 0) {
                    o54VarS1.V(jF0);
                } else if (jD0 != 0) {
                    o54VarS1.V(jD0);
                }
                strD = d74Var.d();
                cl4.b();
                if (la4VarD0.a.z().B(str2, a24.q0)) {
                    o54VarS1.a0(strD);
                }
                d74Var.g();
                o54VarS1.A((int) d74Var.e0());
                la4VarD0.a.z().q();
                o54VarS1.f0(79000L);
                o54VarS1.e0(la4VarD0.a.a().a());
                o54VarS1.Z(z);
                if (la4VarD0.a.z().B(str, a24.u0)) {
                    la4VarD0.b.h(o54VarS1.j0(), o54VarS1);
                }
                l54 l54Var3 = l54VarD;
                l54Var3.s(o54VarS1);
                d74Var.E(o54VarS1.q0());
                d74Var.C(o54VarS1.p0());
                la4VarD0.b.V().p(d74Var);
                la4VarD0.b.V().o();
                la4VarD0.b.V().f0();
            } catch (SecurityException e3) {
                la4VarD0.a.d().q().b("app instance id encryption failed", e3.getMessage());
                bArr = new byte[0];
                if4Var = la4VarD0.b;
            }
            if4Var.V().f0();
            return bArr;
        } catch (Throwable th) {
            la4VarD0.b.V().f0();
            throw th;
        }
    }
}
