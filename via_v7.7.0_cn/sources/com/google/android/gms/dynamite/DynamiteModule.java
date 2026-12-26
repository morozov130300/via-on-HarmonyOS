package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import defpackage.c82;
import defpackage.ch4;
import defpackage.d80;
import defpackage.ek4;
import defpackage.eo0;
import defpackage.ew1;
import defpackage.ff1;
import defpackage.fo0;
import defpackage.fw1;
import defpackage.hx3;
import defpackage.jl4;
import defpackage.jz3;
import defpackage.pa1;
import defpackage.zi4;
import defpackage.zu3;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {
    public static Boolean h = null;
    public static String i = null;
    public static boolean j = false;
    public static int k = -1;
    public static Boolean l;
    public static ek4 q;
    public static jl4 r;
    public final Context a;
    public static final ThreadLocal m = new ThreadLocal();
    public static final ThreadLocal n = new jz3();
    public static final a.InterfaceC0023a o = new com.google.android.gms.dynamite.a();
    public static final a b = new b();
    public static final a c = new c();
    public static final a d = new d();
    public static final a e = new e();
    public static final a f = new f();
    public static final a g = new g();
    public static final a p = new h();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public interface InterfaceC0023a {
            int a(Context context, String str, boolean z);

            int b(Context context, String str);
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static class b {
            public int a = 0;
            public int b = 0;
            public int c = 0;
        }

        b a(Context context, String str, InterfaceC0023a interfaceC0023a);
    }

    public DynamiteModule(Context context) {
        c82.h(context);
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (fw1.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    public static int b(Context context, String str) {
        return e(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e9 A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01f2 A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01fb A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0206 A[Catch: all -> 0x0204, TRY_ENTER, TryCatch #4 {, blocks: (B:33:0x00ad, B:35:0x00b3, B:36:0x00b5, B:112:0x0206, B:113:0x020e), top: B:158:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:139:0x027f A[Catch: all -> 0x0080, TryCatch #1 {all -> 0x0080, blocks: (B:5:0x0044, B:9:0x007a, B:16:0x0086, B:19:0x008c, B:30:0x00a8, B:116:0x0211, B:117:0x021c, B:120:0x021f, B:121:0x0220, B:122:0x0228, B:139:0x027f, B:140:0x0291, B:123:0x0229, B:125:0x0247, B:127:0x0256, B:137:0x0276, B:138:0x027e, B:141:0x0292, B:142:0x02bf), top: B:155:0x0044, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x008c A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #1 {all -> 0x0080, blocks: (B:5:0x0044, B:9:0x007a, B:16:0x0086, B:19:0x008c, B:30:0x00a8, B:116:0x0211, B:117:0x021c, B:120:0x021f, B:121:0x0220, B:122:0x0228, B:139:0x027f, B:140:0x0291, B:123:0x0229, B:125:0x0247, B:127:0x0256, B:137:0x0276, B:138:0x027e, B:141:0x0292, B:142:0x02bf), top: B:155:0x0044, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0094  */
    /* JADX WARN: Code duplicated, block: B:23:0x0098  */
    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3 A[Catch: all -> 0x0204, TryCatch #4 {, blocks: (B:33:0x00ad, B:35:0x00b3, B:36:0x00b5, B:112:0x0206, B:113:0x020e), top: B:158:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8 A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00de A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0153 A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:80:0x015f A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:82:0x017e A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0185 A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:86:0x018d A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:87:0x019c A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x01a7 A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b7 A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01cc A[Catch: all -> 0x0112, LoadingException -> 0x0115, RemoteException -> 0x0118, TRY_LEAVE, TryCatch #8 {RemoteException -> 0x0118, LoadingException -> 0x0115, all -> 0x0112, blocks: (B:32:0x00ac, B:38:0x00b8, B:40:0x00bf, B:41:0x00d8, B:45:0x00de, B:47:0x00e6, B:49:0x00ea, B:50:0x00f3, B:57:0x00fe, B:65:0x012e, B:67:0x0136, B:68:0x013d, B:69:0x0146, B:64:0x011b, B:72:0x0149, B:73:0x014a, B:74:0x0152, B:75:0x0153, B:76:0x015b, B:79:0x015e, B:80:0x015f, B:82:0x017e, B:84:0x0185, B:86:0x018d, B:92:0x01c6, B:94:0x01cc, B:104:0x01e9, B:105:0x01f1, B:87:0x019c, B:88:0x01a4, B:90:0x01a7, B:91:0x01b7, B:106:0x01f2, B:107:0x01fa, B:108:0x01fb, B:109:0x0203, B:115:0x0210), top: B:163:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01db  */
    /* JADX WARN: Instruction removed from duplicated block: B:139:0x027f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00bf, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x015f, please report this as an issue */
    public static DynamiteModule d(Context context, a aVar, String str) throws Throwable {
        long j2;
        int i2;
        Boolean bool;
        ek4 ek4VarK;
        int iY;
        ff1 ff1VarB0;
        Object objY;
        DynamiteModule dynamiteModule;
        ch4 ch4Var;
        Cursor cursor;
        jl4 jl4Var;
        ch4 ch4Var2;
        boolean z;
        ff1 ff1VarY;
        Cursor cursor2;
        ThreadLocal threadLocal = m;
        ch4 ch4Var3 = (ch4) threadLocal.get();
        zi4 zi4Var = null;
        ch4 ch4Var4 = new ch4(null);
        threadLocal.set(ch4Var4);
        ThreadLocal threadLocal2 = n;
        Long l2 = (Long) threadLocal2.get();
        long jLongValue = l2.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            a.b bVarA = aVar.a(context, str, o);
            j2 = jLongValue;
            try {
                Log.i("DynamiteModule", "Considering local module " + str + ":" + bVarA.a + " and remote module " + str + ":" + bVarA.b);
                int i3 = bVarA.c;
                if (i3 != 0) {
                    if (i3 != -1) {
                        if (i3 == 1 || bVarA.b != 0) {
                            if (i3 == -1) {
                                DynamiteModule dynamiteModuleG = g(context, str);
                                if (j2 == 0) {
                                    threadLocal2.remove();
                                } else {
                                    threadLocal2.set(l2);
                                }
                                cursor2 = ch4Var4.a;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                threadLocal.set(ch4Var3);
                                return dynamiteModuleG;
                            }
                            if (i3 == 1) {
                                throw new LoadingException("VersionPolicy returned invalid code:" + i3, null);
                            }
                            try {
                                i2 = bVarA.b;
                                try {
                                    synchronized (DynamiteModule.class) {
                                        if (j(context)) {
                                            throw new LoadingException("Remote loading disabled", null);
                                        }
                                        bool = h;
                                    }
                                    if (bool != null) {
                                        throw new LoadingException("Failed to determine which loading route to use.", null);
                                    }
                                    if (bool.booleanValue()) {
                                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                        synchronized (DynamiteModule.class) {
                                            jl4Var = r;
                                        }
                                        if (jl4Var != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        ch4Var2 = (ch4) threadLocal.get();
                                        if (ch4Var2 != null || ch4Var2.a == null) {
                                            throw new LoadingException("No result cursor", null);
                                        }
                                        Context applicationContext = context.getApplicationContext();
                                        Cursor cursor3 = ch4Var2.a;
                                        ew1.Z(null);
                                        synchronized (DynamiteModule.class) {
                                            z = k >= 2;
                                        }
                                        if (z) {
                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                            ff1VarY = jl4Var.Z(ew1.Z(applicationContext), str, i2, ew1.Z(cursor3));
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                            ff1VarY = jl4Var.Y(ew1.Z(applicationContext), str, i2, ew1.Z(cursor3));
                                        }
                                        Context context2 = (Context) ew1.Y(ff1VarY);
                                        if (context2 == null) {
                                            throw new LoadingException("Failed to get module context", zi4Var);
                                        }
                                        dynamiteModule = new DynamiteModule(context2);
                                    } else {
                                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                        ek4VarK = k(context);
                                        if (ek4VarK != null) {
                                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                        }
                                        iY = ek4VarK.Y();
                                        if (iY >= 3) {
                                            ch4Var = (ch4) threadLocal.get();
                                            if (ch4Var != null) {
                                                throw new LoadingException("No cached result cursor holder", null);
                                            }
                                            ff1VarB0 = ek4VarK.c0(ew1.Z(context), str, i2, ew1.Z(ch4Var.a));
                                        } else if (iY == 2) {
                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                            ff1VarB0 = ek4VarK.d0(ew1.Z(context), str, i2);
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                            ff1VarB0 = ek4VarK.b0(ew1.Z(context), str, i2);
                                        }
                                        objY = ew1.Y(ff1VarB0);
                                        if (objY != null) {
                                            throw new LoadingException("Failed to load remote module.", null);
                                        }
                                        dynamiteModule = new DynamiteModule((Context) objY);
                                    }
                                    if (j2 == 0) {
                                        threadLocal2.remove();
                                    } else {
                                        threadLocal2.set(l2);
                                    }
                                    cursor = ch4Var4.a;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    threadLocal.set(ch4Var3);
                                    return dynamiteModule;
                                } catch (RemoteException e2) {
                                    throw new LoadingException("Failed to load remote module.", e2, null);
                                } catch (LoadingException e3) {
                                    throw e3;
                                } catch (Throwable th) {
                                    d80.a(context, th);
                                    throw new LoadingException("Failed to load remote module.", th, null);
                                }
                            } catch (LoadingException e4) {
                                Log.w("DynamiteModule", "Failed to load remote module: " + e4.getMessage());
                                int i4 = bVarA.a;
                                if (i4 == 0 || aVar.a(context, str, new i(i4, 0)).c != -1) {
                                    throw new LoadingException("Remote load failed. No local fallback found.", e4, null);
                                }
                                DynamiteModule dynamiteModuleG2 = g(context, str);
                                if (j2 == 0) {
                                    n.remove();
                                } else {
                                    n.set(l2);
                                }
                                Cursor cursor4 = ch4Var4.a;
                                if (cursor4 != null) {
                                    cursor4.close();
                                }
                                m.set(ch4Var3);
                                return dynamiteModuleG2;
                            }
                        }
                    } else if (bVarA.a != 0) {
                        i3 = -1;
                        if (i3 == 1) {
                        }
                        if (i3 == -1) {
                            DynamiteModule dynamiteModuleG3 = g(context, str);
                            if (j2 == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(l2);
                            }
                            cursor2 = ch4Var4.a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(ch4Var3);
                            return dynamiteModuleG3;
                        }
                        if (i3 == 1) {
                            throw new LoadingException("VersionPolicy returned invalid code:" + i3, null);
                        }
                        i2 = bVarA.b;
                        synchronized (DynamiteModule.class) {
                            if (j(context)) {
                                throw new LoadingException("Remote loading disabled", null);
                            }
                            bool = h;
                            if (bool != null) {
                                throw new LoadingException("Failed to determine which loading route to use.", null);
                            }
                            if (bool.booleanValue()) {
                                Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                synchronized (DynamiteModule.class) {
                                    jl4Var = r;
                                    if (jl4Var != null) {
                                        throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                    }
                                    ch4Var2 = (ch4) threadLocal.get();
                                    if (ch4Var2 != null) {
                                    }
                                    throw new LoadingException("No result cursor", null);
                                }
                            }
                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                            ek4VarK = k(context);
                            if (ek4VarK != null) {
                                throw new LoadingException("Failed to create IDynamiteLoader.", null);
                            }
                            iY = ek4VarK.Y();
                            if (iY >= 3) {
                                ch4Var = (ch4) threadLocal.get();
                                if (ch4Var != null) {
                                    throw new LoadingException("No cached result cursor holder", null);
                                }
                                ff1VarB0 = ek4VarK.c0(ew1.Z(context), str, i2, ew1.Z(ch4Var.a));
                            } else if (iY == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                ff1VarB0 = ek4VarK.d0(ew1.Z(context), str, i2);
                            } else {
                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                ff1VarB0 = ek4VarK.b0(ew1.Z(context), str, i2);
                            }
                            objY = ew1.Y(ff1VarB0);
                            if (objY != null) {
                                throw new LoadingException("Failed to load remote module.", null);
                            }
                            dynamiteModule = new DynamiteModule((Context) objY);
                            if (j2 == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(l2);
                            }
                            cursor = ch4Var4.a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            threadLocal.set(ch4Var3);
                            return dynamiteModule;
                        }
                    }
                }
                throw new LoadingException("No acceptable module " + str + " found. Local version is " + bVarA.a + " and remote version is " + bVarA.b + ".", null);
            } catch (Throwable th2) {
                th = th2;
                if (j2 == 0) {
                    n.remove();
                } else {
                    n.set(l2);
                }
                Cursor cursor5 = ch4Var4.a;
                if (cursor5 != null) {
                    cursor5.close();
                }
                m.set(ch4Var3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j2 = jLongValue;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:138:0x01cc */
    /* JADX WARN: Code duplicated, block: B:106:0x017d A[Catch: all -> 0x00ec, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00ec, blocks: (B:3:0x0002, B:64:0x00e1, B:66:0x00e7, B:74:0x010d, B:102:0x016f, B:106:0x017d, B:124:0x01d2, B:125:0x01d5, B:119:0x01c9, B:72:0x00f2, B:127:0x01d7, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:62:0x00de, B:21:0x0049, B:45:0x00a1, B:48:0x00a4, B:55:0x00bc, B:63:0x00e0, B:61:0x00c2), top: B:134:0x0002, inners: #5, #11 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0 A[Catch: all -> 0x0036, TryCatch #10 {all -> 0x0036, blocks: (B:9:0x0026, B:11:0x0032, B:52:0x00b9, B:16:0x003b, B:18:0x0042, B:20:0x0048, B:25:0x004f, B:27:0x0053, B:31:0x005d, B:33:0x0065, B:36:0x006c, B:43:0x0098, B:44:0x00a0, B:39:0x0073, B:41:0x0079, B:42:0x008a, B:47:0x00a3, B:50:0x00a6, B:51:0x00b0, B:17:0x003e), top: B:141:0x0026, inners: #12 }] */
    public static int e(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = h;
                Cursor cursor2 = null;
                int iZ = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        h(classLoader);
                                    } catch (LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!j(context)) {
                                        return 0;
                                    }
                                    if (j) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iF = f(context, str, z, true);
                                                String str2 = i;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderA = zu3.a();
                                                    if (classLoaderA == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            fo0.a();
                                                            String str3 = i;
                                                            c82.h(str3);
                                                            classLoaderA = eo0.a(str3, ClassLoader.getSystemClassLoader());
                                                        } else {
                                                            String str4 = i;
                                                            c82.h(str4);
                                                            classLoaderA = new hx3(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    h(classLoaderA);
                                                    declaredField.set(null, classLoaderA);
                                                    h = bool2;
                                                    return iF;
                                                }
                                                return iF;
                                            } catch (LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                h = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e2.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z, false);
                    } catch (LoadingException e3) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e3.getMessage());
                        return 0;
                    }
                }
                ek4 ek4VarK = k(context);
                try {
                    if (ek4VarK != null) {
                        try {
                            int iY = ek4VarK.Y();
                            if (iY >= 3) {
                                ch4 ch4Var = (ch4) m.get();
                                if (ch4Var == null || (cursor = ch4Var.a) == null) {
                                    Cursor cursor3 = (Cursor) ew1.Y(ek4VarK.e0(ew1.Z(context), str, z, ((Long) n.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i2 = cursor3.getInt(0);
                                                cursor2 = (i2 <= 0 || !i(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iZ = i2;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e4) {
                                            remoteException = e4;
                                            cursor2 = cursor3;
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iZ = cursor.getInt(0);
                                }
                            } else if (iY == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iZ = ek4VarK.a0(ew1.Z(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iZ = ek4VarK.Z(ew1.Z(context), str, z);
                            }
                        } catch (RemoteException e5) {
                            remoteException = e5;
                        }
                    }
                    return iZ;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            d80.a(context, th5);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:65:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static int f(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        ?? r1 = 0;
        ?? r2 = 0;
        ?? r3 = 0;
        ?? r4 = 0;
        try {
            try {
                boolean z3 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) n.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z4 = false;
                            int i2 = cursorQuery.getInt(0);
                            if (i2 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        i = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            k = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (cursorQuery.getInt(columnIndex2) == 0) {
                                                z3 = false;
                                            }
                                            j = z3;
                                            z4 = z3;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (i(cursorQuery)) {
                                    cursorQuery = null;
                                }
                            }
                            if (z2 && z4) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", r3 == true ? 1 : 0);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i2;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        if (exc instanceof LoadingException) {
                            throw exc;
                        }
                        throw new LoadingException("V2 version check failed", exc, r2 == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", r4 == true ? 1 : 0);
            } catch (Throwable th3) {
                th = th3;
                r1 = context;
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
        } catch (Exception e3) {
            exc = e3;
        } catch (Throwable th4) {
            th = th4;
            if (r1 != 0) {
                throw th;
            }
            r1.close();
            throw th;
        }
    }

    public static DynamiteModule g(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context.getApplicationContext());
    }

    public static void h(ClassLoader classLoader) throws LoadingException {
        jl4 jl4Var;
        zi4 zi4Var = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                jl4Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                jl4Var = iInterfaceQueryLocalInterface instanceof jl4 ? (jl4) iInterfaceQueryLocalInterface : new jl4(iBinder);
            }
            r = jl4Var;
        } catch (ClassNotFoundException e2) {
            e = e2;
            throw new LoadingException("Failed to instantiate dynamite loader", e, zi4Var);
        } catch (IllegalAccessException e3) {
            e = e3;
            throw new LoadingException("Failed to instantiate dynamite loader", e, zi4Var);
        } catch (InstantiationException e4) {
            e = e4;
            throw new LoadingException("Failed to instantiate dynamite loader", e, zi4Var);
        } catch (NoSuchMethodException e5) {
            e = e5;
            throw new LoadingException("Failed to instantiate dynamite loader", e, zi4Var);
        } catch (InvocationTargetException e6) {
            e = e6;
            throw new LoadingException("Failed to instantiate dynamite loader", e, zi4Var);
        }
    }

    public static boolean i(Cursor cursor) {
        ch4 ch4Var = (ch4) m.get();
        if (ch4Var == null || ch4Var.a != null) {
            return false;
        }
        ch4Var.a = cursor;
        return true;
    }

    public static boolean j(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(l)) {
            return true;
        }
        boolean z = false;
        if (l == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (pa1.b().c(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            l = Boolean.valueOf(z);
            if (z && providerInfoResolveContentProvider != null && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                j = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    public static ek4 k(Context context) {
        ek4 ek4Var;
        synchronized (DynamiteModule.class) {
            ek4 ek4Var2 = q;
            if (ek4Var2 != null) {
                return ek4Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    ek4Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    ek4Var = iInterfaceQueryLocalInterface instanceof ek4 ? (ek4) iInterfaceQueryLocalInterface : new ek4(iBinder);
                }
                if (ek4Var != null) {
                    q = ek4Var;
                    return ek4Var;
                }
            } catch (Exception e2) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e2.getMessage());
            }
            return null;
        }
    }

    public IBinder c(String str) throws LoadingException {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e2, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class LoadingException extends Exception {
        public /* synthetic */ LoadingException(String str, zi4 zi4Var) {
            super(str);
        }

        public /* synthetic */ LoadingException(String str, Throwable th, zi4 zi4Var) {
            super(str, th);
        }
    }
}
