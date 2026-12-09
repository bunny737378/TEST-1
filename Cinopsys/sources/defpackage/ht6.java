package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ht6 {
    public static final jt6 a = new jt6(120, 45.0f, 30, 45.0f, 54.0f, 36.0f, 45.0f, 36);
    public static final jt6 b = new jt6(84, 33.0f, 24, 36.0f, 42.0f, 33.0f, 42.0f, 30);
    public static final fv7 c = new fv7(bn1.O(new wl2(-2582319021948928L), new wl2(-15316012291325952L), new wl2(-3419983673556992L)), null, 0, 9187343241974906880L);
    public static final long d = -2893914604306432L;
    public static final long e = -20964388206804992L;
    public static final long f = -60204858690502656L;

    public static final void a(final String str, final rt6 rt6Var, final long j, final jt6 jt6Var, final boolean z, final boolean z2, uu5 uu5Var, final int i) {
        sr9 sr9VarD;
        boolean z3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1914944433);
        int i2 = (i & 6) == 0 ? (uu5Var2.g(str) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var2.g(rt6Var) : uu5Var2.i(rt6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.f(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.g(jt6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var2.h(z2) ? 131072 : 65536;
        }
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            float f2 = jt6Var.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, f2);
            jhd jhdVar = khd.a;
            int i3 = i2;
            sr9 sr9VarW = v76.w(dtk.g(sr9VarP, jhdVar), wl2.c(0.13f, j), qt.e);
            if (z2) {
                uu5Var2.i0(2015607307);
                Object objT = uu5Var2.T();
                if (objT == a13.a) {
                    objT = new et6((byte) 0);
                    uu5Var2.t0(objT);
                }
                sr9VarD = bv3.t(pr9Var, (gt5) objT);
                uu5Var2.r(false);
            } else if (z) {
                uu5Var2.i0(2015616316);
                uu5Var2.r(false);
                sr9VarD = ual.d(pr9Var, 4.5f, j, jhdVar);
            } else {
                uu5Var2.i0(2015618585);
                uu5Var2.r(false);
                sr9VarD = pr9Var;
            }
            sr9 sr9VarK = sr9VarW.K(sr9VarD);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarK);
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
            if (rt6Var != null) {
                uu5Var2.i0(1372066739);
                dq4.e(rt6Var, ttf.d(pr9Var, 1.0f), null, s73.a, null, uu5Var2, ((i3 >> 3) & 14) | 25008, 232);
                uu5Var2.r(false);
                z3 = true;
            } else {
                uu5Var2.i0(1372176076);
                List listL1 = xcg.l1(str, new char[]{' '}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listL1) {
                    if (!xcg.X0((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                String upperCase = ql2.R0(ql2.q1(arrayList, 2), "", null, null, new et6((byte) 1), 30).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                Set set = fke.a;
                t5h t5hVar = new t5h(j, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182);
                float f3 = jt6Var.b;
                leg.I(upperCase, null, fke.o(t5hVar, f3, 1.2f * f3, po5.A), null, 0, false, 0, 0, null, uu5Var, 0, 1018);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                z3 = true;
            }
            uu5Var2.r(z3);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ft6
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    ht6.a(str, rt6Var, j, jt6Var, z, z2, (uu5) obj2, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0119  */
    /* JADX WARN: Code duplicated, block: B:101:0x011b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0130  */
    /* JADX WARN: Code duplicated, block: B:111:0x0168  */
    /* JADX WARN: Code duplicated, block: B:112:0x016e  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:117:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x0103  */
    /* JADX WARN: Code duplicated, block: B:92:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x0116  */
    public static final void b(final String str, final String str2, final rt6 rt6Var, final long j, final d17 d17Var, final jt6 jt6Var, boolean z, cz2 cz2Var, final boolean z2, String str3, uu5 uu5Var, final int i, final int i2) {
        int i3;
        jt6 jt6Var2;
        boolean z3;
        int i4;
        cz2 cz2Var2;
        int i5;
        int i6;
        int i7;
        boolean z4;
        final String str4;
        final cz2 cz2Var3;
        final boolean z5;
        f0d f0dVarW;
        String str5;
        boolean z6;
        int i8;
        d17Var.getClass();
        uu5Var.k0(-651301302);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? uu5Var.g(rt6Var) : uu5Var.i(rt6Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.f(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.g(d17Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            jt6Var2 = jt6Var;
            i3 |= uu5Var.g(jt6Var2) ? 131072 : 65536;
        } else {
            jt6Var2 = jt6Var;
        }
        int i9 = 1572864 | i3;
        int i10 = i2 & 128;
        if (i10 == 0) {
            if ((12582912 & i) == 0) {
                z3 = z;
                i9 |= uu5Var.h(z3) ? 8388608 : 4194304;
            }
            i4 = i2 & 256;
            if (i4 != 0) {
                i9 |= 100663296;
                cz2Var2 = cz2Var;
            } else {
                cz2Var2 = cz2Var;
                if ((i & 100663296) == 0) {
                    if (uu5Var.i(cz2Var2)) {
                        i5 = 67108864;
                    } else {
                        i5 = 33554432;
                    }
                    i9 |= i5;
                }
            }
            if ((i & 805306368) == 0) {
                if (uu5Var.h(z2)) {
                    i8 = 536870912;
                } else {
                    i8 = 268435456;
                }
                i9 |= i8;
            }
            i6 = i2 & 1024;
            if (i6 != 0) {
                i7 = 6;
            } else if (uu5Var.g(str3)) {
                i7 = 4;
            } else {
                i7 = 2;
            }
            if ((i9 & 306783379) == 306783378 || (i7 & 3) != 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i9 & 1, z4)) {
                if (i10 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    cz2Var3 = null;
                } else {
                    cz2Var3 = cz2Var2;
                }
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                Set set = fke.a;
                kn5 kn5Var = cki.a;
                if (!xcg.X0(str) && str2 == null && rt6Var == null && str5 == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
                bo2 bo2VarA = zn2.a(new ee0(24.0f, true, new ds()), xe8.G, uu5Var, 6);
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
                int i11 = i9 << 3;
                c(str, str2, str5, rt6Var, j, d17Var, jt6Var2, z5, cz2Var3, z2, z6, kn5Var, uu5Var, (i9 & 126) | ((i7 << 6) & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (i11 & 3670016) | (29360128 & i9) | (234881024 & i9) | (i9 & 1879048192));
                uu5Var.i0(-2043145525);
                uu5Var.r(false);
                uu5Var.r(true);
                str4 = str5;
            } else {
                uu5Var.b0();
                str4 = str3;
                cz2Var3 = cz2Var2;
                z5 = z3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ct6
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        ht6.b(str, str2, rt6Var, j, d17Var, jt6Var, z5, cz2Var3, z2, str4, (uu5) obj, iK, i2);
                        return woi.a;
                    }
                };
            }
        }
        i9 = 14155776 | i3;
        z3 = z;
        i4 = i2 & 256;
        if (i4 != 0) {
            i9 |= 100663296;
            cz2Var2 = cz2Var;
        } else {
            cz2Var2 = cz2Var;
            if ((i & 100663296) == 0) {
                if (uu5Var.i(cz2Var2)) {
                    i5 = 67108864;
                } else {
                    i5 = 33554432;
                }
                i9 |= i5;
            }
        }
        if ((i & 805306368) == 0) {
            if (uu5Var.h(z2)) {
                i8 = 536870912;
            } else {
                i8 = 268435456;
            }
            i9 |= i8;
        }
        i6 = i2 & 1024;
        if (i6 != 0) {
            i7 = 6;
        } else if (uu5Var.g(str3)) {
            i7 = 4;
        } else {
            i7 = 2;
        }
        if ((i9 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (uu5Var.Y(i9 & 1, z4)) {
            if (i10 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                cz2Var3 = null;
            } else {
                cz2Var3 = cz2Var2;
            }
            if (i6 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            Set set2 = fke.a;
            kn5 kn5Var2 = cki.a;
            if (!xcg.X0(str)) {
                z6 = false;
            } else {
                z6 = false;
            }
            sr9 sr9VarF2 = ttf.f(pr9.q, 1.0f);
            bo2 bo2VarA2 = zn2.a(new ee0(24.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF2);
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
            int i12 = i9 << 3;
            c(str, str2, str5, rt6Var, j, d17Var, jt6Var2, z5, cz2Var3, z2, z6, kn5Var2, uu5Var, (i9 & 126) | ((i7 << 6) & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (i12 & 3670016) | (29360128 & i9) | (234881024 & i9) | (i9 & 1879048192));
            uu5Var.i0(-2043145525);
            uu5Var.r(false);
            uu5Var.r(true);
            str4 = str5;
        } else {
            uu5Var.b0();
            str4 = str3;
            cz2Var3 = cz2Var2;
            z5 = z3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ct6
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    ht6.b(str, str2, rt6Var, j, d17Var, jt6Var, z5, cz2Var3, z2, str4, (uu5) obj, iK, i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void c(final String str, final String str2, final String str3, final rt6 rt6Var, final long j, final d17 d17Var, final jt6 jt6Var, final boolean z, ut5 ut5Var, final boolean z2, final boolean z3, final kn5 kn5Var, uu5 uu5Var, final int i) {
        int i2;
        final ut5 ut5Var2;
        uu5 uu5Var2;
        float f2;
        boolean z4;
        boolean z5;
        String strF1;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(834902640);
        if ((i & 6) == 0) {
            i2 = (uu5Var3.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var3.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var3.g(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? uu5Var3.g(rt6Var) : uu5Var3.i(rt6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var3.f(j) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= uu5Var3.g(d17Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= uu5Var3.g(jt6Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= uu5Var3.h(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= uu5Var3.i(ut5Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= uu5Var3.h(z2) ? 536870912 : 268435456;
        }
        int i3 = i2;
        if (uu5Var3.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (((uu5Var3.h(z3) ? (char) 4 : (char) 2) | (uu5Var3.g(kn5Var) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            t5h t5hVar = new t5h(d17Var.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182);
            float f3 = jt6Var.f;
            byte b2 = jt6Var.c;
            byte b3 = jt6Var.a;
            t5h t5hVarO = fke.o(t5hVar, f3, jt6Var.g, po5.y);
            t5h t5hVarO2 = fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), jt6Var.d, jt6Var.e, po5.z);
            c5h c5hVarS = zsk.S(0, 1, uu5Var3);
            boolean z6 = b3 <= 84;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var3, 48);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarF);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z7 = uu5Var3.T;
            za7 za7Var = ci7.l0;
            if (z7) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var3, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var3, sr9VarF0);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarJ = ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), z3 ? 0.0f : b3, 0.0f, 2);
            xhd xhdVarA2 = uhd.a(new ee0(b2, true, new ds()), xe8.E, uu5Var3, 48);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarJ);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, xhdVarA2);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF1);
            if (z3) {
                uu5Var2 = uu5Var3;
                f2 = 1.0f;
                uu5Var2.i0(1231710554);
                uu5Var2.r(false);
            } else {
                uu5Var3.i0(1231585624);
                if (xcg.X0(str)) {
                    strF1 = xcg.f1(str2 == null ? "" : str2, "@");
                } else {
                    strF1 = str;
                }
                int i4 = i3 >> 9;
                f2 = 1.0f;
                a(strF1, rt6Var, j, jt6Var, z, z2, uu5Var3, ((i3 >> 6) & 1008) | (i4 & 7168) | (i4 & 57344) | ((i3 >> 12) & 458752));
                uu5Var2 = uu5Var3;
                uu5Var2.r(false);
            }
            if (f2 <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            uu5 uu5Var4 = uu5Var2;
            qt.a(new xj7(f2 > Float.MAX_VALUE ? Float.MAX_VALUE : f2, true), null, ul8.N(393715218, new o10(str2, str3, z2, jt6Var, z6, str, t5hVarO2, t5hVarO, c5hVarS), uu5Var2), uu5Var4, 3072, 6);
            uu5Var3 = uu5Var4;
            uu5Var3.r(true);
            if (ut5Var != null) {
                uu5Var3.i0(-681160691);
                sr9 sr9VarJ0 = leg.J0(pr9Var, 48 - b2, 0.0f, 0.0f, 0.0f, 14);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode3 = Long.hashCode(uu5Var3.U);
                scb scbVarM3 = uu5Var3.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarJ0);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var, uu5Var3, wa9VarC);
                tl8.P(e00Var2, uu5Var3, scbVarM3);
                tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                tl8.P(e00Var4, uu5Var3, sr9VarF2);
                ut5Var2 = ut5Var;
                ut5Var2.p(uu5Var3, Integer.valueOf((i3 >> 24) & 14));
                z4 = true;
                uu5Var3.r(true);
                z5 = false;
            } else {
                ut5Var2 = ut5Var;
                z4 = true;
                z5 = false;
                uu5Var3.i0(358917526);
            }
            uu5Var3.r(z5);
            uu5Var3.r(z4);
        } else {
            ut5Var2 = ut5Var;
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: dt6
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    ht6.c(str, str2, str3, rt6Var, j, d17Var, jt6Var, z, ut5Var2, z2, z3, kn5Var, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final boolean d(int i, c5h c5hVar, t5h t5hVar, String str) {
        return !c5h.a(c5hVar, str, t5hVar, false, 1, h63.b(0, i, 0, 0, 13), null, null, 1988).e();
    }

    public static final void e(final String str, final t5h t5hVar, final Integer num, int i, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        int i5;
        final int i6;
        uu5Var.k0(-2076824321);
        int i7 = (uu5Var.g(str) ? 4 : 2) | i2 | (uu5Var.g(t5hVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i7 |= uu5Var.g(num) ? 256 : 128;
        }
        int i8 = i3 & 8;
        if (i8 != 0) {
            i5 = i7 | 3072;
            i4 = i;
        } else {
            i4 = i;
            i5 = i7 | (uu5Var.e(i4) ? 2048 : 1024);
        }
        if (uu5Var.Y(i5 & 1, (i5 & 1171) != 1170)) {
            if (i8 != 0) {
                i4 = 1;
            }
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            int i9 = i4;
            leg.I(str, bvc.h(uu5Var, sr9VarF0, akd.w, 1.0f, false), t5hVar, null, 2, false, i9, 0, null, uu5Var, (i5 & 14) | 24576 | ((i5 << 3) & 896) | ((i5 << 9) & 3670016), 936);
            if (num != null) {
                b3.r(9.0f, -288778560, uu5Var, uu5Var, pr9Var);
                f(num.intValue(), 0, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-288687265);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            i6 = i9;
        } else {
            uu5Var.b0();
            i6 = i4;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: gt6
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ht6.e(str, t5hVar, num, i6, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void f(float f2, int i, uu5 uu5Var) {
        uu5Var.k0(340618986);
        int i2 = (uu5Var.d(f2) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9 sr9VarP = ttf.p(pr9.q, f2);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new et6((byte) 2);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarP, (gt5) objT, uu5Var, 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pf0(f2, i, (byte) 4);
        }
    }
}
