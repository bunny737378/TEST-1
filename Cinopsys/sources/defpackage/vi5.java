package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vi5 implements j1a, rhd {
    public final de0 a;
    public final ge0 b;
    public final float c;
    public final gh3 d;
    public final float e;
    public final int f;
    public final ti5 g;

    public vi5(de0 de0Var, ge0 ge0Var, float f, gh3 gh3Var, float f2, int i, ti5 ti5Var) {
        this.a = de0Var;
        this.b = ge0Var;
        this.c = f;
        this.d = gh3Var;
        this.e = f2;
        this.f = i;
        this.g = ti5Var;
    }

    public static int k(List list, int i, int i2, int i3, int i4, ti5 ti5Var) {
        int iE0;
        int iU;
        int iU2;
        long jA = k47.a(0, 0);
        if (!list.isEmpty()) {
            int i5 = Integer.MAX_VALUE;
            oi5 oi5Var = new oi5(i4, ti5Var, h63.a(0, i, 0, Integer.MAX_VALUE), i2, i3);
            sa9 sa9Var = (sa9) ql2.N0(0, list);
            if (sa9Var != null) {
                iE0 = sa9Var.e0(i);
                iU = sa9Var.u(iE0);
            } else {
                iE0 = 0;
                iU = 0;
            }
            int i6 = 0;
            if (oi5Var.b(list.size() > 1, 0, k47.a(i, Integer.MAX_VALUE), sa9Var == null ? null : new k47(k47.a(iU, iE0)), 0, 0, 0, false, false).b) {
                ti5Var.getClass();
                jA = jA;
            } else {
                int size = list.size();
                int i7 = i;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i10 < size) {
                    int i13 = i7 - iU;
                    i10++;
                    int iMax = Math.max(i9, iE0);
                    sa9 sa9Var2 = (sa9) ql2.N0(i10, list);
                    if (sa9Var2 != null) {
                        iE0 = sa9Var2.e0(i);
                        iU2 = sa9Var2.u(iE0) + i2;
                    } else {
                        iE0 = 0;
                        iU2 = 0;
                    }
                    int i14 = i10 - i12;
                    int i15 = i8;
                    int i16 = iU2;
                    ni5 ni5VarB = oi5Var.b(i10 + 2 < list.size(), i14, k47.a(i13, i5), sa9Var2 == null ? null : new k47(k47.a(iU2, iE0)), i15, i6, iMax, false, false);
                    if (ni5VarB.a) {
                        int i17 = iMax + i3 + i6;
                        oi5Var.a(ni5VarB, sa9Var2 != null, i15, i17, i13, i14);
                        int i18 = i16 - i2;
                        i8 = i15 + 1;
                        if (ni5VarB.b) {
                            i11 = i10;
                            i6 = i17;
                            break;
                        }
                        i7 = i;
                        i12 = i10;
                        iU = i18;
                        i6 = i17;
                        i9 = 0;
                    } else {
                        iU = i16;
                        i7 = i13;
                        i8 = i15;
                        i9 = iMax;
                    }
                    i11 = i10;
                    i5 = Integer.MAX_VALUE;
                }
                jA = k47.a(i6 - i3, i11);
            }
        }
        return (int) (jA >> 32);
    }

    @Override // defpackage.j1a
    public final int a(w67 w67Var, List list, int i) {
        List list2 = (List) ql2.N0(1, list);
        sa9 sa9Var = list2 != null ? (sa9) ql2.M0(list2) : null;
        List list3 = (List) ql2.N0(2, list);
        this.g.a(sa9Var, list3 != null ? (sa9) ql2.M0(list3) : null, h63.b(0, 0, 0, i, 7));
        List list4 = (List) ql2.M0(list);
        if (list4 == null) {
            list4 = mp4.q;
        }
        int iN0 = w67Var.N0(this.c);
        int size = list4.size();
        int i2 = 0;
        int iMax = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < size) {
            int iD = ((sa9) list4.get(i2)).D(i) + iN0;
            int i5 = i2 + 1;
            if (i5 - i3 == this.f || i5 == list4.size()) {
                iMax = Math.max(iMax, (i4 + iD) - iN0);
                i3 = i2;
                i4 = 0;
            } else {
                i4 += iD;
            }
            i2 = i5;
        }
        return iMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.j1a
    public final xa9 b(ab9 ab9Var, List list, long j) {
        sa9 sa9Var;
        k47 k47Var;
        lib libVar;
        Integer num;
        Integer numValueOf;
        ni5 ni5Var;
        int i;
        sa9 sa9Var2;
        lib libVar2;
        k47 k47Var2;
        Integer num2;
        Integer numValueOf2;
        k47 k47Var3;
        ni5 ni5Var2;
        int i2;
        Integer numValueOf3;
        long jA;
        lib libVar3;
        long jA2;
        lib libVarI;
        int i3 = this.f;
        np4 np4Var = np4.q;
        if (i3 != 0 && !((ArrayList) list).isEmpty()) {
            int iG = g63.g(j);
            ti5 ti5Var = this.g;
            if (iG != 0) {
                List list2 = (List) ql2.K0(list);
                if (list2.isEmpty()) {
                    return ab9Var.a0(0, 0, np4Var, new fw4((byte) 19));
                }
                List list3 = (List) ql2.N0(1, list);
                sa9 sa9Var3 = list3 != null ? (sa9) ql2.M0(list3) : null;
                List list4 = (List) ql2.N0(2, list);
                sa9 sa9Var4 = list4 != null ? (sa9) ql2.M0(list4) : null;
                list2.size();
                ti5Var.getClass();
                qi7 qi7Var = qi7.q;
                long jM0 = xg7.M0(xg7.e0(10, xg7.c0(j, qi7Var)));
                if (sa9Var3 != null) {
                    if (leg.t0(leg.s0(sa9Var3)) == 0.0f) {
                        leg.s0(sa9Var3);
                        lib libVarI2 = sa9Var3.I(jM0);
                        new k47(k47.a(libVarI2.i0(), libVarI2.g0()));
                        libVarI2.i0();
                        libVarI2.g0();
                    } else {
                        sa9Var3.e0(sa9Var3.u(Integer.MAX_VALUE));
                    }
                }
                if (sa9Var4 != null) {
                    if (leg.t0(leg.s0(sa9Var4)) == 0.0f) {
                        leg.s0(sa9Var4);
                        lib libVarI3 = sa9Var4.I(jM0);
                        new k47(k47.a(libVarI3.i0(), libVarI3.g0()));
                        libVarI3.i0();
                        libVarI3.g0();
                    } else {
                        sa9Var4.e0(sa9Var4.u(Integer.MAX_VALUE));
                    }
                }
                Iterator it = list2.iterator();
                long jC0 = xg7.c0(j, qi7Var);
                h4a h4aVar = new h4a(0, new xa9[16]);
                int iH = g63.h(jC0);
                int iJ = g63.j(jC0);
                int iG2 = g63.g(jC0);
                a3a a3aVar = q47.a;
                a3a a3aVar2 = new a3a();
                ArrayList arrayList = new ArrayList();
                int iCeil = (int) Math.ceil(ab9Var.y0(this.c));
                int iCeil2 = (int) Math.ceil(ab9Var.y0(this.e));
                Iterator it2 = it;
                long jA3 = h63.a(0, iH, 0, iG2);
                long jM1 = xg7.M0(xg7.e0(14, jA3));
                if (it2.hasNext()) {
                    try {
                        sa9Var = (sa9) it2.next();
                    } catch (IndexOutOfBoundsException unused) {
                        sa9Var = null;
                    }
                } else {
                    sa9Var = null;
                }
                if (sa9Var != null) {
                    if (leg.t0(leg.s0(sa9Var)) == 0.0f) {
                        leg.s0(sa9Var);
                        libVarI = sa9Var.I(jM1);
                        jA2 = k47.a(libVarI.i0(), libVarI.g0());
                    } else {
                        int iU = sa9Var.u(Integer.MAX_VALUE);
                        jA2 = k47.a(iU, sa9Var.e0(iU));
                        libVarI = null;
                    }
                    k47Var = new k47(jA2);
                    libVar = libVarI;
                } else {
                    it2 = it2;
                    iJ = iJ;
                    k47Var = null;
                    libVar = null;
                }
                if (k47Var != null) {
                    long j2 = k47Var.a;
                    Integer numValueOf4 = Integer.valueOf((int) (j2 >> 32));
                    numValueOf = Integer.valueOf((int) (j2 & 4294967295L));
                    num = numValueOf4;
                } else {
                    num = null;
                    numValueOf = null;
                }
                int[] iArr = new int[16];
                int[] iArr2 = new int[16];
                sa9 sa9Var5 = sa9Var;
                b3a b3aVar = new b3a();
                int i4 = this.f;
                ti5 ti5Var2 = this.g;
                Integer num3 = numValueOf;
                ArrayList arrayList2 = arrayList;
                oi5 oi5Var = new oi5(i4, ti5Var2, jC0, iCeil, iCeil2);
                ni5 ni5VarB = oi5Var.b(it2.hasNext(), 0, k47.a(iH, iG2), k47Var, 0, 0, 0, false, false);
                if (ni5VarB.b) {
                    ni5Var = ni5VarB;
                    oi5Var.a(ni5Var, k47Var != null, -1, 0, iH, 0);
                } else {
                    ni5Var = ni5VarB;
                }
                int i5 = iG2;
                int i6 = iH;
                int i7 = iCeil;
                b3a b3aVar2 = b3aVar;
                ni5 ni5Var3 = ni5Var;
                int i8 = iJ;
                sa9 sa9Var6 = sa9Var5;
                int[] iArrCopyOf = iArr2;
                int[] iArrCopyOf2 = iArr;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                lib libVar4 = libVar;
                while (!ni5Var3.b && sa9Var6 != null) {
                    num.getClass();
                    int iIntValue = num.intValue();
                    num3.getClass();
                    int i17 = i11;
                    int i18 = i13 + iIntValue;
                    int iMax = Math.max(i9, num3.intValue());
                    int i19 = i6 - iIntValue;
                    int i20 = i10 + 1;
                    ti5Var2.getClass();
                    arrayList2.add(sa9Var6);
                    a3aVar2.j(i10, libVar4);
                    sa9Var6.O();
                    int i21 = i20 - i14;
                    if (it2.hasNext()) {
                        try {
                            sa9Var2 = (sa9) it2.next();
                        } catch (IndexOutOfBoundsException unused2) {
                            sa9Var2 = null;
                        }
                        sa9Var6 = sa9Var2;
                    } else {
                        sa9Var6 = null;
                    }
                    if (sa9Var6 != null) {
                        if (leg.t0(leg.s0(sa9Var6)) == 0.0f) {
                            leg.s0(sa9Var6);
                            lib libVarI4 = sa9Var6.I(jM1);
                            libVar3 = libVarI4;
                            jA = k47.a(libVarI4.i0(), libVar3.g0());
                        } else {
                            int iU2 = sa9Var6.u(Integer.MAX_VALUE);
                            jA = k47.a(iU2, sa9Var6.e0(iU2));
                            libVar3 = null;
                        }
                        k47Var2 = new k47(jA);
                        libVar2 = libVar3;
                    } else {
                        libVar2 = null;
                        k47Var2 = null;
                    }
                    lib libVar5 = libVar2;
                    if (k47Var2 != null) {
                        long j3 = k47Var2.a;
                        Integer numValueOf5 = Integer.valueOf(((int) (j3 >> 32)) + i7);
                        numValueOf2 = Integer.valueOf((int) (j3 & 4294967295L));
                        num2 = numValueOf5;
                    } else {
                        num2 = null;
                        numValueOf2 = null;
                    }
                    boolean zHasNext = it2.hasNext();
                    int i22 = i15;
                    long jA4 = k47.a(i19, i5);
                    if (k47Var2 == null) {
                        k47Var3 = null;
                    } else {
                        num2.getClass();
                        int iIntValue2 = num2.intValue();
                        numValueOf2.getClass();
                        k47Var3 = new k47(k47.a(iIntValue2, numValueOf2.intValue()));
                    }
                    ni5 ni5VarB2 = oi5Var.b(zHasNext, i21, jA4, k47Var3, i22, i16, iMax, false, false);
                    if (ni5VarB2.a) {
                        int iMin = Math.min(Math.max(i8, i18), iH);
                        int i23 = i16 + iMax;
                        ni5Var2 = ni5VarB2;
                        oi5 oi5Var2 = oi5Var;
                        oi5Var2.a(ni5Var2, k47Var2 != null, i22, i23, i19, i21);
                        oi5Var = oi5Var2;
                        int i24 = i17 + 1;
                        if (iArrCopyOf.length < i24) {
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i24, (iArrCopyOf.length * 3) / 2));
                        }
                        iArrCopyOf[i17] = iMax;
                        i11 = i17 + 1;
                        int i25 = (i5 - i23) - iCeil2;
                        int i26 = i12 + 1;
                        if (iArrCopyOf2.length < i26) {
                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, Math.max(i26, (iArrCopyOf2.length * 3) / 2));
                        }
                        iArrCopyOf2[i12] = i20;
                        i12++;
                        numValueOf3 = num2 != 0 ? Integer.valueOf(num2.intValue() - i7) : null;
                        i15 = i22 + 1;
                        i16 = i23 + iCeil2;
                        i8 = iMin;
                        i6 = iH;
                        i5 = i25;
                        i14 = i20;
                        i2 = 0;
                        iMax = 0;
                    } else {
                        ni5Var2 = ni5VarB2;
                        i2 = i18;
                        numValueOf3 = num2;
                        i11 = i17;
                        i6 = i19;
                        i15 = i22;
                    }
                    Integer num4 = numValueOf3;
                    libVar4 = libVar5;
                    num = num4;
                    i10 = i20;
                    num3 = numValueOf2;
                    ni5Var3 = ni5Var2;
                    i9 = iMax;
                    i13 = i2;
                    jM1 = jM1;
                }
                int i27 = i11;
                int size = arrayList2.size();
                lib[] libVarArr = new lib[size];
                for (int i28 = 0; i28 < size; i28++) {
                    libVarArr[i28] = a3aVar2.b(i28);
                }
                int[] iArr3 = new int[i12];
                int[] iArr4 = new int[i12];
                ab9 ab9Var2 = ab9Var;
                ri5 ri5Var = new ri5(ab9Var2);
                int[] iArr5 = iArrCopyOf2;
                int i29 = i8;
                int i30 = 0;
                int i31 = 0;
                int i32 = 0;
                while (i31 < i12) {
                    int i33 = iArr5[i31];
                    if (i31 < 0 || i31 >= (i27 = i27)) {
                        p7b.p0("Index must be between 0 and size");
                        throw null;
                    }
                    int iG3 = iArrCopyOf[i31];
                    b3a b3aVar3 = b3aVar2;
                    if (!b3aVar3.c(i31)) {
                        if (g63.g(jA3) == Integer.MAX_VALUE) {
                            iG3 = Integer.MAX_VALUE;
                        } else {
                            iG3 = g63.g(jA3) - i32;
                        }
                    }
                    b3aVar2 = b3aVar3;
                    ArrayList arrayList3 = arrayList2;
                    int i34 = i7;
                    xa9 xa9VarH0 = v7h.h0(this, i29, g63.i(jA3), g63.h(jA3), iG3, i34, ri5Var, arrayList3, libVarArr, i30, i33, iArr3, i31);
                    arrayList2 = arrayList3;
                    int iB = xa9VarH0.b();
                    int iA = xa9VarH0.a();
                    iArr4[i31] = iA;
                    i32 += iA;
                    int iMax2 = Math.max(i29, iB);
                    h4aVar.b(xa9VarH0);
                    i31++;
                    i30 = i33;
                    i7 = i34;
                    ab9Var2 = ab9Var2;
                    iArrCopyOf = iArrCopyOf;
                    i12 = i12;
                    iArr3 = iArr3;
                    i29 = iMax2;
                }
                ab9 ab9Var3 = ab9Var2;
                int i35 = i29;
                int[] iArr6 = iArr3;
                if (h4aVar.u == 0) {
                    i35 = 0;
                    i = 0;
                } else {
                    i = i32;
                }
                ge0 ge0Var = this.b;
                int iN0 = ((h4aVar.u - 1) * ab9Var3.N0(ge0Var.a())) + i;
                int i36 = g63.i(jC0);
                int iG4 = g63.g(jC0);
                if (iN0 < i36) {
                    iN0 = i36;
                }
                if (iN0 <= iG4) {
                    iG4 = iN0;
                }
                ge0Var.l(ab9Var3, iG4, iArr4, iArr6);
                int iJ2 = g63.j(jC0);
                int iH2 = g63.h(jC0);
                if (i35 < iJ2) {
                    i35 = iJ2;
                }
                if (i35 <= iH2) {
                    iH2 = i35;
                }
                return ab9Var3.a0(iH2, iG4, np4Var, new or4(h4aVar, (byte) 10));
            }
            ti5Var.getClass();
        }
        return ab9Var.a0(0, 0, np4Var, new fw4((byte) 18));
    }

    @Override // defpackage.j1a
    public final int c(w67 w67Var, List list, int i) {
        int[] iArr;
        int i2;
        int i3;
        int i4;
        long jA;
        int i5;
        int i6;
        int i7;
        this = this;
        List list2 = (List) ql2.N0(1, list);
        sa9 sa9Var = list2 != null ? (sa9) ql2.M0(list2) : null;
        List list3 = (List) ql2.N0(2, list);
        this.g.a(sa9Var, list3 != null ? (sa9) ql2.M0(list3) : null, h63.b(0, 0, 0, i, 7));
        List list4 = (List) ql2.M0(list);
        if (list4 == null) {
            list4 = mp4.q;
        }
        int iN0 = w67Var.N0(this.c);
        int iN1 = w67Var.N0(this.e);
        long jA2 = k47.a(0, 0);
        if (list4.isEmpty()) {
            return 0;
        }
        int size = list4.size();
        int[] iArr2 = new int[size];
        int size2 = list4.size();
        int[] iArr3 = new int[size2];
        int size3 = list4.size();
        for (int i8 = 0; i8 < size3; i8++) {
            sa9 sa9Var2 = (sa9) list4.get(i8);
            int iU = sa9Var2.u(i);
            iArr2[i8] = iU;
            iArr3[i8] = sa9Var2.e0(iU);
        }
        int size4 = list4.size();
        ti5 ti5Var = this.g;
        if (Integer.MAX_VALUE < size4) {
            ti5Var.getClass();
        }
        if (Integer.MAX_VALUE >= list4.size()) {
            ti5Var.getClass();
        }
        int iMin = Math.min(Integer.MAX_VALUE, list4.size());
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += iArr2[i10];
        }
        int size5 = ((list4.size() - 1) * iN0) + i9;
        if (size2 == 0) {
            w46.b();
            return 0;
        }
        int i11 = iArr3[0];
        int i12 = size2 - 1;
        int i13 = 0;
        if (1 <= i12) {
            int i14 = i11;
            int i15 = 1;
            while (true) {
                int i16 = iArr3[i15];
                if (i14 < i16) {
                    i14 = i16;
                }
                if (i15 == i12) {
                    break;
                }
                i15++;
            }
            i11 = i14;
        }
        if (size == 0) {
            w46.b();
            return 0;
        }
        int i17 = iArr2[0];
        int i18 = size - 1;
        if (1 <= i18) {
            int i19 = 1;
            while (true) {
                int i20 = iArr2[i19];
                if (i17 < i20) {
                    i17 = i20;
                }
                if (i19 == i18) {
                    break;
                }
                i19++;
            }
        }
        int i21 = size5;
        int i22 = i11;
        while (i17 <= i21 && i22 != i) {
            int i23 = (i17 + i21) / 2;
            if (list4.isEmpty()) {
                i4 = i21;
                list4 = list4;
                jA = jA2;
                iArr = iArr3;
            } else {
                int i24 = i13;
                iArr = iArr3;
                oi5 oi5Var = new oi5(this.f, ti5Var, h63.a(i24, i23, i24, Integer.MAX_VALUE), iN0, iN1);
                sa9 sa9Var3 = (sa9) ql2.N0(i24, list4);
                if (sa9Var3 != null) {
                    i2 = iArr[i24];
                    i3 = iArr2[i24];
                } else {
                    i2 = 0;
                    i3 = 0;
                }
                i4 = i21;
                int i25 = 0;
                int i26 = 0;
                if (oi5Var.b(list4.size() > 1, 0, k47.a(i23, Integer.MAX_VALUE), sa9Var3 == null ? null : new k47(k47.a(i3, i2)), 0, 0, 0, false, false).b) {
                    ti5Var.getClass();
                    list4 = list4;
                    jA = jA2;
                } else {
                    int size6 = list4.size();
                    int i27 = i23;
                    int i28 = i3;
                    int i29 = 0;
                    int i30 = 0;
                    int i31 = 0;
                    int i32 = i2;
                    int i33 = 0;
                    while (true) {
                        if (i31 >= size6) {
                            list4 = list4;
                            break;
                        }
                        int i34 = i27 - i28;
                        int i35 = size6;
                        int i36 = i31 + 1;
                        int iMax = Math.max(i29, i32);
                        sa9 sa9Var4 = (sa9) ql2.N0(i36, list4);
                        if (sa9Var4 != null) {
                            int i37 = iArr[i36];
                            int i38 = iArr2[i36] + iN0;
                            i5 = i37;
                            i6 = i38;
                        } else {
                            i5 = 0;
                            i6 = 0;
                        }
                        int i39 = i30;
                        int i40 = i36 - i39;
                        ni5 ni5VarB = oi5Var.b(i31 + 2 < list4.size(), i40, k47.a(i34, Integer.MAX_VALUE), sa9Var4 == null ? null : new k47(k47.a(i6, i5)), i25, i26, iMax, false, false);
                        if (ni5VarB.a) {
                            int i41 = iMax + iN1 + i26;
                            int i42 = i25;
                            oi5Var.a(ni5VarB, sa9Var4 != null, i42, i41, i34, i40);
                            int i43 = i6 - iN0;
                            i25 = i42 + 1;
                            if (ni5VarB.b) {
                                i26 = i41;
                                i33 = i36;
                                break;
                            }
                            i27 = i23;
                            i7 = i43;
                            i26 = i41;
                            i30 = i36;
                            i29 = 0;
                        } else {
                            i7 = i6;
                            i27 = i34;
                            i29 = iMax;
                            i30 = i39;
                        }
                        i28 = i7;
                        size6 = i35;
                        list4 = list4;
                        i31 = i36;
                        i33 = i31;
                        i32 = i5;
                    }
                    jA = k47.a(i26 - iN1, i33);
                }
            }
            int i44 = (int) (jA >> 32);
            int i45 = (int) (jA & 4294967295L);
            if (i44 > i || i45 < iMin) {
                i17 = i23 + 1;
                if (i17 > i4) {
                    return i17;
                }
                i21 = i4;
            } else {
                if (i44 >= i) {
                    return i23;
                }
                i21 = i23 - 1;
            }
            size5 = i23;
            iArr3 = iArr;
            i13 = 0;
            i22 = i44;
            list4 = list4;
        }
        return size5;
    }

    @Override // defpackage.j1a
    public final int d(w67 w67Var, List list, int i) {
        List list2 = (List) ql2.N0(1, list);
        sa9 sa9Var = list2 != null ? (sa9) ql2.M0(list2) : null;
        List list3 = (List) ql2.N0(2, list);
        this.g.a(sa9Var, list3 != null ? (sa9) ql2.M0(list3) : null, h63.b(0, i, 0, 0, 13));
        List list4 = (List) ql2.M0(list);
        if (list4 == null) {
            list4 = mp4.q;
        }
        return k(list4, i, w67Var.N0(this.c), w67Var.N0(this.e), this.f, this.g);
    }

    @Override // defpackage.j1a
    public final int e(w67 w67Var, List list, int i) {
        List list2 = (List) ql2.N0(1, list);
        sa9 sa9Var = list2 != null ? (sa9) ql2.M0(list2) : null;
        List list3 = (List) ql2.N0(2, list);
        this.g.a(sa9Var, list3 != null ? (sa9) ql2.M0(list3) : null, h63.b(0, i, 0, 0, 13));
        List list4 = (List) ql2.M0(list);
        if (list4 == null) {
            list4 = mp4.q;
        }
        return k(list4, i, w67Var.N0(this.c), w67Var.N0(this.e), this.f, this.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vi5)) {
            return false;
        }
        vi5 vi5Var = (vi5) obj;
        return this.a.equals(vi5Var.a) && this.b.equals(vi5Var.b) && cf4.c(this.c, vi5Var.c) && this.d.equals(vi5Var.d) && cf4.c(this.e, vi5Var.e) && this.f == vi5Var.f && e77.i(this.g, vi5Var.g);
    }

    @Override // defpackage.rhd
    public final void f(int i, int[] iArr, int[] iArr2, ab9 ab9Var) {
        this.a.e(ab9Var, i, iArr, ab9Var.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.rhd
    public final long g(int i, int i2, int i3, boolean z) {
        xhd xhdVar = uhd.a;
        return !z ? h63.a(i, i2, 0, i3) : ual.A(i, i2, 0, i3);
    }

    @Override // defpackage.rhd
    public final xa9 h(final lib[] libVarArr, ab9 ab9Var, final int i, final int[] iArr, int i2, final int i3, final int[] iArr2, final int i4, final int i5, final int i6) {
        final eh7 eh7Var = eh7.q;
        return ab9Var.a0(i2, i3, np4.q, new gt5() { // from class: ui5
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                sy1 sy1Var;
                kib kibVar = (kib) obj;
                int[] iArr3 = iArr2;
                int i7 = iArr3 != null ? iArr3[i4] : 0;
                int i8 = i5;
                for (int i9 = i8; i9 < i6; i9++) {
                    lib libVar = libVarArr[i9];
                    libVar.getClass();
                    Object objO = libVar.O();
                    shd shdVar = objO instanceof shd ? (shd) objO : null;
                    if (shdVar == null || (sy1Var = shdVar.c) == null) {
                        sy1Var = this.d;
                    }
                    kibVar.g(libVar, iArr[i9 - i8], sy1Var.t(i3, libVar.g0(), eh7Var, libVar, i) + i7, 0.0f);
                }
                return woi.a;
            }
        });
    }

    public final int hashCode() {
        return this.g.hashCode() + ((((Integer.hashCode(this.f) + fk2.b(this.e, (this.d.hashCode() + fk2.b(this.c, (this.b.hashCode() + ((this.a.hashCode() + 38161) * 31)) * 31, 31)) * 31, 31)) * 31) + Integer.MAX_VALUE) * 31);
    }

    @Override // defpackage.rhd
    public final int i(lib libVar) {
        return libVar.g0();
    }

    @Override // defpackage.rhd
    public final int j(lib libVar) {
        return libVar.i0();
    }

    public final String toString() {
        String strD = cf4.d(this.c);
        String strD2 = cf4.d(this.e);
        StringBuilder sb = new StringBuilder("FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=");
        sb.append(this.a);
        sb.append(", verticalArrangement=");
        sb.append(this.b);
        sb.append(", mainAxisSpacing=");
        sb.append(strD);
        sb.append(", crossAxisAlignment=");
        sb.append(this.d);
        sb.append(", crossAxisArrangementSpacing=");
        cg5.w(this.f, strD2, ", maxItemsInMainAxis=", ", maxLines=2147483647, overflow=", sb);
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
