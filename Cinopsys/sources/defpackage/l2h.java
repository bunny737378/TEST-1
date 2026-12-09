package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l2h implements wa9 {
    public final boolean a;
    public final z1h b;
    public final w1h c;
    public final w1h d;
    public final w1h e;
    public final s1b f;
    public final float g;

    public l2h(boolean z, z1h z1hVar, w1h w1hVar, w1h w1hVar2, w1h w1hVar3, s1b s1bVar, float f) {
        this.a = z;
        this.b = z1hVar;
        this.c = w1hVar;
        this.d = w1hVar2;
        this.e = w1hVar3;
        this.f = s1bVar;
        this.g = f;
    }

    public static int h(List list, int i, ut5 ut5Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (e77.i(wj7.B((sa9) obj7), "TextField")) {
                int iIntValue = ((Number) ut5Var.p(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (e77.i(wj7.B((sa9) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                sa9 sa9Var = (sa9) obj2;
                int iIntValue2 = sa9Var != null ? ((Number) ut5Var.p(sa9Var, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (e77.i(wj7.B((sa9) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                sa9 sa9Var2 = (sa9) obj3;
                int iIntValue3 = sa9Var2 != null ? ((Number) ut5Var.p(sa9Var2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (e77.i(wj7.B((sa9) obj4), "Prefix")) {
                        break;
                    }
                    i5++;
                }
                sa9 sa9Var3 = (sa9) obj4;
                int iIntValue4 = sa9Var3 != null ? ((Number) ut5Var.p(sa9Var3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (e77.i(wj7.B((sa9) obj5), "Suffix")) {
                        break;
                    }
                    i6++;
                }
                sa9 sa9Var4 = (sa9) obj5;
                int iIntValue5 = sa9Var4 != null ? ((Number) ut5Var.p(sa9Var4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (e77.i(wj7.B((sa9) obj6), "Leading")) {
                        break;
                    }
                    i7++;
                }
                sa9 sa9Var5 = (sa9) obj6;
                int iIntValue6 = sa9Var5 != null ? ((Number) ut5Var.p(sa9Var5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    Object obj8 = list.get(i8);
                    if (e77.i(wj7.B((sa9) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                sa9 sa9Var6 = (sa9) obj;
                int i9 = iIntValue4 + iIntValue5;
                return h63.g(Math.max(iIntValue + i9, Math.max((sa9Var6 != null ? ((Number) ut5Var.p(sa9Var6, Integer.valueOf(i))).intValue() : 0) + i9, iIntValue2)) + iIntValue6 + iIntValue3, h63.b(0, 0, 0, 0, 15));
            }
        }
        throw b3.f("Collection contains no element matching the predicate.");
    }

    public static final int i(l2h l2hVar, int i, int i2, lib libVar) {
        return l2hVar.a ? Math.round(((i - libVar.t) / 2.0f) * 1.0f) : i2;
    }

    @Override // defpackage.wa9
    public final int a(w67 w67Var, List list, int i) {
        return h(list, i, new r8g((byte) 12));
    }

    @Override // defpackage.wa9
    public final xa9 b(final ab9 ab9Var, List list, long j) {
        Object obj;
        int i;
        int i2;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i3;
        Object obj6;
        Object obj7;
        lib libVar;
        int i4;
        float f;
        int i5;
        int i6;
        float fB = this.c.b();
        s1b s1bVar = this.f;
        final int iN0 = ab9Var.N0(s1bVar.b);
        int iN1 = ab9Var.N0(s1bVar.d);
        long jA = g63.a(j, 0, 0, 0, 0, 10);
        int size = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i7);
            if (e77.i(f81.j((sa9) obj), "Leading")) {
                break;
            }
            i7++;
        }
        sa9 sa9Var = (sa9) obj;
        lib libVarI = sa9Var != null ? sa9Var.I(jA) : null;
        if (libVarI != null) {
            i = libVarI.q;
            i2 = libVarI.t;
        } else {
            i = 0;
            i2 = 0;
        }
        int iMax = Math.max(0, i2);
        int size2 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i8);
            if (e77.i(f81.j((sa9) obj2), "Trailing")) {
                break;
            }
            i8++;
        }
        sa9 sa9Var2 = (sa9) obj2;
        lib libVarI2 = sa9Var2 != null ? sa9Var2.I(h63.j(-i, 0, 2, jA)) : null;
        int i9 = i + (libVarI2 != null ? libVarI2.q : 0);
        int iMax2 = Math.max(iMax, libVarI2 != null ? libVarI2.t : 0);
        int size3 = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i10);
            if (e77.i(f81.j((sa9) obj3), "Prefix")) {
                break;
            }
            i10++;
        }
        sa9 sa9Var3 = (sa9) obj3;
        lib libVarI3 = sa9Var3 != null ? sa9Var3.I(h63.j(-i9, 0, 2, jA)) : null;
        int i11 = (libVarI3 != null ? libVarI3.q : 0) + i9;
        int iMax3 = Math.max(iMax2, libVarI3 != null ? libVarI3.t : 0);
        int size4 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i12);
            if (e77.i(f81.j((sa9) obj4), "Suffix")) {
                break;
            }
            i12++;
        }
        sa9 sa9Var4 = (sa9) obj4;
        lib libVarI4 = sa9Var4 != null ? sa9Var4.I(h63.j(-i11, 0, 2, jA)) : null;
        int i13 = i11 + (libVarI4 != null ? libVarI4.q : 0);
        int iMax4 = Math.max(iMax3, libVarI4 != null ? libVarI4.t : 0);
        int size5 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i14);
            int i15 = size5;
            if (e77.i(f81.j((sa9) obj5), "Label")) {
                break;
            }
            i14++;
            size5 = i15;
        }
        sa9 sa9Var5 = (sa9) obj5;
        final o1d o1dVar = new o1d();
        int i16 = -i13;
        o1dVar.q = sa9Var5 != null ? sa9Var5.I(h63.i(i16, -iN1, jA)) : null;
        int size6 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size6) {
                i3 = iN1;
                obj6 = null;
                break;
            }
            obj6 = list.get(i17);
            i3 = iN1;
            if (e77.i(f81.j((sa9) obj6), "Supporting")) {
                break;
            }
            i17++;
            iN1 = i3;
        }
        sa9 sa9Var6 = (sa9) obj6;
        int iE0 = sa9Var6 != null ? sa9Var6.e0(g63.j(j)) : 0;
        lib libVar2 = (lib) o1dVar.q;
        int i18 = iN0 + (libVar2 != null ? libVar2.t : 0);
        long jI = h63.i(i16, ((-i18) - i3) - iE0, g63.a(j, 0, 0, 0, 0, 11));
        int size7 = list.size();
        int i19 = 0;
        while (i19 < size7) {
            int i20 = i18;
            sa9 sa9Var7 = (sa9) list.get(i19);
            int i21 = size7;
            float f2 = fB;
            if (e77.i(f81.j(sa9Var7), "TextField")) {
                final lib libVarI5 = sa9Var7.I(jI);
                long jA2 = g63.a(jI, 0, 0, 0, 0, 14);
                int size8 = list.size();
                int i22 = 0;
                while (true) {
                    if (i22 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i22);
                    int i23 = size8;
                    int i24 = i22;
                    if (e77.i(f81.j((sa9) obj7), "Hint")) {
                        break;
                    }
                    i22 = i24 + 1;
                    size8 = i23;
                }
                sa9 sa9Var8 = (sa9) obj7;
                lib libVarI6 = sa9Var8 != null ? sa9Var8.I(jA2) : null;
                int iMax5 = Math.max(iMax4, Math.max(libVarI5.t, libVarI6 != null ? libVarI6.t : 0) + i20 + i3);
                int i25 = libVarI != null ? libVarI.q : 0;
                int i26 = libVarI2 != null ? libVarI2.q : 0;
                int i27 = libVarI3 != null ? libVarI3.q : 0;
                int i28 = libVarI4 != null ? libVarI4.q : 0;
                int i29 = i26;
                int i30 = libVarI5.q;
                lib libVar3 = (lib) o1dVar.q;
                int i31 = i27 + i28;
                final int iG = h63.g(Math.max(i30 + i31, Math.max((libVarI6 != null ? libVarI6.q : 0) + i31, libVar3 != null ? libVar3.q : 0)) + i25 + i29, j);
                lib libVarI7 = sa9Var6 != null ? sa9Var6.I(g63.a(h63.j(0, -iMax5, 1, jA), 0, iG, 0, 0, 9)) : null;
                int i32 = libVarI7 != null ? libVarI7.t : 0;
                int i33 = libVarI5.t;
                lib libVar4 = (lib) o1dVar.q;
                int i34 = libVar4 != null ? libVar4.t : 0;
                int i35 = libVarI != null ? libVarI.t : 0;
                int i36 = libVarI2 != null ? libVarI2.t : 0;
                int i37 = libVarI3 != null ? libVarI3.t : 0;
                final lib libVar5 = libVarI2;
                int i38 = libVarI4 != null ? libVarI4.t : 0;
                if (libVarI6 != null) {
                    i4 = libVarI6.t;
                    libVar = libVarI;
                } else {
                    libVar = libVarI;
                    i4 = 0;
                }
                if (libVarI7 != null) {
                    f = f2;
                    i5 = libVarI7.t;
                    i6 = 0;
                } else {
                    f = f2;
                    i5 = 0;
                    i6 = 0;
                }
                final int iF = f(ab9Var, i33, i34, i35, i36, i37, i38, i4, i5, j, f);
                final int i39 = iF - i32;
                int size9 = list.size();
                for (int i40 = i6; i40 < size9; i40++) {
                    sa9 sa9Var9 = (sa9) list.get(i40);
                    if (e77.i(f81.j(sa9Var9), "Container")) {
                        final lib libVarI8 = sa9Var9.I(h63.a(iG != 2147483647 ? iG : i6, iG, i39 != Integer.MAX_VALUE ? i39 : i6, i39));
                        final lib libVar6 = libVar;
                        final lib libVar7 = libVarI3;
                        final lib libVar8 = libVarI6;
                        final lib libVar9 = libVarI7;
                        final float f3 = f;
                        final lib libVar10 = libVarI4;
                        return ab9Var.a0(iG, iF, np4.q, new gt5() { // from class: k2h
                            /* JADX WARN: Code duplicated, block: B:22:0x009f  */
                            @Override // defpackage.gt5
                            public final Object j(Object obj8) {
                                int i41;
                                int iN2;
                                int i42;
                                lib libVar11;
                                int i43;
                                l2h l2hVar = this;
                                w1h w1hVar = l2hVar.e;
                                w1h w1hVar2 = l2hVar.d;
                                kib kibVar = (kib) obj8;
                                o1d o1dVar2 = o1dVar;
                                Object obj9 = o1dVar2.q;
                                int i44 = iG;
                                int i45 = iF;
                                lib libVar12 = libVarI5;
                                lib libVar13 = libVar8;
                                lib libVar14 = libVar6;
                                lib libVar15 = libVar5;
                                lib libVar16 = libVar7;
                                lib libVar17 = libVar10;
                                lib libVar18 = libVarI8;
                                lib libVar19 = libVar9;
                                if (obj9 != null) {
                                    boolean z = l2hVar.a;
                                    int i46 = iN0;
                                    if (z) {
                                        iN2 = Math.round(((i39 - ((lib) obj9).t) / 2.0f) * 1.0f);
                                    } else {
                                        iN2 = kibVar.N0(l2hVar.g) + i46;
                                    }
                                    lib libVar20 = (lib) o1dVar2.q;
                                    int i47 = libVar20.t + i46;
                                    eh7 layoutDirection = ab9Var.getLayoutDirection();
                                    z1h z1hVar = l2hVar.b;
                                    kibVar.g(libVar18, 0, 0, 0.0f);
                                    int i48 = i45 - (libVar19 != null ? libVar19.t : 0);
                                    if (libVar14 != null) {
                                        kib.m(kibVar, libVar14, 0, Math.round(((i48 - libVar14.t) / 2.0f) * 1.0f));
                                    }
                                    float f4 = f3;
                                    int iX = tl8.x(f4, iN2, i46);
                                    if (layoutDirection == eh7.q) {
                                        if (libVar14 != null) {
                                            i42 = libVar14.q;
                                        } else {
                                            i42 = 0;
                                        }
                                    } else if (libVar15 != null) {
                                        i42 = libVar15.q;
                                    } else {
                                        i42 = 0;
                                    }
                                    if (z1hVar == null) {
                                        w46.s("Unknown position: ", z1hVar);
                                        return null;
                                    }
                                    int i49 = i42;
                                    kibVar.g(libVar20, tl8.x(f4, z1hVar.b.a(libVar20.q, (i44 - (libVar14 != null ? libVar14.q : 0)) - (libVar15 != null ? libVar15.q : 0), layoutDirection) + i49, ((pg1) h7e.Q(z1hVar)).a(libVar20.q, (i44 - (libVar14 != null ? libVar14.q : 0)) - (libVar15 != null ? libVar15.q : 0), layoutDirection) + i49), iX, 0.0f);
                                    if (libVar16 != null) {
                                        libVar11 = libVar16;
                                        i43 = i47;
                                        kib.o(kibVar, libVar11, libVar14 != null ? libVar14.q : 0, i43, new hva(w1hVar, (byte) 7), 4);
                                    } else {
                                        libVar11 = libVar16;
                                        i43 = i47;
                                    }
                                    int i50 = (libVar14 != null ? libVar14.q : 0) + (libVar11 != null ? libVar11.q : 0);
                                    kib.m(kibVar, libVar12, i50, i43);
                                    if (libVar13 != null) {
                                        kib.o(kibVar, libVar13, i50, i43, new hva(w1hVar2, (byte) 8), 4);
                                    }
                                    if (libVar17 != null) {
                                        kib.o(kibVar, libVar17, (i44 - (libVar15 != null ? libVar15.q : 0)) - libVar17.q, i43, new hva(w1hVar, (byte) 3), 4);
                                    }
                                    if (libVar15 != null) {
                                        kib.m(kibVar, libVar15, i44 - libVar15.q, Math.round(((i48 - libVar15.t) / 2.0f) * 1.0f));
                                    }
                                    if (libVar19 != 0) {
                                        kib.m(kibVar, libVar19, 0, i48);
                                    }
                                } else {
                                    float fB2 = kibVar.b();
                                    kib.k(kibVar, libVar18, 0L);
                                    int i51 = i45 - (libVar19 != null ? libVar19.t : 0);
                                    int iR = ul8.R(l2hVar.f.b * fB2);
                                    if (libVar14 != null) {
                                        kib.m(kibVar, libVar14, 0, Math.round(((i51 - libVar14.t) / 2.0f) * 1.0f));
                                    }
                                    if (libVar16 != null) {
                                        i41 = iR;
                                        kibVar = kibVar;
                                        kib.o(kibVar, libVar16, libVar14 != null ? libVar14.q : 0, l2h.i(l2hVar, i51, iR, libVar16), new hva(w1hVar, (byte) 4), 4);
                                    } else {
                                        i41 = iR;
                                    }
                                    int i52 = (libVar14 != null ? libVar14.q : 0) + (libVar16 != null ? libVar16.q : 0);
                                    kib.m(kibVar, libVar12, i52, l2h.i(l2hVar, i51, i41, libVar12));
                                    if (libVar13 != null) {
                                        kib.o(kibVar, libVar13, i52, l2h.i(l2hVar, i51, i41, libVar13), new hva(w1hVar2, (byte) 5), 4);
                                    }
                                    if (libVar17 != null) {
                                        kib.o(kibVar, libVar17, (i44 - (libVar15 != null ? libVar15.q : 0)) - libVar17.q, l2h.i(l2hVar, i51, i41, libVar17), new hva(w1hVar, (byte) 6), 4);
                                    }
                                    if (libVar15 != null) {
                                        kib.m(kibVar, libVar15, i44 - libVar15.q, Math.round(((i51 - libVar15.t) / 2.0f) * 1.0f));
                                    }
                                    if (r0 != 0) {
                                        kib.m(kibVar, libVar19, 0, i51);
                                    }
                                }
                                return woi.a;
                            }
                        });
                    }
                }
                throw b3.f("Collection contains no element matching the predicate.");
            }
            fB = f2;
            i19++;
            size7 = i21;
            i18 = i20;
            jI = jI;
        }
        throw b3.f("Collection contains no element matching the predicate.");
    }

    @Override // defpackage.wa9
    public final int c(w67 w67Var, List list, int i) {
        return h(list, i, new r8g((byte) 11));
    }

    @Override // defpackage.wa9
    public final int d(w67 w67Var, List list, int i) {
        return g(w67Var, list, i, new r8g((byte) 9));
    }

    @Override // defpackage.wa9
    public final int e(w67 w67Var, List list, int i) {
        return g(w67Var, list, i, new r8g((byte) 10));
    }

    public final int f(w04 w04Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        s1b s1bVar = this.f;
        return h63.f(Math.max(i3, Math.max(i4, w04Var.N0(s1bVar.d + s1bVar.b) + (i2 > 0 ? Math.max(w04Var.N0(this.g * 2.0f), tl8.x(new sh3(0.3f, 0.0f, 0.8f, 0.15f).b(f), 0, i2)) : 0) + pv2.l0(new int[]{i7, i5, i6, tl8.x(f, i2, 0)}, i))) + i8, j);
    }

    public final int g(w67 w67Var, List list, int i, ut5 ut5Var) {
        Object obj;
        int i2;
        int iIntValue;
        int iH0;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int i3;
        Object obj5;
        int i4;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (e77.i(wj7.B((sa9) obj), "Leading")) {
                break;
            }
            i5++;
        }
        sa9 sa9Var = (sa9) obj;
        if (sa9Var != null) {
            i2 = i;
            iH0 = wj7.h0(i2, sa9Var.D(Integer.MAX_VALUE));
            iIntValue = ((Number) ut5Var.p(sa9Var, Integer.valueOf(i2))).intValue();
        } else {
            i2 = i;
            iIntValue = 0;
            iH0 = i2;
        }
        int size2 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i6);
            if (e77.i(wj7.B((sa9) obj2), "Trailing")) {
                break;
            }
            i6++;
        }
        sa9 sa9Var2 = (sa9) obj2;
        if (sa9Var2 != null) {
            iH0 = wj7.h0(iH0, sa9Var2.D(Integer.MAX_VALUE));
            iIntValue2 = ((Number) ut5Var.p(sa9Var2, Integer.valueOf(i2))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i7);
            if (e77.i(wj7.B((sa9) obj3), "Label")) {
                break;
            }
            i7++;
        }
        Object obj8 = (sa9) obj3;
        int iIntValue3 = obj8 != null ? ((Number) ut5Var.p(obj8, Integer.valueOf(iH0))).intValue() : 0;
        int size4 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i8);
            if (e77.i(wj7.B((sa9) obj4), "Prefix")) {
                break;
            }
            i8++;
        }
        sa9 sa9Var3 = (sa9) obj4;
        if (sa9Var3 != null) {
            int iIntValue4 = ((Number) ut5Var.p(sa9Var3, Integer.valueOf(iH0))).intValue();
            iH0 = wj7.h0(iH0, sa9Var3.D(Integer.MAX_VALUE));
            i3 = iIntValue4;
        } else {
            i3 = 0;
        }
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i9);
            if (e77.i(wj7.B((sa9) obj5), "Suffix")) {
                break;
            }
            i9++;
        }
        sa9 sa9Var4 = (sa9) obj5;
        if (sa9Var4 != null) {
            int iIntValue5 = ((Number) ut5Var.p(sa9Var4, Integer.valueOf(iH0))).intValue();
            iH0 = wj7.h0(iH0, sa9Var4.D(Integer.MAX_VALUE));
            i4 = iIntValue5;
        } else {
            i4 = 0;
        }
        int size6 = list.size();
        for (int i10 = 0; i10 < size6; i10++) {
            Object obj9 = list.get(i10);
            if (e77.i(wj7.B((sa9) obj9), "TextField")) {
                int iIntValue6 = ((Number) ut5Var.p(obj9, Integer.valueOf(iH0))).intValue();
                int size7 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i11);
                    if (e77.i(wj7.B((sa9) obj6), "Hint")) {
                        break;
                    }
                    i11++;
                }
                Object obj10 = (sa9) obj6;
                int iIntValue7 = obj10 != null ? ((Number) ut5Var.p(obj10, Integer.valueOf(iH0))).intValue() : 0;
                int size8 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i12);
                    if (e77.i(wj7.B((sa9) obj7), "Supporting")) {
                        break;
                    }
                    i12++;
                }
                Object obj11 = (sa9) obj7;
                return f(w67Var, iIntValue6, iIntValue3, iIntValue, iIntValue2, i3, i4, iIntValue7, obj11 != null ? ((Number) ut5Var.p(obj11, Integer.valueOf(i2))).intValue() : 0, h63.b(0, 0, 0, 0, 15), this.c.b());
            }
        }
        throw b3.f("Collection contains no element matching the predicate.");
    }
}
