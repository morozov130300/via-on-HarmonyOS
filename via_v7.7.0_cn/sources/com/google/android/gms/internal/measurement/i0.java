package com.google.android.gms.internal.measurement;

import defpackage.ac4;
import defpackage.af4;
import defpackage.ag4;
import defpackage.ah4;
import defpackage.ai4;
import defpackage.bg4;
import defpackage.cc4;
import defpackage.ff4;
import defpackage.id4;
import defpackage.ih4;
import defpackage.jh4;
import defpackage.lf4;
import defpackage.lg4;
import defpackage.nf4;
import defpackage.ng4;
import defpackage.py1;
import defpackage.qg4;
import defpackage.rh4;
import defpackage.sg4;
import defpackage.su1;
import defpackage.vg4;
import defpackage.vy1;
import defpackage.xg4;
import defpackage.yd4;
import defpackage.yg4;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements yg4 {
    public static final int[] p = new int[0];
    public static final Unsafe q = rh4.l();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final qg4 e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final ag4 k;
    public final ih4 l;
    public final yd4 m;
    public final sg4 n;
    public final lg4 o;

    public i0(int[] iArr, Object[] objArr, int i, int i2, qg4 qg4Var, boolean z, boolean z2, int[] iArr2, int i3, int i4, sg4 sg4Var, ag4 ag4Var, ih4 ih4Var, yd4 yd4Var, lg4 lg4Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = z;
        boolean z3 = false;
        if (yd4Var != null && yd4Var.c(qg4Var)) {
            z3 = true;
        }
        this.f = z3;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.n = sg4Var;
        this.k = ag4Var;
        this.l = ih4Var;
        this.m = yd4Var;
        this.e = qg4Var;
        this.o = lg4Var;
    }

    public static boolean A(Object obj, int i, yg4 yg4Var) {
        return yg4Var.b(rh4.k(obj, i & 1048575));
    }

    public static boolean B(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof g0) {
            return ((g0) obj).A();
        }
        return true;
    }

    public static boolean D(Object obj, long j) {
        return ((Boolean) rh4.k(obj, j)).booleanValue();
    }

    public static final void E(int i, Object obj, ai4 ai4Var) {
        if (obj instanceof String) {
            ai4Var.h(i, (String) obj);
        } else {
            ai4Var.z(i, (zzka) obj);
        }
    }

    public static jh4 G(Object obj) {
        g0 g0Var = (g0) obj;
        jh4 jh4Var = g0Var.zzc;
        if (jh4Var != jh4.c()) {
            return jh4Var;
        }
        jh4 jh4VarF = jh4.f();
        g0Var.zzc = jh4VarF;
        return jh4VarF;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0277  */
    /* JADX WARN: Code duplicated, block: B:125:0x027a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0291  */
    /* JADX WARN: Code duplicated, block: B:129:0x0294  */
    /* JADX WARN: Code duplicated, block: B:177:0x038e  */
    public static i0 H(Class cls, ng4 ng4Var, sg4 sg4Var, ag4 ag4Var, ih4 ih4Var, yd4 yd4Var, lg4 lg4Var) {
        int i;
        int iCharAt;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        xg4 xg4Var;
        int i15;
        int i16;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i17;
        int i18;
        int i19;
        int i20;
        Field fieldO;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        Object obj;
        Field fieldO2;
        int i24;
        Object obj2;
        Field fieldO3;
        int i25;
        char cCharAt10;
        int i26;
        char cCharAt11;
        int i27;
        char cCharAt12;
        int i28;
        char cCharAt13;
        if (!(ng4Var instanceof xg4)) {
            su1.a(ng4Var);
            throw null;
        }
        xg4 xg4Var2 = (xg4) ng4Var;
        int iB = xg4Var2.b();
        String strC = xg4Var2.c();
        int length = strC.length();
        int i29 = 0;
        int i30 = 55296;
        if (strC.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i = i31 + 1;
                if (strC.charAt(i31) < 55296) {
                    break;
                }
                i31 = i;
            }
        } else {
            i = 1;
        }
        int i32 = i + 1;
        int iCharAt2 = strC.charAt(i);
        if (iCharAt2 >= 55296) {
            int i33 = iCharAt2 & 8191;
            int i34 = 13;
            while (true) {
                i28 = i32 + 1;
                cCharAt13 = strC.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i28;
            }
            iCharAt2 = i33 | (cCharAt13 << i34);
            i32 = i28;
        }
        if (iCharAt2 == 0) {
            iArr = p;
            i2 = 0;
            i5 = 0;
            iCharAt = 0;
            i4 = 0;
            i6 = 0;
            i3 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt3 = strC.charAt(i32);
            if (iCharAt3 >= 55296) {
                int i36 = iCharAt3 & 8191;
                int i37 = 13;
                while (true) {
                    i14 = i35 + 1;
                    cCharAt8 = strC.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i14;
                }
                iCharAt3 = i36 | (cCharAt8 << i37);
                i35 = i14;
            }
            int i38 = i35 + 1;
            int iCharAt4 = strC.charAt(i35);
            if (iCharAt4 >= 55296) {
                int i39 = iCharAt4 & 8191;
                int i40 = 13;
                while (true) {
                    i13 = i38 + 1;
                    cCharAt7 = strC.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i13;
                }
                iCharAt4 = i39 | (cCharAt7 << i40);
                i38 = i13;
            }
            int i41 = i38 + 1;
            int iCharAt5 = strC.charAt(i38);
            if (iCharAt5 >= 55296) {
                int i42 = iCharAt5 & 8191;
                int i43 = 13;
                while (true) {
                    i12 = i41 + 1;
                    cCharAt6 = strC.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i12;
                }
                iCharAt5 = i42 | (cCharAt6 << i43);
                i41 = i12;
            }
            int i44 = i41 + 1;
            int iCharAt6 = strC.charAt(i41);
            if (iCharAt6 >= 55296) {
                int i45 = iCharAt6 & 8191;
                int i46 = 13;
                while (true) {
                    i11 = i44 + 1;
                    cCharAt5 = strC.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i11;
                }
                iCharAt6 = i45 | (cCharAt5 << i46);
                i44 = i11;
            }
            int i47 = i44 + 1;
            iCharAt = strC.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i10 = i47 + 1;
                    cCharAt4 = strC.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i10;
                }
                iCharAt = i48 | (cCharAt4 << i49);
                i47 = i10;
            }
            int i50 = i47 + 1;
            int iCharAt7 = strC.charAt(i47);
            if (iCharAt7 >= 55296) {
                int i51 = iCharAt7 & 8191;
                int i52 = 13;
                while (true) {
                    i9 = i50 + 1;
                    cCharAt3 = strC.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i9;
                }
                iCharAt7 = i51 | (cCharAt3 << i52);
                i50 = i9;
            }
            int i53 = i50 + 1;
            int iCharAt8 = strC.charAt(i50);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i8 = i53 + 1;
                    cCharAt2 = strC.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i8;
                }
                iCharAt8 = i54 | (cCharAt2 << i55);
                i53 = i8;
            }
            int i56 = i53 + 1;
            int iCharAt9 = strC.charAt(i53);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = i56;
                int i59 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt = strC.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i58 = i7;
                }
                iCharAt9 = i57 | (cCharAt << i59);
                i56 = i7;
            }
            int i60 = iCharAt9 + iCharAt7 + iCharAt8;
            int i61 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[i60];
            i29 = iCharAt3;
            iArr = iArr2;
            i2 = iCharAt7;
            i3 = iCharAt9;
            i32 = i56;
            i4 = iCharAt5;
            i5 = i61;
            i6 = iCharAt6;
        }
        Unsafe unsafe = q;
        Object[] objArrD = xg4Var2.d();
        Class<?> cls2 = xg4Var2.zza().getClass();
        int i62 = i3 + i2;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i63];
        int i64 = i3;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (true) {
            boolean z = iB == 2;
            if (i32 >= length) {
                return new i0(iArr3, objArr, i4, i6, xg4Var2.zza(), z, false, iArr, i3, i62, sg4Var, ag4Var, ih4Var, yd4Var, lg4Var);
            }
            int i68 = i32 + 1;
            int iCharAt10 = strC.charAt(i32);
            if (iCharAt10 >= i30) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i27 = i70 + 1;
                    cCharAt12 = strC.charAt(i70);
                    xg4Var = xg4Var2;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i27;
                    xg4Var2 = xg4Var;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i15 = i27;
            } else {
                xg4Var = xg4Var2;
                i15 = i68;
            }
            int i72 = i15 + 1;
            int iCharAt11 = strC.charAt(i15);
            int i73 = iB;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i74 = iCharAt11 & 8191;
                int i75 = 13;
                while (true) {
                    i26 = i72 + 1;
                    cCharAt11 = strC.charAt(i72);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i74 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i72 = i26;
                    c = 55296;
                }
                iCharAt11 = i74 | (cCharAt11 << i75);
                i72 = i26;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i76 = iCharAt11 & 255;
            int i77 = length;
            if (i76 >= 51) {
                int i78 = i72 + 1;
                int iCharAt12 = strC.charAt(i72);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i79 = iCharAt12 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i25 = i80 + 1;
                        cCharAt10 = strC.charAt(i80);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i79 |= (cCharAt10 & 8191) << i81;
                        i81 += 13;
                        i80 = i25;
                        c2 = 55296;
                    }
                    iCharAt12 = i79 | (cCharAt10 << i81);
                    i21 = i25;
                } else {
                    i21 = i78;
                }
                int i82 = i21;
                int i83 = i76 - 51;
                i16 = i29;
                if (i83 == 9 || i83 == 17) {
                    int i84 = i67 / 3;
                    i22 = i5 + 1;
                    objArr[i84 + i84 + 1] = objArrD[i5];
                } else {
                    if (i83 == 12 && !z) {
                        int i85 = i67 / 3;
                        i22 = i5 + 1;
                        objArr[i85 + i85 + 1] = objArrD[i5];
                    }
                    i23 = iCharAt12 + iCharAt12;
                    obj = objArrD[i23];
                    if (obj instanceof Field) {
                        fieldO2 = (Field) obj;
                    } else {
                        fieldO2 = o(cls2, (String) obj);
                        objArrD[i23] = fieldO2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO2);
                    i24 = i23 + 1;
                    obj2 = objArrD[i24];
                    if (obj2 instanceof Field) {
                        fieldO3 = (Field) obj2;
                    } else {
                        fieldO3 = o(cls2, (String) obj2);
                        objArrD[i24] = fieldO3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                    i19 = iObjectFieldOffset3;
                    strC = strC;
                    i72 = i82;
                    i18 = 0;
                }
                i5 = i22;
                i23 = iCharAt12 + iCharAt12;
                obj = objArrD[i23];
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = o(cls2, (String) obj);
                    objArrD[i23] = fieldO2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldO2);
                i24 = i23 + 1;
                obj2 = objArrD[i24];
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = o(cls2, (String) obj2);
                    objArrD[i24] = fieldO3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                i19 = iObjectFieldOffset4;
                strC = strC;
                i72 = i82;
                i18 = 0;
            } else {
                i16 = i29;
                int i86 = i5 + 1;
                Field fieldO4 = o(cls2, (String) objArrD[i5]);
                if (i76 == 9 || i76 == 17) {
                    int i87 = i67 / 3;
                    objArr[i87 + i87 + 1] = fieldO4.getType();
                } else {
                    if (i76 == 27 || i76 == 49) {
                        int i88 = i67 / 3;
                        i5 += 2;
                        objArr[i88 + i88 + 1] = objArrD[i86];
                    } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                        if (!z) {
                            int i89 = i67 / 3;
                            i5 += 2;
                            objArr[i89 + i89 + 1] = objArrD[i86];
                        }
                    } else if (i76 == 50) {
                        int i90 = i64 + 1;
                        iArr[i64] = i67;
                        int i91 = i67 / 3;
                        int i92 = i5 + 2;
                        int i93 = i91 + i91;
                        objArr[i93] = objArrD[i86];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr[i93 + 1] = objArrD[i92];
                            i5 += 3;
                        } else {
                            i5 = i92;
                        }
                        i64 = i90;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) == 4096 || i76 > 17) {
                        i17 = 0;
                    } else {
                        int i94 = i72 + 1;
                        int iCharAt13 = strC.charAt(i72);
                        if (iCharAt13 >= 55296) {
                            int i95 = iCharAt13 & 8191;
                            int i96 = 13;
                            while (true) {
                                i20 = i94 + 1;
                                cCharAt9 = strC.charAt(i94);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i95 |= (cCharAt9 & 8191) << i96;
                                i96 += 13;
                                i94 = i20;
                            }
                            iCharAt13 = i95 | (cCharAt9 << i96);
                        } else {
                            i20 = i94;
                        }
                        int i97 = i16 + i16 + (iCharAt13 / 32);
                        Object obj3 = objArrD[i97];
                        if (obj3 instanceof Field) {
                            fieldO = (Field) obj3;
                        } else {
                            fieldO = o(cls2, (String) obj3);
                            objArrD[i97] = fieldO;
                        }
                        i17 = iCharAt13 % 32;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO);
                        i72 = i20;
                    }
                    if (i76 >= 18 && i76 <= 49) {
                        iArr[i65] = iObjectFieldOffset;
                        i65++;
                    }
                    i18 = i17;
                    i19 = iObjectFieldOffset;
                }
                i5 = i86;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) == 4096) {
                    i17 = 0;
                } else {
                    i17 = 0;
                }
                if (i76 >= 18) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
                i18 = i17;
                i19 = iObjectFieldOffset;
            }
            int i98 = i67 + 1;
            iArr3[i67] = iCharAt10;
            int i99 = i67 + 2;
            iArr3[i98] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i76 << 20) | i19;
            i67 += 3;
            iArr3[i99] = (i18 << 20) | iObjectFieldOffset2;
            i32 = i72;
            i66 = i66;
            iB = i73;
            length = i77;
            xg4Var2 = xg4Var;
            strC = strC;
            i29 = i16;
            i30 = 55296;
        }
    }

    public static double I(Object obj, long j) {
        return ((Double) rh4.k(obj, j)).doubleValue();
    }

    public static float J(Object obj, long j) {
        return ((Float) rh4.k(obj, j)).floatValue();
    }

    public static int L(Object obj, long j) {
        return ((Integer) rh4.k(obj, j)).intValue();
    }

    public static int T(int i) {
        return (i >>> 20) & 255;
    }

    public static long V(Object obj, long j) {
        return ((Long) rh4.k(obj, j)).longValue();
    }

    public static Field o(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static void p(Object obj) {
        if (B(obj)) {
            return;
        }
        py1.a("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    public final boolean C(Object obj, int i, int i2) {
        return rh4.h(obj, (long) (R(i2) & 1048575)) == i;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12421. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int F(java.lang.Object r28, byte[] r29, int r30, int r31, int r32, defpackage.ac4 r33) {
        /*
            Method dump skipped, instruction units count: 1242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.i0.F(java.lang.Object, byte[], int, int, int, ac4):int");
    }

    public final int K(Object obj) {
        int i;
        int iY;
        int iY2;
        int iZ;
        int iY3;
        int iY4;
        int iY5;
        int iY6;
        int iJ;
        int iY7;
        int iZ2;
        int iY8;
        int iY9;
        Unsafe unsafe = q;
        int i2 = 0;
        int i3 = 1048575;
        int i4 = 0;
        for (int i5 = 0; i5 < this.a.length; i5 += 3) {
            int iU = U(i5);
            int[] iArr = this.a;
            int i6 = iArr[i5];
            int iT = T(iU);
            if (iT <= 17) {
                int i7 = iArr[i5 + 2];
                int i8 = i7 & 1048575;
                int i9 = i7 >>> 20;
                if (i8 != i3) {
                    i4 = unsafe.getInt(obj, i8);
                    i3 = i8;
                }
                i = 1 << i9;
            } else {
                i = 0;
            }
            long j = iU & 1048575;
            switch (iT) {
                case 0:
                    if ((i4 & i) != 0) {
                        iY = f0.y(i6 << 3);
                        iJ = iY + 8;
                        i2 += iJ;
                    }
                    break;
                case 1:
                    if ((i4 & i) != 0) {
                        iY2 = f0.y(i6 << 3);
                        iJ = iY2 + 4;
                        i2 += iJ;
                    }
                    break;
                case 2:
                    if ((i4 & i) != 0) {
                        iZ = f0.z(unsafe.getLong(obj, j));
                        iY3 = f0.y(i6 << 3);
                        i2 += iY3 + iZ;
                    }
                    break;
                case 3:
                    if ((i4 & i) != 0) {
                        iZ = f0.z(unsafe.getLong(obj, j));
                        iY3 = f0.y(i6 << 3);
                        i2 += iY3 + iZ;
                    }
                    break;
                case 4:
                    if ((i4 & i) != 0) {
                        iZ = f0.v(unsafe.getInt(obj, j));
                        iY3 = f0.y(i6 << 3);
                        i2 += iY3 + iZ;
                    }
                    break;
                case 5:
                    if ((i4 & i) != 0) {
                        iY = f0.y(i6 << 3);
                        iJ = iY + 8;
                        i2 += iJ;
                    }
                    break;
                case 6:
                    if ((i4 & i) != 0) {
                        iY2 = f0.y(i6 << 3);
                        iJ = iY2 + 4;
                        i2 += iJ;
                    }
                    break;
                case 7:
                    if ((i4 & i) != 0) {
                        iY4 = f0.y(i6 << 3);
                        iJ = iY4 + 1;
                        i2 += iJ;
                    }
                    break;
                case 8:
                    if ((i4 & i) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzka) {
                            int i10 = i6 << 3;
                            Logger logger = f0.b;
                            int iZzd = ((zzka) object).zzd();
                            iY5 = f0.y(iZzd) + iZzd;
                            iY6 = f0.y(i10);
                            iJ = iY6 + iY5;
                            i2 += iJ;
                        } else {
                            iZ = f0.x((String) object);
                            iY3 = f0.y(i6 << 3);
                            i2 += iY3 + iZ;
                        }
                    }
                    break;
                case 9:
                    if ((i4 & i) != 0) {
                        iJ = ah4.J(i6, unsafe.getObject(obj, j), k(i5));
                        i2 += iJ;
                    }
                    break;
                case 10:
                    if ((i4 & i) != 0) {
                        zzka zzkaVar = (zzka) unsafe.getObject(obj, j);
                        int i11 = i6 << 3;
                        Logger logger2 = f0.b;
                        int iZzd2 = zzkaVar.zzd();
                        iY5 = f0.y(iZzd2) + iZzd2;
                        iY6 = f0.y(i11);
                        iJ = iY6 + iY5;
                        i2 += iJ;
                    }
                    break;
                case 11:
                    if ((i4 & i) != 0) {
                        iZ = f0.y(unsafe.getInt(obj, j));
                        iY3 = f0.y(i6 << 3);
                        i2 += iY3 + iZ;
                    }
                    break;
                case 12:
                    if ((i4 & i) != 0) {
                        iZ = f0.v(unsafe.getInt(obj, j));
                        iY3 = f0.y(i6 << 3);
                        i2 += iY3 + iZ;
                    }
                    break;
                case 13:
                    if ((i4 & i) != 0) {
                        iY2 = f0.y(i6 << 3);
                        iJ = iY2 + 4;
                        i2 += iJ;
                    }
                    break;
                case 14:
                    if ((i4 & i) != 0) {
                        iY = f0.y(i6 << 3);
                        iJ = iY + 8;
                        i2 += iJ;
                    }
                    break;
                case 15:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(obj, j);
                        iY3 = f0.y(i6 << 3);
                        iZ = f0.y((i12 >> 31) ^ (i12 + i12));
                        i2 += iY3 + iZ;
                    }
                    break;
                case 16:
                    if ((i & i4) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        iY7 = f0.y(i6 << 3);
                        iZ2 = f0.z((j2 >> 63) ^ (j2 + j2));
                        iJ = iY7 + iZ2;
                        i2 += iJ;
                    }
                    break;
                case 17:
                    if ((i4 & i) != 0) {
                        iJ = f0.u(i6, (qg4) unsafe.getObject(obj, j), k(i5));
                        i2 += iJ;
                    }
                    break;
                case 18:
                    iJ = ah4.C(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 19:
                    iJ = ah4.A(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 20:
                    iJ = ah4.H(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 21:
                    iJ = ah4.S(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 22:
                    iJ = ah4.F(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 23:
                    iJ = ah4.C(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 24:
                    iJ = ah4.A(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 25:
                    iJ = ah4.w(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 26:
                    iJ = ah4.P(i6, (List) unsafe.getObject(obj, j));
                    i2 += iJ;
                    break;
                case 27:
                    iJ = ah4.K(i6, (List) unsafe.getObject(obj, j), k(i5));
                    i2 += iJ;
                    break;
                case 28:
                    iJ = ah4.x(i6, (List) unsafe.getObject(obj, j));
                    i2 += iJ;
                    break;
                case 29:
                    iJ = ah4.Q(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 30:
                    iJ = ah4.y(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 31:
                    iJ = ah4.A(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 32:
                    iJ = ah4.C(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 33:
                    iJ = ah4.L(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 34:
                    iJ = ah4.N(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += iJ;
                    break;
                case 35:
                    iZ = ah4.D((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i13 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i13);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 36:
                    iZ = ah4.B((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i14 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i14);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 37:
                    iZ = ah4.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i15 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i15);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 38:
                    iZ = ah4.T((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i16 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i16);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 39:
                    iZ = ah4.G((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i17 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i17);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 40:
                    iZ = ah4.D((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i18 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i18);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 41:
                    iZ = ah4.B((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i19 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i19);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = ah4.a;
                    iZ = list.size();
                    if (iZ > 0) {
                        int i20 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i20);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 43:
                    iZ = ah4.R((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i21 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i21);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 44:
                    iZ = ah4.z((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i22 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i22);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 45:
                    iZ = ah4.B((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i23 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i23);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 46:
                    iZ = ah4.D((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i24 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i24);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 47:
                    iZ = ah4.M((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i25 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i25);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 48:
                    iZ = ah4.O((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i26 = i6 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i26);
                        iY3 = iY9 + iY8;
                        i2 += iY3 + iZ;
                    }
                    break;
                case 49:
                    iJ = ah4.E(i6, (List) unsafe.getObject(obj, j), k(i5));
                    i2 += iJ;
                    break;
                case 50:
                    lg4.a(i6, unsafe.getObject(obj, j), l(i5));
                    break;
                case 51:
                    if (C(obj, i6, i5)) {
                        iY = f0.y(i6 << 3);
                        iJ = iY + 8;
                        i2 += iJ;
                    }
                    break;
                case 52:
                    if (C(obj, i6, i5)) {
                        iY2 = f0.y(i6 << 3);
                        iJ = iY2 + 4;
                        i2 += iJ;
                    }
                    break;
                case 53:
                    if (C(obj, i6, i5)) {
                        iZ = f0.z(V(obj, j));
                        iY3 = f0.y(i6 << 3);
                        i2 += iY3 + iZ;
                    }
                    break;
                case 54:
                    if (C(obj, i6, i5)) {
                        iZ = f0.z(V(obj, j));
                        iY3 = f0.y(i6 << 3);
                        i2 += iY3 + iZ;
                    }
                    break;
                case 55:
                    if (C(obj, i6, i5)) {
                        iZ = f0.v(L(obj, j));
                        iY3 = f0.y(i6 << 3);
                        i2 += iY3 + iZ;
                    }
                    break;
                case 56:
                    if (C(obj, i6, i5)) {
                        iY = f0.y(i6 << 3);
                        iJ = iY + 8;
                        i2 += iJ;
                    }
                    break;
                case 57:
                    if (C(obj, i6, i5)) {
                        iY2 = f0.y(i6 << 3);
                        iJ = iY2 + 4;
                        i2 += iJ;
                    }
                    break;
                case 58:
                    if (C(obj, i6, i5)) {
                        iY4 = f0.y(i6 << 3);
                        iJ = iY4 + 1;
                        i2 += iJ;
                    }
                    break;
                case 59:
                    if (C(obj, i6, i5)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzka) {
                            int i27 = i6 << 3;
                            Logger logger3 = f0.b;
                            int iZzd3 = ((zzka) object2).zzd();
                            iY5 = f0.y(iZzd3) + iZzd3;
                            iY6 = f0.y(i27);
                            iJ = iY6 + iY5;
                            i2 += iJ;
                        } else {
                            iZ = f0.x((String) object2);
                            iY3 = f0.y(i6 << 3);
                            i2 += iY3 + iZ;
                        }
                    }
                    break;
                case 60:
                    if (C(obj, i6, i5)) {
                        iJ = ah4.J(i6, unsafe.getObject(obj, j), k(i5));
                        i2 += iJ;
                    }
                    break;
                case 61:
                    if (C(obj, i6, i5)) {
                        zzka zzkaVar2 = (zzka) unsafe.getObject(obj, j);
                        int i28 = i6 << 3;
                        Logger logger4 = f0.b;
                        int iZzd4 = zzkaVar2.zzd();
                        iY5 = f0.y(iZzd4) + iZzd4;
                        iY6 = f0.y(i28);
                        iJ = iY6 + iY5;
                        i2 += iJ;
                    }
                    break;
                case 62:
                    if (C(obj, i6, i5)) {
                        iZ = f0.y(L(obj, j));
                        iY3 = f0.y(i6 << 3);
                        i2 += iY3 + iZ;
                    }
                    break;
                case 63:
                    if (C(obj, i6, i5)) {
                        iZ = f0.v(L(obj, j));
                        iY3 = f0.y(i6 << 3);
                        i2 += iY3 + iZ;
                    }
                    break;
                case 64:
                    if (C(obj, i6, i5)) {
                        iY2 = f0.y(i6 << 3);
                        iJ = iY2 + 4;
                        i2 += iJ;
                    }
                    break;
                case 65:
                    if (C(obj, i6, i5)) {
                        iY = f0.y(i6 << 3);
                        iJ = iY + 8;
                        i2 += iJ;
                    }
                    break;
                case 66:
                    if (C(obj, i6, i5)) {
                        int iL = L(obj, j);
                        iY3 = f0.y(i6 << 3);
                        iZ = f0.y((iL >> 31) ^ (iL + iL));
                        i2 += iY3 + iZ;
                    }
                    break;
                case 67:
                    if (C(obj, i6, i5)) {
                        long jV = V(obj, j);
                        iY7 = f0.y(i6 << 3);
                        iZ2 = f0.z((jV >> 63) ^ (jV + jV));
                        iJ = iY7 + iZ2;
                        i2 += iJ;
                    }
                    break;
                case 68:
                    if (C(obj, i6, i5)) {
                        iJ = f0.u(i6, (qg4) unsafe.getObject(obj, j), k(i5));
                        i2 += iJ;
                    }
                    break;
            }
        }
        ih4 ih4Var = this.l;
        int iA = i2 + ih4Var.a(ih4Var.d(obj));
        if (!this.f) {
            return iA;
        }
        this.m.a(obj);
        throw null;
    }

    public final int M(Object obj, byte[] bArr, int i, int i2, int i3, long j, ac4 ac4Var) {
        Unsafe unsafe = q;
        Object objL = l(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((zzmc) object).zze()) {
            zzmc zzmcVarZzb = zzmc.zza().zzb();
            lg4.b(zzmcVarZzb, object);
            unsafe.putObject(obj, j, zzmcVarZzb);
        }
        su1.a(objL);
        throw null;
    }

    public final int N(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, ac4 ac4Var) throws zzll {
        Unsafe unsafe = q;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(cc4.p(bArr, i))));
                int i9 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(cc4.b(bArr, i))));
                int i10 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iM = cc4.m(bArr, i, ac4Var);
                unsafe.putObject(obj, j, Long.valueOf(ac4Var.b));
                unsafe.putInt(obj, j2, i4);
                return iM;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iJ = cc4.j(bArr, i, ac4Var);
                unsafe.putObject(obj, j, Integer.valueOf(ac4Var.a));
                unsafe.putInt(obj, j2, i4);
                return iJ;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(cc4.p(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(cc4.b(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iM2 = cc4.m(bArr, i, ac4Var);
                unsafe.putObject(obj, j, Boolean.valueOf(ac4Var.b != 0));
                unsafe.putInt(obj, j2, i4);
                return iM2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iJ2 = cc4.j(bArr, i, ac4Var);
                int i13 = ac4Var.a;
                if (i13 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !l0.e(bArr, iJ2, iJ2 + i13)) {
                        throw zzll.zzc();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iJ2, i13, nf4.b));
                    iJ2 += i13;
                }
                unsafe.putInt(obj, j2, i4);
                return iJ2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objN = n(obj, i4, i8);
                int iO = cc4.o(objN, k(i8), bArr, i, i2, ac4Var);
                v(obj, i4, i8, objN);
                return iO;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iA = cc4.a(bArr, i, ac4Var);
                unsafe.putObject(obj, j, ac4Var.c);
                unsafe.putInt(obj, j2, i4);
                return iA;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iJ3 = cc4.j(bArr, i, ac4Var);
                int i14 = ac4Var.a;
                ff4 ff4VarJ = j(i8);
                if (ff4VarJ != null && !ff4VarJ.i(i14)) {
                    G(obj).j(i3, Long.valueOf(i14));
                    return iJ3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i14));
                unsafe.putInt(obj, j2, i4);
                return iJ3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iJ4 = cc4.j(bArr, i, ac4Var);
                unsafe.putObject(obj, j, Integer.valueOf(id4.a(ac4Var.a)));
                unsafe.putInt(obj, j2, i4);
                return iJ4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iM3 = cc4.m(bArr, i, ac4Var);
                unsafe.putObject(obj, j, Long.valueOf(id4.b(ac4Var.b)));
                unsafe.putInt(obj, j2, i4);
                return iM3;
            case 68:
                if (i5 == 3) {
                    Object objN2 = n(obj, i4, i8);
                    int iN = cc4.n(objN2, k(i8), bArr, i, i2, (i3 & (-8)) | 4, ac4Var);
                    v(obj, i4, i8, objN2);
                    return iN;
                }
                break;
        }
        return i;
    }

    public final int O(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, ac4 ac4Var) throws zzll {
        int iL;
        Unsafe unsafe = q;
        lf4 lf4VarJ = (lf4) unsafe.getObject(obj, j2);
        if (!lf4VarJ.b()) {
            int size = lf4VarJ.size();
            lf4VarJ = lf4VarJ.j(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, lf4VarJ);
        }
        lf4 lf4Var = lf4VarJ;
        Object objA = null;
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                    if (i5 == 1) {
                        su1.a(lf4Var);
                        Double.longBitsToDouble(cc4.p(bArr, i));
                        throw null;
                    }
                    return i;
                }
                su1.a(lf4Var);
                int iJ = cc4.j(bArr, i, ac4Var);
                int i8 = ac4Var.a + iJ;
                if (iJ < i8) {
                    Double.longBitsToDouble(cc4.p(bArr, iJ));
                    throw null;
                }
                if (iJ == i8) {
                    return iJ;
                }
                throw zzll.zzf();
            case 19:
            case 36:
                if (i5 != 2) {
                    if (i5 == 5) {
                        su1.a(lf4Var);
                        Float.intBitsToFloat(cc4.b(bArr, i));
                        throw null;
                    }
                    return i;
                }
                su1.a(lf4Var);
                int iJ2 = cc4.j(bArr, i, ac4Var);
                int i9 = ac4Var.a + iJ2;
                if (iJ2 < i9) {
                    Float.intBitsToFloat(cc4.b(bArr, iJ2));
                    throw null;
                }
                if (iJ2 == i9) {
                    return iJ2;
                }
                throw zzll.zzf();
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    bg4 bg4Var = (bg4) lf4Var;
                    int iJ3 = cc4.j(bArr, i, ac4Var);
                    int i10 = ac4Var.a + iJ3;
                    while (iJ3 < i10) {
                        iJ3 = cc4.m(bArr, iJ3, ac4Var);
                        bg4Var.g(ac4Var.b);
                    }
                    if (iJ3 == i10) {
                        return iJ3;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 0) {
                    bg4 bg4Var2 = (bg4) lf4Var;
                    int iM = cc4.m(bArr, i, ac4Var);
                    bg4Var2.g(ac4Var.b);
                    while (iM < i2) {
                        int iJ4 = cc4.j(bArr, iM, ac4Var);
                        if (i3 != ac4Var.a) {
                            return iM;
                        }
                        iM = cc4.m(bArr, iJ4, ac4Var);
                        bg4Var2.g(ac4Var.b);
                    }
                    return iM;
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return cc4.f(bArr, i, lf4Var, ac4Var);
                }
                if (i5 == 0) {
                    return cc4.l(i3, bArr, i, i2, lf4Var, ac4Var);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    bg4 bg4Var3 = (bg4) lf4Var;
                    int iJ5 = cc4.j(bArr, i, ac4Var);
                    int i11 = ac4Var.a + iJ5;
                    while (iJ5 < i11) {
                        bg4Var3.g(cc4.p(bArr, iJ5));
                        iJ5 += 8;
                    }
                    if (iJ5 == i11) {
                        return iJ5;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 1) {
                    bg4 bg4Var4 = (bg4) lf4Var;
                    bg4Var4.g(cc4.p(bArr, i));
                    int i12 = i + 8;
                    while (i12 < i2) {
                        int iJ6 = cc4.j(bArr, i12, ac4Var);
                        if (i3 != ac4Var.a) {
                            return i12;
                        }
                        bg4Var4.g(cc4.p(bArr, iJ6));
                        i12 = iJ6 + 8;
                    }
                    return i12;
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    af4 af4Var = (af4) lf4Var;
                    int iJ7 = cc4.j(bArr, i, ac4Var);
                    int i13 = ac4Var.a + iJ7;
                    while (iJ7 < i13) {
                        af4Var.h(cc4.b(bArr, iJ7));
                        iJ7 += 4;
                    }
                    if (iJ7 == i13) {
                        return iJ7;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 5) {
                    af4 af4Var2 = (af4) lf4Var;
                    af4Var2.h(cc4.b(bArr, i));
                    int i14 = i + 4;
                    while (i14 < i2) {
                        int iJ8 = cc4.j(bArr, i14, ac4Var);
                        if (i3 != ac4Var.a) {
                            return i14;
                        }
                        af4Var2.h(cc4.b(bArr, iJ8));
                        i14 = iJ8 + 4;
                    }
                    return i14;
                }
                return i;
            case 25:
            case 42:
                if (i5 != 2) {
                    if (i5 == 0) {
                        su1.a(lf4Var);
                        cc4.m(bArr, i, ac4Var);
                        long j3 = ac4Var.b;
                        throw null;
                    }
                    return i;
                }
                su1.a(lf4Var);
                int iJ9 = cc4.j(bArr, i, ac4Var);
                int i15 = ac4Var.a + iJ9;
                if (iJ9 < i15) {
                    cc4.m(bArr, iJ9, ac4Var);
                    throw null;
                }
                if (iJ9 == i15) {
                    return iJ9;
                }
                throw zzll.zzf();
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int iJ10 = cc4.j(bArr, i, ac4Var);
                        int i16 = ac4Var.a;
                        if (i16 < 0) {
                            throw zzll.zzd();
                        }
                        if (i16 == 0) {
                            lf4Var.add("");
                        } else {
                            lf4Var.add(new String(bArr, iJ10, i16, nf4.b));
                            iJ10 += i16;
                        }
                        while (iJ10 < i2) {
                            int iJ11 = cc4.j(bArr, iJ10, ac4Var);
                            if (i3 != ac4Var.a) {
                                return iJ10;
                            }
                            iJ10 = cc4.j(bArr, iJ11, ac4Var);
                            int i17 = ac4Var.a;
                            if (i17 < 0) {
                                throw zzll.zzd();
                            }
                            if (i17 == 0) {
                                lf4Var.add("");
                            } else {
                                lf4Var.add(new String(bArr, iJ10, i17, nf4.b));
                                iJ10 += i17;
                            }
                        }
                        return iJ10;
                    }
                    int iJ12 = cc4.j(bArr, i, ac4Var);
                    int i18 = ac4Var.a;
                    if (i18 < 0) {
                        throw zzll.zzd();
                    }
                    if (i18 == 0) {
                        lf4Var.add("");
                    } else {
                        int i19 = iJ12 + i18;
                        if (!l0.e(bArr, iJ12, i19)) {
                            throw zzll.zzc();
                        }
                        lf4Var.add(new String(bArr, iJ12, i18, nf4.b));
                        iJ12 = i19;
                    }
                    while (iJ12 < i2) {
                        int iJ13 = cc4.j(bArr, iJ12, ac4Var);
                        if (i3 != ac4Var.a) {
                            return iJ12;
                        }
                        iJ12 = cc4.j(bArr, iJ13, ac4Var);
                        int i20 = ac4Var.a;
                        if (i20 < 0) {
                            throw zzll.zzd();
                        }
                        if (i20 == 0) {
                            lf4Var.add("");
                        } else {
                            int i21 = iJ12 + i20;
                            if (!l0.e(bArr, iJ12, i21)) {
                                throw zzll.zzc();
                            }
                            lf4Var.add(new String(bArr, iJ12, i20, nf4.b));
                            iJ12 = i21;
                        }
                    }
                    return iJ12;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return cc4.e(k(i6), i3, bArr, i, i2, lf4Var, ac4Var);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int iJ14 = cc4.j(bArr, i, ac4Var);
                    int i22 = ac4Var.a;
                    if (i22 < 0) {
                        throw zzll.zzd();
                    }
                    if (i22 > bArr.length - iJ14) {
                        throw zzll.zzf();
                    }
                    if (i22 == 0) {
                        lf4Var.add(zzka.zzb);
                    } else {
                        lf4Var.add(zzka.zzl(bArr, iJ14, i22));
                        iJ14 += i22;
                    }
                    while (iJ14 < i2) {
                        int iJ15 = cc4.j(bArr, iJ14, ac4Var);
                        if (i3 != ac4Var.a) {
                            return iJ14;
                        }
                        iJ14 = cc4.j(bArr, iJ15, ac4Var);
                        int i23 = ac4Var.a;
                        if (i23 < 0) {
                            throw zzll.zzd();
                        }
                        if (i23 > bArr.length - iJ14) {
                            throw zzll.zzf();
                        }
                        if (i23 == 0) {
                            lf4Var.add(zzka.zzb);
                        } else {
                            lf4Var.add(zzka.zzl(bArr, iJ14, i23));
                            iJ14 += i23;
                        }
                    }
                    return iJ14;
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iL = cc4.l(i3, bArr, i, i2, lf4Var, ac4Var);
                    }
                    return i;
                }
                iL = cc4.f(bArr, i, lf4Var, ac4Var);
                ff4 ff4VarJ = j(i6);
                ih4 ih4Var = this.l;
                Class cls = ah4.a;
                if (ff4VarJ != null) {
                    if (vy1.a(lf4Var)) {
                        int size2 = lf4Var.size();
                        int i24 = 0;
                        for (int i25 = 0; i25 < size2; i25++) {
                            Integer num = (Integer) lf4Var.get(i25);
                            int iIntValue = num.intValue();
                            if (ff4VarJ.i(iIntValue)) {
                                if (i25 != i24) {
                                    lf4Var.set(i24, num);
                                }
                                i24++;
                            } else {
                                objA = ah4.a(obj, i4, iIntValue, objA, ih4Var);
                            }
                        }
                        if (i24 != size2) {
                            lf4Var.subList(i24, size2).clear();
                            return iL;
                        }
                    } else {
                        Iterator it = lf4Var.iterator();
                        while (it.hasNext()) {
                            int iIntValue2 = ((Integer) it.next()).intValue();
                            if (!ff4VarJ.i(iIntValue2)) {
                                objA = ah4.a(obj, i4, iIntValue2, objA, ih4Var);
                                it.remove();
                            }
                        }
                    }
                }
                return iL;
            case 33:
            case 47:
                if (i5 == 2) {
                    af4 af4Var3 = (af4) lf4Var;
                    int iJ16 = cc4.j(bArr, i, ac4Var);
                    int i26 = ac4Var.a + iJ16;
                    while (iJ16 < i26) {
                        iJ16 = cc4.j(bArr, iJ16, ac4Var);
                        af4Var3.h(id4.a(ac4Var.a));
                    }
                    if (iJ16 == i26) {
                        return iJ16;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 0) {
                    af4 af4Var4 = (af4) lf4Var;
                    int iJ17 = cc4.j(bArr, i, ac4Var);
                    af4Var4.h(id4.a(ac4Var.a));
                    while (iJ17 < i2) {
                        int iJ18 = cc4.j(bArr, iJ17, ac4Var);
                        if (i3 != ac4Var.a) {
                            return iJ17;
                        }
                        iJ17 = cc4.j(bArr, iJ18, ac4Var);
                        af4Var4.h(id4.a(ac4Var.a));
                    }
                    return iJ17;
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    bg4 bg4Var5 = (bg4) lf4Var;
                    int iJ19 = cc4.j(bArr, i, ac4Var);
                    int i27 = ac4Var.a + iJ19;
                    while (iJ19 < i27) {
                        iJ19 = cc4.m(bArr, iJ19, ac4Var);
                        bg4Var5.g(id4.b(ac4Var.b));
                    }
                    if (iJ19 == i27) {
                        return iJ19;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 0) {
                    bg4 bg4Var6 = (bg4) lf4Var;
                    int iM2 = cc4.m(bArr, i, ac4Var);
                    bg4Var6.g(id4.b(ac4Var.b));
                    while (iM2 < i2) {
                        int iJ20 = cc4.j(bArr, iM2, ac4Var);
                        if (i3 != ac4Var.a) {
                            return iM2;
                        }
                        iM2 = cc4.m(bArr, iJ20, ac4Var);
                        bg4Var6.g(id4.b(ac4Var.b));
                    }
                    return iM2;
                }
                return i;
            default:
                if (i5 == 3) {
                    yg4 yg4VarK = k(i6);
                    int i28 = (i3 & (-8)) | 4;
                    int iC = cc4.c(yg4VarK, bArr, i, i2, i28, ac4Var);
                    yg4 yg4Var = yg4VarK;
                    ac4 ac4Var2 = ac4Var;
                    lf4Var.add(ac4Var2.c);
                    while (iC < i2) {
                        int iJ21 = cc4.j(bArr, iC, ac4Var2);
                        if (i3 != ac4Var2.a) {
                            return iC;
                        }
                        yg4 yg4Var2 = yg4Var;
                        ac4 ac4Var3 = ac4Var2;
                        iC = cc4.c(yg4Var2, bArr, iJ21, i2, i28, ac4Var3);
                        lf4Var.add(ac4Var3.c);
                        yg4Var = yg4Var2;
                        ac4Var2 = ac4Var3;
                    }
                    return iC;
                }
                return i;
        }
    }

    public final int P(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return S(i, 0);
    }

    public final int Q(int i, int i2) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return S(i, i2);
    }

    public final int R(int i) {
        return this.a[i + 2];
    }

    public final int S(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int U(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080 A[SYNTHETIC] */
    @Override // defpackage.yg4
    public final void a(Object obj) {
        if (B(obj)) {
            if (obj instanceof g0) {
                g0 g0Var = (g0) obj;
                g0Var.z(Integer.MAX_VALUE);
                g0Var.zzb = 0;
                g0Var.x();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iU = U(i);
                int i2 = 1048575 & iU;
                int iT = T(iU);
                long j = i2;
                if (iT != 9) {
                    if (iT != 60 && iT != 68) {
                        switch (iT) {
                            case 17:
                                if (y(obj, i)) {
                                    k(i).a(q.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.k.a(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = q;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzmc) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (C(obj, this.a[i], i)) {
                        k(i).a(q.getObject(obj, j));
                    }
                } else if (y(obj, i)) {
                    k(i).a(q.getObject(obj, j));
                }
            }
            this.l.g(obj);
            if (this.f) {
                this.m.b(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b9 A[LOOP:1: B:46:0x00a8->B:51:0x00b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce A[SYNTHETIC] */
    @Override // defpackage.yg4
    public final boolean b(Object obj) {
        int i;
        int i2;
        int i3;
        List list;
        yg4 yg4VarK;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < this.i) {
            int i8 = this.h[i7];
            int i9 = this.a[i8];
            int iU = U(i8);
            int i10 = this.a[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i6 = q.getInt(obj, i11);
                }
                i = i6;
                i5 = i11;
            } else {
                i = i6;
            }
            if ((268435456 & iU) != 0) {
                i2 = i8;
                i3 = i5;
                if (!z(obj, i2, i3, i, i12)) {
                    return false;
                }
            } else {
                i2 = i8;
                i3 = i5;
            }
            int iT = T(iU);
            if (iT == 9 || iT == 17) {
                if (z(obj, i2, i3, i, i12) && !A(obj, iU, k(i2))) {
                    return false;
                }
            } else if (iT == 27) {
                list = (List) rh4.k(obj, iU & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    yg4VarK = k(i2);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!yg4VarK.b(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iT == 60 || iT == 68) {
                if (C(obj, i9, i2) && !A(obj, iU, k(i2))) {
                    return false;
                }
            } else if (iT == 49) {
                list = (List) rh4.k(obj, iU & 1048575);
                if (list.isEmpty()) {
                    yg4VarK = k(i2);
                    while (i4 < list.size()) {
                        if (!yg4VarK.b(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iT == 50 && !((zzmc) rh4.k(obj, iU & 1048575)).isEmpty()) {
                su1.a(l(i2));
                throw null;
            }
            i7++;
            i5 = i3;
            i6 = i;
        }
        if (!this.f) {
            return true;
        }
        this.m.a(obj);
        throw null;
    }

    @Override // defpackage.yg4
    public final int c(Object obj) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int length = this.a.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iU = U(i4);
            int i5 = this.a[i4];
            long j = 1048575 & iU;
            int iHashCode = 37;
            switch (T(iU)) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(rh4.f(obj, j));
                    Charset charset = nf4.a;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(rh4.g(obj, j));
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = rh4.i(obj, j);
                    Charset charset2 = nf4.a;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = rh4.i(obj, j);
                    Charset charset3 = nf4.a;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i3 * 53;
                    iFloatToIntBits = rh4.h(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = rh4.i(obj, j);
                    Charset charset4 = nf4.a;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i3 * 53;
                    iFloatToIntBits = rh4.h(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 7:
                    i2 = i3 * 53;
                    iFloatToIntBits = nf4.a(rh4.B(obj, j));
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 8:
                    i2 = i3 * 53;
                    iFloatToIntBits = ((String) rh4.k(obj, j)).hashCode();
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 9:
                    Object objK = rh4.k(obj, j);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i3 * 53;
                    iFloatToIntBits = rh4.k(obj, j).hashCode();
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 11:
                    i2 = i3 * 53;
                    iFloatToIntBits = rh4.h(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 12:
                    i2 = i3 * 53;
                    iFloatToIntBits = rh4.h(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 13:
                    i2 = i3 * 53;
                    iFloatToIntBits = rh4.h(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = rh4.i(obj, j);
                    Charset charset5 = nf4.a;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i3 * 53;
                    iFloatToIntBits = rh4.h(obj, j);
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = rh4.i(obj, j);
                    Charset charset6 = nf4.a;
                    i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    Object objK2 = rh4.k(obj, j);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i3 * 53;
                    iFloatToIntBits = rh4.k(obj, j).hashCode();
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 50:
                    i2 = i3 * 53;
                    iFloatToIntBits = rh4.k(obj, j).hashCode();
                    i3 = i2 + iFloatToIntBits;
                    break;
                case 51:
                    if (C(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(I(obj, j));
                        Charset charset7 = nf4.a;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(J(obj, j));
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (C(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = V(obj, j);
                        Charset charset8 = nf4.a;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (C(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = V(obj, j);
                        Charset charset9 = nf4.a;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = L(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (C(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = V(obj, j);
                        Charset charset10 = nf4.a;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = L(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = nf4.a(D(obj, j));
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = ((String) rh4.k(obj, j)).hashCode();
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = rh4.k(obj, j).hashCode();
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = rh4.k(obj, j).hashCode();
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = L(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = L(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = L(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (C(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = V(obj, j);
                        Charset charset11 = nf4.a;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = L(obj, j);
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (C(obj, i5, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = V(obj, j);
                        Charset charset12 = nf4.a;
                        i3 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (C(obj, i5, i4)) {
                        i2 = i3 * 53;
                        iFloatToIntBits = rh4.k(obj, j).hashCode();
                        i3 = i2 + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i3 * 53) + this.l.d(obj).hashCode();
        if (!this.f) {
            return iHashCode2;
        }
        this.m.a(obj);
        throw null;
    }

    @Override // defpackage.yg4
    public final Object d() {
        return ((g0) this.e).o();
    }

    @Override // defpackage.yg4
    public final int e(Object obj) {
        int iY;
        int iY2;
        int iZ;
        int iY3;
        int iY4;
        int iY5;
        int iY6;
        int iJ;
        int iY7;
        int iZ2;
        int iY8;
        int iY9;
        if (!this.g) {
            return K(obj);
        }
        Unsafe unsafe = q;
        int i = 0;
        for (int i2 = 0; i2 < this.a.length; i2 += 3) {
            int iU = U(i2);
            int iT = T(iU);
            int i3 = this.a[i2];
            int i4 = iU & 1048575;
            if (iT >= zzkt.zzJ.zza() && iT <= zzkt.zzW.zza()) {
                int i5 = this.a[i2 + 2];
            }
            long j = i4;
            switch (iT) {
                case 0:
                    if (y(obj, i2)) {
                        iY = f0.y(i3 << 3);
                        iJ = iY + 8;
                        i += iJ;
                    }
                    break;
                case 1:
                    if (y(obj, i2)) {
                        iY2 = f0.y(i3 << 3);
                        iJ = iY2 + 4;
                        i += iJ;
                    }
                    break;
                case 2:
                    if (y(obj, i2)) {
                        iZ = f0.z(rh4.i(obj, j));
                        iY3 = f0.y(i3 << 3);
                        i += iY3 + iZ;
                    }
                    break;
                case 3:
                    if (y(obj, i2)) {
                        iZ = f0.z(rh4.i(obj, j));
                        iY3 = f0.y(i3 << 3);
                        i += iY3 + iZ;
                    }
                    break;
                case 4:
                    if (y(obj, i2)) {
                        iZ = f0.v(rh4.h(obj, j));
                        iY3 = f0.y(i3 << 3);
                        i += iY3 + iZ;
                    }
                    break;
                case 5:
                    if (y(obj, i2)) {
                        iY = f0.y(i3 << 3);
                        iJ = iY + 8;
                        i += iJ;
                    }
                    break;
                case 6:
                    if (y(obj, i2)) {
                        iY2 = f0.y(i3 << 3);
                        iJ = iY2 + 4;
                        i += iJ;
                    }
                    break;
                case 7:
                    if (y(obj, i2)) {
                        iY4 = f0.y(i3 << 3);
                        iJ = iY4 + 1;
                        i += iJ;
                    }
                    break;
                case 8:
                    if (y(obj, i2)) {
                        Object objK = rh4.k(obj, j);
                        if (objK instanceof zzka) {
                            int i6 = i3 << 3;
                            Logger logger = f0.b;
                            int iZzd = ((zzka) objK).zzd();
                            iY5 = f0.y(iZzd) + iZzd;
                            iY6 = f0.y(i6);
                            iJ = iY6 + iY5;
                            i += iJ;
                        } else {
                            iZ = f0.x((String) objK);
                            iY3 = f0.y(i3 << 3);
                            i += iY3 + iZ;
                        }
                    }
                    break;
                case 9:
                    if (y(obj, i2)) {
                        iJ = ah4.J(i3, rh4.k(obj, j), k(i2));
                        i += iJ;
                    }
                    break;
                case 10:
                    if (y(obj, i2)) {
                        zzka zzkaVar = (zzka) rh4.k(obj, j);
                        int i7 = i3 << 3;
                        Logger logger2 = f0.b;
                        int iZzd2 = zzkaVar.zzd();
                        iY5 = f0.y(iZzd2) + iZzd2;
                        iY6 = f0.y(i7);
                        iJ = iY6 + iY5;
                        i += iJ;
                    }
                    break;
                case 11:
                    if (y(obj, i2)) {
                        iZ = f0.y(rh4.h(obj, j));
                        iY3 = f0.y(i3 << 3);
                        i += iY3 + iZ;
                    }
                    break;
                case 12:
                    if (y(obj, i2)) {
                        iZ = f0.v(rh4.h(obj, j));
                        iY3 = f0.y(i3 << 3);
                        i += iY3 + iZ;
                    }
                    break;
                case 13:
                    if (y(obj, i2)) {
                        iY2 = f0.y(i3 << 3);
                        iJ = iY2 + 4;
                        i += iJ;
                    }
                    break;
                case 14:
                    if (y(obj, i2)) {
                        iY = f0.y(i3 << 3);
                        iJ = iY + 8;
                        i += iJ;
                    }
                    break;
                case 15:
                    if (y(obj, i2)) {
                        int iH = rh4.h(obj, j);
                        iY3 = f0.y(i3 << 3);
                        iZ = f0.y((iH >> 31) ^ (iH + iH));
                        i += iY3 + iZ;
                    }
                    break;
                case 16:
                    if (y(obj, i2)) {
                        long jI = rh4.i(obj, j);
                        iY7 = f0.y(i3 << 3);
                        iZ2 = f0.z((jI >> 63) ^ (jI + jI));
                        iJ = iY7 + iZ2;
                        i += iJ;
                    }
                    break;
                case 17:
                    if (y(obj, i2)) {
                        iJ = f0.u(i3, (qg4) rh4.k(obj, j), k(i2));
                        i += iJ;
                    }
                    break;
                case 18:
                    iJ = ah4.C(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 19:
                    iJ = ah4.A(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 20:
                    iJ = ah4.H(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 21:
                    iJ = ah4.S(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 22:
                    iJ = ah4.F(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 23:
                    iJ = ah4.C(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 24:
                    iJ = ah4.A(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 25:
                    iJ = ah4.w(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 26:
                    iJ = ah4.P(i3, (List) rh4.k(obj, j));
                    i += iJ;
                    break;
                case 27:
                    iJ = ah4.K(i3, (List) rh4.k(obj, j), k(i2));
                    i += iJ;
                    break;
                case 28:
                    iJ = ah4.x(i3, (List) rh4.k(obj, j));
                    i += iJ;
                    break;
                case 29:
                    iJ = ah4.Q(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 30:
                    iJ = ah4.y(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 31:
                    iJ = ah4.A(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 32:
                    iJ = ah4.C(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 33:
                    iJ = ah4.L(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 34:
                    iJ = ah4.N(i3, (List) rh4.k(obj, j), false);
                    i += iJ;
                    break;
                case 35:
                    iZ = ah4.D((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i8 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i8);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 36:
                    iZ = ah4.B((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i9 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i9);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 37:
                    iZ = ah4.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i10 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i10);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 38:
                    iZ = ah4.T((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i11 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i11);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 39:
                    iZ = ah4.G((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i12 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i12);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 40:
                    iZ = ah4.D((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i13 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i13);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 41:
                    iZ = ah4.B((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i14 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i14);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = ah4.a;
                    iZ = list.size();
                    if (iZ > 0) {
                        int i15 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i15);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 43:
                    iZ = ah4.R((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i16 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i16);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 44:
                    iZ = ah4.z((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i17 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i17);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 45:
                    iZ = ah4.B((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i18 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i18);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 46:
                    iZ = ah4.D((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i19 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i19);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 47:
                    iZ = ah4.M((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i20 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i20);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 48:
                    iZ = ah4.O((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        int i21 = i3 << 3;
                        iY8 = f0.y(iZ);
                        iY9 = f0.y(i21);
                        iY3 = iY9 + iY8;
                        i += iY3 + iZ;
                    }
                    break;
                case 49:
                    iJ = ah4.E(i3, (List) rh4.k(obj, j), k(i2));
                    i += iJ;
                    break;
                case 50:
                    lg4.a(i3, rh4.k(obj, j), l(i2));
                    break;
                case 51:
                    if (C(obj, i3, i2)) {
                        iY = f0.y(i3 << 3);
                        iJ = iY + 8;
                        i += iJ;
                    }
                    break;
                case 52:
                    if (C(obj, i3, i2)) {
                        iY2 = f0.y(i3 << 3);
                        iJ = iY2 + 4;
                        i += iJ;
                    }
                    break;
                case 53:
                    if (C(obj, i3, i2)) {
                        iZ = f0.z(V(obj, j));
                        iY3 = f0.y(i3 << 3);
                        i += iY3 + iZ;
                    }
                    break;
                case 54:
                    if (C(obj, i3, i2)) {
                        iZ = f0.z(V(obj, j));
                        iY3 = f0.y(i3 << 3);
                        i += iY3 + iZ;
                    }
                    break;
                case 55:
                    if (C(obj, i3, i2)) {
                        iZ = f0.v(L(obj, j));
                        iY3 = f0.y(i3 << 3);
                        i += iY3 + iZ;
                    }
                    break;
                case 56:
                    if (C(obj, i3, i2)) {
                        iY = f0.y(i3 << 3);
                        iJ = iY + 8;
                        i += iJ;
                    }
                    break;
                case 57:
                    if (C(obj, i3, i2)) {
                        iY2 = f0.y(i3 << 3);
                        iJ = iY2 + 4;
                        i += iJ;
                    }
                    break;
                case 58:
                    if (C(obj, i3, i2)) {
                        iY4 = f0.y(i3 << 3);
                        iJ = iY4 + 1;
                        i += iJ;
                    }
                    break;
                case 59:
                    if (C(obj, i3, i2)) {
                        Object objK2 = rh4.k(obj, j);
                        if (objK2 instanceof zzka) {
                            int i22 = i3 << 3;
                            Logger logger3 = f0.b;
                            int iZzd3 = ((zzka) objK2).zzd();
                            iY5 = f0.y(iZzd3) + iZzd3;
                            iY6 = f0.y(i22);
                            iJ = iY6 + iY5;
                            i += iJ;
                        } else {
                            iZ = f0.x((String) objK2);
                            iY3 = f0.y(i3 << 3);
                            i += iY3 + iZ;
                        }
                    }
                    break;
                case 60:
                    if (C(obj, i3, i2)) {
                        iJ = ah4.J(i3, rh4.k(obj, j), k(i2));
                        i += iJ;
                    }
                    break;
                case 61:
                    if (C(obj, i3, i2)) {
                        zzka zzkaVar2 = (zzka) rh4.k(obj, j);
                        int i23 = i3 << 3;
                        Logger logger4 = f0.b;
                        int iZzd4 = zzkaVar2.zzd();
                        iY5 = f0.y(iZzd4) + iZzd4;
                        iY6 = f0.y(i23);
                        iJ = iY6 + iY5;
                        i += iJ;
                    }
                    break;
                case 62:
                    if (C(obj, i3, i2)) {
                        iZ = f0.y(L(obj, j));
                        iY3 = f0.y(i3 << 3);
                        i += iY3 + iZ;
                    }
                    break;
                case 63:
                    if (C(obj, i3, i2)) {
                        iZ = f0.v(L(obj, j));
                        iY3 = f0.y(i3 << 3);
                        i += iY3 + iZ;
                    }
                    break;
                case 64:
                    if (C(obj, i3, i2)) {
                        iY2 = f0.y(i3 << 3);
                        iJ = iY2 + 4;
                        i += iJ;
                    }
                    break;
                case 65:
                    if (C(obj, i3, i2)) {
                        iY = f0.y(i3 << 3);
                        iJ = iY + 8;
                        i += iJ;
                    }
                    break;
                case 66:
                    if (C(obj, i3, i2)) {
                        int iL = L(obj, j);
                        iY3 = f0.y(i3 << 3);
                        iZ = f0.y((iL >> 31) ^ (iL + iL));
                        i += iY3 + iZ;
                    }
                    break;
                case 67:
                    if (C(obj, i3, i2)) {
                        long jV = V(obj, j);
                        iY7 = f0.y(i3 << 3);
                        iZ2 = f0.z((jV >> 63) ^ (jV + jV));
                        iJ = iY7 + iZ2;
                        i += iJ;
                    }
                    break;
                case 68:
                    if (C(obj, i3, i2)) {
                        iJ = f0.u(i3, (qg4) rh4.k(obj, j), k(i2));
                        i += iJ;
                    }
                    break;
            }
        }
        ih4 ih4Var = this.l;
        return i + ih4Var.a(ih4Var.d(obj));
    }

    @Override // defpackage.yg4
    public final void f(Object obj, Object obj2) {
        p(obj);
        obj2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int iU = U(i);
            int i2 = this.a[i];
            long j = 1048575 & iU;
            switch (T(iU)) {
                case 0:
                    if (y(obj2, i)) {
                        rh4.t(obj, j, rh4.f(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 1:
                    if (y(obj2, i)) {
                        rh4.u(obj, j, rh4.g(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 2:
                    if (y(obj2, i)) {
                        rh4.w(obj, j, rh4.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 3:
                    if (y(obj2, i)) {
                        rh4.w(obj, j, rh4.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 4:
                    if (y(obj2, i)) {
                        rh4.v(obj, j, rh4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 5:
                    if (y(obj2, i)) {
                        rh4.w(obj, j, rh4.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 6:
                    if (y(obj2, i)) {
                        rh4.v(obj, j, rh4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 7:
                    if (y(obj2, i)) {
                        rh4.r(obj, j, rh4.B(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 8:
                    if (y(obj2, i)) {
                        rh4.x(obj, j, rh4.k(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 9:
                    q(obj, obj2, i);
                    break;
                case 10:
                    if (y(obj2, i)) {
                        rh4.x(obj, j, rh4.k(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 11:
                    if (y(obj2, i)) {
                        rh4.v(obj, j, rh4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 12:
                    if (y(obj2, i)) {
                        rh4.v(obj, j, rh4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 13:
                    if (y(obj2, i)) {
                        rh4.v(obj, j, rh4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 14:
                    if (y(obj2, i)) {
                        rh4.w(obj, j, rh4.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 15:
                    if (y(obj2, i)) {
                        rh4.v(obj, j, rh4.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 16:
                    if (y(obj2, i)) {
                        rh4.w(obj, j, rh4.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 17:
                    q(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.k.b(obj, obj2, j);
                    break;
                case 50:
                    Class cls = ah4.a;
                    rh4.x(obj, j, lg4.b(rh4.k(obj, j), rh4.k(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (C(obj2, i2, i)) {
                        rh4.x(obj, j, rh4.k(obj2, j));
                        t(obj, i2, i);
                    }
                    break;
                case 60:
                    r(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (C(obj2, i2, i)) {
                        rh4.x(obj, j, rh4.k(obj2, j));
                        t(obj, i2, i);
                    }
                    break;
                case 68:
                    r(obj, obj2, i);
                    break;
            }
        }
        ah4.b(this.l, obj, obj2);
        if (this.f) {
            this.m.a(obj2);
            throw null;
        }
    }

    @Override // defpackage.yg4
    public final boolean g(Object obj, Object obj2) {
        boolean zV;
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int iU = U(i);
            long j = iU & 1048575;
            switch (T(iU)) {
                case 0:
                    if (!x(obj, obj2, i) || Double.doubleToLongBits(rh4.f(obj, j)) != Double.doubleToLongBits(rh4.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!x(obj, obj2, i) || Float.floatToIntBits(rh4.g(obj, j)) != Float.floatToIntBits(rh4.g(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!x(obj, obj2, i) || rh4.i(obj, j) != rh4.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!x(obj, obj2, i) || rh4.i(obj, j) != rh4.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!x(obj, obj2, i) || rh4.h(obj, j) != rh4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!x(obj, obj2, i) || rh4.i(obj, j) != rh4.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!x(obj, obj2, i) || rh4.h(obj, j) != rh4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!x(obj, obj2, i) || rh4.B(obj, j) != rh4.B(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!x(obj, obj2, i) || !ah4.v(rh4.k(obj, j), rh4.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!x(obj, obj2, i) || !ah4.v(rh4.k(obj, j), rh4.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!x(obj, obj2, i) || !ah4.v(rh4.k(obj, j), rh4.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!x(obj, obj2, i) || rh4.h(obj, j) != rh4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!x(obj, obj2, i) || rh4.h(obj, j) != rh4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!x(obj, obj2, i) || rh4.h(obj, j) != rh4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!x(obj, obj2, i) || rh4.i(obj, j) != rh4.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!x(obj, obj2, i) || rh4.h(obj, j) != rh4.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!x(obj, obj2, i) || rh4.i(obj, j) != rh4.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!x(obj, obj2, i) || !ah4.v(rh4.k(obj, j), rh4.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zV = ah4.v(rh4.k(obj, j), rh4.k(obj2, j));
                    break;
                case 50:
                    zV = ah4.v(rh4.k(obj, j), rh4.k(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jR = R(i) & 1048575;
                    if (rh4.h(obj, jR) != rh4.h(obj2, jR) || !ah4.v(rh4.k(obj, j), rh4.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zV) {
                return false;
            }
        }
        if (!this.l.d(obj).equals(this.l.d(obj2))) {
            return false;
        }
        if (!this.f) {
            return true;
        }
        this.m.a(obj);
        this.m.a(obj2);
        throw null;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9881. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.yg4
    public final void h(java.lang.Object r26, byte[] r27, int r28, int r29, defpackage.ac4 r30) {
        /*
            Method dump skipped, instruction units count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.i0.h(java.lang.Object, byte[], int, int, ac4):void");
    }

    @Override // defpackage.yg4
    public final void i(Object obj, ai4 ai4Var) throws zzkg {
        int i;
        boolean z = this.g;
        boolean z2 = this.f;
        int i2 = 1048575;
        if (z) {
            if (z2) {
                this.m.a(obj);
                throw null;
            }
            int length = this.a.length;
            for (int i3 = 0; i3 < length; i3 += 3) {
                int iU = U(i3);
                int i4 = this.a[i3];
                switch (T(iU)) {
                    case 0:
                        if (y(obj, i3)) {
                            ai4Var.s(i4, rh4.f(obj, iU & 1048575));
                        }
                        break;
                    case 1:
                        if (y(obj, i3)) {
                            ai4Var.v(i4, rh4.g(obj, iU & 1048575));
                        }
                        break;
                    case 2:
                        if (y(obj, i3)) {
                            ai4Var.i(i4, rh4.i(obj, iU & 1048575));
                        }
                        break;
                    case 3:
                        if (y(obj, i3)) {
                            ai4Var.D(i4, rh4.i(obj, iU & 1048575));
                        }
                        break;
                    case 4:
                        if (y(obj, i3)) {
                            ai4Var.q(i4, rh4.h(obj, iU & 1048575));
                        }
                        break;
                    case 5:
                        if (y(obj, i3)) {
                            ai4Var.G(i4, rh4.i(obj, iU & 1048575));
                        }
                        break;
                    case 6:
                        if (y(obj, i3)) {
                            ai4Var.e(i4, rh4.h(obj, iU & 1048575));
                        }
                        break;
                    case 7:
                        if (y(obj, i3)) {
                            ai4Var.f(i4, rh4.B(obj, iU & 1048575));
                        }
                        break;
                    case 8:
                        if (y(obj, i3)) {
                            E(i4, rh4.k(obj, iU & 1048575), ai4Var);
                        }
                        break;
                    case 9:
                        if (y(obj, i3)) {
                            ai4Var.d(i4, rh4.k(obj, iU & 1048575), k(i3));
                        }
                        break;
                    case 10:
                        if (y(obj, i3)) {
                            ai4Var.z(i4, (zzka) rh4.k(obj, iU & 1048575));
                        }
                        break;
                    case 11:
                        if (y(obj, i3)) {
                            ai4Var.a(i4, rh4.h(obj, iU & 1048575));
                        }
                        break;
                    case 12:
                        if (y(obj, i3)) {
                            ai4Var.o(i4, rh4.h(obj, iU & 1048575));
                        }
                        break;
                    case 13:
                        if (y(obj, i3)) {
                            ai4Var.u(i4, rh4.h(obj, iU & 1048575));
                        }
                        break;
                    case 14:
                        if (y(obj, i3)) {
                            ai4Var.k(i4, rh4.i(obj, iU & 1048575));
                        }
                        break;
                    case 15:
                        if (y(obj, i3)) {
                            ai4Var.g(i4, rh4.h(obj, iU & 1048575));
                        }
                        break;
                    case 16:
                        if (y(obj, i3)) {
                            ai4Var.I(i4, rh4.i(obj, iU & 1048575));
                        }
                        break;
                    case 17:
                        if (y(obj, i3)) {
                            ai4Var.C(i4, rh4.k(obj, iU & 1048575), k(i3));
                        }
                        break;
                    case 18:
                        ah4.f(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 19:
                        ah4.j(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 20:
                        ah4.m(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 21:
                        ah4.u(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 22:
                        ah4.l(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 23:
                        ah4.i(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 24:
                        ah4.h(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 25:
                        ah4.d(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 26:
                        ah4.s(i4, (List) rh4.k(obj, iU & 1048575), ai4Var);
                        break;
                    case 27:
                        ah4.n(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, k(i3));
                        break;
                    case 28:
                        ah4.e(i4, (List) rh4.k(obj, iU & 1048575), ai4Var);
                        break;
                    case 29:
                        ah4.t(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 30:
                        ah4.g(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 31:
                        ah4.o(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 32:
                        ah4.p(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 33:
                        ah4.q(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 34:
                        ah4.r(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, false);
                        break;
                    case 35:
                        ah4.f(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 36:
                        ah4.j(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 37:
                        ah4.m(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 38:
                        ah4.u(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 39:
                        ah4.l(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 40:
                        ah4.i(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 41:
                        ah4.h(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 42:
                        ah4.d(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 43:
                        ah4.t(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 44:
                        ah4.g(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 45:
                        ah4.o(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 46:
                        ah4.p(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 47:
                        ah4.q(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 48:
                        ah4.r(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, true);
                        break;
                    case 49:
                        ah4.k(i4, (List) rh4.k(obj, iU & 1048575), ai4Var, k(i3));
                        break;
                    case 50:
                        w(ai4Var, i4, rh4.k(obj, iU & 1048575), i3);
                        break;
                    case 51:
                        if (C(obj, i4, i3)) {
                            ai4Var.s(i4, I(obj, iU & 1048575));
                        }
                        break;
                    case 52:
                        if (C(obj, i4, i3)) {
                            ai4Var.v(i4, J(obj, iU & 1048575));
                        }
                        break;
                    case 53:
                        if (C(obj, i4, i3)) {
                            ai4Var.i(i4, V(obj, iU & 1048575));
                        }
                        break;
                    case 54:
                        if (C(obj, i4, i3)) {
                            ai4Var.D(i4, V(obj, iU & 1048575));
                        }
                        break;
                    case 55:
                        if (C(obj, i4, i3)) {
                            ai4Var.q(i4, L(obj, iU & 1048575));
                        }
                        break;
                    case 56:
                        if (C(obj, i4, i3)) {
                            ai4Var.G(i4, V(obj, iU & 1048575));
                        }
                        break;
                    case 57:
                        if (C(obj, i4, i3)) {
                            ai4Var.e(i4, L(obj, iU & 1048575));
                        }
                        break;
                    case 58:
                        if (C(obj, i4, i3)) {
                            ai4Var.f(i4, D(obj, iU & 1048575));
                        }
                        break;
                    case 59:
                        if (C(obj, i4, i3)) {
                            E(i4, rh4.k(obj, iU & 1048575), ai4Var);
                        }
                        break;
                    case 60:
                        if (C(obj, i4, i3)) {
                            ai4Var.d(i4, rh4.k(obj, iU & 1048575), k(i3));
                        }
                        break;
                    case 61:
                        if (C(obj, i4, i3)) {
                            ai4Var.z(i4, (zzka) rh4.k(obj, iU & 1048575));
                        }
                        break;
                    case 62:
                        if (C(obj, i4, i3)) {
                            ai4Var.a(i4, L(obj, iU & 1048575));
                        }
                        break;
                    case 63:
                        if (C(obj, i4, i3)) {
                            ai4Var.o(i4, L(obj, iU & 1048575));
                        }
                        break;
                    case 64:
                        if (C(obj, i4, i3)) {
                            ai4Var.u(i4, L(obj, iU & 1048575));
                        }
                        break;
                    case 65:
                        if (C(obj, i4, i3)) {
                            ai4Var.k(i4, V(obj, iU & 1048575));
                        }
                        break;
                    case 66:
                        if (C(obj, i4, i3)) {
                            ai4Var.g(i4, L(obj, iU & 1048575));
                        }
                        break;
                    case 67:
                        if (C(obj, i4, i3)) {
                            ai4Var.I(i4, V(obj, iU & 1048575));
                        }
                        break;
                    case 68:
                        if (C(obj, i4, i3)) {
                            ai4Var.C(i4, rh4.k(obj, iU & 1048575), k(i3));
                        }
                        break;
                }
            }
            ih4 ih4Var = this.l;
            ih4Var.i(ih4Var.d(obj), ai4Var);
            return;
        }
        if (z2) {
            this.m.a(obj);
            throw null;
        }
        int length2 = this.a.length;
        Unsafe unsafe = q;
        int i5 = 0;
        int i6 = 1048575;
        int i7 = 0;
        while (i5 < length2) {
            int iU2 = U(i5);
            int[] iArr = this.a;
            int i8 = iArr[i5];
            int iT = T(iU2);
            if (iT <= 17) {
                int i9 = iArr[i5 + 2];
                int i10 = i9 & i2;
                if (i10 != i6) {
                    i7 = unsafe.getInt(obj, i10);
                    i6 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            int i11 = i6;
            long j = iU2 & i2;
            switch (iT) {
                case 0:
                    if ((i7 & i) != 0) {
                        ai4Var.s(i8, rh4.f(obj, j));
                    }
                    break;
                case 1:
                    if ((i7 & i) != 0) {
                        ai4Var.v(i8, rh4.g(obj, j));
                    }
                    break;
                case 2:
                    if ((i7 & i) != 0) {
                        ai4Var.i(i8, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if ((i7 & i) != 0) {
                        ai4Var.D(i8, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if ((i7 & i) != 0) {
                        ai4Var.q(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if ((i7 & i) != 0) {
                        ai4Var.G(i8, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if ((i7 & i) != 0) {
                        ai4Var.e(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if ((i7 & i) != 0) {
                        ai4Var.f(i8, rh4.B(obj, j));
                    }
                    break;
                case 8:
                    if ((i7 & i) != 0) {
                        E(i8, unsafe.getObject(obj, j), ai4Var);
                    }
                    break;
                case 9:
                    if ((i7 & i) != 0) {
                        ai4Var.d(i8, unsafe.getObject(obj, j), k(i5));
                    }
                    break;
                case 10:
                    if ((i7 & i) != 0) {
                        ai4Var.z(i8, (zzka) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if ((i7 & i) != 0) {
                        ai4Var.a(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if ((i7 & i) != 0) {
                        ai4Var.o(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    if ((i7 & i) != 0) {
                        ai4Var.u(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if ((i7 & i) != 0) {
                        ai4Var.k(i8, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if ((i7 & i) != 0) {
                        ai4Var.g(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 16:
                    if ((i7 & i) != 0) {
                        ai4Var.I(i8, unsafe.getLong(obj, j));
                    }
                    break;
                case 17:
                    if ((i7 & i) != 0) {
                        ai4Var.C(i8, unsafe.getObject(obj, j), k(i5));
                    }
                    break;
                case 18:
                    ah4.f(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 19:
                    ah4.j(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 20:
                    ah4.m(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 21:
                    ah4.u(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 22:
                    ah4.l(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 23:
                    ah4.i(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 24:
                    ah4.h(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 25:
                    ah4.d(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 26:
                    ah4.s(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var);
                    break;
                case 27:
                    ah4.n(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, k(i5));
                    break;
                case 28:
                    ah4.e(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var);
                    break;
                case 29:
                    ah4.t(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 30:
                    ah4.g(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 31:
                    ah4.o(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 32:
                    ah4.p(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 33:
                    ah4.q(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 34:
                    ah4.r(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, false);
                    break;
                case 35:
                    ah4.f(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 36:
                    ah4.j(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 37:
                    ah4.m(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 38:
                    ah4.u(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 39:
                    ah4.l(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 40:
                    ah4.i(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 41:
                    ah4.h(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 42:
                    ah4.d(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 43:
                    ah4.t(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 44:
                    ah4.g(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 45:
                    ah4.o(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 46:
                    ah4.p(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 47:
                    ah4.q(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 48:
                    ah4.r(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, true);
                    break;
                case 49:
                    ah4.k(this.a[i5], (List) unsafe.getObject(obj, j), ai4Var, k(i5));
                    break;
                case 50:
                    w(ai4Var, i8, unsafe.getObject(obj, j), i5);
                    break;
                case 51:
                    if (C(obj, i8, i5)) {
                        ai4Var.s(i8, I(obj, j));
                    }
                    break;
                case 52:
                    if (C(obj, i8, i5)) {
                        ai4Var.v(i8, J(obj, j));
                    }
                    break;
                case 53:
                    if (C(obj, i8, i5)) {
                        ai4Var.i(i8, V(obj, j));
                    }
                    break;
                case 54:
                    if (C(obj, i8, i5)) {
                        ai4Var.D(i8, V(obj, j));
                    }
                    break;
                case 55:
                    if (C(obj, i8, i5)) {
                        ai4Var.q(i8, L(obj, j));
                    }
                    break;
                case 56:
                    if (C(obj, i8, i5)) {
                        ai4Var.G(i8, V(obj, j));
                    }
                    break;
                case 57:
                    if (C(obj, i8, i5)) {
                        ai4Var.e(i8, L(obj, j));
                    }
                    break;
                case 58:
                    if (C(obj, i8, i5)) {
                        ai4Var.f(i8, D(obj, j));
                    }
                    break;
                case 59:
                    if (C(obj, i8, i5)) {
                        E(i8, unsafe.getObject(obj, j), ai4Var);
                    }
                    break;
                case 60:
                    if (C(obj, i8, i5)) {
                        ai4Var.d(i8, unsafe.getObject(obj, j), k(i5));
                    }
                    break;
                case 61:
                    if (C(obj, i8, i5)) {
                        ai4Var.z(i8, (zzka) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (C(obj, i8, i5)) {
                        ai4Var.a(i8, L(obj, j));
                    }
                    break;
                case 63:
                    if (C(obj, i8, i5)) {
                        ai4Var.o(i8, L(obj, j));
                    }
                    break;
                case 64:
                    if (C(obj, i8, i5)) {
                        ai4Var.u(i8, L(obj, j));
                    }
                    break;
                case 65:
                    if (C(obj, i8, i5)) {
                        ai4Var.k(i8, V(obj, j));
                    }
                    break;
                case 66:
                    if (C(obj, i8, i5)) {
                        ai4Var.g(i8, L(obj, j));
                    }
                    break;
                case 67:
                    if (C(obj, i8, i5)) {
                        ai4Var.I(i8, V(obj, j));
                    }
                    break;
                case 68:
                    if (C(obj, i8, i5)) {
                        ai4Var.C(i8, unsafe.getObject(obj, j), k(i5));
                    }
                    break;
            }
            i5 += 3;
            i6 = i11;
            i2 = 1048575;
        }
        ih4 ih4Var2 = this.l;
        ih4Var2.i(ih4Var2.d(obj), ai4Var);
    }

    public final ff4 j(int i) {
        int i2 = i / 3;
        return (ff4) this.b[i2 + i2 + 1];
    }

    public final yg4 k(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        yg4 yg4Var = (yg4) this.b[i3];
        if (yg4Var != null) {
            return yg4Var;
        }
        yg4 yg4VarB = vg4.a().b((Class) this.b[i3 + 1]);
        this.b[i3] = yg4VarB;
        return yg4VarB;
    }

    public final Object l(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    public final Object m(Object obj, int i) {
        yg4 yg4VarK = k(i);
        int iU = U(i) & 1048575;
        if (!y(obj, i)) {
            return yg4VarK.d();
        }
        Object object = q.getObject(obj, iU);
        if (B(object)) {
            return object;
        }
        Object objD = yg4VarK.d();
        if (object != null) {
            yg4VarK.f(objD, object);
        }
        return objD;
    }

    public final Object n(Object obj, int i, int i2) {
        yg4 yg4VarK = k(i2);
        if (!C(obj, i, i2)) {
            return yg4VarK.d();
        }
        Object object = q.getObject(obj, U(i2) & 1048575);
        if (B(object)) {
            return object;
        }
        Object objD = yg4VarK.d();
        if (object != null) {
            yg4VarK.f(objD, object);
        }
        return objD;
    }

    public final void q(Object obj, Object obj2, int i) {
        if (y(obj2, i)) {
            int iU = U(i) & 1048575;
            Unsafe unsafe = q;
            long j = iU;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2.toString());
            }
            yg4 yg4VarK = k(i);
            if (!y(obj, i)) {
                if (B(object)) {
                    Object objD = yg4VarK.d();
                    yg4VarK.f(objD, object);
                    unsafe.putObject(obj, j, objD);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                s(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!B(object2)) {
                Object objD2 = yg4VarK.d();
                yg4VarK.f(objD2, object2);
                unsafe.putObject(obj, j, objD2);
                object2 = objD2;
            }
            yg4VarK.f(object2, object);
        }
    }

    public final void r(Object obj, Object obj2, int i) {
        int i2 = this.a[i];
        if (C(obj2, i2, i)) {
            int iU = U(i) & 1048575;
            Unsafe unsafe = q;
            long j = iU;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2.toString());
            }
            yg4 yg4VarK = k(i);
            if (!C(obj, i2, i)) {
                if (B(object)) {
                    Object objD = yg4VarK.d();
                    yg4VarK.f(objD, object);
                    unsafe.putObject(obj, j, objD);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                t(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!B(object2)) {
                Object objD2 = yg4VarK.d();
                yg4VarK.f(objD2, object2);
                unsafe.putObject(obj, j, objD2);
                object2 = objD2;
            }
            yg4VarK.f(object2, object);
        }
    }

    public final void s(Object obj, int i) {
        int iR = R(i);
        long j = 1048575 & iR;
        if (j == 1048575) {
            return;
        }
        rh4.v(obj, j, (1 << (iR >>> 20)) | rh4.h(obj, j));
    }

    public final void t(Object obj, int i, int i2) {
        rh4.v(obj, R(i2) & 1048575, i);
    }

    public final void u(Object obj, int i, Object obj2) {
        q.putObject(obj, U(i) & 1048575, obj2);
        s(obj, i);
    }

    public final void v(Object obj, int i, int i2, Object obj2) {
        q.putObject(obj, U(i2) & 1048575, obj2);
        t(obj, i, i2);
    }

    public final void w(ai4 ai4Var, int i, Object obj, int i2) {
        if (obj == null) {
            return;
        }
        su1.a(l(i2));
        throw null;
    }

    public final boolean x(Object obj, Object obj2, int i) {
        return y(obj, i) == y(obj2, i);
    }

    public final boolean y(Object obj, int i) {
        int iR = R(i);
        long j = iR & 1048575;
        if (j != 1048575) {
            return (rh4.h(obj, j) & (1 << (iR >>> 20))) != 0;
        }
        int iU = U(i);
        long j2 = iU & 1048575;
        switch (T(iU)) {
            case 0:
                return Double.doubleToRawLongBits(rh4.f(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(rh4.g(obj, j2)) != 0;
            case 2:
                return rh4.i(obj, j2) != 0;
            case 3:
                return rh4.i(obj, j2) != 0;
            case 4:
                return rh4.h(obj, j2) != 0;
            case 5:
                return rh4.i(obj, j2) != 0;
            case 6:
                return rh4.h(obj, j2) != 0;
            case 7:
                return rh4.B(obj, j2);
            case 8:
                Object objK = rh4.k(obj, j2);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof zzka) {
                    return !zzka.zzb.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return rh4.k(obj, j2) != null;
            case 10:
                return !zzka.zzb.equals(rh4.k(obj, j2));
            case 11:
                return rh4.h(obj, j2) != 0;
            case 12:
                return rh4.h(obj, j2) != 0;
            case 13:
                return rh4.h(obj, j2) != 0;
            case 14:
                return rh4.i(obj, j2) != 0;
            case 15:
                return rh4.h(obj, j2) != 0;
            case 16:
                return rh4.i(obj, j2) != 0;
            case 17:
                return rh4.k(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean z(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return y(obj, i);
        }
        return (i3 & i4) != 0;
    }
}
