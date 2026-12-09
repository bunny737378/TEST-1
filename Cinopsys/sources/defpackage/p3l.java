package defpackage;

import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class p3l {
    public static final p3l b = new p3l();
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    /* JADX WARN: Code duplicated, block: B:148:0x030c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0311  */
    /* JADX WARN: Code duplicated, block: B:153:0x032f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0332  */
    /* JADX WARN: Code duplicated, block: B:206:0x0455  */
    public final x3l a(Class cls) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int iCharAt2;
        int i5;
        int i6;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        int i14;
        char cCharAt2;
        int i15;
        char cCharAt3;
        int i16;
        char cCharAt4;
        int i17;
        char cCharAt5;
        int i18;
        char cCharAt6;
        int i19;
        char cCharAt7;
        x3l k3lVar;
        int i20;
        int i21;
        int i22;
        int i23;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i24;
        int i25;
        int i26;
        int i27;
        Field fieldD;
        int i28;
        char cCharAt8;
        int i29;
        int i30;
        int i31;
        int i32;
        Object obj;
        Field fieldD2;
        int i33;
        Object obj2;
        Field fieldD3;
        int i34;
        char cCharAt9;
        int i35;
        int i36;
        char cCharAt10;
        int i37;
        int i38;
        char cCharAt11;
        int i39;
        int i40;
        char cCharAt12;
        ConcurrentHashMap concurrentHashMap = this.a;
        Object obj3 = concurrentHashMap.get(cls);
        if (obj3 != null) {
            return (x3l) obj3;
        }
        iyk iykVar = bv3.c;
        dyk dykVar = z3l.a;
        if (!a1l.class.isAssignableFrom(cls)) {
            int i41 = gzk.a;
        }
        int i42 = gzk.a;
        if (!a1l.class.isAssignableFrom(cls)) {
            ds.i("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            v3l v3lVar = (v3l) a1l.m(cls.asSubclass(a1l.class)).j(3);
            int i43 = 0;
            if ((v3lVar.d & 2) == 2) {
                k3lVar = m3l.j(z3l.a, v3lVar.a);
            } else {
                dyk dykVar2 = z3l.a;
                iyk iykVar2 = v3lVar.a() + (-1) != 1 ? iykVar : null;
                Unsafe unsafe = k3l.j;
                if (unsafe == null) {
                    throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
                }
                if (!(v3lVar instanceof v3l)) {
                    w46.o();
                    return null;
                }
                String str = v3lVar.b;
                int length = str.length();
                if (str.charAt(0) >= 55296) {
                    int i44 = 1;
                    while (true) {
                        i = i44 + 1;
                        if (str.charAt(i44) < 55296) {
                            break;
                        }
                        i44 = i;
                    }
                } else {
                    i = 1;
                }
                int i45 = i + 1;
                int iCharAt3 = str.charAt(i);
                if (iCharAt3 >= 55296) {
                    int i46 = iCharAt3 & 8191;
                    int i47 = 13;
                    while (true) {
                        i40 = i45 + 1;
                        cCharAt12 = str.charAt(i45);
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i46 |= (cCharAt12 & 8191) << i47;
                        i47 += 13;
                        i45 = i40;
                    }
                    iCharAt3 = i46 | (cCharAt12 << i47);
                    i45 = i40;
                }
                if (iCharAt3 == 0) {
                    iArr = k3l.i;
                    i7 = i45;
                    i12 = 0;
                    i10 = 0;
                    i9 = 0;
                    iCharAt2 = 0;
                    iCharAt = 0;
                    i11 = 0;
                } else {
                    int i48 = i45 + 1;
                    int iCharAt4 = str.charAt(i45);
                    if (iCharAt4 >= 55296) {
                        int i49 = iCharAt4 & 8191;
                        int i50 = 13;
                        while (true) {
                            i19 = i48 + 1;
                            cCharAt7 = str.charAt(i48);
                            if (cCharAt7 < 55296) {
                                break;
                            }
                            i49 |= (cCharAt7 & 8191) << i50;
                            i50 += 13;
                            i48 = i19;
                        }
                        iCharAt4 = i49 | (cCharAt7 << i50);
                        i48 = i19;
                    }
                    int i51 = i48 + 1;
                    int iCharAt5 = str.charAt(i48);
                    if (iCharAt5 >= 55296) {
                        int i52 = iCharAt5 & 8191;
                        int i53 = 13;
                        while (true) {
                            i18 = i51 + 1;
                            cCharAt6 = str.charAt(i51);
                            if (cCharAt6 < 55296) {
                                break;
                            }
                            i52 |= (cCharAt6 & 8191) << i53;
                            i53 += 13;
                            i51 = i18;
                        }
                        iCharAt5 = i52 | (cCharAt6 << i53);
                        i51 = i18;
                    }
                    int i54 = i51 + 1;
                    iCharAt = str.charAt(i51);
                    if (iCharAt >= 55296) {
                        int i55 = iCharAt & 8191;
                        int i56 = i54;
                        int i57 = 13;
                        while (true) {
                            i17 = i56 + 1;
                            cCharAt5 = str.charAt(i56);
                            if (cCharAt5 < 55296) {
                                break;
                            }
                            i55 |= (cCharAt5 & 8191) << i57;
                            i57 += 13;
                            i56 = i17;
                        }
                        iCharAt = i55 | (cCharAt5 << i57);
                        i2 = i17;
                    } else {
                        i2 = i54;
                    }
                    int i58 = i2 + 1;
                    int iCharAt6 = str.charAt(i2);
                    if (iCharAt6 >= 55296) {
                        int i59 = iCharAt6 & 8191;
                        int i60 = i58;
                        int i61 = 13;
                        while (true) {
                            i16 = i60 + 1;
                            cCharAt4 = str.charAt(i60);
                            if (cCharAt4 < 55296) {
                                break;
                            }
                            i59 |= (cCharAt4 & 8191) << i61;
                            i61 += 13;
                            i60 = i16;
                        }
                        iCharAt6 = i59 | (cCharAt4 << i61);
                        i3 = i16;
                    } else {
                        i3 = i58;
                    }
                    int i62 = i3 + 1;
                    int iCharAt7 = str.charAt(i3);
                    if (iCharAt7 >= 55296) {
                        int i63 = iCharAt7 & 8191;
                        int i64 = i62;
                        int i65 = 13;
                        while (true) {
                            i15 = i64 + 1;
                            cCharAt3 = str.charAt(i64);
                            if (cCharAt3 < 55296) {
                                break;
                            }
                            i63 |= (cCharAt3 & 8191) << i65;
                            i65 += 13;
                            i64 = i15;
                        }
                        iCharAt7 = i63 | (cCharAt3 << i65);
                        i4 = i15;
                    } else {
                        i4 = i62;
                    }
                    int i66 = i4 + 1;
                    iCharAt2 = str.charAt(i4);
                    if (iCharAt2 >= 55296) {
                        int i67 = iCharAt2 & 8191;
                        int i68 = i66;
                        int i69 = 13;
                        while (true) {
                            i14 = i68 + 1;
                            cCharAt2 = str.charAt(i68);
                            if (cCharAt2 < 55296) {
                                break;
                            }
                            i67 |= (cCharAt2 & 8191) << i69;
                            i69 += 13;
                            i68 = i14;
                        }
                        iCharAt2 = i67 | (cCharAt2 << i69);
                        i5 = i14;
                    } else {
                        i5 = i66;
                    }
                    int i70 = i5 + 1;
                    if (str.charAt(i5) >= 55296) {
                        do {
                            i6 = i70;
                            i70 = i6 + 1;
                        } while (str.charAt(i6) >= 55296);
                    }
                    int i71 = i70;
                    i7 = i71 + 1;
                    int iCharAt8 = str.charAt(i71);
                    if (iCharAt8 >= 55296) {
                        int i72 = iCharAt8 & 8191;
                        int i73 = i7;
                        int i74 = 13;
                        while (true) {
                            i13 = i73 + 1;
                            cCharAt = str.charAt(i73);
                            i8 = iCharAt6;
                            if (cCharAt < 55296) {
                                break;
                            }
                            i72 |= (cCharAt & 8191) << i74;
                            i74 += 13;
                            i73 = i13;
                            iCharAt6 = i8;
                        }
                        iCharAt8 = i72 | (cCharAt << i74);
                        i7 = i13;
                    } else {
                        i8 = iCharAt6;
                    }
                    int i75 = (iCharAt4 << 1) + iCharAt5;
                    iArr = new int[iCharAt8 + iCharAt2 + iCharAt4];
                    i9 = iCharAt8;
                    i10 = i75;
                    i11 = iCharAt7;
                    i43 = iCharAt4;
                    i12 = i8;
                }
                Object[] objArr = v3lVar.c;
                Class<?> cls2 = v3lVar.a.getClass();
                int i76 = iCharAt2 + i9;
                int i77 = i12;
                int i78 = i43;
                int[] iArr2 = new int[i11 * 3];
                Object[] objArr2 = new Object[i11 << 1];
                int i79 = i7;
                int i80 = i9;
                int i81 = i76;
                int i82 = 0;
                int i83 = 0;
                while (i79 < length) {
                    int i84 = i79 + 1;
                    int iCharAt9 = str.charAt(i79);
                    int i85 = length;
                    if (iCharAt9 >= 55296) {
                        int i86 = iCharAt9 & 8191;
                        int i87 = i84;
                        int i88 = 13;
                        while (true) {
                            i38 = i87 + 1;
                            cCharAt11 = str.charAt(i87);
                            i39 = i86;
                            if (cCharAt11 < 55296) {
                                break;
                            }
                            i86 = i39 | ((cCharAt11 & 8191) << i88);
                            i88 += 13;
                            i87 = i38;
                        }
                        iCharAt9 = i39 | (cCharAt11 << i88);
                        i20 = i38;
                    } else {
                        i20 = i84;
                    }
                    int i89 = i20 + 1;
                    int iCharAt10 = str.charAt(i20);
                    int i90 = iCharAt9;
                    if (iCharAt10 >= 55296) {
                        int i91 = iCharAt10 & 8191;
                        int i92 = i89;
                        int i93 = 13;
                        while (true) {
                            i36 = i92 + 1;
                            cCharAt10 = str.charAt(i92);
                            i37 = i91;
                            if (cCharAt10 < 55296) {
                                break;
                            }
                            i91 = i37 | ((cCharAt10 & 8191) << i93);
                            i93 += 13;
                            i92 = i36;
                        }
                        iCharAt10 = i37 | (cCharAt10 << i93);
                        i21 = i36;
                    } else {
                        i21 = i89;
                    }
                    int[] iArr3 = iArr2;
                    if ((iCharAt10 & 1024) != 0) {
                        iArr[i82] = i83;
                        i82++;
                    }
                    int i94 = iCharAt10 & 255;
                    int i95 = i10;
                    int i96 = iCharAt10 & 2048;
                    if (i94 >= 51) {
                        int i97 = i21 + 1;
                        int iCharAt11 = str.charAt(i21);
                        if (iCharAt11 >= 55296) {
                            int i98 = iCharAt11 & 8191;
                            int i99 = i97;
                            int i100 = 13;
                            while (true) {
                                i34 = i99 + 1;
                                cCharAt9 = str.charAt(i99);
                                i35 = i98;
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i98 = i35 | ((cCharAt9 & 8191) << i100);
                                i100 += 13;
                                i99 = i34;
                            }
                            iCharAt11 = i35 | (cCharAt9 << i100);
                            i30 = i34;
                        } else {
                            i30 = i97;
                        }
                        int i101 = iCharAt11;
                        int i102 = i94 - 51;
                        i24 = i30;
                        if (i102 == 9 || i102 == 17) {
                            i31 = i95 + 1;
                            objArr2[((i83 / 3) << 1) + 1] = objArr[i95];
                        } else {
                            if (i102 == 12) {
                                if (v3lVar.a() == 1 || i96 != 0) {
                                    i31 = i95 + 1;
                                    objArr2[((i83 / 3) << 1) + 1] = objArr[i95];
                                } else {
                                    i96 = 0;
                                }
                            }
                            i32 = i101 << 1;
                            obj = objArr[i32];
                            if (obj instanceof Field) {
                                fieldD2 = (Field) obj;
                            } else {
                                fieldD2 = k3l.D(cls2, (String) obj);
                                objArr[i32] = fieldD2;
                                iArr[i81] = i83;
                                i81++;
                            }
                            i22 = i9;
                            int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldD2);
                            i33 = i32 + 1;
                            obj2 = objArr[i33];
                            if (obj2 instanceof Field) {
                                fieldD3 = (Field) obj2;
                            } else {
                                fieldD3 = k3l.D(cls2, (String) obj2);
                                objArr[i33] = fieldD3;
                            }
                            iArr = iArr;
                            i10 = i95;
                            i25 = i96;
                            i27 = 0;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldD3);
                            i26 = iObjectFieldOffset3;
                        }
                        i95 = i31;
                        i32 = i101 << 1;
                        obj = objArr[i32];
                        if (obj instanceof Field) {
                            fieldD2 = (Field) obj;
                        } else {
                            fieldD2 = k3l.D(cls2, (String) obj);
                            objArr[i32] = fieldD2;
                            iArr[i81] = i83;
                            i81++;
                        }
                        i22 = i9;
                        int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldD2);
                        i33 = i32 + 1;
                        obj2 = objArr[i33];
                        if (obj2 instanceof Field) {
                            fieldD3 = (Field) obj2;
                        } else {
                            fieldD3 = k3l.D(cls2, (String) obj2);
                            objArr[i33] = fieldD3;
                        }
                        iArr = iArr;
                        i10 = i95;
                        i25 = i96;
                        i27 = 0;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldD3);
                        i26 = iObjectFieldOffset4;
                    } else {
                        i22 = i9;
                        Field fieldD4 = k3l.D(cls2, (String) objArr[i95]);
                        int i103 = i95 + 1;
                        if (i94 == 9 || i94 == 17) {
                            iArr = iArr;
                            objArr2[((i83 / 3) << 1) + 1] = fieldD4.getType();
                        } else {
                            if (i94 == 27 || i94 == 49) {
                                i29 = i95 + 2;
                                objArr2[((i83 / 3) << 1) + 1] = objArr[i103];
                                i103 = i29;
                            } else if (i94 == 12 || i94 == 30 || i94 == 44) {
                                iArr = iArr;
                                if (v3lVar.a() == 1 || i96 != 0) {
                                    i29 = i95 + 2;
                                    objArr2[((i83 / 3) << 1) + 1] = objArr[i103];
                                    i103 = i29;
                                } else {
                                    i23 = 0;
                                }
                            } else if (i94 == 50) {
                                int i104 = i95 + 2;
                                i80++;
                                iArr[i80] = i83;
                                int i105 = (i83 / 3) << 1;
                                objArr2[i105] = objArr[i103];
                                if (i96 != 0) {
                                    objArr2[i105 + 1] = objArr[i104];
                                    i103 = i95 + 3;
                                    i23 = i96;
                                } else {
                                    i103 = i104;
                                    i23 = 0;
                                }
                                iArr = iArr;
                            } else {
                                iArr = iArr;
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD4);
                            iObjectFieldOffset2 = 1048575;
                            if ((iCharAt10 & 4096) != 0 || i94 > 17) {
                                i24 = i21;
                                i25 = i23;
                                i26 = iObjectFieldOffset;
                                i10 = i103;
                                i27 = 0;
                            } else {
                                int i106 = i21 + 1;
                                int iCharAt12 = str.charAt(i21);
                                if (iCharAt12 >= 55296) {
                                    int i107 = iCharAt12 & 8191;
                                    int i108 = 13;
                                    while (true) {
                                        i28 = i106 + 1;
                                        cCharAt8 = str.charAt(i106);
                                        if (cCharAt8 < 55296) {
                                            break;
                                        }
                                        i107 |= (cCharAt8 & 8191) << i108;
                                        i108 += 13;
                                        i106 = i28;
                                    }
                                    iCharAt12 = i107 | (cCharAt8 << i108);
                                    i106 = i28;
                                }
                                int i109 = (iCharAt12 / 32) + (i78 << 1);
                                Object obj4 = objArr[i109];
                                if (obj4 instanceof Field) {
                                    fieldD = (Field) obj4;
                                } else {
                                    fieldD = k3l.D(cls2, (String) obj4);
                                    objArr[i109] = fieldD;
                                }
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldD);
                                i27 = iCharAt12 % 32;
                                i25 = i23;
                                i26 = iObjectFieldOffset;
                                i24 = i106;
                                i10 = i103;
                            }
                        }
                        i23 = i96;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt10 & 4096) != 0) {
                            i24 = i21;
                            i25 = i23;
                            i26 = iObjectFieldOffset;
                            i10 = i103;
                            i27 = 0;
                        } else {
                            i24 = i21;
                            i25 = i23;
                            i26 = iObjectFieldOffset;
                            i10 = i103;
                            i27 = 0;
                        }
                    }
                    int i110 = i83 + 1;
                    iArr3[i83] = i90;
                    int i111 = i83 + 2;
                    iArr3[i110] = ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | (i25 != 0 ? Integer.MIN_VALUE : 0) | (i94 << 20) | i26;
                    i83 += 3;
                    iArr3[i111] = (i27 << 20) | iObjectFieldOffset2;
                    length = i85;
                    iArr2 = iArr3;
                    iArr = iArr;
                    str = str;
                    cls2 = cls2;
                    i79 = i24;
                    i9 = i22;
                }
                k3lVar = new k3l(iArr2, objArr2, iCharAt, i77, v3lVar.a, iArr, i9, i76, dykVar2, iykVar2);
            }
            x3l x3lVar = (x3l) concurrentHashMap.putIfAbsent(cls, k3lVar);
            return x3lVar != null ? x3lVar : k3lVar;
        } catch (Exception e) {
            fn2.h("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}
