package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bbg {
    public static final fv7 a = new fv7(bn1.O(new wl2(-147205709103104L), new wl2(-64609193033728L)), null, 0, 2139095040);
    public static final long b = -87763361726464L;
    public static final List c = bn1.O(new nn4(-9.0f, 30.0f, 0.0f, 2.2f), new nn4(-3.0f, 38.0f, 0.08f, 1.8f), new nn4(5.0f, 34.0f, 0.02f, 2.4f), new nn4(11.0f, 28.0f, 0.14f, 1.6f), new nn4(1.0f, 42.0f, 0.2f, 1.4f), new nn4(-12.0f, 24.0f, 0.24f, 1.8f));

    /* JADX WARN: Code duplicated, block: B:93:0x037e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0384  */
    /* JADX WARN: Code duplicated, block: B:99:0x03ab  */
    public static final void a(ls9 ls9Var, et5 et5Var, sr9 sr9Var, Integer num, et5 et5Var2, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var3;
        uu5 uu5Var2;
        Object rydVar;
        c4b c4bVar;
        Integer num2;
        jy1 jy1Var;
        pr9 pr9Var;
        boolean z;
        boolean zI;
        Object objT;
        int i3;
        ls9 ls9Var2 = ls9Var;
        et5Var.getClass();
        uu5Var.k0(-533641240);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(ls9Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(num) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            et5Var3 = et5Var2;
            i2 |= uu5Var.i(et5Var3) ? 16384 : 8192;
        } else {
            et5Var3 = et5Var2;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Object objT2 = uu5Var.T();
            jy1 jy1Var2 = a13.a;
            if (objT2 == jy1Var2) {
                objT2 = new c4b(0);
                uu5Var.t0(objT2);
            }
            c4b c4bVar2 = (c4b) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var2) {
                objT3 = bf3.a(0.0f);
                uu5Var.t0(objT3);
            }
            yz yzVar = (yz) objT3;
            boolean zF = g06.f(uu5Var);
            boolean z2 = ((i2 & 7168) == 2048) | ((i2 & 57344) == 16384);
            Object objT4 = uu5Var.T();
            ja3 ja3Var = null;
            if (z2 || objT4 == jy1Var2) {
                et5 et5Var4 = et5Var3;
                c4bVar = c4bVar2;
                num2 = num;
                rydVar = new ryd(num2, et5Var4, c4bVar, ja3Var, (byte) 9);
                uu5Var.t0(rydVar);
            } else {
                num2 = num;
                c4bVar = c4bVar2;
                rydVar = objT4;
            }
            jn4.h((ut5) rydVar, uu5Var, num2);
            Integer numValueOf = Integer.valueOf(c4bVar.h());
            boolean zH = uu5Var.h(zF) | uu5Var.i(yzVar);
            Object objT5 = uu5Var.T();
            if (zH || objT5 == jy1Var2) {
                objT5 = new lb1(zF, (Object) yzVar, (Object) c4bVar, ja3Var, (byte) 13);
                uu5Var.t0(objT5);
            }
            jn4.h((ut5) objT5, uu5Var, numValueOf);
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf2);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            pr9 pr9Var2 = pr9.q;
            if (ls9Var2 == null) {
                uu5Var.i0(-625620265);
                c(0, uu5Var);
                uu5Var.r(false);
                uu5Var2 = uu5Var;
                i3 = 2;
                pr9Var = pr9Var2;
                z = true;
            } else {
                uu5Var.i0(-625484485);
                qg1 qg1Var = xe8.E;
                xe8 xe8Var = jn4.g;
                sr9 sr9VarJ = ttf.j(ttf.f(pr9Var2, 1.0f), 56.0f, 0.0f, 2);
                uu5Var.i0(-625094785);
                uu5Var.r(false);
                sr9 sr9VarH0 = leg.H0(ayc.s(sr9VarJ, false, null, null, null, null, et5Var, 239), 16.0f, 0.0f, 2);
                xhd xhdVarA = uhd.a(xe8Var, qg1Var, uu5Var, 54);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH0);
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
                ee0 ee0Var = new ee0(10.0f, true, new ds());
                sr9 sr9VarJ0 = leg.J0(new xj7(1.0f, true), 0.0f, 0.0f, 12.0f, 0.0f, 11);
                xhd xhdVarA2 = uhd.a(ee0Var, qg1Var, uu5Var, 54);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarJ0);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, xhdVarA2);
                tl8.P(e00Var2, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF2);
                boolean zI2 = uu5Var.i(yzVar);
                Object objT6 = uu5Var.T();
                if (zI2) {
                    jy1Var = jy1Var2;
                } else {
                    jy1Var = jy1Var2;
                    if (objT6 == jy1Var) {
                    }
                    b((et5) objT6, ttf.p(pr9Var2, 34.0f), uu5Var, 48);
                    String strValueOf = String.valueOf(hoe.U(ls9Var.c, uu5Var));
                    zk4 zk4Var = sl8.a;
                    jy1 jy1Var3 = jy1Var;
                    pr9Var = pr9Var2;
                    z = true;
                    r4h.b(strValueOf, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.f, uu5Var, 1572864, 24576, 114618);
                    r4h.b(ual.d0(R.string.streak_bar_unit, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, qt.D(14), 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 0, 25008, 108538);
                    uu5Var.r(true);
                    xhd xhdVarA3 = uhd.a(new ee0(10.0f, true, new ds()), qg1Var, uu5Var, 54);
                    int iHashCode4 = Long.hashCode(uu5Var.U);
                    scb scbVarM4 = uu5Var.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, xhdVarA3);
                    tl8.P(e00Var2, uu5Var, scbVarM4);
                    tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF3);
                    ls9Var2 = ls9Var;
                    tdb tdbVar = ls9Var2.b;
                    zI = uu5Var.i(yzVar);
                    objT = uu5Var.T();
                    if (zI || objT == jy1Var3) {
                        objT = new r9(yzVar, (byte) 14);
                        uu5Var.t0(objT);
                    }
                    d(tdbVar, (et5) objT, null, uu5Var, 0);
                    rs6.a(lt4.H(), null, ttf.p(pr9Var, 20.0f), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, 432, 0);
                    uu5Var2 = uu5Var;
                    lra.x(uu5Var2, true, true, false);
                    i3 = 2;
                }
                objT6 = new r9(yzVar, (byte) 13);
                uu5Var.t0(objT6);
                b((et5) objT6, ttf.p(pr9Var2, 34.0f), uu5Var, 48);
                String strValueOf2 = String.valueOf(hoe.U(ls9Var.c, uu5Var));
                zk4 zk4Var2 = sl8.a;
                jy1 jy1Var4 = jy1Var;
                pr9Var = pr9Var2;
                z = true;
                r4h.b(strValueOf2, null, ((pl8) uu5Var.k(zk4Var2)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var2)).b.f, uu5Var, 1572864, 24576, 114618);
                r4h.b(ual.d0(R.string.streak_bar_unit, uu5Var), null, ((pl8) uu5Var.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, qt.D(14), 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var2)).b.n, uu5Var, 0, 25008, 108538);
                uu5Var.r(true);
                xhd xhdVarA4 = uhd.a(new ee0(10.0f, true, new ds()), qg1Var, uu5Var, 54);
                int iHashCode5 = Long.hashCode(uu5Var.U);
                scb scbVarM5 = uu5Var.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var, pr9Var);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, xhdVarA4);
                tl8.P(e00Var2, uu5Var, scbVarM5);
                tb2.x(iHashCode5, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF4);
                ls9Var2 = ls9Var;
                tdb tdbVar2 = ls9Var2.b;
                zI = uu5Var.i(yzVar);
                objT = uu5Var.T();
                if (zI) {
                    objT = new r9(yzVar, (byte) 14);
                    uu5Var.t0(objT);
                } else {
                    objT = new r9(yzVar, (byte) 14);
                    uu5Var.t0(objT);
                }
                d(tdbVar2, (et5) objT, null, uu5Var, 0);
                rs6.a(lt4.H(), null, ttf.p(pr9Var, 20.0f), ((pl8) uu5Var.k(zk4Var2)).a.s, uu5Var, 432, 0);
                uu5Var2 = uu5Var;
                lra.x(uu5Var2, true, true, false);
                i3 = 2;
            }
            jz1.l(leg.H0(pr9Var, 16.0f, 0.0f, i3), 0.0f, wl2.c(0.08f, ((pl8) uu5Var2.k(sl8.a)).a.q), uu5Var2, 6, 2);
            uu5Var2.r(z);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mz0((byte) 8, i, et5Var, (Object) ls9Var2, (Object) sr9Var, (Object) num, (Object) et5Var2);
        }
    }

    public static final void b(et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(-482105170);
        byte b2 = 2;
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new i4c(et5Var, (byte) 11);
                uu5Var.t0(objT);
            }
            sr9 sr9VarR = bv3.r(sr9Var, (gt5) objT);
            boolean z2 = i3 == 4;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new i4c(et5Var, (byte) 12);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarT = bv3.t(sr9VarR, (gt5) objT2);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarT);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            jw6 jw6VarE = wj7.E();
            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
            boolean z3 = i3 == 4;
            Object objT3 = uu5Var.T();
            if (z3 || objT3 == jy1Var) {
                objT3 = new i4c(et5Var, (byte) 13);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarA0 = ick.a0(ick.Z(sr9VarD, (gt5) objT3), 0.0f, 0.0f, 0.99f, 0.0f, 0.0f, null, false, 1048571);
            Object objT4 = uu5Var.T();
            if (objT4 == jy1Var) {
                objT4 = new f9g(b2);
                uu5Var.t0(objT4);
            }
            rs6.a(jw6VarE, null, bv3.t(sr9VarA0, (gt5) objT4), -72057594037927936L, uu5Var, 3120, 0);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xf(et5Var, sr9Var, i, (byte) 9);
        }
    }

    public static final void c(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.k0(-1643049909);
        byte b2 = 1;
        byte b3 = 2;
        if (uu5Var.Y(i & 1, i != 0)) {
            o07 o07VarK0 = s06.k0(0, uu5Var, "streakSkeleton");
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var)).a.G;
            long j2 = ((pl8) uu5Var.k(zk4Var)).a.F;
            l07 l07VarI = ayc.I(ayc.o0(1000, 0, null, 6), i9d.t, 4);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new zji(ee2.M, new uo1(wl2.f(j2), b2));
                uu5Var.t0(objT);
            }
            uu5Var2 = uu5Var;
            m07 m07VarG = s06.g(o07VarK0, new wl2(j), new wl2(j2), (zji) objT, l07VarI, "streakShimmer", uu5Var2, 229384);
            qg1 qg1Var = xe8.E;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.j(ttf.f(pr9Var, 1.0f), 56.0f, 0.0f, 2), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            tn1.a(0, uu5Var2, v76.w(ttf.h(ttf.t(pr9Var, 150.0f), 22.0f), ((wl2) m07VarG.v.getValue()).a, khd.b(6.0f)));
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r8g(i, b3);
        }
    }

    public static final void d(Map map, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        long j;
        long j2;
        long j3;
        sr9 sr9VarR;
        Map map2 = map;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var.k0(1102281952);
        int i2 = i | (uu5Var.g(map2) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | 384;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                gu3 gu3Var = gu3.a;
                objT = gu3.N();
                uu5Var.t0(objT);
            }
            ea8 ea8Var = (ea8) objT;
            boolean zG = uu5Var.g(ea8Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                int iC = ez1.C(ea8Var.b()) - 1;
                eu3.Companion.getClass();
                objT2 = tl8.z(ea8Var, iC, eu3.a);
                uu5Var.t0(objT2);
            }
            ea8 ea8Var2 = (ea8) objT2;
            boolean zG2 = uu5Var.g(ea8Var2);
            Object objT3 = uu5Var.T();
            Object obj2 = objT3;
            if (zG2 || objT3 == obj) {
                u47 u47Var = new u47(0, 6, 1);
                ArrayList arrayList = new ArrayList(rl2.t0(u47Var, 10));
                Iterator it = u47Var.iterator();
                while (true) {
                    t47 t47Var = (t47) it;
                    if (!t47Var.u) {
                        break;
                    }
                    int iNextInt = t47Var.nextInt();
                    eu3.Companion.getClass();
                    arrayList.add(tl8.I(ea8Var2, iNextInt, eu3.a));
                }
                uu5Var.t0(arrayList);
                obj2 = arrayList;
            }
            List list = (List) obj2;
            egc egcVar = sl8.a;
            long j4 = ((pl8) uu5Var.k(egcVar)).a.a;
            long jC = wl2.c(0.55f, ((pl8) uu5Var.k(egcVar)).a.q);
            long jC2 = wl2.c(0.12f, ((pl8) uu5Var.k(egcVar)).a.q);
            xhd xhdVarA = uhd.a(new ee0(3.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            long j5 = j4;
            boolean z = uu5Var.T;
            et5 et5Var2 = ci7.l0;
            if (z) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, xhdVarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            for (Iterator itP = b3.p(uu5Var, sr9VarF0, e00Var, -1102398546, list); itP.hasNext(); itP = itP) {
                ea8 ea8Var3 = (ea8) itP.next();
                ks9 ks9Var = (ks9) map2.get(ea8Var3);
                int i3 = ks9Var != null ? ks9Var.b + ks9Var.a : 0;
                boolean z2 = ea8Var3.compareTo(ea8Var) > 0;
                boolean zEquals = ea8Var3.equals(ea8Var);
                if (z2) {
                    j = 0;
                } else if (i3 > 0) {
                    j = zEquals ? j5 : jC;
                } else {
                    j = jC2;
                }
                if (z2) {
                    j2 = jC2;
                } else if (zEquals) {
                    j2 = j5;
                } else {
                    j2 = i3 > 0 ? jC : 0L;
                }
                rg1 rg1Var = xe8.y;
                ea8 ea8Var4 = ea8Var;
                sr9 sr9VarH = ttf.h(ttf.t(pr9Var, 11.0f), 22.0f);
                if (zEquals) {
                    j3 = j5;
                    sr9VarR = bv3.r(ick.Z(pr9Var, new i4c(et5Var, (byte) 10)), new lf2(et5Var, j3, (byte) 2));
                } else {
                    j3 = j5;
                    sr9VarR = pr9Var;
                }
                sr9 sr9VarD = ual.d(sr9VarH.K(sr9VarR), 1.0f, zEquals ? -4294967296L : 0L, khd.a(50));
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarD);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var2);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, wa9VarC);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF1);
                tn1.a(0, uu5Var, v76.w(ual.d(ttf.h(ttf.f(leg.F0(pr9Var, 2.0f), 1.0f), 18.0f), 0.5f, j2, khd.a(50)), j, khd.a(50)));
                uu5Var.r(true);
                map2 = map;
                j5 = j3;
                ea8Var = ea8Var4;
            }
            uu5Var.r(false);
            uu5Var.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) map, et5Var, (Object) sr9Var2, i, (byte) 29);
        }
    }

    public static final float e(float f) {
        return (float) Math.sin(((float) Math.pow(zsk.t(f, 0.0f, 1.0f), 0.6000000238418579d)) * 3.1415927f);
    }
}
