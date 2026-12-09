package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ou implements wa9 {
    public static final ou b = new ou(0);
    public static final ou c = new ou(1);
    public static final ou d = new ou(2);
    public static final ou e = new ou(3);
    public static final ou f = new ou(4);
    public static final ou g = new ou(5);
    public static final ou h = new ou(6);
    public static final ou i = new ou(7);
    public static final ou j = new ou(8);
    public static final ou k = new ou(9);
    public final /* synthetic */ byte a;

    public /* synthetic */ ou(byte b2) {
        this.a = b2;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01df A[PHI: r4 r6
      0x01df: PHI (r4v49 int) = (r4v48 int), (r4v53 int), (r4v53 int) binds: [B:75:0x01d6, B:70:0x01b5, B:72:0x01bb] A[DONT_GENERATE, DONT_INLINE]
      0x01df: PHI (r6v24 int) = (r6v23 int), (r6v29 int), (r6v29 int) binds: [B:75:0x01d6, B:70:0x01b5, B:72:0x01bb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j2) {
        Object obj;
        Object obj2;
        int i2;
        int i3;
        int i4;
        int i5;
        int iN0;
        int iMax;
        int i6;
        int iF0;
        byte b2 = this.a;
        int i7 = 2;
        np4 np4Var = np4.q;
        switch (b2) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int iJ = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    lib libVarI = ((sa9) list.get(i9)).I(j2);
                    iJ = Math.max(iJ, libVarI.q);
                    i8 = Math.max(i8, libVarI.t);
                    arrayList.add(libVarI);
                }
                if (list.isEmpty()) {
                    iJ = g63.j(j2);
                    i8 = g63.i(j2);
                }
                return ab9Var.a0(iJ, i8, np4Var, new nu(arrayList, (byte) 0));
            case 1:
                int size2 = list.size();
                if (size2 == 0) {
                    return ab9Var.a0(0, 0, np4Var, tw.t);
                }
                if (size2 == 1) {
                    lib libVarI2 = ((sa9) list.get(0)).I(j2);
                    return ab9Var.a0(libVarI2.q, libVarI2.t, np4Var, new uw(libVarI2, (byte) 0));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                int iMax2 = 0;
                int iMax3 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    lib libVarI3 = ((sa9) list.get(i10)).I(j2);
                    iMax2 = Math.max(iMax2, libVarI3.q);
                    iMax3 = Math.max(iMax3, libVarI3.t);
                    arrayList2.add(libVarI3);
                }
                return ab9Var.a0(iMax2, iMax3, np4Var, new vw(arrayList2, (byte) 0));
            case 2:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size4 = list.size();
                for (int i11 = 0; i11 < size4; i11++) {
                    arrayList3.add(((sa9) list.get(i11)).I(j2));
                }
                return ab9Var.a0(g63.h(j2), g63.g(j2), np4Var, new nu(arrayList3, (byte) 1));
            case 3:
                int size5 = list.size();
                for (int i12 = 0; i12 < size5; i12++) {
                    sa9 sa9Var = (sa9) list.get(i12);
                    if (e77.i(f81.j(sa9Var), "badge")) {
                        lib libVarI4 = sa9Var.I(g63.a(j2, 0, 0, 0, 0, 11));
                        int size6 = list.size();
                        for (int i13 = 0; i13 < size6; i13++) {
                            sa9 sa9Var2 = (sa9) list.get(i13);
                            if (e77.i(f81.j(sa9Var2), "anchor")) {
                                lib libVarI5 = sa9Var2.I(j2);
                                yk6 yk6Var = ym.a;
                                int iF1 = libVarI5.f0(yk6Var);
                                yk6 yk6Var2 = ym.b;
                                return ab9Var.a0(libVarI5.q, libVarI5.t, jk8.S(new k3b(yk6Var, Integer.valueOf(iF1)), new k3b(yk6Var2, Integer.valueOf(libVarI5.f0(yk6Var2)))), new z(libVarI4, libVarI5, (byte) 22));
                            }
                        }
                        throw b3.f("Collection contains no element matching the predicate.");
                    }
                }
                throw b3.f("Collection contains no element matching the predicate.");
            case 4:
                list.getClass();
                sa9 sa9Var3 = (sa9) list.get(0);
                sa9 sa9Var4 = (sa9) list.get(1);
                int iU = sa9Var3.u(g63.g(j2));
                lib libVarI6 = sa9Var4.I(h63.j(-iU, 0, 2, j2));
                int i14 = libVarI6.q + iU;
                int i15 = libVarI6.t;
                return ab9Var.a0(i14, i15, np4Var, new hj1(sa9Var3.I(g63.a(j2, 0, iU, i15, i15, 1)), libVarI6, iU));
            case 5:
                return ab9Var.a0(g63.j(j2), g63.i(j2), np4Var, new et6((byte) 3));
            case 6:
                list.getClass();
                int iH = (g63.h(j2) - 80) / 5;
                int i16 = (iH * 3) / 2;
                int i17 = (i16 << 1) + 20;
                long jB = ual.B((iH << 1) + 20, i17);
                long jB2 = ual.B(iH, i16);
                ArrayList arrayList4 = new ArrayList(rl2.t0(list, 10));
                int i18 = 0;
                for (Object obj3 : list) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    int i20 = i16;
                    arrayList4.add(((sa9) obj3).I(i18 == 0 ? jB : jB2));
                    i18 = i19;
                    i16 = i20;
                }
                return ab9Var.a0(g63.h(j2), i17, np4Var, new mg7((byte) 0, iH, i16, arrayList4));
            case 7:
                list.getClass();
                sa9 sa9Var5 = (sa9) list.get(0);
                sa9 sa9Var6 = (sa9) list.get(1);
                sa9 sa9Var7 = (sa9) list.get(2);
                int iH2 = g63.h(j2);
                lib libVarI7 = sa9Var7.I(h63.b(0, 0, 0, 0, 15));
                int i21 = (iH2 - libVarI7.q) - 36;
                if (i21 < 0) {
                    i21 = 0;
                }
                lib libVarI8 = sa9Var5.I(h63.b(0, i21, 0, 0, 13));
                int i22 = ((iH2 - libVarI8.q) - libVarI7.q) - 36;
                if (i22 < 0) {
                    i22 = 0;
                }
                if (i22 < 0) {
                    l17.a("width(" + i22 + ") must be >= 0");
                }
                return ab9Var.a0(iH2, Math.max(libVarI8.t, libVarI7.t), np4Var, new if2((byte) 2, libVarI8.f0(ym.a), iH2, libVarI8, sa9Var6.I(h63.h(i22, i22, 0, Integer.MAX_VALUE)), libVarI7));
            case 8:
                ArrayList arrayList5 = new ArrayList(list.size());
                int size7 = list.size();
                int iMax4 = 0;
                int iMax5 = 0;
                for (int i23 = 0; i23 < size7; i23++) {
                    lib libVarI9 = ((sa9) list.get(i23)).I(j2);
                    iMax4 = Math.max(iMax4, libVarI9.q);
                    iMax5 = Math.max(iMax5, libVarI9.t);
                    arrayList5.add(libVarI9);
                }
                return ab9Var.a0(iMax4, iMax5, np4Var, new nu(arrayList5, (byte) 12));
            case 9:
                list.getClass();
                sa9 sa9Var8 = (sa9) ql2.k1(list);
                int iD = sa9Var8.D(g63.g(j2));
                lib libVarI10 = sa9Var8.I(g63.a(j2, iD, iD, 0, 0, 12));
                float fMin = Math.min(1.0f, g63.h(j2) / libVarI10.q);
                return ab9Var.a0((int) (libVarI10.q * fMin), (int) (libVarI10.t * fMin), np4Var, new za((Object) libVarI10, fMin, (Object) ab9Var, (byte) 9));
            case 10:
                int iMin = Math.min(g63.h(j2), ab9Var.N0(600.0f));
                int size8 = list.size();
                int i24 = 0;
                while (true) {
                    if (i24 < size8) {
                        obj = list.get(i24);
                        if (!e77.i(f81.j((sa9) obj), "action")) {
                            i24++;
                        }
                    } else {
                        obj = null;
                    }
                }
                sa9 sa9Var9 = (sa9) obj;
                lib libVarI11 = sa9Var9 != null ? sa9Var9.I(j2) : null;
                int size9 = list.size();
                int i25 = 0;
                while (true) {
                    if (i25 < size9) {
                        obj2 = list.get(i25);
                        if (!e77.i(f81.j((sa9) obj2), "dismissAction")) {
                            i25++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                sa9 sa9Var10 = (sa9) obj2;
                lib libVarI12 = sa9Var10 != null ? sa9Var10.I(j2) : null;
                if (libVarI11 != null) {
                    i3 = libVarI11.q;
                    i2 = libVarI11.t;
                } else {
                    i2 = 0;
                    i3 = 0;
                }
                if (libVarI12 != null) {
                    int i26 = libVarI12.q;
                    i4 = libVarI12.t;
                    i5 = i26;
                } else {
                    i4 = 0;
                    i5 = 0;
                }
                int iN1 = ((iMin - i3) - i5) - (i5 == 0 ? ab9Var.N0(8.0f) : 0);
                int iJ2 = g63.j(j2);
                if (iN1 < iJ2) {
                    iN1 = iJ2;
                }
                int size10 = list.size();
                int i27 = 0;
                while (i27 < size10) {
                    sa9 sa9Var11 = (sa9) list.get(i27);
                    int i28 = size10;
                    int i29 = i4;
                    if (e77.i(f81.j(sa9Var11), "text")) {
                        final lib libVarI13 = sa9Var11.I(g63.a(j2, 0, iN1, 0, 0, 9));
                        yk6 yk6Var3 = ym.a;
                        int iF2 = libVarI13.f0(yk6Var3);
                        int iF3 = libVarI13.f0(ym.b);
                        final int i30 = iMin - i5;
                        final int i31 = i30 - i3;
                        if (iF2 == iF3 || !(iF2 != Integer.MIN_VALUE && iF3 != Integer.MIN_VALUE)) {
                            iMax = Math.max(ab9Var.N0(48.0f), Math.max(i2, i29));
                            iN0 = (iMax - libVarI13.t) / 2;
                            if (libVarI11 == null || (iF0 = libVarI11.f0(yk6Var3)) == Integer.MIN_VALUE) {
                                i6 = 0;
                            } else {
                                i6 = (iF2 + iN0) - iF0;
                            }
                        } else {
                            iN0 = ab9Var.N0(30.0f) - iF2;
                            iMax = Math.max(ab9Var.N0(68.0f), libVarI13.t + iN0);
                            if (libVarI11 != null) {
                                i6 = (iMax - libVarI11.t) / 2;
                            } else {
                                i6 = 0;
                            }
                        }
                        final int i32 = i6;
                        final int i33 = iN0;
                        final int i34 = libVarI12 != null ? (iMax - libVarI12.t) / 2 : 0;
                        final lib libVar = libVarI11;
                        final lib libVar2 = libVarI12;
                        return ab9Var.a0(iMin, iMax, np4Var, new gt5() { // from class: gyf
                            @Override // defpackage.gt5
                            public final Object j(Object obj4) {
                                kib kibVar = (kib) obj4;
                                kib.m(kibVar, libVarI13, 0, i33);
                                lib libVar3 = libVar;
                                if (libVar3 != null) {
                                    kib.m(kibVar, libVar3, i31, i32);
                                }
                                lib libVar4 = libVar2;
                                if (libVar4 != null) {
                                    kib.m(kibVar, libVar4, i30, i34);
                                }
                                return woi.a;
                            }
                        });
                    }
                    i4 = i29;
                    i27++;
                    size10 = i28;
                }
                throw b3.f("Collection contains no element matching the predicate.");
            case 11:
                z2a z2aVar = oah.a;
                int iN2 = ab9Var.N0(4.0f);
                ab9Var.N0(16.0f);
                ArrayList arrayList6 = new ArrayList(list.size());
                int size11 = list.size();
                int i35 = 0;
                while (i35 < size11) {
                    sa9 sa9Var12 = (sa9) list.get(i35);
                    int iH3 = (g63.h(j2) - iN2) / i7;
                    arrayList6.add(sa9Var12.I(g63.a(j2, 0, iH3 < 0 ? 0 : iH3, 0, 0, 8)));
                    i35++;
                    i7 = i7;
                }
                return ab9Var.a0(g63.h(j2), g63.g(j2), np4Var, new bg(arrayList6, iN2, (byte) 1));
            default:
                z2a z2aVar2 = oah.a;
                int iN3 = ab9Var.N0(4.0f);
                ab9Var.N0(8.0f);
                ArrayList arrayList7 = new ArrayList(list.size());
                int size12 = list.size();
                for (int i36 = 0; i36 < size12; i36++) {
                    sa9 sa9Var13 = (sa9) list.get(i36);
                    int iG = (g63.g(j2) - iN3) / 2;
                    arrayList7.add(sa9Var13.I(g63.a(j2, 0, 0, 0, iG < 0 ? 0 : iG, 2)));
                }
                return ab9Var.a0(g63.h(j2), g63.g(j2), np4Var, new bg(arrayList7, iN3, (byte) 2));
        }
    }
}
