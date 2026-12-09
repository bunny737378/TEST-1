package defpackage;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class cl9 implements qod {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final n2 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final hba j;
    public final r38 k;
    public final cpi l;
    public final lj8 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new vpi((byte) 0));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public cl9(int[] iArr, Object[] objArr, int i, int i2, n2 n2Var, int[] iArr2, int i3, int i4, hba hbaVar, r38 r38Var, cpi cpiVar, j25 j25Var, lj8 lj8Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = n2Var instanceof pv5;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = hbaVar;
        this.k = r38Var;
        this.l = cpiVar;
        this.e = n2Var;
        this.m = lj8Var;
    }

    public static long A(int i) {
        return i & 1048575;
    }

    public static int B(long j, Object obj) {
        return ((Integer) dqi.j(j, obj)).intValue();
    }

    public static long C(long j, Object obj) {
        return ((Long) dqi.j(j, obj)).longValue();
    }

    public static Field I(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbU = lra.u("Field ", str, " for ");
            sbU.append(cls.getName());
            sbU.append(" not found. Known fields are ");
            sbU.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbU.toString());
        }
    }

    public static int O(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void l(Object obj) {
        if (s(obj)) {
            return;
        }
        ds.i(bjb.o("Mutating immutable message: ", obj));
    }

    public static boolean s(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof pv5) {
            return ((pv5) obj).g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0269  */
    /* JADX WARN: Code duplicated, block: B:126:0x0270  */
    /* JADX WARN: Code duplicated, block: B:129:0x0286  */
    /* JADX WARN: Code duplicated, block: B:130:0x0289  */
    /* JADX WARN: Code duplicated, block: B:164:0x032f  */
    /* JADX WARN: Code duplicated, block: B:180:0x037c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0386  */
    /* JADX WARN: Code duplicated, block: B:187:0x0394  */
    public static cl9 z(uxc uxcVar, hba hbaVar, r38 r38Var, cpi cpiVar, j25 j25Var, lj8 lj8Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int i20;
        int i21;
        int i22;
        int iObjectFieldOffset2;
        Field fieldI;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldI2;
        int i27;
        Object obj2;
        Field fieldI3;
        int i28;
        char cCharAt10;
        int i29;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(uxcVar instanceof uxc)) {
            w46.o();
            return null;
        }
        String str = uxcVar.b;
        int length = str.length();
        char c = 55296;
        if (str.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (str.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i35 = iCharAt2 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                cCharAt13 = str.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            iCharAt2 = i35 | (cCharAt13 << i36);
            i34 = i32;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = n;
            i4 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt3 = str.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = str.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt3 = i38 | (cCharAt8 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt4 = str.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = str.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt4 = i41 | (cCharAt7 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt5 = str.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = str.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt5 = i44 | (cCharAt6 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            int iCharAt6 = str.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = str.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt6 = i47 | (cCharAt5 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            iCharAt = str.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            int iCharAt7 = str.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt3 = str.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                iCharAt7 = i53 | (cCharAt3 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int iCharAt8 = str.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt2 = str.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i9;
            }
            int i58 = i55 + 1;
            int iCharAt9 = str.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i8 = i58 + 1;
                    cCharAt = str.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i8;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i61 = (iCharAt3 << 1) + iCharAt4;
            int i62 = iCharAt7;
            i2 = iCharAt5;
            i3 = i62;
            i4 = iCharAt3;
            i34 = i58;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = i61;
            i7 = iCharAt9;
        }
        Object[] objArr = uxcVar.c;
        Class<?> cls = uxcVar.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt << 1];
        int i63 = i7 + i3;
        int i64 = i63;
        int i65 = i7;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = str.charAt(i34);
            if (iCharAt10 >= c) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    cCharAt12 = str.charAt(i70);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i16 = i31;
            } else {
                i16 = i68;
            }
            int i72 = i16 + 1;
            int iCharAt11 = str.charAt(i16);
            if (iCharAt11 >= c) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i30 = i74 + 1;
                    cCharAt11 = str.charAt(i74);
                    i17 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i30;
                    length = i17;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i18 = i30;
            } else {
                i17 = length;
                i18 = i72;
            }
            int i76 = iCharAt11 & 255;
            int i77 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i78 = i4;
            Unsafe unsafe = o;
            if (i76 >= 51) {
                int i79 = i18 + 1;
                int iCharAt12 = str.charAt(i18);
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i28 = i81 + 1;
                        cCharAt10 = str.charAt(i81);
                        i29 = i80;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i80 = i29 | ((cCharAt10 & 8191) << i82);
                        i82 += 13;
                        i81 = i28;
                    }
                    iCharAt12 = i29 | (cCharAt10 << i82);
                    i24 = i28;
                } else {
                    i24 = i79;
                }
                int i83 = iCharAt12;
                int i84 = i76 - 51;
                int i85 = i24;
                if (i84 == 9 || i84 == 17) {
                    i25 = i6 + 1;
                    objArr2[((i67 / 3) << 1) + 1] = objArr[i6];
                } else {
                    if (i84 == 12 && (lra.a(uxcVar.a(), 1) || (iCharAt11 & 2048) != 0)) {
                        i25 = i6 + 1;
                        objArr2[((i67 / 3) << 1) + 1] = objArr[i6];
                    }
                    i26 = i83 << 1;
                    obj = objArr[i26];
                    if (obj instanceof Field) {
                        fieldI2 = (Field) obj;
                    } else {
                        fieldI2 = I(cls, (String) obj);
                        objArr[i26] = fieldI2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldI2);
                    i27 = i26 + 1;
                    obj2 = objArr[i27];
                    if (obj2 instanceof Field) {
                        fieldI3 = (Field) obj2;
                    } else {
                        fieldI3 = I(cls, (String) obj2);
                        objArr[i27] = fieldI3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldI3);
                    i20 = i85;
                    i22 = 0;
                }
                i6 = i25;
                i26 = i83 << 1;
                obj = objArr[i26];
                if (obj instanceof Field) {
                    fieldI2 = (Field) obj;
                } else {
                    fieldI2 = I(cls, (String) obj);
                    objArr[i26] = fieldI2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldI2);
                i27 = i26 + 1;
                obj2 = objArr[i27];
                if (obj2 instanceof Field) {
                    fieldI3 = (Field) obj2;
                } else {
                    fieldI3 = I(cls, (String) obj2);
                    objArr[i27] = fieldI3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldI3);
                i20 = i85;
                i22 = 0;
            } else {
                int i86 = i6 + 1;
                Field fieldI4 = I(cls, (String) objArr[i6]);
                if (i76 == 9 || i76 == 17) {
                    i19 = i86;
                    objArr2[((i67 / 3) << 1) + 1] = fieldI4.getType();
                } else {
                    if (i76 == 27 || i76 == 49) {
                        i23 = i6 + 2;
                        objArr2[((i67 / 3) << 1) + 1] = objArr[i86];
                    } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                        i19 = i86;
                        if (uxcVar.a() == 1 || (iCharAt11 & 2048) != 0) {
                            i23 = i6 + 2;
                            objArr2[((i67 / 3) << 1) + 1] = objArr[i19];
                        }
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldI4);
                        if ((iCharAt11 & 4096) != 0 || i76 > 17) {
                            iObjectFieldOffset = 1048575;
                            i20 = i18;
                            i21 = 0;
                        } else {
                            int i87 = i18 + 1;
                            int iCharAt13 = str.charAt(i18);
                            if (iCharAt13 >= 55296) {
                                int i88 = iCharAt13 & 8191;
                                int i89 = 13;
                                while (true) {
                                    i20 = i87 + 1;
                                    cCharAt9 = str.charAt(i87);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i88 |= (cCharAt9 & 8191) << i89;
                                    i89 += 13;
                                    i87 = i20;
                                }
                                iCharAt13 = i88 | (cCharAt9 << i89);
                            } else {
                                i20 = i87;
                            }
                            int i90 = (iCharAt13 / 32) + (i78 << 1);
                            Object obj3 = objArr[i90];
                            if (obj3 instanceof Field) {
                                fieldI = (Field) obj3;
                            } else {
                                fieldI = I(cls, (String) obj3);
                                objArr[i90] = fieldI;
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldI);
                            i21 = iCharAt13 % 32;
                        }
                        if (i76 < 18 && i76 <= 49) {
                            iArr[i64] = iObjectFieldOffset3;
                            i64++;
                        }
                        i22 = i21;
                        iObjectFieldOffset2 = iObjectFieldOffset3;
                    } else if (i76 == 50) {
                        int i91 = i65 + 1;
                        iArr[i65] = i67;
                        int i92 = (i67 / 3) << 1;
                        i19 = i6 + 2;
                        objArr2[i92] = objArr[i86];
                        if ((iCharAt11 & 2048) != 0) {
                            i6 += 3;
                            objArr2[i92 + 1] = objArr[i19];
                            i65 = i91;
                        } else {
                            i65 = i91;
                        }
                        int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldI4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset = 1048575;
                            i20 = i18;
                            i21 = 0;
                        } else {
                            iObjectFieldOffset = 1048575;
                            i20 = i18;
                            i21 = 0;
                        }
                        if (i76 < 18) {
                        }
                        i22 = i21;
                        iObjectFieldOffset2 = iObjectFieldOffset4;
                    } else {
                        i19 = i86;
                    }
                    i6 = i23;
                    int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldI4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset = 1048575;
                        i20 = i18;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset = 1048575;
                        i20 = i18;
                        i21 = 0;
                    }
                    if (i76 < 18) {
                    }
                    i22 = i21;
                    iObjectFieldOffset2 = iObjectFieldOffset5;
                }
                i6 = i19;
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldI4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset = 1048575;
                    i20 = i18;
                    i21 = 0;
                } else {
                    iObjectFieldOffset = 1048575;
                    i20 = i18;
                    i21 = 0;
                }
                if (i76 < 18) {
                }
                i22 = i21;
                iObjectFieldOffset2 = iObjectFieldOffset6;
            }
            int i93 = i67 + 1;
            iArr3[i67] = i77;
            int i94 = i67 + 2;
            String str2 = str;
            iArr3[i93] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i76 << 20) | iObjectFieldOffset2;
            i67 += 3;
            iArr3[i94] = (i22 << 20) | iObjectFieldOffset;
            str = str2;
            i34 = i20;
            length = i17;
            i4 = i78;
            iArr3 = iArr3;
            i63 = i63;
            c = 55296;
        }
        return new cl9(iArr3, objArr2, i2, i5, uxcVar.a, iArr, i7, i63, hbaVar, r38Var, cpiVar, j25Var, lj8Var);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 31241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int D(java.lang.Object r33, byte[] r34, int r35, int r36, int r37, defpackage.ie0 r38) {
        /*
            Method dump skipped, instruction units count: 3124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl9.D(java.lang.Object, byte[], int, int, int, ie0):int");
    }

    public final void E(Object obj, long j, lj1 lj1Var, qod qodVar, g25 g25Var) throws k87 {
        int iA;
        this.k.getClass();
        h67 h67VarA = r38.a(j, obj);
        ej2 ej2Var = (ej2) lj1Var.e;
        int i = lj1Var.b;
        if ((i & 7) != 3) {
            throw n87.c();
        }
        do {
            pv5 pv5VarD = qodVar.d();
            lj1Var.c(pv5VarD, qodVar, g25Var);
            qodVar.b(pv5VarD);
            h67VarA.add(pv5VarD);
            if (ej2Var.d() || lj1Var.d != 0) {
                return;
            } else {
                iA = ej2Var.A();
            }
        } while (iA == i);
        lj1Var.d = iA;
    }

    public final void F(Object obj, int i, lj1 lj1Var, qod qodVar, g25 g25Var) throws n87 {
        int iA;
        this.k.getClass();
        h67 h67VarA = r38.a(i & 1048575, obj);
        ej2 ej2Var = (ej2) lj1Var.e;
        int i2 = lj1Var.b;
        if ((i2 & 7) != 2) {
            throw n87.c();
        }
        do {
            pv5 pv5VarD = qodVar.d();
            lj1Var.d(pv5VarD, qodVar, g25Var);
            qodVar.b(pv5VarD);
            h67VarA.add(pv5VarD);
            if (ej2Var.d() || lj1Var.d != 0) {
                return;
            } else {
                iA = ej2Var.A();
            }
        } while (iA == i2);
        lj1Var.d = iA;
    }

    public final void G(int i, lj1 lj1Var, Object obj) throws k87 {
        if ((536870912 & i) != 0) {
            lj1Var.w(2);
            dqi.q(obj, i & 1048575, ((ej2) lj1Var.e).z());
            return;
        }
        int i2 = i & 1048575;
        if (!this.f) {
            dqi.q(obj, i2, lj1Var.f());
        } else {
            lj1Var.w(2);
            dqi.q(obj, i2, ((ej2) lj1Var.e).y());
        }
    }

    public final void H(int i, lj1 lj1Var, Object obj) throws k87 {
        boolean z = (536870912 & i) != 0;
        r38 r38Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            r38Var.getClass();
            lj1Var.s(r38.a(i2, obj), true);
        } else {
            r38Var.getClass();
            lj1Var.s(r38.a(i2, obj), false);
        }
    }

    public final void J(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        dqi.o(obj, j, dqi.h(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void K(int i, int i2, Object obj) {
        dqi.o(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final int L(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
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

    public final void M(int i, Object obj, Object obj2) {
        o.putObject(obj, P(i) & 1048575, obj2);
        J(i, obj);
    }

    public final void N(int i, int i2, Object obj, Object obj2) {
        o.putObject(obj, P(i2) & 1048575, obj2);
        K(i, i2, obj);
    }

    public final int P(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.qod
    public final void a(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                yod.k(this.l, obj, obj2);
                return;
            }
            int iP = P(i);
            long j = 1048575 & iP;
            int i2 = iArr[i];
            switch (O(iP)) {
                case 0:
                    if (!q(i, obj2)) {
                        obj3 = obj;
                    } else {
                        s03 s03Var = dqi.c;
                        obj3 = obj;
                        s03Var.k(obj3, j, s03Var.e(j, obj2));
                        J(i, obj3);
                    }
                    break;
                case 1:
                    if (q(i, obj2)) {
                        s03 s03Var2 = dqi.c;
                        s03Var2.l(obj, j, s03Var2.f(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (q(i, obj2)) {
                        dqi.p(obj, j, dqi.i(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (q(i, obj2)) {
                        dqi.p(obj, j, dqi.i(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (q(i, obj2)) {
                        dqi.o(obj, j, dqi.h(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (q(i, obj2)) {
                        dqi.p(obj, j, dqi.i(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (q(i, obj2)) {
                        dqi.o(obj, j, dqi.h(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (q(i, obj2)) {
                        s03 s03Var3 = dqi.c;
                        s03Var3.i(obj, j, s03Var3.c(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (q(i, obj2)) {
                        dqi.q(obj, j, dqi.j(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    v(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (q(i, obj2)) {
                        dqi.q(obj, j, dqi.j(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (q(i, obj2)) {
                        dqi.o(obj, j, dqi.h(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (q(i, obj2)) {
                        dqi.o(obj, j, dqi.h(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (q(i, obj2)) {
                        dqi.o(obj, j, dqi.h(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (q(i, obj2)) {
                        dqi.p(obj, j, dqi.i(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (q(i, obj2)) {
                        dqi.o(obj, j, dqi.h(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (q(i, obj2)) {
                        dqi.p(obj, j, dqi.i(j, obj2));
                        J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    v(i, obj, obj2);
                    obj3 = obj;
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
                    this.k.getClass();
                    h67 h67VarC = (h67) dqi.j(j, obj);
                    h67 h67Var = (h67) dqi.j(j, obj2);
                    int size = h67VarC.size();
                    int size2 = h67Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((z2) h67VarC).q) {
                            h67VarC = h67VarC.c(size2 + size);
                        }
                        h67VarC.addAll(h67Var);
                    }
                    if (size > 0) {
                        h67Var = h67VarC;
                    }
                    dqi.q(obj, j, h67Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = yod.a;
                    Object objJ = dqi.j(j, obj);
                    Object objJ2 = dqi.j(j, obj2);
                    this.m.getClass();
                    dqi.q(obj, j, lj8.a(objJ, objJ2));
                    obj3 = obj;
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
                    if (t(i2, i, obj2)) {
                        dqi.q(obj, j, dqi.j(j, obj2));
                        K(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    w(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (t(i2, i, obj2)) {
                        dqi.q(obj, j, dqi.j(j, obj2));
                        K(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    w(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b A[SYNTHETIC] */
    @Override // defpackage.qod
    public final void b(Object obj) {
        if (s(obj)) {
            if (obj instanceof pv5) {
                pv5 pv5Var = (pv5) obj;
                pv5Var.k(Integer.MAX_VALUE);
                pv5Var.memoizedHashCode = 0;
                pv5Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iP = P(i);
                long j = 1048575 & iP;
                int iO = O(iP);
                Unsafe unsafe = o;
                if (iO != 9) {
                    if (iO != 60 && iO != 68) {
                        switch (iO) {
                            case 17:
                                if (q(i, obj)) {
                                    p(i).b(unsafe.getObject(obj, j));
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
                                this.k.getClass();
                                z2 z2Var = (z2) ((h67) dqi.j(j, obj));
                                if (z2Var.q) {
                                    z2Var.q = false;
                                }
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((ij8) object).q = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (t(iArr[i], i, obj)) {
                        p(i).b(unsafe.getObject(obj, j));
                    }
                } else if (q(i, obj)) {
                    p(i).b(unsafe.getObject(obj, j));
                }
            }
            this.l.getClass();
            zoi zoiVar = ((pv5) obj).unknownFields;
            if (zoiVar.e) {
                zoiVar.e = false;
            }
        }
    }

    @Override // defpackage.qod
    public final boolean c(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.h) {
            int i6 = this.g[i5];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iP = P(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = o.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                int i11 = i4;
                i = i3;
                i2 = i11;
            }
            if ((268435456 & iP) == 0 || r(obj, i6, i, i2, i10)) {
                int iO = O(iP);
                if (iO != 9 && iO != 17) {
                    if (iO != 27) {
                        if (iO == 60 || iO == 68) {
                            if (!t(i7, i6, obj) || p(i6).c(dqi.j(iP & 1048575, obj))) {
                            }
                        } else if (iO != 49) {
                            if (iO == 50) {
                                Object objJ = dqi.j(iP & 1048575, obj);
                                this.m.getClass();
                                if (!((ij8) objJ).isEmpty()) {
                                    lra.z(o(i6));
                                    throw null;
                                }
                            } else {
                                continue;
                            }
                        }
                        i5++;
                        i3 = i;
                        i4 = i2;
                    }
                    List list = (List) dqi.j(iP & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        qod qodVarP = p(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (qodVarP.c(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else if (!r(obj, i6, i, i2, i10) || p(i6).c(dqi.j(iP & 1048575, obj))) {
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.qod
    public final pv5 d() {
        this.j.getClass();
        return ((pv5) this.e).i();
    }

    /* JADX WARN: Code duplicated, block: B:196:0x04ad  */
    @Override // defpackage.qod
    public final int e(pv5 pv5Var) {
        int i;
        int iD;
        int iD2;
        int iD3;
        int iF;
        int iD4;
        int iF2;
        int iD5;
        int iD6;
        int iC;
        int iD7;
        int iA;
        int iD8;
        int iA2;
        int iC2;
        int iD9;
        int size;
        int i2;
        int iD10;
        int iD11;
        int size2;
        int iD12;
        int iA3;
        int iD13;
        int iD14;
        int iF3;
        int iD15;
        int iF4;
        int iC3;
        cl9 cl9Var = this;
        pv5 pv5Var2 = pv5Var;
        int i3 = 0;
        int i4 = 0;
        int iC4 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = cl9Var.a;
            if (i3 >= iArr.length) {
                cl9Var.l.getClass();
                return pv5Var2.unknownFields.b() + iC4;
            }
            int iP = cl9Var.P(i3);
            int iO = O(iP);
            int i6 = iArr[i3];
            int i7 = iArr[i3 + 2];
            int i8 = i7 & 1048575;
            Unsafe unsafe = o;
            if (iO <= 17) {
                if (i8 != i5) {
                    i4 = i8 == 1048575 ? 0 : unsafe.getInt(pv5Var2, i8);
                    i5 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = iP & 1048575;
            if (iO >= sa5.t.q) {
                byte b = sa5.u.q;
            }
            switch (iO) {
                case 0:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        iD = mj2.d(i6);
                        iC2 = iD + 8;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 1:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        iD2 = mj2.d(i6);
                        iD6 = iD2 + 4;
                        iC4 += iD6;
                    }
                    cl9Var = this;
                    pv5Var2 = pv5Var;
                    i3 += 3;
                    break;
                case 2:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        long j2 = unsafe.getLong(pv5Var2, j);
                        iD3 = mj2.d(i6);
                        iF = mj2.f(j2);
                        iC4 += iF + iD3;
                    }
                    cl9Var = this;
                    i3 += 3;
                    break;
                case 3:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        long j3 = unsafe.getLong(pv5Var2, j);
                        iD3 = mj2.d(i6);
                        iF = mj2.f(j3);
                        iC4 += iF + iD3;
                    }
                    cl9Var = this;
                    i3 += 3;
                    break;
                case 4:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        int i9 = unsafe.getInt(pv5Var2, j);
                        iD4 = mj2.d(i6);
                        iF2 = mj2.f(i9);
                        iC4 += iF2 + iD4;
                    }
                    cl9Var = this;
                    i3 += 3;
                    break;
                case 5:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        iD5 = mj2.d(i6);
                        iD6 = iD5 + 8;
                        iC4 += iD6;
                    }
                    cl9Var = this;
                    pv5Var2 = pv5Var;
                    i3 += 3;
                    break;
                case 6:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        iD2 = mj2.d(i6);
                        iD6 = iD2 + 4;
                        iC4 += iD6;
                    }
                    cl9Var = this;
                    pv5Var2 = pv5Var;
                    i3 += 3;
                    break;
                case 7:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        iD6 = mj2.d(i6) + 1;
                        iC4 += iD6;
                    }
                    cl9Var = this;
                    pv5Var2 = pv5Var;
                    i3 += 3;
                    break;
                case 8:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        Object object = unsafe.getObject(pv5Var2, j);
                        if (object instanceof yt1) {
                            int iD16 = mj2.d(i6);
                            int size3 = ((yt1) object).size();
                            iC = ee6.c(size3, size3, iD16, iC4);
                        } else {
                            iC = mj2.c((String) object) + mj2.d(i6) + iC4;
                        }
                        iC4 = iC;
                    }
                    cl9Var = this;
                    i3 += 3;
                    break;
                case 9:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        Object object2 = unsafe.getObject(pv5Var2, j);
                        qod qodVarP = cl9Var.p(i3);
                        Class cls = yod.a;
                        iD7 = mj2.d(i6);
                        iA = ((n2) object2).a(qodVarP);
                        iC4 = ee6.c(iA, iA, iD7, iC4);
                    }
                    i3 += 3;
                    break;
                case 10:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        yt1 yt1Var = (yt1) unsafe.getObject(pv5Var2, j);
                        int iD17 = mj2.d(i6);
                        int size4 = yt1Var.size();
                        iC4 = ee6.c(size4, size4, iD17, iC4);
                    }
                    cl9Var = this;
                    i3 += 3;
                    break;
                case 11:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        int i10 = unsafe.getInt(pv5Var2, j);
                        iD4 = mj2.d(i6);
                        iF2 = mj2.e(i10);
                        iC4 += iF2 + iD4;
                    }
                    cl9Var = this;
                    i3 += 3;
                    break;
                case 12:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        int i11 = unsafe.getInt(pv5Var2, j);
                        iD4 = mj2.d(i6);
                        iF2 = mj2.f(i11);
                        iC4 += iF2 + iD4;
                    }
                    cl9Var = this;
                    i3 += 3;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        iD2 = mj2.d(i6);
                        iD6 = iD2 + 4;
                        iC4 += iD6;
                    }
                    cl9Var = this;
                    pv5Var2 = pv5Var;
                    i3 += 3;
                    break;
                case 14:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        iD5 = mj2.d(i6);
                        iD6 = iD5 + 8;
                        iC4 += iD6;
                    }
                    cl9Var = this;
                    pv5Var2 = pv5Var;
                    i3 += 3;
                    break;
                case 15:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        int i12 = unsafe.getInt(pv5Var2, j);
                        iD4 = mj2.d(i6);
                        iF2 = mj2.a(i12);
                        iC4 += iF2 + iD4;
                    }
                    cl9Var = this;
                    i3 += 3;
                    break;
                case 16:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        long j4 = unsafe.getLong(pv5Var2, j);
                        iD3 = mj2.d(i6);
                        iF = mj2.b(j4);
                        iC4 += iF + iD3;
                    }
                    cl9Var = this;
                    i3 += 3;
                    break;
                case 17:
                    if (cl9Var.r(pv5Var2, i3, i5, i4, i)) {
                        n2 n2Var = (n2) unsafe.getObject(pv5Var2, j);
                        qod qodVarP2 = cl9Var.p(i3);
                        iD8 = mj2.d(i6) << 1;
                        iA2 = n2Var.a(qodVarP2);
                        iC2 = iA2 + iD8;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 18:
                    iC2 = yod.c(i6, (List) unsafe.getObject(pv5Var2, j));
                    iC4 += iC2;
                    i3 += 3;
                    break;
                case 19:
                    iC2 = yod.b(i6, (List) unsafe.getObject(pv5Var2, j));
                    iC4 += iC2;
                    i3 += 3;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(pv5Var2, j);
                    Class cls2 = yod.a;
                    if (list.size() == 0) {
                        iD9 = 0;
                    } else {
                        iD9 = (mj2.d(i6) * list.size()) + yod.e(list);
                    }
                    iC4 += iD9;
                    i3 += 3;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls3 = yod.a;
                    size = list2.size();
                    if (size != 0) {
                        i2 = yod.i(list2);
                        iD10 = mj2.d(i6);
                        iD9 = (iD10 * size) + i2;
                    } else {
                        iD9 = 0;
                    }
                    iC4 += iD9;
                    i3 += 3;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls4 = yod.a;
                    size = list3.size();
                    if (size != 0) {
                        i2 = yod.d(list3);
                        iD10 = mj2.d(i6);
                        iD9 = (iD10 * size) + i2;
                    } else {
                        iD9 = 0;
                    }
                    iC4 += iD9;
                    i3 += 3;
                    break;
                case 23:
                    iC2 = yod.c(i6, (List) unsafe.getObject(pv5Var2, j));
                    iC4 += iC2;
                    i3 += 3;
                    break;
                case 24:
                    iC2 = yod.b(i6, (List) unsafe.getObject(pv5Var2, j));
                    iC4 += iC2;
                    i3 += 3;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls5 = yod.a;
                    int size5 = list4.size();
                    iC4 += size5 == 0 ? 0 : (mj2.d(i6) + 1) * size5;
                    i3 += 3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls6 = yod.a;
                    int size6 = list5.size();
                    if (size6 != 0) {
                        iD9 = mj2.d(i6) * size6;
                        for (int i13 = 0; i13 < size6; i13++) {
                            Object obj = list5.get(i13);
                            if (obj instanceof yt1) {
                                int size7 = ((yt1) obj).size();
                                iD9 = mj2.e(size7) + size7 + iD9;
                            } else {
                                iD9 = mj2.c((String) obj) + iD9;
                            }
                        }
                    } else {
                        iD9 = 0;
                    }
                    iC4 += iD9;
                    i3 += 3;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(pv5Var2, j);
                    qod qodVarP3 = cl9Var.p(i3);
                    Class cls7 = yod.a;
                    int size8 = list6.size();
                    if (size8 == 0) {
                        iD11 = 0;
                    } else {
                        iD11 = mj2.d(i6) * size8;
                        for (int i14 = 0; i14 < size8; i14++) {
                            int iA4 = ((n2) list6.get(i14)).a(qodVarP3);
                            iD11 += mj2.e(iA4) + iA4;
                        }
                    }
                    iC4 += iD11;
                    i3 += 3;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls8 = yod.a;
                    int size9 = list7.size();
                    if (size9 != 0) {
                        iD9 = mj2.d(i6) * size9;
                        for (int i15 = 0; i15 < list7.size(); i15++) {
                            int size10 = ((yt1) list7.get(i15)).size();
                            iD9 += mj2.e(size10) + size10;
                        }
                    } else {
                        iD9 = 0;
                    }
                    iC4 += iD9;
                    i3 += 3;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls9 = yod.a;
                    size = list8.size();
                    if (size != 0) {
                        i2 = yod.h(list8);
                        iD10 = mj2.d(i6);
                        iD9 = (iD10 * size) + i2;
                    } else {
                        iD9 = 0;
                    }
                    iC4 += iD9;
                    i3 += 3;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls10 = yod.a;
                    size = list9.size();
                    if (size != 0) {
                        i2 = yod.a(list9);
                        iD10 = mj2.d(i6);
                        iD9 = (iD10 * size) + i2;
                    } else {
                        iD9 = 0;
                    }
                    iC4 += iD9;
                    i3 += 3;
                    break;
                case 31:
                    iC2 = yod.b(i6, (List) unsafe.getObject(pv5Var2, j));
                    iC4 += iC2;
                    i3 += 3;
                    break;
                case 32:
                    iC2 = yod.c(i6, (List) unsafe.getObject(pv5Var2, j));
                    iC4 += iC2;
                    i3 += 3;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls11 = yod.a;
                    size = list10.size();
                    if (size != 0) {
                        i2 = yod.f(list10);
                        iD10 = mj2.d(i6);
                        iD9 = (iD10 * size) + i2;
                    } else {
                        iD9 = 0;
                    }
                    iC4 += iD9;
                    i3 += 3;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls12 = yod.a;
                    size = list11.size();
                    if (size != 0) {
                        i2 = yod.g(list11);
                        iD10 = mj2.d(i6);
                        iD9 = (iD10 * size) + i2;
                    } else {
                        iD9 = 0;
                    }
                    iC4 += iD9;
                    i3 += 3;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls13 = yod.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls14 = yod.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 37:
                    size2 = yod.e((List) unsafe.getObject(pv5Var2, j));
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 38:
                    size2 = yod.i((List) unsafe.getObject(pv5Var2, j));
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 39:
                    size2 = yod.d((List) unsafe.getObject(pv5Var2, j));
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls15 = yod.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls16 = yod.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls17 = yod.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 43:
                    size2 = yod.h((List) unsafe.getObject(pv5Var2, j));
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 44:
                    size2 = yod.a((List) unsafe.getObject(pv5Var2, j));
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls18 = yod.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(pv5Var2, j);
                    Class cls19 = yod.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 47:
                    size2 = yod.f((List) unsafe.getObject(pv5Var2, j));
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 48:
                    size2 = yod.g((List) unsafe.getObject(pv5Var2, j));
                    if (size2 > 0) {
                        iD12 = mj2.d(i6);
                        iC4 = ee6.c(size2, iD12, size2, iC4);
                    }
                    i3 += 3;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(pv5Var2, j);
                    qod qodVarP4 = cl9Var.p(i3);
                    Class cls20 = yod.a;
                    int size11 = list19.size();
                    if (size11 == 0) {
                        iA3 = 0;
                    } else {
                        iA3 = 0;
                        for (int i16 = 0; i16 < size11; i16++) {
                            iA3 += ((n2) list19.get(i16)).a(qodVarP4) + (mj2.d(i6) << 1);
                        }
                    }
                    iC4 += iA3;
                    i3 += 3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(pv5Var2, j);
                    Object objO = cl9Var.o(i3);
                    cl9Var.m.getClass();
                    ij8 ij8Var = (ij8) object3;
                    if (objO != null) {
                        w46.o();
                        return 0;
                    }
                    if (ij8Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = ij8Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i3 += 3;
                    break;
                case 51:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        iD = mj2.d(i6);
                        iC2 = iD + 8;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 52:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        iD13 = mj2.d(i6);
                        iC2 = iD13 + 4;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 53:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        long jC = C(j, pv5Var2);
                        iD14 = mj2.d(i6);
                        iF3 = mj2.f(jC);
                        iC4 += iF3 + iD14;
                    }
                    i3 += 3;
                    break;
                case 54:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        long jC2 = C(j, pv5Var2);
                        iD14 = mj2.d(i6);
                        iF3 = mj2.f(jC2);
                        iC4 += iF3 + iD14;
                    }
                    i3 += 3;
                    break;
                case 55:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        int iB = B(j, pv5Var2);
                        iD15 = mj2.d(i6);
                        iF4 = mj2.f(iB);
                        iC2 = iF4 + iD15;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 56:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        iD = mj2.d(i6);
                        iC2 = iD + 8;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 57:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        iD13 = mj2.d(i6);
                        iC2 = iD13 + 4;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 58:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        iC2 = mj2.d(i6) + 1;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 59:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        Object object4 = unsafe.getObject(pv5Var2, j);
                        if (object4 instanceof yt1) {
                            int iD18 = mj2.d(i6);
                            int size12 = ((yt1) object4).size();
                            iC3 = ee6.c(size12, size12, iD18, iC4);
                        } else {
                            iC3 = mj2.c((String) object4) + mj2.d(i6) + iC4;
                        }
                        iC4 = iC3;
                    }
                    i3 += 3;
                    break;
                case 60:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        Object object5 = unsafe.getObject(pv5Var2, j);
                        qod qodVarP5 = cl9Var.p(i3);
                        Class cls21 = yod.a;
                        iD7 = mj2.d(i6);
                        iA = ((n2) object5).a(qodVarP5);
                        iC4 = ee6.c(iA, iA, iD7, iC4);
                    }
                    i3 += 3;
                    break;
                case 61:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        yt1 yt1Var2 = (yt1) unsafe.getObject(pv5Var2, j);
                        int iD19 = mj2.d(i6);
                        int size13 = yt1Var2.size();
                        iC4 = ee6.c(size13, size13, iD19, iC4);
                    }
                    i3 += 3;
                    break;
                case 62:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        int iB2 = B(j, pv5Var2);
                        iD15 = mj2.d(i6);
                        iF4 = mj2.e(iB2);
                        iC2 = iF4 + iD15;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 63:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        int iB3 = B(j, pv5Var2);
                        iD15 = mj2.d(i6);
                        iF4 = mj2.f(iB3);
                        iC2 = iF4 + iD15;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 64:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        iD13 = mj2.d(i6);
                        iC2 = iD13 + 4;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 65:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        iD = mj2.d(i6);
                        iC2 = iD + 8;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 66:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        int iB4 = B(j, pv5Var2);
                        iD15 = mj2.d(i6);
                        iF4 = mj2.a(iB4);
                        iC2 = iF4 + iD15;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                case 67:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        long jC3 = C(j, pv5Var2);
                        iD14 = mj2.d(i6);
                        iF3 = mj2.b(jC3);
                        iC4 += iF3 + iD14;
                    }
                    i3 += 3;
                    break;
                case 68:
                    if (cl9Var.t(i6, i3, pv5Var2)) {
                        n2 n2Var2 = (n2) unsafe.getObject(pv5Var2, j);
                        qod qodVarP6 = cl9Var.p(i3);
                        iD8 = mj2.d(i6) << 1;
                        iA2 = n2Var2.a(qodVarP6);
                        iC2 = iA2 + iD8;
                        iC4 += iC2;
                    }
                    i3 += 3;
                    break;
                default:
                    i3 += 3;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x06eb A[Catch: all -> 0x0710, TryCatch #0 {all -> 0x0710, blocks: (B:141:0x06e6, B:143:0x06eb, B:144:0x06f0, B:105:0x0450, B:106:0x0455, B:107:0x0469, B:108:0x047d, B:109:0x0491, B:110:0x04a5, B:111:0x04b9, B:112:0x04cd, B:113:0x04e1, B:114:0x04f5, B:115:0x050f, B:116:0x052a, B:117:0x0546, B:118:0x0562, B:119:0x057e, B:120:0x059d, B:121:0x05b9, B:122:0x05cd, B:123:0x05e8, B:124:0x05f4, B:125:0x0612, B:126:0x062e, B:127:0x064a, B:128:0x0666, B:129:0x0682, B:130:0x069e, B:131:0x06bb, B:135:0x06d8), top: B:164:0x06e6 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x06fb A[LOOP:2: B:147:0x06f9->B:148:0x06fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x0719 A[LOOP:3: B:158:0x0717->B:159:0x0719, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x0723  */
    /* JADX WARN: Code duplicated, block: B:189:0x06f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.qod
    public final void f(Object obj, lj1 lj1Var, g25 g25Var) throws Throwable {
        int i;
        int i2;
        lj1 lj1Var2;
        int i3;
        cl9 cl9Var = this;
        Object obj2 = obj;
        lj1 lj1Var3 = lj1Var;
        g25 g25Var2 = g25Var;
        g25Var2.getClass();
        l(obj2);
        cpi cpiVar = cl9Var.l;
        int[] iArr = cl9Var.g;
        int i4 = cl9Var.i;
        int i5 = cl9Var.h;
        zoi zoiVarA = null;
        while (true) {
            try {
                int iB = lj1Var3.b();
                int iL = (iB < cl9Var.c || iB > cl9Var.d) ? -1 : cl9Var.L(iB, 0);
                if (iL >= 0) {
                    int iP = cl9Var.P(iL);
                    try {
                        int iO = O(iP);
                        r38 r38Var = cl9Var.k;
                        switch (iO) {
                            case 0:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA = A(iP);
                                lj1Var2.w(1);
                                Object obj3 = obj2;
                                try {
                                    dqi.c.k(obj3, jA, ((ej2) lj1Var2.e).f());
                                    obj2 = obj3;
                                    cl9Var.J(iL, obj2);
                                } catch (k87 unused) {
                                    obj2 = obj3;
                                    try {
                                        cpiVar.getClass();
                                        if (zoiVarA == null) {
                                            zoiVarA = cpi.a(obj2);
                                        }
                                        if (!cpi.b(0, lj1Var2, zoiVarA)) {
                                            for (i3 = i; i3 < i4; i3++) {
                                                cl9Var.m(iArr[i3], obj2, zoiVarA);
                                            }
                                            if (zoiVarA == null) {
                                                return;
                                            }
                                            ((pv5) obj2).unknownFields = zoiVarA;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        for (i2 = i; i2 < i4; i2++) {
                                            cl9Var.m(iArr[i2], obj2, zoiVarA);
                                        }
                                        if (zoiVarA != null) {
                                            cpiVar.getClass();
                                            ((pv5) obj2).unknownFields = zoiVarA;
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj2 = obj3;
                                    while (i2 < i4) {
                                        cl9Var.m(iArr[i2], obj2, zoiVarA);
                                    }
                                    if (zoiVarA != null) {
                                        cpiVar.getClass();
                                        ((pv5) obj2).unknownFields = zoiVarA;
                                    }
                                    throw th;
                                }
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 1:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA2 = A(iP);
                                lj1Var2.w(5);
                                dqi.c.l(obj2, jA2, ((ej2) lj1Var2.e).j());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 2:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA3 = A(iP);
                                lj1Var2.w(0);
                                dqi.p(obj2, jA3, ((ej2) lj1Var2.e).l());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 3:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA4 = A(iP);
                                lj1Var2.w(0);
                                dqi.p(obj2, jA4, ((ej2) lj1Var2.e).C());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 4:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA5 = A(iP);
                                lj1Var2.w(0);
                                dqi.o(obj2, jA5, ((ej2) lj1Var2.e).k());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 5:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA6 = A(iP);
                                lj1Var2.w(1);
                                dqi.p(obj2, jA6, ((ej2) lj1Var2.e).i());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 6:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA7 = A(iP);
                                lj1Var2.w(5);
                                dqi.o(obj2, jA7, ((ej2) lj1Var2.e).h());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 7:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA8 = A(iP);
                                lj1Var2.w(0);
                                dqi.c.i(obj2, jA8, ((ej2) lj1Var2.e).e());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 8:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                cl9Var.G(iP, lj1Var2, obj2);
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 9:
                                g25 g25Var3 = g25Var2;
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                n2 n2Var = (n2) cl9Var.x(iL, obj2);
                                qod qodVarP = cl9Var.p(iL);
                                lj1Var2.w(2);
                                lj1Var2.d(n2Var, qodVarP, g25Var3);
                                cl9Var.M(iL, obj2, n2Var);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 10:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                dqi.q(obj2, A(iP), lj1Var2.f());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 11:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA9 = A(iP);
                                lj1Var2.w(0);
                                dqi.o(obj2, jA9, ((ej2) lj1Var2.e).B());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 12:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                lj1Var2.w(0);
                                int iG = ((ej2) lj1Var2.e).g();
                                cl9Var.n(iL);
                                dqi.o(obj2, A(iP), iG);
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA10 = A(iP);
                                lj1Var2.w(5);
                                dqi.o(obj2, jA10, ((ej2) lj1Var2.e).u());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 14:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA11 = A(iP);
                                lj1Var2.w(1);
                                dqi.p(obj2, jA11, ((ej2) lj1Var2.e).v());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 15:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA12 = A(iP);
                                lj1Var2.w(0);
                                dqi.o(obj2, jA12, ((ej2) lj1Var2.e).w());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 16:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA13 = A(iP);
                                lj1Var2.w(0);
                                dqi.p(obj2, jA13, ((ej2) lj1Var2.e).x());
                                cl9Var.J(iL, obj2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 17:
                                g25 g25Var4 = g25Var2;
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                n2 n2Var2 = (n2) cl9Var.x(iL, obj2);
                                qod qodVarP2 = cl9Var.p(iL);
                                lj1Var2.w(3);
                                lj1Var2.c(n2Var2, qodVarP2, g25Var4);
                                cl9Var.M(iL, obj2, n2Var2);
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 18:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA14 = A(iP);
                                r38Var.getClass();
                                lj1Var2.h(r38.a(jA14, obj2));
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 19:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA15 = A(iP);
                                r38Var.getClass();
                                lj1Var2.l(r38.a(jA15, obj2));
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 20:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA16 = A(iP);
                                r38Var.getClass();
                                lj1Var2.n(r38.a(jA16, obj2));
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 21:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA17 = A(iP);
                                r38Var.getClass();
                                lj1Var2.u(r38.a(jA17, obj2));
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 22:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA18 = A(iP);
                                r38Var.getClass();
                                lj1Var2.m(r38.a(jA18, obj2));
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 23:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA19 = A(iP);
                                r38Var.getClass();
                                lj1Var2.k(r38.a(jA19, obj2));
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 24:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA20 = A(iP);
                                r38Var.getClass();
                                lj1Var2.j(r38.a(jA20, obj2));
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 25:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                long jA21 = A(iP);
                                r38Var.getClass();
                                lj1Var2.e(r38.a(jA21, obj2));
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 26:
                                i = i5;
                                cl9Var = cl9Var;
                                lj1Var2 = lj1Var3;
                                try {
                                    cl9Var.H(iP, lj1Var2, obj2);
                                } catch (k87 unused2) {
                                    cpiVar.getClass();
                                    if (zoiVarA == null) {
                                        zoiVarA = cpi.a(obj2);
                                    }
                                    if (!cpi.b(0, lj1Var2, zoiVarA)) {
                                        while (i3 < i4) {
                                            cl9Var.m(iArr[i3], obj2, zoiVarA);
                                        }
                                        if (zoiVarA == null) {
                                            return;
                                        }
                                        ((pv5) obj2).unknownFields = zoiVarA;
                                    }
                                }
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 27:
                                i = i5;
                                try {
                                    cl9Var.F(obj2, iP, lj1Var3, cl9Var.p(iL), g25Var);
                                    lj1Var2 = lj1Var3;
                                    cl9Var = cl9Var;
                                } catch (k87 unused3) {
                                    lj1Var2 = lj1Var3;
                                    cl9Var = cl9Var;
                                    cpiVar.getClass();
                                    if (zoiVarA == null) {
                                        zoiVarA = cpi.a(obj2);
                                    }
                                    if (!cpi.b(0, lj1Var2, zoiVarA)) {
                                        while (i3 < i4) {
                                            cl9Var.m(iArr[i3], obj2, zoiVarA);
                                        }
                                        if (zoiVarA == null) {
                                            return;
                                        }
                                        ((pv5) obj2).unknownFields = zoiVarA;
                                    }
                                }
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 28:
                                i = i5;
                                long jA22 = A(iP);
                                r38Var.getClass();
                                lj1Var3.g(r38.a(jA22, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 29:
                                i = i5;
                                long jA23 = A(iP);
                                r38Var.getClass();
                                lj1Var3.t(r38.a(jA23, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 30:
                                i = i5;
                                long jA24 = A(iP);
                                r38Var.getClass();
                                h67 h67VarA = r38.a(jA24, obj2);
                                lj1Var3.i(h67VarA);
                                cl9Var.n(iL);
                                yod.j(obj2, iB, h67VarA, zoiVarA, cpiVar);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 31:
                                i = i5;
                                long jA25 = A(iP);
                                r38Var.getClass();
                                lj1Var3.o(r38.a(jA25, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 32:
                                i = i5;
                                long jA26 = A(iP);
                                r38Var.getClass();
                                lj1Var3.p(r38.a(jA26, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 33:
                                i = i5;
                                long jA27 = A(iP);
                                r38Var.getClass();
                                lj1Var3.q(r38.a(jA27, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 34:
                                i = i5;
                                long jA28 = A(iP);
                                r38Var.getClass();
                                lj1Var3.r(r38.a(jA28, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 35:
                                i = i5;
                                long jA29 = A(iP);
                                r38Var.getClass();
                                lj1Var3.h(r38.a(jA29, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 36:
                                i = i5;
                                long jA30 = A(iP);
                                r38Var.getClass();
                                lj1Var3.l(r38.a(jA30, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 37:
                                i = i5;
                                long jA31 = A(iP);
                                r38Var.getClass();
                                lj1Var3.n(r38.a(jA31, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 38:
                                i = i5;
                                long jA32 = A(iP);
                                r38Var.getClass();
                                lj1Var3.u(r38.a(jA32, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 39:
                                i = i5;
                                long jA33 = A(iP);
                                r38Var.getClass();
                                lj1Var3.m(r38.a(jA33, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 40:
                                i = i5;
                                long jA34 = A(iP);
                                r38Var.getClass();
                                lj1Var3.k(r38.a(jA34, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 41:
                                i = i5;
                                long jA35 = A(iP);
                                r38Var.getClass();
                                lj1Var3.j(r38.a(jA35, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 42:
                                i = i5;
                                long jA36 = A(iP);
                                r38Var.getClass();
                                lj1Var3.e(r38.a(jA36, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 43:
                                i = i5;
                                long jA37 = A(iP);
                                r38Var.getClass();
                                lj1Var3.t(r38.a(jA37, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 44:
                                i = i5;
                                long jA38 = A(iP);
                                r38Var.getClass();
                                h67 h67VarA2 = r38.a(jA38, obj2);
                                lj1Var3.i(h67VarA2);
                                cl9Var.n(iL);
                                yod.j(obj2, iB, h67VarA2, zoiVarA, cpiVar);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 45:
                                i = i5;
                                long jA39 = A(iP);
                                r38Var.getClass();
                                lj1Var3.o(r38.a(jA39, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 46:
                                i = i5;
                                long jA40 = A(iP);
                                r38Var.getClass();
                                lj1Var3.p(r38.a(jA40, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 47:
                                i = i5;
                                long jA41 = A(iP);
                                r38Var.getClass();
                                lj1Var3.q(r38.a(jA41, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 48:
                                i = i5;
                                long jA42 = A(iP);
                                r38Var.getClass();
                                lj1Var3.r(r38.a(jA42, obj2));
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 49:
                                i = i5;
                                try {
                                    try {
                                        cl9Var.E(obj2, A(iP), lj1Var, cl9Var.p(iL), g25Var);
                                        lj1Var3 = lj1Var;
                                        lj1Var2 = lj1Var3;
                                    } catch (k87 unused4) {
                                        cl9Var = cl9Var;
                                        lj1Var2 = lj1Var;
                                        cpiVar.getClass();
                                        if (zoiVarA == null) {
                                            zoiVarA = cpi.a(obj2);
                                        }
                                        if (!cpi.b(0, lj1Var2, zoiVarA)) {
                                            while (i3 < i4) {
                                                cl9Var.m(iArr[i3], obj2, zoiVarA);
                                            }
                                            if (zoiVarA == null) {
                                                return;
                                            }
                                            ((pv5) obj2).unknownFields = zoiVarA;
                                        }
                                    }
                                } catch (k87 unused5) {
                                    lj1Var2 = lj1Var;
                                    cl9Var = cl9Var;
                                    cpiVar.getClass();
                                    if (zoiVarA == null) {
                                        zoiVarA = cpi.a(obj2);
                                    }
                                    if (!cpi.b(0, lj1Var2, zoiVarA)) {
                                        while (i3 < i4) {
                                            cl9Var.m(iArr[i3], obj2, zoiVarA);
                                        }
                                        if (zoiVarA == null) {
                                            return;
                                        }
                                        ((pv5) obj2).unknownFields = zoiVarA;
                                    }
                                    cl9Var = cl9Var;
                                    lj1Var3 = lj1Var2;
                                    i5 = i;
                                    g25Var2 = g25Var;
                                    break;
                                }
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 50:
                                i = i5;
                                cl9Var.u(iL, obj2, cl9Var.o(iL));
                                throw null;
                            case 51:
                                i = i5;
                                long jA43 = A(iP);
                                lj1Var3.w(1);
                                dqi.q(obj2, jA43, Double.valueOf(((ej2) lj1Var3.e).f()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 52:
                                i = i5;
                                long jA44 = A(iP);
                                lj1Var3.w(5);
                                dqi.q(obj2, jA44, Float.valueOf(((ej2) lj1Var3.e).j()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 53:
                                i = i5;
                                long jA45 = A(iP);
                                lj1Var3.w(0);
                                dqi.q(obj2, jA45, Long.valueOf(((ej2) lj1Var3.e).l()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 54:
                                i = i5;
                                long jA46 = A(iP);
                                lj1Var3.w(0);
                                dqi.q(obj2, jA46, Long.valueOf(((ej2) lj1Var3.e).C()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 55:
                                i = i5;
                                long jA47 = A(iP);
                                lj1Var3.w(0);
                                dqi.q(obj2, jA47, Integer.valueOf(((ej2) lj1Var3.e).k()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 56:
                                i = i5;
                                long jA48 = A(iP);
                                lj1Var3.w(1);
                                dqi.q(obj2, jA48, Long.valueOf(((ej2) lj1Var3.e).i()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 57:
                                i = i5;
                                long jA49 = A(iP);
                                lj1Var3.w(5);
                                dqi.q(obj2, jA49, Integer.valueOf(((ej2) lj1Var3.e).h()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 58:
                                i = i5;
                                long jA50 = A(iP);
                                lj1Var3.w(0);
                                dqi.q(obj2, jA50, Boolean.valueOf(((ej2) lj1Var3.e).e()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 59:
                                i = i5;
                                cl9Var.G(iP, lj1Var3, obj2);
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 60:
                                i = i5;
                                n2 n2Var3 = (n2) cl9Var.y(iB, iL, obj2);
                                qod qodVarP3 = cl9Var.p(iL);
                                lj1Var3.w(2);
                                lj1Var3.d(n2Var3, qodVarP3, g25Var2);
                                cl9Var.N(iB, iL, obj2, n2Var3);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 61:
                                i = i5;
                                dqi.q(obj2, A(iP), lj1Var3.f());
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 62:
                                i = i5;
                                long jA51 = A(iP);
                                lj1Var3.w(0);
                                dqi.q(obj2, jA51, Integer.valueOf(((ej2) lj1Var3.e).B()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 63:
                                i = i5;
                                lj1Var3.w(0);
                                int iG2 = ((ej2) lj1Var3.e).g();
                                cl9Var.n(iL);
                                dqi.q(obj2, A(iP), Integer.valueOf(iG2));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 64:
                                i = i5;
                                long jA52 = A(iP);
                                lj1Var3.w(5);
                                dqi.q(obj2, jA52, Integer.valueOf(((ej2) lj1Var3.e).u()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 65:
                                i = i5;
                                long jA53 = A(iP);
                                lj1Var3.w(1);
                                dqi.q(obj2, jA53, Long.valueOf(((ej2) lj1Var3.e).v()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 66:
                                i = i5;
                                long jA54 = A(iP);
                                lj1Var3.w(0);
                                dqi.q(obj2, jA54, Integer.valueOf(((ej2) lj1Var3.e).w()));
                                cl9Var.K(iB, iL, obj2);
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            case 67:
                                i = i5;
                                try {
                                    try {
                                        long jA55 = A(iP);
                                        lj1Var3.w(0);
                                        dqi.q(obj2, jA55, Long.valueOf(((ej2) lj1Var3.e).x()));
                                        cl9Var.K(iB, iL, obj2);
                                        lj1Var2 = lj1Var3;
                                    } catch (k87 unused6) {
                                        lj1Var2 = lj1Var3;
                                        cpiVar.getClass();
                                        if (zoiVarA == null) {
                                            zoiVarA = cpi.a(obj2);
                                        }
                                        if (!cpi.b(0, lj1Var2, zoiVarA)) {
                                            while (i3 < i4) {
                                                cl9Var.m(iArr[i3], obj2, zoiVarA);
                                            }
                                            if (zoiVarA == null) {
                                                return;
                                            }
                                            ((pv5) obj2).unknownFields = zoiVarA;
                                        }
                                    }
                                    cl9Var = cl9Var;
                                    lj1Var3 = lj1Var2;
                                    i5 = i;
                                    g25Var2 = g25Var;
                                } catch (Throwable th3) {
                                    th = th3;
                                    cl9Var = cl9Var;
                                    while (i2 < i4) {
                                        cl9Var.m(iArr[i2], obj2, zoiVarA);
                                    }
                                    if (zoiVarA != null) {
                                        cpiVar.getClass();
                                        ((pv5) obj2).unknownFields = zoiVarA;
                                    }
                                    throw th;
                                }
                                break;
                            case 68:
                                n2 n2Var4 = (n2) cl9Var.y(iB, iL, obj2);
                                qod qodVarP4 = cl9Var.p(iL);
                                lj1Var3.w(3);
                                lj1Var3.c(n2Var4, qodVarP4, g25Var2);
                                cl9Var.N(iB, iL, obj2, n2Var4);
                                i = i5;
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                            default:
                                if (zoiVarA == null) {
                                    cpiVar.getClass();
                                    zoiVarA = cpi.a(obj2);
                                }
                                cpiVar.getClass();
                                if (!cpi.b(0, lj1Var3, zoiVarA)) {
                                    while (i5 < i4) {
                                        cl9Var.m(iArr[i5], obj2, zoiVarA);
                                        i5++;
                                    }
                                    if (zoiVarA == null) {
                                        return;
                                    }
                                }
                                i = i5;
                                lj1Var2 = lj1Var3;
                                cl9Var = cl9Var;
                                lj1Var3 = lj1Var2;
                                i5 = i;
                                g25Var2 = g25Var;
                                break;
                        }
                    } catch (k87 unused7) {
                        i = i5;
                    }
                } else if (iB == Integer.MAX_VALUE) {
                    while (i5 < i4) {
                        cl9Var.m(iArr[i5], obj2, zoiVarA);
                        i5++;
                    }
                    if (zoiVarA == null) {
                        return;
                    } else {
                        cpiVar.getClass();
                    }
                } else {
                    cpiVar.getClass();
                    if (zoiVarA == null) {
                        zoiVarA = cpi.a(obj2);
                    }
                    if (!cpi.b(0, lj1Var3, zoiVarA)) {
                        while (i5 < i4) {
                            cl9Var.m(iArr[i5], obj2, zoiVarA);
                            i5++;
                        }
                        if (zoiVarA == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                cl9Var = cl9Var;
                i = i5;
            }
        }
        ((pv5) obj2).unknownFields = zoiVarA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qod
    public final void g(Object obj, ztk ztkVar) {
        char c;
        int i;
        cl9 cl9Var = this;
        ztkVar.getClass();
        mj2 mj2Var = (mj2) ztkVar.t;
        int[] iArr = cl9Var.a;
        int length = iArr.length;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iP = cl9Var.P(i4);
            int i5 = iArr[i4];
            int iO = O(iP);
            Unsafe unsafe = o;
            if (iO <= 17) {
                int i6 = iArr[i4 + 2];
                c = 1;
                int i7 = i6 & 1048575;
                if (i7 != i2) {
                    i3 = i7 == 1048575 ? 0 : unsafe.getInt(obj, i7);
                    i2 = i7;
                }
                i = 1 << (i6 >>> 20);
            } else {
                c = 1;
                i = 0;
            }
            long j = iP & 1048575;
            switch (iO) {
                case 0:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.m(i5, Double.doubleToRawLongBits(dqi.c.e(j, obj)));
                        continue;
                    }
                    break;
                case 1:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.k(i5, Float.floatToRawIntBits(dqi.c.f(j, obj)));
                    }
                    break;
                case 2:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.w(i5, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.w(i5, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.o(i5, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.m(i5, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.k(i5, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.i(i5, dqi.c.c(j, obj));
                    }
                    break;
                case 8:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            mj2Var.s(i5, (String) object);
                        } else {
                            mj2Var.j(i5, (yt1) object);
                        }
                    }
                    break;
                case 9:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.r(i5, (n2) unsafe.getObject(obj, j), cl9Var.p(i4));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.j(i5, (yt1) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.u(i5, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.o(i5, unsafe.getInt(obj, j));
                    }
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.k(i5, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        mj2Var.m(i5, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        int i8 = unsafe.getInt(obj, j);
                        mj2Var.u(i5, (i8 << 1) ^ (i8 >> 31));
                    }
                    break;
                case 16:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        mj2Var.w(i5, (j2 << 1) ^ (j2 >> 63));
                    }
                    break;
                case 17:
                    if (cl9Var.r(obj, i4, i2, i3, i)) {
                        ztkVar.I(i5, unsafe.getObject(obj, j), cl9Var.p(i4));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    yod.n(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 19:
                    yod.r(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 20:
                    yod.t(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 21:
                    yod.z(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 22:
                    yod.s(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 23:
                    yod.q(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 24:
                    yod.p(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 25:
                    yod.m(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 26:
                    int i9 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = yod.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            mj2Var.s(i9, (String) list.get(i10));
                        }
                    }
                    break;
                case 27:
                    int i11 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    qod qodVarP = cl9Var.p(i4);
                    Class cls2 = yod.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i12 = 0; i12 < list2.size(); i12++) {
                            mj2Var.r(i11, (n2) list2.get(i12), qodVarP);
                        }
                    }
                    break;
                case 28:
                    int i13 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = yod.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            mj2Var.j(i13, (yt1) list3.get(i14));
                        }
                    }
                    break;
                case 29:
                    yod.y(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 30:
                    yod.o(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 31:
                    yod.u(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 32:
                    yod.v(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 33:
                    yod.w(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 34:
                    yod.x(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, false);
                    continue;
                    break;
                case 35:
                    yod.n(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 36:
                    yod.r(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 37:
                    yod.t(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 38:
                    yod.z(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 39:
                    yod.s(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 40:
                    yod.q(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 41:
                    yod.p(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 42:
                    yod.m(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 43:
                    yod.y(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 44:
                    yod.o(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 45:
                    yod.u(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 46:
                    yod.v(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 47:
                    yod.w(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 48:
                    yod.x(iArr[i4], (List) unsafe.getObject(obj, j), ztkVar, c);
                    continue;
                    break;
                case 49:
                    int i15 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    qod qodVarP2 = cl9Var.p(i4);
                    Class cls4 = yod.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i16 = 0; i16 < list4.size(); i16++) {
                            ztkVar.I(i15, list4.get(i16), qodVarP2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object objO = cl9Var.o(i4);
                        cl9Var.m.getClass();
                        lra.z(objO);
                        throw null;
                    }
                    continue;
                    break;
                    break;
                case 51:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.m(i5, Double.doubleToRawLongBits(((Double) dqi.j(j, obj)).doubleValue()));
                    } else {
                        continue;
                    }
                    break;
                case 52:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.k(i5, Float.floatToRawIntBits(((Float) dqi.j(j, obj)).floatValue()));
                    } else {
                        continue;
                    }
                    break;
                case 53:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.w(i5, C(j, obj));
                    } else {
                        continue;
                    }
                    break;
                case 54:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.w(i5, C(j, obj));
                    } else {
                        continue;
                    }
                    break;
                case 55:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.o(i5, B(j, obj));
                    } else {
                        continue;
                    }
                    break;
                case 56:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.m(i5, C(j, obj));
                    } else {
                        continue;
                    }
                    break;
                case 57:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.k(i5, B(j, obj));
                    } else {
                        continue;
                    }
                    break;
                case 58:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.i(i5, ((Boolean) dqi.j(j, obj)).booleanValue());
                    } else {
                        continue;
                    }
                    break;
                case 59:
                    if (cl9Var.t(i5, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            mj2Var.s(i5, (String) object2);
                        } else {
                            mj2Var.j(i5, (yt1) object2);
                        }
                    } else {
                        continue;
                    }
                    break;
                case 60:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.r(i5, (n2) unsafe.getObject(obj, j), cl9Var.p(i4));
                    } else {
                        continue;
                    }
                    break;
                case 61:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.j(i5, (yt1) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    break;
                case 62:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.u(i5, B(j, obj));
                    } else {
                        continue;
                    }
                    break;
                case 63:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.o(i5, B(j, obj));
                    } else {
                        continue;
                    }
                    break;
                case 64:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.k(i5, B(j, obj));
                    } else {
                        continue;
                    }
                    break;
                case 65:
                    if (cl9Var.t(i5, i4, obj)) {
                        mj2Var.m(i5, C(j, obj));
                    } else {
                        continue;
                    }
                    break;
                case 66:
                    if (cl9Var.t(i5, i4, obj)) {
                        int iB = B(j, obj);
                        mj2Var.u(i5, (iB << 1) ^ (iB >> 31));
                    } else {
                        continue;
                    }
                    break;
                case 67:
                    if (cl9Var.t(i5, i4, obj)) {
                        long jC = C(j, obj);
                        mj2Var.w(i5, (jC << c) ^ (jC >> 63));
                    } else {
                        continue;
                    }
                    break;
                case 68:
                    if (cl9Var.t(i5, i4, obj)) {
                        ztkVar.I(i5, unsafe.getObject(obj, j), cl9Var.p(i4));
                    } else {
                        continue;
                    }
                    break;
                default:
                    continue;
                    break;
            }
            cl9Var = this;
        }
        cl9Var.l.getClass();
        ((pv5) obj).unknownFields.e(ztkVar);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01ef A[PHI: r3
      0x01ef: PHI (r3v30 int) = (r3v10 int), (r3v33 int) binds: [B:82:0x01ed, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.qod
    public final int h(pv5 pv5Var) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iP = P(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iP;
            int i6 = 1237;
            int iHashCode = 37;
            switch (O(iP)) {
                case 0:
                    i = i3 * 53;
                    iB = k67.b(Double.doubleToLongBits(dqi.c.e(j, pv5Var)));
                    i3 = iB + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(dqi.c.f(j, pv5Var));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = k67.b(dqi.i(j, pv5Var));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = k67.b(dqi.i(j, pv5Var));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = dqi.h(j, pv5Var);
                    i3 = iB + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iB = k67.b(dqi.i(j, pv5Var));
                    i3 = iB + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iB = dqi.h(j, pv5Var);
                    i3 = iB + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zC = dqi.c.c(j, pv5Var);
                    Charset charset = k67.a;
                    if (zC) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iB = ((String) dqi.j(j, pv5Var)).hashCode();
                    i3 = iB + i;
                    break;
                case 9:
                    Object objJ = dqi.j(j, pv5Var);
                    if (objJ != null) {
                        iHashCode = objJ.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iB = dqi.j(j, pv5Var).hashCode();
                    i3 = iB + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iB = dqi.h(j, pv5Var);
                    i3 = iB + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iB = dqi.h(j, pv5Var);
                    i3 = iB + i;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    i = i3 * 53;
                    iB = dqi.h(j, pv5Var);
                    i3 = iB + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iB = k67.b(dqi.i(j, pv5Var));
                    i3 = iB + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iB = dqi.h(j, pv5Var);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = k67.b(dqi.i(j, pv5Var));
                    i3 = iB + i;
                    break;
                case 17:
                    Object objJ2 = dqi.j(j, pv5Var);
                    if (objJ2 != null) {
                        iHashCode = objJ2.hashCode();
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
                    i = i3 * 53;
                    iB = dqi.j(j, pv5Var).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = dqi.j(j, pv5Var).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = k67.b(Double.doubleToLongBits(((Double) dqi.j(j, pv5Var)).doubleValue()));
                        i3 = iB + i;
                    }
                    break;
                case 52:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) dqi.j(j, pv5Var)).floatValue());
                        i3 = iB + i;
                    }
                    break;
                case 53:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = k67.b(C(j, pv5Var));
                        i3 = iB + i;
                    }
                    break;
                case 54:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = k67.b(C(j, pv5Var));
                        i3 = iB + i;
                    }
                    break;
                case 55:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = B(j, pv5Var);
                        i3 = iB + i;
                    }
                    break;
                case 56:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = k67.b(C(j, pv5Var));
                        i3 = iB + i;
                    }
                    break;
                case 57:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = B(j, pv5Var);
                        i3 = iB + i;
                    }
                    break;
                case 58:
                    if (t(i5, i4, pv5Var)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) dqi.j(j, pv5Var)).booleanValue();
                        Charset charset2 = k67.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = ((String) dqi.j(j, pv5Var)).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 60:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = dqi.j(j, pv5Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 61:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = dqi.j(j, pv5Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 62:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = B(j, pv5Var);
                        i3 = iB + i;
                    }
                    break;
                case 63:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = B(j, pv5Var);
                        i3 = iB + i;
                    }
                    break;
                case 64:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = B(j, pv5Var);
                        i3 = iB + i;
                    }
                    break;
                case 65:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = k67.b(C(j, pv5Var));
                        i3 = iB + i;
                    }
                    break;
                case 66:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = B(j, pv5Var);
                        i3 = iB + i;
                    }
                    break;
                case 67:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = k67.b(C(j, pv5Var));
                        i3 = iB + i;
                    }
                    break;
                case 68:
                    if (t(i5, i4, pv5Var)) {
                        i = i3 * 53;
                        iB = dqi.j(j, pv5Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
            }
        }
        this.l.getClass();
        return pv5Var.unknownFields.hashCode() + (i3 * 53);
    }

    @Override // defpackage.qod
    public final void i(Object obj, byte[] bArr, int i, int i2, ie0 ie0Var) {
        D(obj, bArr, i, i2, 0, ie0Var);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c7  */
    @Override // defpackage.qod
    public final boolean j(pv5 pv5Var, pv5 pv5Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int iP = P(i);
                long j = iP & 1048575;
                switch (O(iP)) {
                    case 0:
                        if (!k(pv5Var, pv5Var2, i)) {
                            zL = false;
                        } else {
                            s03 s03Var = dqi.c;
                            if (Double.doubleToLongBits(s03Var.e(j, pv5Var)) != Double.doubleToLongBits(s03Var.e(j, pv5Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!k(pv5Var, pv5Var2, i)) {
                            zL = false;
                        } else {
                            s03 s03Var2 = dqi.c;
                            if (Float.floatToIntBits(s03Var2.f(j, pv5Var)) != Float.floatToIntBits(s03Var2.f(j, pv5Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!k(pv5Var, pv5Var2, i) || dqi.i(j, pv5Var) != dqi.i(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case 3:
                        if (!k(pv5Var, pv5Var2, i) || dqi.i(j, pv5Var) != dqi.i(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case 4:
                        if (!k(pv5Var, pv5Var2, i) || dqi.h(j, pv5Var) != dqi.h(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case 5:
                        if (!k(pv5Var, pv5Var2, i) || dqi.i(j, pv5Var) != dqi.i(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case 6:
                        if (!k(pv5Var, pv5Var2, i) || dqi.h(j, pv5Var) != dqi.h(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case 7:
                        if (!k(pv5Var, pv5Var2, i)) {
                            zL = false;
                        } else {
                            s03 s03Var3 = dqi.c;
                            if (s03Var3.c(j, pv5Var) != s03Var3.c(j, pv5Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!k(pv5Var, pv5Var2, i) || !yod.l(dqi.j(j, pv5Var), dqi.j(j, pv5Var2))) {
                            zL = false;
                        }
                        break;
                    case 9:
                        if (!k(pv5Var, pv5Var2, i) || !yod.l(dqi.j(j, pv5Var), dqi.j(j, pv5Var2))) {
                            zL = false;
                        }
                        break;
                    case 10:
                        if (!k(pv5Var, pv5Var2, i) || !yod.l(dqi.j(j, pv5Var), dqi.j(j, pv5Var2))) {
                            zL = false;
                        }
                        break;
                    case 11:
                        if (!k(pv5Var, pv5Var2, i) || dqi.h(j, pv5Var) != dqi.h(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case 12:
                        if (!k(pv5Var, pv5Var2, i) || dqi.h(j, pv5Var) != dqi.h(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (!k(pv5Var, pv5Var2, i) || dqi.h(j, pv5Var) != dqi.h(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case 14:
                        if (!k(pv5Var, pv5Var2, i) || dqi.i(j, pv5Var) != dqi.i(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case 15:
                        if (!k(pv5Var, pv5Var2, i) || dqi.h(j, pv5Var) != dqi.h(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case 16:
                        if (!k(pv5Var, pv5Var2, i) || dqi.i(j, pv5Var) != dqi.i(j, pv5Var2)) {
                            zL = false;
                        }
                        break;
                    case 17:
                        if (!k(pv5Var, pv5Var2, i) || !yod.l(dqi.j(j, pv5Var), dqi.j(j, pv5Var2))) {
                            zL = false;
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
                        zL = yod.l(dqi.j(j, pv5Var), dqi.j(j, pv5Var2));
                        break;
                    case 50:
                        zL = yod.l(dqi.j(j, pv5Var), dqi.j(j, pv5Var2));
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
                        long j2 = iArr[i + 2] & 1048575;
                        if (dqi.h(j2, pv5Var) != dqi.h(j2, pv5Var2) || !yod.l(dqi.j(j, pv5Var), dqi.j(j, pv5Var2))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i += 3;
                }
            } else {
                this.l.getClass();
                if (pv5Var.unknownFields.equals(pv5Var2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean k(pv5 pv5Var, pv5 pv5Var2, int i) {
        return q(i, pv5Var) == q(i, pv5Var2);
    }

    public final void m(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (dqi.j(P(i) & 1048575, obj) == null) {
            return;
        }
        n(i);
    }

    public final void n(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        w46.o();
    }

    public final Object o(int i) {
        return this.b[(i / 3) << 1];
    }

    public final qod p(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        qod qodVar = (qod) objArr[i2];
        if (qodVar != null) {
            return qodVar;
        }
        qod qodVarA = ufc.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = qodVarA;
        return qodVarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f0 A[RETURN] */
    public final boolean q(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if ((dqi.h(j, obj) & (1 << (i2 >>> 20))) != 0) {
                return true;
            }
            return false;
        }
        int iP = P(i);
        long j2 = 1048575 & iP;
        switch (O(iP)) {
            case 0:
                if (Double.doubleToRawLongBits(dqi.c.e(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(dqi.c.f(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (dqi.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (dqi.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (dqi.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (dqi.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (dqi.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return dqi.c.c(j2, obj);
            case 8:
                Object objJ = dqi.j(j2, obj);
                if (objJ instanceof String) {
                    return !((String) objJ).isEmpty();
                }
                if (objJ instanceof yt1) {
                    return !yt1.t.equals(objJ);
                }
                vbd.q();
                return false;
            case 9:
                if (dqi.j(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !yt1.t.equals(dqi.j(j2, obj));
            case 11:
                if (dqi.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (dqi.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (dqi.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (dqi.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (dqi.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (dqi.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (dqi.j(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                vbd.q();
                return false;
        }
    }

    public final boolean r(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return q(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean t(int i, int i2, Object obj) {
        return dqi.h((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final void u(int i, Object obj, Object obj2) {
        long jP = P(i) & 1048575;
        Object objJ = dqi.j(jP, obj);
        lj8 lj8Var = this.m;
        if (objJ != null) {
            lj8Var.getClass();
            if (!((ij8) objJ).q) {
                Object objC = ij8.t.c();
                lj8.a(objC, objJ);
                dqi.q(obj, jP, objC);
                objJ = objC;
            }
        } else {
            lj8Var.getClass();
            objJ = ij8.t.c();
            dqi.q(obj, jP, objJ);
        }
        lj8Var.getClass();
        lra.z(obj2);
        throw null;
    }

    public final void v(int i, Object obj, Object obj2) {
        if (q(i, obj2)) {
            long jP = P(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jP);
            if (object == null) {
                w46.e(this.a[i], obj2);
                return;
            }
            qod qodVarP = p(i);
            if (!q(i, obj)) {
                if (s(object)) {
                    pv5 pv5VarD = qodVarP.d();
                    qodVarP.a(pv5VarD, object);
                    unsafe.putObject(obj, jP, pv5VarD);
                } else {
                    unsafe.putObject(obj, jP, object);
                }
                J(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jP);
            if (!s(object2)) {
                pv5 pv5VarD2 = qodVarP.d();
                qodVarP.a(pv5VarD2, object2);
                unsafe.putObject(obj, jP, pv5VarD2);
                object2 = pv5VarD2;
            }
            qodVarP.a(object2, object);
        }
    }

    public final void w(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (t(i2, i, obj2)) {
            long jP = P(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jP);
            if (object == null) {
                w46.e(iArr[i], obj2);
                return;
            }
            qod qodVarP = p(i);
            if (!t(i2, i, obj)) {
                if (s(object)) {
                    pv5 pv5VarD = qodVarP.d();
                    qodVarP.a(pv5VarD, object);
                    unsafe.putObject(obj, jP, pv5VarD);
                } else {
                    unsafe.putObject(obj, jP, object);
                }
                K(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jP);
            if (!s(object2)) {
                pv5 pv5VarD2 = qodVarP.d();
                qodVarP.a(pv5VarD2, object2);
                unsafe.putObject(obj, jP, pv5VarD2);
                object2 = pv5VarD2;
            }
            qodVarP.a(object2, object);
        }
    }

    public final Object x(int i, Object obj) {
        qod qodVarP = p(i);
        long jP = P(i) & 1048575;
        if (!q(i, obj)) {
            return qodVarP.d();
        }
        Object object = o.getObject(obj, jP);
        if (s(object)) {
            return object;
        }
        pv5 pv5VarD = qodVarP.d();
        if (object != null) {
            qodVarP.a(pv5VarD, object);
        }
        return pv5VarD;
    }

    public final Object y(int i, int i2, Object obj) {
        qod qodVarP = p(i2);
        if (!t(i, i2, obj)) {
            return qodVarP.d();
        }
        Object object = o.getObject(obj, P(i2) & 1048575);
        if (s(object)) {
            return object;
        }
        pv5 pv5VarD = qodVarP.d();
        if (object != null) {
            qodVarP.a(pv5VarD, object);
        }
        return pv5VarD;
    }
}
