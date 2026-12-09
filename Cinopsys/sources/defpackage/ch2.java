package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ch2 {
    public static final ded a = new ded(bn1.O(Float.valueOf(42.0f), Float.valueOf(39.0f)), 1.38f, po5.x, -0.005d, 0);
    public static final char[] b = {',', ';', ':', '.', '!', '?', '-', 8211, 8212, 8230, ' ', ' ', 12290, 12289, 65292, 65281, 65311};

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    public static final void a(final rt6 rt6Var, final int i, final long j, float f, uu5 uu5Var, final int i2, final int i3) {
        float f2;
        boolean z;
        final float f3;
        f0d f0dVarW;
        float f4;
        rt6Var.getClass();
        uu5Var.k0(-118993427);
        int i4 = (uu5Var.g(rt6Var) ? 4 : 2) | i2 | (uu5Var.e(i) ? 32 : 16) | (uu5Var.f(j) ? 256 : 128);
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                f2 = f;
                i4 |= uu5Var.d(f2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i4 & 1, z)) {
                if (i5 != 0) {
                    f4 = 0.12f;
                } else {
                    f4 = f2;
                }
                pr9 pr9Var = pr9.q;
                dq4.e(rt6Var, ttf.h(ttf.f(pr9Var, 1.0f), i), null, s73.a, null, uu5Var, (i4 & 14) | 24624, 232);
                tn1.a(0, uu5Var, v76.v(ttf.h(ttf.f(pr9Var, 1.0f), i + 3), n(f4, j), null, 6));
                f3 = f4;
            } else {
                uu5Var.b0();
                f3 = f2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ah2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ch2.a(rt6Var, i, j, f3, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 3072;
        f2 = f;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i4 & 1, z)) {
            if (i5 != 0) {
                f4 = 0.12f;
            } else {
                f4 = f2;
            }
            pr9 pr9Var2 = pr9.q;
            dq4.e(rt6Var, ttf.h(ttf.f(pr9Var2, 1.0f), i), null, s73.a, null, uu5Var, (i4 & 14) | 24624, 232);
            tn1.a(0, uu5Var, v76.v(ttf.h(ttf.f(pr9Var2, 1.0f), i + 3), n(f4, j), null, 6));
            f3 = f4;
        } else {
            uu5Var.b0();
            f3 = f2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ah2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ch2.a(rt6Var, i, j, f3, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void b(final rke rkeVar, final fz1 fz1Var, gt5 gt5Var, uu5 uu5Var, int i) {
        char c;
        uu5 uu5Var2 = uu5Var;
        idh idhVar = rkeVar.g;
        nz1 nz1Var = rkeVar.b;
        bz1 bz1Var = rkeVar.a;
        gt5Var.getClass();
        uu5Var2.k0(-2091870742);
        int i2 = i | (uu5Var2.g(rkeVar) ? 4 : 2) | (uu5Var2.g(fz1Var) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            d17 d17VarW = dq4.w(nz1Var);
            final long jV = v(nz1Var, fz1Var, uu5Var2);
            ir5 ir5VarE = tz1.e(bz1Var);
            bz1 bz1Var2 = bz1.v;
            boolean z = bz1Var == bz1Var2;
            idh idhVar2 = idh.q;
            boolean z2 = idhVar == idhVar2 && !z;
            int iOrdinal = bz1Var.ordinal();
            if (iOrdinal == 0) {
                c = 6;
            } else if (iOrdinal == 1) {
                c = 5;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                c = 3;
            }
            Map map = ldh.a;
            boolean z3 = idhVar == idhVar2 && bz1Var != bz1Var2 && rkeVar.m == null;
            int i3 = i2 & 14;
            j27 j27VarS = s(rkeVar, a, 936, c, z3, uu5Var2, i3 | 384, 16);
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), jV, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            int size = ((List) j27VarS.t).size() - 1;
            boolean zI = ((i2 & 896) == 256) | uu5Var2.i(j27VarS);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                objT = new xa2(gt5Var, j27VarS, (byte) 1);
                uu5Var2.t0(objT);
            }
            final boolean z4 = z2;
            tz1.d(ir5VarE, size, null, (gt5) objT, ul8.N(804107837, new wt5() { // from class: vg2
                /* JADX WARN: Code duplicated, block: B:31:0x0094  */
                @Override // defpackage.wt5
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i4;
                    int iIntValue = ((Integer) obj).intValue();
                    ((Integer) obj2).getClass();
                    uu5 uu5Var3 = (uu5) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= uu5Var3.e(iIntValue) ? 4 : 2;
                    }
                    if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 131) != 130)) {
                        rke rkeVar2 = rkeVar;
                        String str = rkeVar2.s;
                        bz1 bz1Var3 = rkeVar2.a;
                        if (str != null) {
                            fz1 fz1Var2 = fz1Var;
                            if (fz1Var2.b != null) {
                                uu5Var3.i0(2144056331);
                                boolean z5 = z4;
                                long j = jV;
                                if (z5) {
                                    uu5Var3.i0(2144083673);
                                    rt6 rt6Var = fz1Var2.b;
                                    if (bz1Var3 == bz1.t) {
                                        i4 = 840;
                                    } else {
                                        i4 = rkeVar2.m == null ? 720 : 570;
                                    }
                                    ch2.a(rt6Var, i4, j, 0.0f, uu5Var3, 0, 8);
                                    uu5Var3 = uu5Var3;
                                    uu5Var3.r(false);
                                } else {
                                    uu5Var3.i0(2144197040);
                                    ch2.c(fz1Var2.b, j, iIntValue, bz1Var3.q, uu5Var3, (iIntValue2 << 6) & 896);
                                    uu5Var3.r(false);
                                }
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(2144327333);
                                uu5Var3.r(false);
                            }
                        } else {
                            uu5Var3.i0(2144327333);
                            uu5Var3.r(false);
                        }
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), ul8.N(-359342919, new wg2((Object) j27VarS, z4, (Object) rkeVar, (Object) fz1Var, (Object) d17VarW, (byte) 0), uu5Var2), uu5Var, 221184, 4);
            uu5Var2 = uu5Var;
            fke.d(rkeVar, ir5VarE.c, d17VarW.b, fz1Var, uu5Var2, i3 | ((i2 << 6) & 7168), 0);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ab2(rkeVar, fz1Var, gt5Var, i, (byte) 1);
        }
    }

    public static final void c(final rt6 rt6Var, final long j, final int i, final int i2, uu5 uu5Var, final int i3) {
        int i4;
        rt6Var.getClass();
        uu5Var.k0(-1556547932);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? uu5Var.g(rt6Var) : uu5Var.i(rt6Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var.f(j) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= uu5Var.e(i) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= uu5Var.e(i2) ? 2048 : 1024;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            dq4.e(rt6Var, ttf.d(pr9Var, 1.0f), null, s73.a, null, uu5Var, (i4 & 14) | 25008, 232);
            float f = i2;
            tn1.a(0, uu5Var, v76.v(ttf.d(pr9Var, 1.0f), pp6.B(new k3b[]{new k3b(Float.valueOf(0.0f), new wl2(wl2.c(0.3f, j))), new k3b(Float.valueOf(zsk.t((i - 120) / f, 0.0f, 1.0f)), new wl2(wl2.c(0.3f, j))), new k3b(Float.valueOf(zsk.t((i + 110) / f, 0.0f, 1.0f)), new wl2(wl2.c(0.8f, j))), new k3b(Float.valueOf(zsk.t((i + 330) / f, 0.0f, 1.0f)), new wl2(wl2.c(0.93f, j))), new k3b(Float.valueOf(1.0f), new wl2(wl2.c(0.93f, j)))}), null, 6));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: xg2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ch2.c(rt6Var, j, i, i2, (uu5) obj, nal.K(i3 | 1));
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v22 */
    public static final void d(rke rkeVar, final d17 d17Var, final int i, final int i2, hf5 hf5Var, boolean z, int i3, boolean z2, sr9 sr9Var, uu5 uu5Var, final int i4, final int i5) {
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        hf5 hf5Var2;
        rke rkeVar2;
        final boolean z4;
        final sr9 sr9Var2;
        final boolean z5;
        final int i11;
        boolean z6;
        int i12;
        boolean z7;
        pr9 pr9Var;
        e00 e00Var;
        za7 za7Var;
        e00 e00Var2;
        be0 be0Var;
        String str;
        float f;
        List list;
        uu5 uu5Var2;
        boolean z8;
        rke rkeVar3;
        boolean z9;
        uu5 uu5Var3;
        ?? r10;
        uu5 uu5Var4;
        uu5 uu5Var5;
        int i13;
        be0 be0Var2 = jn4.c;
        rkeVar.getClass();
        List list2 = rkeVar.o;
        String str2 = rkeVar.k;
        hf5Var.getClass();
        uu5Var.k0(-650047218);
        int i14 = (uu5Var.g(rkeVar) ? 4 : 2) | i4 | (uu5Var.g(d17Var) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128);
        if ((i4 & 3072) == 0) {
            i14 |= uu5Var.e(i2) ? 2048 : 1024;
        }
        int i15 = i14 | (uu5Var.g(hf5Var) ? 16384 : 8192);
        int i16 = i5 & 32;
        if (i16 != 0) {
            i6 = i15 | 196608;
            z3 = z;
        } else {
            z3 = z;
            i6 = i15 | (uu5Var.h(z3) ? 131072 : 65536);
        }
        int i17 = i5 & 64;
        if (i17 != 0) {
            i8 = i6 | 1572864;
            i7 = i3;
        } else {
            i7 = i3;
            i8 = i6 | (uu5Var.e(i7) ? 1048576 : 524288);
        }
        int i18 = i5 & 128;
        if (i18 != 0) {
            i9 = i8 | 12582912;
        } else {
            i9 = i8 | (uu5Var.h(z2) ? 8388608 : 4194304);
        }
        int i19 = i5 & 256;
        if (i19 != 0) {
            i10 = i9 | 100663296;
        } else {
            i10 = i9 | (uu5Var.g(sr9Var) ? 67108864 : 33554432);
        }
        if (uu5Var.Y(i10 & 1, (i10 & 38347923) != 38347922)) {
            boolean z10 = i16 != 0 ? false : z3;
            int i20 = i17 != 0 ? 0 : i7;
            boolean z11 = i18 != 0 ? false : z2;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF = i19 != 0 ? ttf.f(pr9Var2, 1.0f) : sr9Var;
            c5h c5hVarS = zsk.S(0, 1, uu5Var);
            pg1 pg1Var = i == 3 ? xe8.H : xe8.G;
            boolean z12 = rkeVar.h.length() > 0;
            boolean z13 = (str2 == null && list2.isEmpty()) ? false : true;
            boolean z14 = z12;
            int i21 = i20;
            sr9 sr9VarJ = ttf.j(sr9VarF, i20, 0.0f, 2);
            bo2 bo2VarA = zn2.a(i21 > 0 ? jn4.g : be0Var2, pg1Var, uu5Var, 0);
            int i22 = i10;
            sr9 sr9Var3 = sr9VarF;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ);
            u03.d.getClass();
            uu5Var.m0();
            boolean z15 = uu5Var.T;
            za7 za7Var2 = ci7.l0;
            if (z15) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            e00 e00Var3 = akd.y;
            tl8.P(e00Var3, uu5Var, bo2VarA);
            e00 e00Var4 = akd.x;
            tl8.P(e00Var4, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var5 = akd.z;
            tl8.P(e00Var5, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var6 = akd.w;
            tl8.P(e00Var6, uu5Var, sr9VarF0);
            bo2 bo2VarA2 = zn2.a(be0Var2, pg1Var, uu5Var, 0);
            boolean z16 = z10;
            boolean z17 = z11;
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var3, uu5Var, bo2VarA2);
            tl8.P(e00Var4, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var5, uu5Var);
            tl8.P(e00Var6, uu5Var, sr9VarF1);
            if (z14) {
                uu5Var.i0(1527371658);
                pr9Var = pr9Var2;
                l(rkeVar.h, d17Var, i, i2, rkeVar.a, z16, z17, uu5Var, (i22 & 466928) | ((i22 >> 3) & 3670016));
                z7 = z16;
                z6 = z17;
                uu5Var.r(false);
                uu5Var.i0(103977492);
                e(rkeVar, d17Var, i, i2, c5hVarS, leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), uu5Var, (i22 & 14) | 196608 | (i22 & 112) | (i22 & 896) | (i22 & 7168));
                uu5Var.r(false);
                uu5Var4 = uu5Var;
                za7Var = za7Var2;
                e00Var = e00Var4;
                i12 = i22;
                e00Var2 = e00Var5;
                be0Var = be0Var2;
                list = list2;
                f = 0.0f;
                r10 = 0;
            } else {
                z6 = z17;
                i12 = i22;
                z7 = z16;
                pr9Var = pr9Var2;
                uu5Var.i0(103950336);
                uu5Var.r(false);
                uu5Var.i0(104121332);
                String str3 = rkeVar.i;
                if (str3.length() <= 0) {
                    str3 = null;
                }
                if (str3 == null) {
                    uu5Var.i0(104316135);
                    uu5Var.r(false);
                    rkeVar3 = rkeVar;
                    uu5Var2 = uu5Var;
                    str = str3;
                    z8 = false;
                    za7Var = za7Var2;
                    e00Var = e00Var4;
                    e00Var2 = e00Var5;
                    be0Var = be0Var2;
                    list = list2;
                    f = 0.0f;
                } else {
                    uu5Var.i0(104316136);
                    Set set = fke.a;
                    e00Var = e00Var4;
                    za7Var = za7Var2;
                    e00Var2 = e00Var5;
                    be0Var = be0Var2;
                    str = str3;
                    f = 0.0f;
                    list = list2;
                    leg.I(str, null, fke.o(new t5h(d17Var.a, 0L, null, null, cki.a, fke.r(str3, -0.015d), 0L, i, 0, 0L, null, null, 0, 16744286), 48.0f, 56.0f, po5.z), null, 2, false, 2, 0, null, uu5Var, 1597440, 938);
                    uu5Var2 = uu5Var;
                    z8 = false;
                    uu5Var2.r(false);
                    rkeVar3 = rkeVar;
                }
                String str4 = rkeVar3.j;
                if (str4 == null) {
                    uu5Var2.i0(104753235);
                    uu5Var2.r(z8);
                    uu5Var3 = uu5Var2;
                    z9 = z8;
                } else {
                    uu5Var2.i0(104753236);
                    sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, str != null ? 12.0f : f, 0.0f, 0.0f, 13);
                    Set set2 = fke.a;
                    uu5 uu5Var6 = uu5Var;
                    leg.I(str4, sr9VarJ0, fke.o(new t5h(d17Var.b, 0L, null, null, cki.a, 0L, 0L, i, 0, 0L, null, null, 0, 16744414), 36.0f, 46.0f, po5.y), null, 2, false, 1, 0, null, uu5Var6, 1597440, 936);
                    z9 = false;
                    uu5Var6.r(false);
                    uu5Var3 = uu5Var6;
                }
                uu5Var3.r(z9);
                uu5Var4 = uu5Var3;
                r10 = z9;
            }
            uu5Var4.r(true);
            if (z13) {
                uu5Var4.i0(-950265075);
                sr9 sr9VarJ1 = leg.J0(pr9Var, 0.0f, 28.0f, 0.0f, 0.0f, 13);
                bo2 bo2VarA3 = zn2.a(be0Var, pg1Var, uu5Var4, r10);
                int iHashCode3 = Long.hashCode(uu5Var4.U);
                scb scbVarM3 = uu5Var4.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarJ1);
                uu5Var4.m0();
                if (uu5Var4.T) {
                    uu5Var4.l(za7Var);
                } else {
                    uu5Var4.w0();
                }
                tl8.P(e00Var3, uu5Var4, bo2VarA3);
                tl8.P(e00Var, uu5Var4, scbVarM3);
                tb2.x(iHashCode3, uu5Var4, e00Var2, uu5Var4);
                tl8.P(e00Var6, uu5Var4, sr9VarF2);
                if (str2 == null) {
                    uu5Var4.i0(1213119853);
                    uu5Var4.r(r10);
                    rkeVar2 = rkeVar;
                    hf5Var2 = hf5Var;
                    i13 = i12;
                } else {
                    uu5Var4.i0(1213119854);
                    rkeVar2 = rkeVar;
                    i13 = i12;
                    h(str2, d17Var, hf5Var, rkeVar2.l, uu5Var4, (i13 & 112) | ((i13 >> 6) & 896));
                    hf5Var2 = hf5Var;
                    uu5Var4.r(r10);
                }
                f(list, d17Var, i, hf5Var2.c ? 18 : 24, leg.J0(pr9Var, 0.0f, str2 != null ? 20.0f : f, 0.0f, 0.0f, 13), 0.0f, 0, uu5Var, i13 & 1008, 96);
                uu5 uu5Var7 = uu5Var;
                uu5Var7.r(true);
                uu5Var7.r(r10);
                uu5Var5 = uu5Var7;
            } else {
                rkeVar2 = rkeVar;
                hf5Var2 = hf5Var;
                uu5Var4.i0(-949837430);
                uu5Var4.r(r10);
                uu5Var5 = uu5Var4;
            }
            uu5Var5.r(true);
            i11 = i21;
            sr9Var2 = sr9Var3;
            z5 = z7;
            z4 = z6;
        } else {
            hf5Var2 = hf5Var;
            rkeVar2 = rkeVar;
            uu5Var.b0();
            z4 = z2;
            sr9Var2 = sr9Var;
            z5 = z3;
            i11 = i7;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final rke rkeVar4 = rkeVar2;
            final hf5 hf5Var3 = hf5Var2;
            f0dVarW.d = new ut5() { // from class: pg2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ch2.d(rkeVar4, d17Var, i, i2, hf5Var3, z5, i11, z4, sr9Var2, (uu5) obj, nal.K(i4 | 1), i5);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final void e(rke rkeVar, d17 d17Var, int i, int i2, c5h c5hVar, sr9 sr9Var, uu5 uu5Var, int i3) {
        int i4;
        int i5;
        int i6;
        uu5 uu5Var2;
        f0d f0dVarW;
        qg2 qg2Var;
        String str;
        String str2;
        t5h t5hVar;
        jy1 jy1Var;
        boolean z;
        c5h c5hVar2;
        String str3;
        uu5Var.k0(679303859);
        if ((i3 & 6) == 0) {
            i4 = (uu5Var.g(rkeVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var.g(d17Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 = i;
            i4 |= uu5Var.e(i5) ? 256 : 128;
        } else {
            i5 = i;
        }
        if ((i3 & 3072) == 0) {
            i4 |= uu5Var.e(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= uu5Var.g(c5hVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i4 & 1, (74899 & i4) != 74898)) {
            String str4 = rkeVar.i;
            if (str4.length() <= 0) {
                str4 = null;
            }
            String str5 = rkeVar.j;
            Set set = fke.a;
            t5h t5hVarO = fke.o(new t5h(d17Var.b, 0L, null, null, cki.a, 0L, 0L, i5, 0, 0L, null, null, 0, 16744414), 36.0f, 46.0f, po5.y);
            String strR0 = ql2.R0(ze0.M0(new String[]{str4, str5}), " · ", null, null, null, 62);
            if (strR0.length() == 0) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    qg2Var = new qg2(rkeVar, d17Var, i, i2, c5hVar, sr9Var, i3, (byte) 0);
                }
            } else {
                i6 = i2;
                int i7 = i4 & 7168;
                boolean zG = uu5Var.g(strR0) | (i7 == 2048);
                Object objT = uu5Var.T();
                jy1 jy1Var2 = a13.a;
                if (zG || objT == jy1Var2) {
                    str = str4;
                    str2 = strR0;
                    t5hVar = t5hVarO;
                    jy1Var = jy1Var2;
                    z = true;
                    c5hVar2 = c5hVar;
                    objT = Boolean.valueOf(!c5h.a(c5hVar2, str2, t5hVar, false, 1, h63.b(0, i6, 0, 0, 13), null, null, 1992).f());
                    uu5Var.t0(objT);
                } else {
                    jy1Var = jy1Var2;
                    t5hVar = t5hVarO;
                    str2 = strR0;
                    z = true;
                    str = str4;
                    c5hVar2 = c5hVar;
                }
                boolean zBooleanValue = ((Boolean) objT).booleanValue();
                if (zBooleanValue || str == null || r3 == 0) {
                    uu5Var2 = uu5Var;
                    boolean z2 = z;
                    jy1 jy1Var3 = jy1Var;
                    uu5Var2.i0(-743836225);
                    if (zBooleanValue || str == null) {
                        uu5Var2.i0(-23991655);
                        uu5Var2.r(false);
                        str3 = str2;
                    } else {
                        uu5Var2.i0(-743727601);
                        boolean zG2 = uu5Var2.g(str) | (i7 == 2048 ? z2 : false);
                        Object objT2 = uu5Var2.T();
                        if (zG2 || objT2 == jy1Var3) {
                            objT2 = o(i6, c5hVar2, t5hVar, str);
                            uu5Var2.t0(objT2);
                        }
                        str3 = (String) objT2;
                        uu5Var2.r(false);
                    }
                    leg.I(str3, sr9Var, t5hVar, null, 2, false, zBooleanValue ? 2 : z2, 0, null, uu5Var2, ((i4 >> 12) & 112) | 24576, 936);
                    uu5Var2.r(false);
                } else {
                    uu5Var.i0(-743526845);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    boolean zG3 = uu5Var.g(str) | (i7 == 2048 ? z : false);
                    Object objT3 = uu5Var.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = o(i6, c5hVar2, t5hVar, str);
                        uu5Var.t0(objT3);
                    }
                    uu5Var2 = uu5Var;
                    leg.I((String) objT3, null, t5hVar, null, 2, false, 1, 0, null, uu5Var2, 1597440, 938);
                    leg.I(str5, null, t5hVar, null, 2, false, 1, 0, null, uu5Var2, 1597440, 938);
                    uu5Var2.r(z);
                    uu5Var2.r(false);
                }
            }
            f0dVarW.d = qg2Var;
        }
        i6 = i2;
        uu5Var2 = uu5Var;
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            qg2Var = new qg2(rkeVar, d17Var, i, i6, c5hVar, sr9Var, i3, (byte) 1);
            f0dVarW.d = qg2Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x0120  */
    /* JADX WARN: Code duplicated, block: B:87:0x0123  */
    /* JADX WARN: Code duplicated, block: B:89:0x0168  */
    /* JADX WARN: Code duplicated, block: B:92:0x0174  */
    /* JADX WARN: Code duplicated, block: B:93:0x0189 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void f(final List list, final d17 d17Var, final int i, final int i2, final sr9 sr9Var, float f, int i3, uu5 uu5Var, final int i4, final int i5) {
        int i6;
        final sr9 sr9Var2;
        float f2;
        int i7;
        int i8;
        int i9;
        byte b2;
        boolean z;
        d17 d17Var2;
        final float f3;
        final int i10;
        f0d f0dVarW;
        ut5 ut5Var;
        final float f4;
        final int i11;
        pg1 pg1Var;
        uu5Var.k0(202762480);
        if ((i4 & 6) == 0) {
            i6 = ((i4 & 8) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= uu5Var.g(d17Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= uu5Var.e(i) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= uu5Var.e(i2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            sr9Var2 = sr9Var;
            i6 |= uu5Var.g(sr9Var2) ? 16384 : 8192;
        } else {
            sr9Var2 = sr9Var;
        }
        int i12 = i5 & 32;
        if (i12 == 0) {
            if ((196608 & i4) == 0) {
                f2 = f;
                i6 |= uu5Var.d(f2) ? 131072 : 65536;
            }
            i7 = i5 & 64;
            if (i7 != 0) {
                if ((1572864 & i4) == 0) {
                    i8 = i3;
                    if (uu5Var.e(i8)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i6 |= i9;
                }
                b2 = 0;
                if ((599187 & i6) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i6 & 1, z)) {
                    if (i12 != 0) {
                        f4 = 36.0f;
                    } else {
                        f4 = f2;
                    }
                    if (i7 != 0) {
                        i11 = Integer.MAX_VALUE;
                    } else {
                        i11 = i8;
                    }
                    if (list.isEmpty()) {
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            return;
                        }
                        final byte b3 = 0;
                        ut5Var = new ut5() { // from class: tg2
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                byte b4 = b3;
                                woi woiVar = woi.a;
                                int i13 = i4;
                                switch (b4) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i13 | 1);
                                        ch2.f(list, d17Var, i, i2, sr9Var2, f4, i11, (uu5) obj, iK, i5);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iK2 = nal.K(i13 | 1);
                                        ch2.f(list, d17Var, i, i2, sr9Var2, f4, i11, (uu5) obj, iK2, i5);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                    } else {
                        d17Var2 = d17Var;
                        float f5 = f4;
                        Set set = fke.a;
                        t5h t5hVarO = fke.o(new t5h(d17Var2.a, 0L, null, null, cki.a, 0L, 0L, 0, 1, 0L, null, null, 0, 16711646), 36.0f, 46.0f, po5.z);
                        float f6 = i2;
                        if (i == 3) {
                            pg1Var = xe8.H;
                        } else {
                            pg1Var = xe8.G;
                        }
                        int i13 = i11;
                        dq4.a(sr9Var, new ee0(f6, true, new cc(pg1Var, (byte) 1)), new ee0(12.0f, true, new ds()), null, i13, 0, ul8.N(-1683191915, new ug2(list, f5, t5hVarO, b2), r7), uu5Var, ((i6 >> 12) & 14) | 1573248 | ((i6 >> 6) & 57344), 40);
                        i10 = i13;
                        f3 = f5;
                    }
                    f0dVarW.d = ut5Var;
                }
                d17Var2 = d17Var;
                uu5Var.b0();
                f3 = f2;
                i10 = i8;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b4 = 1;
                    final d17 d17Var3 = d17Var2;
                    ut5Var = new ut5() { // from class: tg2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b5 = b4;
                            woi woiVar = woi.a;
                            int i14 = i4;
                            switch (b5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i14 | 1);
                                    ch2.f(list, d17Var3, i, i2, sr9Var, f3, i10, (uu5) obj, iK, i5);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i14 | 1);
                                    ch2.f(list, d17Var3, i, i2, sr9Var, f3, i10, (uu5) obj, iK2, i5);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    f0dVarW.d = ut5Var;
                }
            }
            i6 |= 1572864;
            i8 = i3;
            b2 = 0;
            if ((599187 & i6) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i6 & 1, z)) {
                if (i12 != 0) {
                    f4 = 36.0f;
                } else {
                    f4 = f2;
                }
                if (i7 != 0) {
                    i11 = Integer.MAX_VALUE;
                } else {
                    i11 = i8;
                }
                if (list.isEmpty()) {
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        return;
                    }
                    final byte b5 = 0;
                    ut5Var = new ut5() { // from class: tg2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b6 = b5;
                            woi woiVar = woi.a;
                            int i14 = i4;
                            switch (b6) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i14 | 1);
                                    ch2.f(list, d17Var, i, i2, sr9Var2, f4, i11, (uu5) obj, iK, i5);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i14 | 1);
                                    ch2.f(list, d17Var, i, i2, sr9Var2, f4, i11, (uu5) obj, iK2, i5);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    d17Var2 = d17Var;
                    float f7 = f4;
                    Set set2 = fke.a;
                    t5h t5hVarO2 = fke.o(new t5h(d17Var2.a, 0L, null, null, cki.a, 0L, 0L, 0, 1, 0L, null, null, 0, 16711646), 36.0f, 46.0f, po5.z);
                    float f8 = i2;
                    if (i == 3) {
                        pg1Var = xe8.H;
                    } else {
                        pg1Var = xe8.G;
                    }
                    int i14 = i11;
                    dq4.a(sr9Var, new ee0(f8, true, new cc(pg1Var, (byte) 1)), new ee0(12.0f, true, new ds()), null, i14, 0, ul8.N(-1683191915, new ug2(list, f7, t5hVarO2, b2), r7), uu5Var, ((i6 >> 12) & 14) | 1573248 | ((i6 >> 6) & 57344), 40);
                    i10 = i14;
                    f3 = f7;
                }
                f0dVarW.d = ut5Var;
            }
            d17Var2 = d17Var;
            uu5Var.b0();
            f3 = f2;
            i10 = i8;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b6 = 1;
                final d17 d17Var4 = d17Var2;
                ut5Var = new ut5() { // from class: tg2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b7 = b6;
                        woi woiVar = woi.a;
                        int i15 = i4;
                        switch (b7) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i15 | 1);
                                ch2.f(list, d17Var4, i, i2, sr9Var, f3, i10, (uu5) obj, iK, i5);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i15 | 1);
                                ch2.f(list, d17Var4, i, i2, sr9Var, f3, i10, (uu5) obj, iK2, i5);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
        }
        i6 |= 196608;
        f2 = f;
        i7 = i5 & 64;
        if (i7 != 0) {
            if ((1572864 & i4) == 0) {
                i8 = i3;
                if (uu5Var.e(i8)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i6 |= i9;
            }
            b2 = 0;
            if ((599187 & i6) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i6 & 1, z)) {
                if (i12 != 0) {
                    f4 = 36.0f;
                } else {
                    f4 = f2;
                }
                if (i7 != 0) {
                    i11 = Integer.MAX_VALUE;
                } else {
                    i11 = i8;
                }
                if (list.isEmpty()) {
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        return;
                    }
                    final byte b7 = 0;
                    ut5Var = new ut5() { // from class: tg2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b8 = b7;
                            woi woiVar = woi.a;
                            int i15 = i4;
                            switch (b8) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i15 | 1);
                                    ch2.f(list, d17Var, i, i2, sr9Var2, f4, i11, (uu5) obj, iK, i5);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i15 | 1);
                                    ch2.f(list, d17Var, i, i2, sr9Var2, f4, i11, (uu5) obj, iK2, i5);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    d17Var2 = d17Var;
                    float f9 = f4;
                    Set set3 = fke.a;
                    t5h t5hVarO3 = fke.o(new t5h(d17Var2.a, 0L, null, null, cki.a, 0L, 0L, 0, 1, 0L, null, null, 0, 16711646), 36.0f, 46.0f, po5.z);
                    float f10 = i2;
                    if (i == 3) {
                        pg1Var = xe8.H;
                    } else {
                        pg1Var = xe8.G;
                    }
                    int i15 = i11;
                    dq4.a(sr9Var, new ee0(f10, true, new cc(pg1Var, (byte) 1)), new ee0(12.0f, true, new ds()), null, i15, 0, ul8.N(-1683191915, new ug2(list, f9, t5hVarO3, b2), r7), uu5Var, ((i6 >> 12) & 14) | 1573248 | ((i6 >> 6) & 57344), 40);
                    i10 = i15;
                    f3 = f9;
                }
                f0dVarW.d = ut5Var;
            }
            d17Var2 = d17Var;
            uu5Var.b0();
            f3 = f2;
            i10 = i8;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b8 = 1;
                final d17 d17Var5 = d17Var2;
                ut5Var = new ut5() { // from class: tg2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b9 = b8;
                        woi woiVar = woi.a;
                        int i16 = i4;
                        switch (b9) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i16 | 1);
                                ch2.f(list, d17Var5, i, i2, sr9Var, f3, i10, (uu5) obj, iK, i5);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i16 | 1);
                                ch2.f(list, d17Var5, i, i2, sr9Var, f3, i10, (uu5) obj, iK2, i5);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
        }
        i6 |= 1572864;
        i8 = i3;
        b2 = 0;
        if ((599187 & i6) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i6 & 1, z)) {
            if (i12 != 0) {
                f4 = 36.0f;
            } else {
                f4 = f2;
            }
            if (i7 != 0) {
                i11 = Integer.MAX_VALUE;
            } else {
                i11 = i8;
            }
            if (list.isEmpty()) {
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    return;
                }
                final byte b9 = 0;
                ut5Var = new ut5() { // from class: tg2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b10 = b9;
                        woi woiVar = woi.a;
                        int i16 = i4;
                        switch (b10) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i16 | 1);
                                ch2.f(list, d17Var, i, i2, sr9Var2, f4, i11, (uu5) obj, iK, i5);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i16 | 1);
                                ch2.f(list, d17Var, i, i2, sr9Var2, f4, i11, (uu5) obj, iK2, i5);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                d17Var2 = d17Var;
                float f11 = f4;
                Set set4 = fke.a;
                t5h t5hVarO4 = fke.o(new t5h(d17Var2.a, 0L, null, null, cki.a, 0L, 0L, 0, 1, 0L, null, null, 0, 16711646), 36.0f, 46.0f, po5.z);
                float f12 = i2;
                if (i == 3) {
                    pg1Var = xe8.H;
                } else {
                    pg1Var = xe8.G;
                }
                int i16 = i11;
                dq4.a(sr9Var, new ee0(f12, true, new cc(pg1Var, (byte) 1)), new ee0(12.0f, true, new ds()), null, i16, 0, ul8.N(-1683191915, new ug2(list, f11, t5hVarO4, b2), r7), uu5Var, ((i6 >> 12) & 14) | 1573248 | ((i6 >> 6) & 57344), 40);
                i10 = i16;
                f3 = f11;
            }
            f0dVarW.d = ut5Var;
        }
        d17Var2 = d17Var;
        uu5Var.b0();
        f3 = f2;
        i10 = i8;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b10 = 1;
            final d17 d17Var6 = d17Var2;
            ut5Var = new ut5() { // from class: tg2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b11 = b10;
                    woi woiVar = woi.a;
                    int i17 = i4;
                    switch (b11) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i17 | 1);
                            ch2.f(list, d17Var6, i, i2, sr9Var, f3, i10, (uu5) obj, iK, i5);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i17 | 1);
                            ch2.f(list, d17Var6, i, i2, sr9Var, f3, i10, (uu5) obj, iK2, i5);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    /* JADX WARN: Code duplicated, block: B:80:0x011d  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void g(final rt6 rt6Var, final sr9 sr9Var, float f, long j, final float f2, boolean z, uu5 uu5Var, final int i, final int i2) {
        final float f3;
        int i3;
        long j2;
        int i4;
        int i5;
        int i6;
        boolean z2;
        int i7;
        boolean z3;
        final long j3;
        final boolean z4;
        f0d f0dVarW;
        float f4;
        long j4;
        ma3 ma3Var;
        sr9 sr9VarQ;
        sr9 sr9VarG;
        long j5;
        int i8;
        sr9Var.getClass();
        uu5Var.k0(448075378);
        int i9 = (uu5Var.g(rt6Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i9 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 == 0) {
            if ((i & 384) == 0) {
                f3 = f;
                i9 |= uu5Var.d(f3) ? 256 : 128;
            }
            i3 = i2 & 8;
            if (i3 != 0) {
                i5 = i9 | 3072;
                j2 = j;
            } else {
                j2 = j;
                if (uu5Var.f(j2)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i5 = i9 | i4;
            }
            if ((i & 24576) == 0) {
                if (uu5Var.d(f2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i5 |= i8;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i5 |= i7;
                }
                if ((74899 & i5) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i5 & 1, z3)) {
                    if (i10 != 0) {
                        f4 = 27.0f;
                    } else {
                        f4 = f3;
                    }
                    if (i3 != 0) {
                        j4 = 2594073385365405696L;
                    } else {
                        j4 = j2;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    ma3Var = new ma3(f4);
                    if (f2 > 0.0f) {
                        sr9VarQ = fke.q(sr9Var, f4, f2);
                    } else {
                        sr9VarQ = sr9Var;
                    }
                    sr9VarG = dtk.g(sr9VarQ, ma3Var);
                    if (rt6Var != null) {
                        uu5Var.i0(-144386777);
                        j5 = j4;
                        dq4.e(rt6Var, ual.d(sr9VarG, 1.5f, j4, ma3Var), null, s73.a, null, uu5Var, (i5 & 14) | 24624, 232);
                        uu5Var.r(false);
                    } else {
                        j5 = j4;
                        if (z2) {
                            uu5Var.i0(-144261258);
                            tn1.a(0, uu5Var, v76.w(sr9VarG, 3711107380197457920L, qt.e));
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-144196158);
                            ayc.k(uu5Var, sr9Var);
                            uu5Var.r(false);
                        }
                    }
                    f3 = f4;
                    j3 = j5;
                } else {
                    uu5Var.b0();
                    j3 = j2;
                }
                z4 = z2;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: zg2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ch2.g(rt6Var, sr9Var, f3, j3, f2, z4, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i5 |= 196608;
            z2 = z;
            if ((74899 & i5) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i5 & 1, z3)) {
                if (i10 != 0) {
                    f4 = 27.0f;
                } else {
                    f4 = f3;
                }
                if (i3 != 0) {
                    j4 = 2594073385365405696L;
                } else {
                    j4 = j2;
                }
                if (i6 != 0) {
                    z2 = false;
                }
                ma3Var = new ma3(f4);
                if (f2 > 0.0f) {
                    sr9VarQ = fke.q(sr9Var, f4, f2);
                } else {
                    sr9VarQ = sr9Var;
                }
                sr9VarG = dtk.g(sr9VarQ, ma3Var);
                if (rt6Var != null) {
                    uu5Var.i0(-144386777);
                    j5 = j4;
                    dq4.e(rt6Var, ual.d(sr9VarG, 1.5f, j4, ma3Var), null, s73.a, null, uu5Var, (i5 & 14) | 24624, 232);
                    uu5Var.r(false);
                } else {
                    j5 = j4;
                    if (z2) {
                        uu5Var.i0(-144261258);
                        tn1.a(0, uu5Var, v76.w(sr9VarG, 3711107380197457920L, qt.e));
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-144196158);
                        ayc.k(uu5Var, sr9Var);
                        uu5Var.r(false);
                    }
                }
                f3 = f4;
                j3 = j5;
            } else {
                uu5Var.b0();
                j3 = j2;
            }
            z4 = z2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: zg2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ch2.g(rt6Var, sr9Var, f3, j3, f2, z4, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i9 |= 384;
        f3 = f;
        i3 = i2 & 8;
        if (i3 != 0) {
            i5 = i9 | 3072;
            j2 = j;
        } else {
            j2 = j;
            if (uu5Var.f(j2)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i5 = i9 | i4;
        }
        if ((i & 24576) == 0) {
            if (uu5Var.d(f2)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i5 |= i8;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
            if ((74899 & i5) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i5 & 1, z3)) {
                if (i10 != 0) {
                    f4 = 27.0f;
                } else {
                    f4 = f3;
                }
                if (i3 != 0) {
                    j4 = 2594073385365405696L;
                } else {
                    j4 = j2;
                }
                if (i6 != 0) {
                    z2 = false;
                }
                ma3Var = new ma3(f4);
                if (f2 > 0.0f) {
                    sr9VarQ = fke.q(sr9Var, f4, f2);
                } else {
                    sr9VarQ = sr9Var;
                }
                sr9VarG = dtk.g(sr9VarQ, ma3Var);
                if (rt6Var != null) {
                    uu5Var.i0(-144386777);
                    j5 = j4;
                    dq4.e(rt6Var, ual.d(sr9VarG, 1.5f, j4, ma3Var), null, s73.a, null, uu5Var, (i5 & 14) | 24624, 232);
                    uu5Var.r(false);
                } else {
                    j5 = j4;
                    if (z2) {
                        uu5Var.i0(-144261258);
                        tn1.a(0, uu5Var, v76.w(sr9VarG, 3711107380197457920L, qt.e));
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-144196158);
                        ayc.k(uu5Var, sr9Var);
                        uu5Var.r(false);
                    }
                }
                f3 = f4;
                j3 = j5;
            } else {
                uu5Var.b0();
                j3 = j2;
            }
            z4 = z2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: zg2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ch2.g(rt6Var, sr9Var, f3, j3, f2, z4, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i5 |= 196608;
        z2 = z;
        if ((74899 & i5) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i5 & 1, z3)) {
            if (i10 != 0) {
                f4 = 27.0f;
            } else {
                f4 = f3;
            }
            if (i3 != 0) {
                j4 = 2594073385365405696L;
            } else {
                j4 = j2;
            }
            if (i6 != 0) {
                z2 = false;
            }
            ma3Var = new ma3(f4);
            if (f2 > 0.0f) {
                sr9VarQ = fke.q(sr9Var, f4, f2);
            } else {
                sr9VarQ = sr9Var;
            }
            sr9VarG = dtk.g(sr9VarQ, ma3Var);
            if (rt6Var != null) {
                uu5Var.i0(-144386777);
                j5 = j4;
                dq4.e(rt6Var, ual.d(sr9VarG, 1.5f, j4, ma3Var), null, s73.a, null, uu5Var, (i5 & 14) | 24624, 232);
                uu5Var.r(false);
            } else {
                j5 = j4;
                if (z2) {
                    uu5Var.i0(-144261258);
                    tn1.a(0, uu5Var, v76.w(sr9VarG, 3711107380197457920L, qt.e));
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-144196158);
                    ayc.k(uu5Var, sr9Var);
                    uu5Var.r(false);
                }
            }
            f3 = f4;
            j3 = j5;
        } else {
            uu5Var.b0();
            j3 = j2;
        }
        z4 = z2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: zg2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ch2.g(rt6Var, sr9Var, f3, j3, f2, z4, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void h(String str, d17 d17Var, hf5 hf5Var, boolean z, uu5 uu5Var, int i) {
        int i2;
        boolean z2;
        hf5 hf5Var2;
        d17 d17Var2;
        String str2;
        str.getClass();
        hf5Var.getClass();
        uu5Var.k0(1846458790);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(d17Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var.g(hf5Var) : uu5Var.i(hf5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Float fQ0 = ddg.q0(str);
            ggc ggcVarA = x13.j.a(eh7.q);
            z2 = z;
            rg2 rg2Var = new rg2(fQ0, z2, hf5Var, d17Var, str, (byte) 0);
            hf5Var2 = hf5Var;
            d17Var2 = d17Var;
            str2 = str;
            ick.c(ggcVarA, ul8.N(-1116205466, rg2Var, uu5Var), uu5Var, 56);
        } else {
            z2 = z;
            hf5Var2 = hf5Var;
            d17Var2 = d17Var;
            str2 = str;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sg2(str2, d17Var2, hf5Var2, z2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0225  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ad A[PHI: r0
      0x00ad: PHI (r0v7 ded) = (r0v2 ded), (r0v0 ded) binds: [B:53:0x00b6, B:48:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00df  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:72:0x0100  */
    /* JADX WARN: Code duplicated, block: B:75:0x0115  */
    /* JADX WARN: Code duplicated, block: B:78:0x0145  */
    /* JADX WARN: Code duplicated, block: B:79:0x014b  */
    /* JADX WARN: Code duplicated, block: B:82:0x016f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0172  */
    /* JADX WARN: Code duplicated, block: B:86:0x0193  */
    /* JADX WARN: Code duplicated, block: B:95:0x0208  */
    /* JADX WARN: Code duplicated, block: B:97:0x021a  */
    public static final void i(rke rkeVar, d17 d17Var, lie lieVar, hf5 hf5Var, ded dedVar, boolean z, uu5 uu5Var, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        ded dedVar2;
        boolean z4;
        f0d f0dVarW;
        boolean z5;
        boolean z6;
        int iOrdinal;
        long j;
        long jC;
        float f;
        long jC2;
        ma3 ma3Var;
        sr9 sr9VarF;
        long j2;
        ded dedVar3 = dedVar;
        rkeVar.getClass();
        nz1 nz1Var = rkeVar.b;
        d17Var.getClass();
        lieVar.getClass();
        hf5Var.getClass();
        uu5Var.k0(2024633525);
        int i4 = i | (uu5Var.g(rkeVar) ? 4 : 2) | (uu5Var.g(d17Var) ? 32 : 16) | (uu5Var.g(lieVar) ? 256 : 128) | (uu5Var.g(hf5Var) ? 2048 : 1024);
        if ((i2 & 16) != 0) {
            i3 = 8192;
        } else {
            if ((i & 32768) == 0 ? uu5Var.g(dedVar3) : uu5Var.i(dedVar3)) {
                i3 = 16384;
            } else {
                i3 = 8192;
            }
        }
        int i5 = i4 | i3;
        int i6 = i2 & 32;
        if (i6 == 0) {
            if ((i & 196608) == 0) {
                z2 = z;
                i5 |= uu5Var.h(z2) ? 131072 : 65536;
            }
            if ((74899 & i5) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i5 & 1, z3)) {
                uu5Var.d0();
                if ((i & 1) != 0 || uu5Var.D()) {
                    if ((i2 & 16) != 0) {
                        dedVar3 = a;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    }
                    uu5Var.s();
                    if (rkeVar.n == uk1.t) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    iOrdinal = nz1Var.ordinal();
                    j = -4294967296L;
                    if (iOrdinal == 0) {
                        jC = wl2.c(0.72f, -4294967296L);
                    } else if (iOrdinal == 1) {
                        jC = wl2.c(0.09f, -4294967296L);
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return;
                        }
                        jC = wl2.c(0.08f, -4294967296L);
                    }
                    if (nz1Var == nz1.q) {
                        j = -72057594037927936L;
                        f = 0.06f;
                    } else {
                        f = 0.1f;
                    }
                    jC2 = wl2.c(f, j);
                    ma3Var = new ma3(48.0f);
                    pr9 pr9Var = pr9.q;
                    sr9VarF = ttf.f(pr9Var, 1.0f);
                    if (z5) {
                        sr9VarF = leg.F0(ual.d(v76.w(sr9VarF, jC, ma3Var), 1.5f, jC2, ma3Var), 48.0f);
                    }
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    String str = lieVar.a;
                    float f2 = lieVar.b;
                    if (z6) {
                        j2 = d17Var.b;
                    } else {
                        j2 = d17Var.a;
                    }
                    ded dedVar4 = dedVar3;
                    leg.I(str, null, t(dedVar3, f2, str, j2), null, 2, false, hf5Var.a, 0, null, uu5Var, 24576, 938);
                    if (lieVar.c || !hf5Var.b || z6) {
                        uu5Var.i0(-736727465);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1223152114);
                        String str2 = rkeVar.q;
                        if (str2 == null) {
                            uu5Var.i0(-736990129);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-736990128);
                            sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13);
                            Set set = fke.a;
                            leg.I(str2, sr9VarJ0, fke.o(new t5h(d17Var.b, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 33.0f, 45.0f, po5.z), null, 0, false, 0, 0, null, uu5Var, 48, 1016);
                            uu5Var.r(false);
                        }
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    dedVar2 = dedVar4;
                    z4 = z5;
                } else {
                    uu5Var.b0();
                }
                z5 = z2;
                uu5Var.s();
                if (rkeVar.n == uk1.t) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                iOrdinal = nz1Var.ordinal();
                j = -4294967296L;
                if (iOrdinal == 0) {
                    jC = wl2.c(0.72f, -4294967296L);
                } else if (iOrdinal == 1) {
                    jC = wl2.c(0.09f, -4294967296L);
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return;
                    }
                    jC = wl2.c(0.08f, -4294967296L);
                }
                if (nz1Var == nz1.q) {
                    j = -72057594037927936L;
                    f = 0.06f;
                } else {
                    f = 0.1f;
                }
                jC2 = wl2.c(f, j);
                ma3Var = new ma3(48.0f);
                pr9 pr9Var2 = pr9.q;
                sr9VarF = ttf.f(pr9Var2, 1.0f);
                if (z5) {
                    sr9VarF = leg.F0(ual.d(v76.w(sr9VarF, jC, ma3Var), 1.5f, jC2, ma3Var), 48.0f);
                }
                bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, bo2VarA2);
                tl8.P(akd.x, uu5Var, scbVarM2);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1);
                String str3 = lieVar.a;
                float f3 = lieVar.b;
                if (z6) {
                    j2 = d17Var.b;
                } else {
                    j2 = d17Var.a;
                }
                ded dedVar5 = dedVar3;
                leg.I(str3, null, t(dedVar3, f3, str3, j2), null, 2, false, hf5Var.a, 0, null, uu5Var, 24576, 938);
                if (lieVar.c) {
                    uu5Var.i0(-736727465);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-736727465);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                dedVar2 = dedVar5;
                z4 = z5;
            } else {
                uu5Var.b0();
                dedVar2 = dedVar3;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new bh2(rkeVar, d17Var, lieVar, hf5Var, dedVar2, z4, i, i2, (byte) 0);
            }
        }
        i5 |= 196608;
        z2 = z;
        if ((74899 & i5) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i5 & 1, z3)) {
            uu5Var.d0();
            if ((i & 1) != 0) {
                if ((i2 & 16) != 0) {
                    dedVar3 = a;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            } else {
                if ((i2 & 16) != 0) {
                    dedVar3 = a;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            }
            uu5Var.s();
            if (rkeVar.n == uk1.t) {
                z6 = true;
            } else {
                z6 = false;
            }
            iOrdinal = nz1Var.ordinal();
            j = -4294967296L;
            if (iOrdinal == 0) {
                jC = wl2.c(0.72f, -4294967296L);
            } else if (iOrdinal == 1) {
                jC = wl2.c(0.09f, -4294967296L);
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                jC = wl2.c(0.08f, -4294967296L);
            }
            if (nz1Var == nz1.q) {
                j = -72057594037927936L;
                f = 0.06f;
            } else {
                f = 0.1f;
            }
            jC2 = wl2.c(f, j);
            ma3Var = new ma3(48.0f);
            pr9 pr9Var3 = pr9.q;
            sr9VarF = ttf.f(pr9Var3, 1.0f);
            if (z5) {
                sr9VarF = leg.F0(ual.d(v76.w(sr9VarF, jC, ma3Var), 1.5f, jC2, ma3Var), 48.0f);
            }
            bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarF);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA3);
            tl8.P(akd.x, uu5Var, scbVarM3);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF2);
            String str4 = lieVar.a;
            float f4 = lieVar.b;
            if (z6) {
                j2 = d17Var.b;
            } else {
                j2 = d17Var.a;
            }
            ded dedVar6 = dedVar3;
            leg.I(str4, null, t(dedVar3, f4, str4, j2), null, 2, false, hf5Var.a, 0, null, uu5Var, 24576, 938);
            if (lieVar.c) {
                uu5Var.i0(-736727465);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-736727465);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            dedVar2 = dedVar6;
            z4 = z5;
        } else {
            uu5Var.b0();
            dedVar2 = dedVar3;
            z4 = z2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bh2(rkeVar, d17Var, lieVar, hf5Var, dedVar2, z4, i, i2, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [int] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void j(rke rkeVar, fz1 fz1Var, d17 d17Var, hf5 hf5Var, lie lieVar, uu5 uu5Var, int i) {
        k3b k3bVar;
        int i2;
        boolean z;
        rt6 rt6Var = fz1Var.a;
        uu5Var.k0(857052926);
        int i3 = i | (uu5Var.g(rkeVar) ? 4 : 2) | (uu5Var.g(fz1Var) ? 32 : 16) | (uu5Var.g(d17Var) ? 256 : 128) | (uu5Var.g(hf5Var) ? 2048 : 1024) | (uu5Var.g(lieVar) ? 16384 : 8192);
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            bz1 bz1Var = rkeVar.a;
            boolean z2 = bz1Var == bz1.v;
            boolean z3 = lieVar != null;
            if (z2) {
                k3bVar = !z3 ? new k3b(360, 540) : new k3b(Integer.valueOf(ModuleDescriptor.MODULE_VERSION), 324);
            } else {
                k3bVar = bz1Var == bz1.t ? new k3b(288, 432) : new k3b(264, 396);
            }
            int iIntValue = ((Number) k3bVar.q).intValue();
            int iIntValue2 = ((Number) k3bVar.t).intValue();
            int iA = hf5Var.a(iIntValue);
            int i4 = (iIntValue2 * iA) / iIntValue;
            boolean z4 = rt6Var != null;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
            u03.d.getClass();
            uu5Var.m0();
            boolean z5 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z5) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            boolean z6 = z4;
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            boolean z7 = z2;
            boolean z8 = z3;
            xhd xhdVarA = uhd.a(new ee0(48.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            if (rt6Var != null) {
                uu5Var.i0(-1909203498);
                i2 = iA;
                g(fz1Var.a, ttf.q(pr9Var, iA, i4), 0.0f, 0L, rkeVar.b == nz1.q ? 0.22f : 0.45f, false, uu5Var, 0, 44);
                z = false;
            } else {
                i2 = iA;
                z = false;
                uu5Var.i0(944324042);
            }
            uu5Var.r(z);
            int i5 = (i3 & 14) | ((i3 >> 3) & 112);
            d(rkeVar, d17Var, 5, z6 ? 888 - i2 : 936, hf5Var, !z8, z6 ? i4 : z, (z7 && z8) ? true : z, new xj7(1.0f, true), uu5Var, ((i3 << 3) & 57344) | i5, 0);
            uu5Var.r(true);
            if (lieVar != null) {
                bvc.p(72.0f, -879731194, uu5Var, uu5Var, pr9Var);
                i(rkeVar, d17Var, lieVar, hf5Var, null, false, uu5Var, i5 | ((i3 >> 6) & 896) | (i3 & 7168), 48);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-879631250);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yg2(rkeVar, fz1Var, d17Var, hf5Var, lieVar, i, (byte) 0);
        }
    }

    public static final void k(rke rkeVar, fz1 fz1Var, d17 d17Var, hf5 hf5Var, lie lieVar, uu5 uu5Var, int i) {
        k3b k3bVar;
        uu5Var.k0(-1335319991);
        int i2 = i | (uu5Var.g(rkeVar) ? 4 : 2) | (uu5Var.g(fz1Var) ? 32 : 16) | (uu5Var.g(d17Var) ? 256 : 128) | (uu5Var.g(hf5Var) ? 2048 : 1024) | (uu5Var.g(lieVar) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z = rkeVar.a == bz1.t;
            boolean z2 = lieVar != null;
            if (z) {
                k3bVar = z2 ? new k3b(360, 540) : new k3b(504, 756);
            } else {
                k3bVar = z2 ? new k3b(288, 432) : new k3b(450, 675);
            }
            int iIntValue = ((Number) k3bVar.q).intValue();
            int iIntValue2 = ((Number) k3bVar.t).intValue();
            int iA = hf5Var.a(iIntValue);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            g(fz1Var.a, ttf.q(pr9Var, iA, (iA * iIntValue2) / iIntValue), 0.0f, 0L, rkeVar.b == nz1.q ? 0.22f : 0.45f, false, uu5Var, 0, 44);
            ayc.k(uu5Var, ttf.h(pr9Var, 48.0f));
            int i3 = i2 & 14;
            int i4 = (i2 >> 3) & 112;
            d(rkeVar, d17Var, 3, 936, hf5Var, !z2, 0, false, null, uu5Var, i3 | 3072 | i4 | ((i2 << 3) & 57344), 448);
            if (lieVar != null) {
                bvc.p(72.0f, -1789611961, uu5Var, uu5Var, pr9Var);
                i(rkeVar, d17Var, lieVar, hf5Var, null, false, uu5Var, i3 | i4 | ((i2 >> 6) & 896) | (i2 & 7168), 48);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1789512017);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yg2(rkeVar, fz1Var, d17Var, hf5Var, lieVar, i, (byte) 1);
        }
    }

    public static final void l(String str, d17 d17Var, int i, int i2, bz1 bz1Var, boolean z, boolean z2, uu5 uu5Var, int i3) {
        int i4;
        List listO;
        int i5;
        int i6 = i2;
        str.getClass();
        uu5Var.k0(-1563231619);
        if ((i3 & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var.g(d17Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= uu5Var.e(i) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= uu5Var.e(i6) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= uu5Var.e(bz1Var.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= uu5Var.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= uu5Var.h(z2) ? 1048576 : 524288;
        }
        if (uu5Var.Y(i4 & 1, (599187 & i4) != 599186)) {
            c5h c5hVarS = zsk.S(0, 1, uu5Var);
            int i7 = i4 & 14;
            boolean z3 = (i7 == 4) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384) | ((458752 & i4) == 131072) | ((i4 & 3670016) == 1048576);
            Object objT = uu5Var.T();
            double d = -0.015d;
            if (z3 || objT == a13.a) {
                Float fValueOf = Float.valueOf(60.0f);
                int i8 = bz1Var == bz1.v ? 2 : 3;
                if (z2) {
                    listO = bn1.N(fValueOf);
                } else {
                    listO = z ? bn1.O(Float.valueOf(78.0f), Float.valueOf(66.0f), fValueOf) : bn1.O(Float.valueOf(72.0f), fValueOf);
                }
                List list = listO;
                Iterator it = ql2.H0(list).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i5 = i7;
                        float fFloatValue = ((Number) ql2.S0(list)).floatValue();
                        objT = new aeh(fFloatValue, 6.0f + fFloatValue, i8);
                        break;
                    }
                    float fFloatValue2 = ((Number) it.next()).floatValue();
                    Set set = fke.a;
                    float f = 6.0f + fFloatValue2;
                    int i9 = i8;
                    c5h c5hVar = c5hVarS;
                    i5 = i7;
                    if (c5h.a(c5hVar, str, fke.o(new t5h(0L, 0L, null, null, cki.a, fke.r(str, d), 0L, 0, 0, 0L, null, null, 0, 16777055), fFloatValue2, f, po5.A), false, 0, h63.b(0, i6, 0, 0, 13), null, null, 2012).b.f <= 2) {
                        objT = new aeh(fFloatValue2, f, 2);
                        break;
                    }
                    c5hVarS = c5hVar;
                    i8 = i9;
                    i7 = i5;
                    d = -0.015d;
                    i6 = i2;
                }
                uu5Var.t0(objT);
            } else {
                i5 = i7;
            }
            aeh aehVar = (aeh) objT;
            Set set2 = fke.a;
            leg.I(str, null, fke.o(new t5h(d17Var.a, 0L, null, null, cki.a, fke.r(str, -0.015d), 0L, i, 0, 0L, null, null, 0, 16744286), aehVar.a, aehVar.b, po5.A), null, 2, false, aehVar.c, 0, null, uu5Var, i5 | 24576, 938);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new b20(str, d17Var, i, i2, bz1Var, z, z2, i3);
        }
    }

    public static final int m(c5h c5hVar, List list, int i, int i2) {
        c5hVar.getClass();
        Set set = fke.a;
        t5h t5hVarO = fke.o(new t5h(0L, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777183), 36.0f, 46.0f, po5.z);
        Iterator it = list.iterator();
        int iR = 0;
        while (it.hasNext()) {
            nke nkeVar = (nke) it.next();
            float f = i;
            float f2 = 1.0f;
            switch (nkeVar.a) {
                case t:
                    f2 = 1.98f;
                    break;
                case u:
                    f2 = 0.98f;
                    break;
                case v:
                case w:
                case x:
                case y:
                    break;
                case z:
                    f2 = 0.92f;
                    break;
                default:
                    qp3.c();
                    return 0;
            }
            iR += ul8.R(f2 * f) + 12 + ((int) (c5h.a(c5hVar, nkeVar.b, t5hVarO, false, 0, h63.b(0, 0, 0, 0, 15), null, null, 2004).c >> 32));
        }
        int size = list.size() - 1;
        return (i2 * (size >= 0 ? size : 0)) + iR;
    }

    public static final fv7 n(float f, long j) {
        k3b[] k3bVarArr = new k3b[11];
        for (int i = 0; i < 11; i++) {
            float f2 = i / 10.0f;
            k3bVarArr[i] = new k3b(Float.valueOf(((1.0f - f) * f2) + f), new wl2(wl2.c(((((6.0f * f2) - 15.0f) * f2) + 10.0f) * f2 * f2 * f2, j)));
        }
        return pp6.B(k3bVarArr);
    }

    public static final String o(int i, c5h c5hVar, t5h t5hVar, String str) {
        c5hVar.getClass();
        if (!p(i, c5hVar, t5hVar, str)) {
            int iZ0 = xcg.Z0(str, ' ', 0, 6);
            while (iZ0 > 0) {
                String strSubstring = str.substring(0, iZ0);
                char[] cArr = b;
                String strD = bjb.D(xcg.A1(strSubstring, Arrays.copyOf(cArr, cArr.length)), "…");
                if (p(i, c5hVar, t5hVar, strD)) {
                    return strD;
                }
                iZ0 = xcg.Z0(str, ' ', iZ0 - 1, 4);
            }
        }
        return str;
    }

    public static final boolean p(int i, c5h c5hVar, t5h t5hVar, String str) {
        return !c5h.a(c5hVar, str, t5hVar, false, 1, h63.b(0, i, 0, 0, 13), null, null, 1988).e();
    }

    public static final b40 q(String str, d17 d17Var, int i) {
        str.getClass();
        z30 z30Var = new z30();
        int i2 = z30Var.i(new f2g(0L, qt.D(i), po5.A, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65529));
        try {
            z30Var.d(str);
            z30Var.g(i2);
            int i3 = z30Var.i(new f2g(wl2.c(0.6f, d17Var.a), qt.D(33), (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65532));
            try {
                z30Var.d("/10");
                return z30Var.j();
            } finally {
                z30Var.g(i3);
            }
        } catch (Throwable th) {
            z30Var.g(i2);
            throw th;
        }
    }

    public static final t5h r(d17 d17Var) {
        Set set = fke.a;
        kn5 kn5Var = cki.a;
        return new t5h(d17Var.a, 0L, po5.z, null, kn5Var, 0L, 0L, 0, 1, 0L, null, null, 0, 16711642);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r25v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v5, types: [mp4] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final j27 s(rke rkeVar, ded dedVar, int i, int i2, boolean z, uu5 uu5Var, int i3, int i4) {
        int iIntValue;
        int i5;
        int iMin;
        ?? arrayList;
        Object obj;
        c5h c5hVar;
        ded dedVar2 = dedVar;
        String str = rkeVar.m;
        dedVar2.getClass();
        List list = dedVar2.a;
        ?? r9 = 0;
        boolean z2 = (i4 & 16) != 0;
        boolean z3 = (i4 & 32) != 0 ? false : z;
        c5h c5hVarS = zsk.S(0, 1, uu5Var);
        if (str == null) {
            iMin = 0;
        } else {
            Integer num = rkeVar.p;
            if (num != null) {
                iIntValue = num.intValue();
                i5 = i2;
            } else {
                iIntValue = i2;
                i5 = iIntValue;
            }
            iMin = Math.min(i5, iIntValue);
        }
        boolean zE = uu5Var.e(iMin) | uu5Var.h(z3);
        Object objT = uu5Var.T();
        char c = 2;
        jy1 jy1Var = a13.a;
        if (zE || objT == jy1Var) {
            if (z3) {
                List list2 = tz1.a;
                arrayList = new ArrayList(rl2.t0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new hf5(iMin, false, ((Number) it.next()).floatValue(), 22));
                }
            } else {
                arrayList = mp4.q;
            }
            List list3 = tz1.a;
            pw7 pw7VarW = bn1.w();
            pw7VarW.add(new hf5(iMin, false, 0.0f, 30));
            pw7VarW.add(new hf5(iMin, false, 0.0f, 28));
            int i6 = iMin - 1;
            for (int i7 = 1; i7 < i6; i7 = 1) {
                pw7VarW.add(new hf5(i6, false, 0.0f, 28));
                i6--;
            }
            int iMin2 = Math.min(iMin, 2);
            pw7VarW.add(new hf5(iMin2, true, 0.0f, 24));
            Iterator it2 = tz1.b.iterator();
            while (it2.hasNext()) {
                pw7VarW.add(new hf5(iMin2, true, ((Number) it2.next()).floatValue(), 16));
                c = c;
            }
            ArrayList arrayListF1 = ql2.f1(arrayList, bn1.n(pw7VarW));
            uu5Var.t0(arrayListF1);
            obj = arrayListF1;
        } else {
            obj = objT;
        }
        List<hf5> list4 = (List) obj;
        int i8 = i - (z2 ? 96 : 0);
        uu5Var.i0(1619717872);
        ArrayList arrayList2 = new ArrayList(rl2.t0(list4, 10));
        for (hf5 hf5Var : list4) {
            boolean z4 = ((((uu5Var.g(str) ? 1 : 0) | ((((i3 & 112) ^ 48) <= 32 || !uu5Var.g(dedVar2)) ? r9 : 1)) | (uu5Var.e(i8) ? 1 : 0)) == true ? 1 : 0) | (uu5Var.e(hf5Var.a) ? 1 : 0);
            Object objT2 = uu5Var.T();
            if (z4 != 0 || objT2 == jy1Var) {
                if (str != null) {
                    int i9 = hf5Var.a;
                    str.getClass();
                    int iZ0 = xcg.Z0(str, ' ', r9, 6);
                    String string = (iZ0 <= 0 || iZ0 >= str.length() + (-1)) ? str : xcg.i1(str, iZ0, iZ0 + 1, " ").toString();
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            c5h c5hVar2 = c5hVarS;
                            String str2 = string;
                            c5hVar = c5hVar2;
                            float fFloatValue = ((Number) list.get(dedVar2.e ? 1 : 0)).floatValue();
                            u4h u4hVarU = u(c5hVar, dedVar2, str, i9, i8, str2, fFloatValue);
                            String str3 = str;
                            ?? r14 = r9;
                            while (true) {
                                if (r14 >= 8) {
                                    objT2 = new lie(fFloatValue, str3, true);
                                    break;
                                }
                                q1a q1aVar = u4hVarU.b;
                                String strA1 = xcg.A1(str3.substring(0, zsk.u(q1aVar.c(q1aVar.f - 1, true), 0, str3.length())), 8230, ' ', 160);
                                c5h c5hVar3 = c5hVar;
                                int iZ1 = xcg.Z0(strA1, ' ', 0, 6);
                                if (iZ1 <= strA1.length() / 2) {
                                    iZ1 = strA1.length();
                                }
                                String strSubstring = strA1.substring(0, iZ1);
                                char[] cArr = b;
                                String strD = bjb.D(xcg.A1(strSubstring, Arrays.copyOf(cArr, cArr.length)), "…");
                                c5hVar = c5hVar3;
                                u4h u4hVarU2 = u(c5hVar, dedVar, str, i9, i8, strD, fFloatValue);
                                if (!u4hVarU2.f()) {
                                    objT2 = new lie(fFloatValue, strD, true);
                                    break;
                                }
                                str3 = strD;
                                u4hVarU = u4hVarU2;
                                r14++;
                            }
                        } else {
                            float fFloatValue2 = ((Number) it3.next()).floatValue();
                            c5h c5hVar4 = c5hVarS;
                            String str4 = string;
                            c5hVar = c5hVar4;
                            if (!u(c5hVar, dedVar2, str, i9, i8, str4, fFloatValue2).f()) {
                                objT2 = new lie(fFloatValue2, str4, r9);
                                break;
                            }
                            c5hVarS = c5hVar;
                            string = str4;
                        }
                    }
                } else {
                    c5hVar = c5hVarS;
                    objT2 = null;
                }
                uu5Var.t0(objT2);
            } else {
                c5hVar = c5hVarS;
            }
            arrayList2.add((lie) objT2);
            dedVar2 = dedVar;
            c5hVarS = c5hVar;
            r9 = 0;
        }
        uu5Var.r(r9);
        return new j27(arrayList2, list4);
    }

    public static final t5h t(ded dedVar, float f, String str, long j) {
        long jM;
        Set set = fke.a;
        kn5 kn5Var = cki.a;
        long jM2 = qt.M(f, 4294967296L);
        po5 po5Var = dedVar.c;
        long jR = fke.r(str, dedVar.d);
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                jM = qt.M(dedVar.b, 8589934592L);
                break;
            }
            char cCharAt = str.charAt(i);
            if ((1536 <= cCharAt && cCharAt < 1792) || ((3584 <= cCharAt && cCharAt < 3712) || (2304 <= cCharAt && cCharAt < 2432))) {
                jM = qt.z(1.6d);
                break;
            }
            i++;
        }
        long j2 = jM;
        vu7.a(0.5f);
        return new t5h(j, jM2, po5Var, null, kn5Var, jR, 0L, 5, 3, j2, null, new yu7(0.5f, 0, 0), 0, 15499096);
    }

    public static final u4h u(c5h c5hVar, ded dedVar, String str, int i, int i2, String str2, float f) {
        return c5h.a(c5hVar, str2, t(dedVar, f, str, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u)), false, i, h63.b(0, i2, 0, 0, 13), null, null, 1992);
    }

    public static final long v(nz1 nz1Var, fz1 fz1Var, uu5 uu5Var) {
        Object vy1Var;
        long j;
        rt6 rt6Var = fz1Var.a;
        boolean zG = uu5Var.g(rt6Var);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            if (rt6Var != null) {
                iji ijiVarE = d77.e(ez1.m(rt6Var));
                double dDoubleValue = ((Number) ijiVarE.q).doubleValue();
                double dDoubleValue2 = ((Number) ijiVarE.t).doubleValue();
                Long lM = d77.m(dDoubleValue, Math.min(dDoubleValue2, 0.35d), 0.92d, 3174841411L);
                long jLongValue = lM != null ? lM.longValue() : 4294045932L;
                Long lM2 = d77.m(dDoubleValue, Math.min(dDoubleValue2, 0.3d), 0.12d, 2834033653L);
                vy1Var = new vy1(jLongValue, lM2 != null ? lM2.longValue() : 4279111184L);
            } else {
                vy1Var = d77.b;
            }
            objT = vy1Var;
            uu5Var.t0(objT);
        }
        vy1 vy1Var2 = (vy1) objT;
        int iOrdinal = nz1Var.ordinal();
        if (iOrdinal == 0) {
            j = vy1Var2.a;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return -72057594037927936L;
                }
                qp3.c();
                return 0L;
            }
            j = vy1Var2.b;
        }
        return j << 32;
    }
}
