package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lri {
    public static final List a;
    public static final short b;
    public static final int c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;

    static {
        float f2 = r9g.a;
        zra zraVar = new zra(-60739689493037056L, null, 2);
        zra zraVar2 = new zra(-93458488360960L, nal.o(), 4);
        jw6 jw6VarB = ry1.a;
        if (jw6VarB == null) {
            iw6 iw6Var = new iw6("Filled.ChatBubble", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            h1g h1gVar = new h1g(-72057594037927936L);
            q6b q6bVar = new q6b();
            q6bVar.j(20.0f, 2.0f);
            q6bVar.f(4.0f);
            q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
            q6bVar.o(18.0f);
            q6bVar.i(4.0f, -4.0f);
            q6bVar.g(14.0f);
            q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            q6bVar.n(4.0f);
            q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            q6bVar.c();
            iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
            jw6VarB = iw6Var.b();
            ry1.a = jw6VarB;
        }
        List listO = bn1.O(zraVar, zraVar2, new zra(-52536435101663232L, jw6VarB, 4), new zra(-64890075304951808L, zsk.I(), 4), new zra(-7236878159839232L, jn4.K(), 4), new zra(-56138606992949248L, ul8.A(), 4), new zra(-37401391257354240L, k2a.E(), 4));
        a = listO;
        b = (short) 2900;
        c = 3200;
        float size = ((listO.size() - 1) * 90.0f) + 3000.0f + 1000.0f;
        d = size;
        e = size + 100.0f;
        f = 104.0f;
        g = 176.0f;
        h = 64.0f;
    }

    public static final void a(int i, uu5 uu5Var, boolean z) {
        uu5Var.k0(-1815337815);
        byte b2 = 2;
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.e(R.drawable.ic_wetrakr_icon) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            egc egcVar = sl8.a;
            long j = ((pl8) uu5Var.k(egcVar)).a.a;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = bf3.a(0.0f);
                uu5Var.t0(objT);
            }
            yz yzVar = (yz) objT;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = ((i2 & 14) == 4) | uu5Var.i(yzVar);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new fa(z, yzVar, null, b2);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            boolean zI2 = uu5Var.i(yzVar);
            Object objT3 = uu5Var.T();
            if (zI2 || objT3 == obj) {
                objT3 = new r9(yzVar, (byte) 19);
                uu5Var.t0(objT3);
            }
            et5 et5Var = (et5) objT3;
            rg1 rg1Var = xe8.y;
            float f2 = g;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = ttf.h(pr9Var, f2);
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            et5 et5Var2 = ci7.l0;
            if (z2) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarP = ttf.p(bn1.o0(pr9Var, -2.0f), 170.0f);
            boolean zG = uu5Var.g(et5Var);
            Object objT4 = uu5Var.T();
            if (zG || objT4 == obj) {
                objT4 = new i4c(et5Var, (byte) 25);
                uu5Var.t0(objT4);
            }
            tn1.a(0, uu5Var, v76.v(ick.Z(sr9VarP, (gt5) objT4), new xpc(bn1.O(new wl2(wl2.c(0.9f, j)), new wl2(0L)), null, 9205357640488583168L, Float.POSITIVE_INFINITY), khd.a, 4));
            e(et5Var, ((pl8) uu5Var.k(egcVar)).a.s, uu5Var, 0);
            boolean zG2 = uu5Var.g(et5Var);
            Object objT5 = uu5Var.T();
            if (zG2 || objT5 == obj) {
                objT5 = new i4c(et5Var, (byte) 26);
                uu5Var.t0(objT5);
            }
            sr9 sr9VarZ = ick.Z(pr9Var, (gt5) objT5);
            wa9 wa9VarC2 = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarZ);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            c((i2 >> 3) & 14, uu5Var);
            uu5Var.r(true);
            uu5Var.i0(-374362907);
            Iterator it = bn1.E(a).iterator();
            while (true) {
                t47 t47Var = (t47) it;
                if (!t47Var.u) {
                    break;
                } else {
                    d(t47Var.nextInt(), et5Var, uu5Var, 0);
                }
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kri(i, z);
        }
    }

    public static final void b(gri griVar, s40 s40Var, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        boolean z2 = z;
        uu5Var.k0(-1464198439);
        int i2 = i | (uu5Var.g(griVar) ? 4 : 2) | (uu5Var.g(s40Var) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var), true), 20.0f, 0.0f, 2), 0.0f, 8.0f, 0.0f, 32.0f, 5);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
            int i3 = (i2 >> 6) & 14;
            a(i3, uu5Var, z2);
            ayc.k(uu5Var, ttf.h(pr9Var, 16.0f));
            cz2 cz2VarN = ul8.N(-242341225, new ab(griVar, (byte) 12), uu5Var);
            int i4 = i3 | 432;
            short s = b;
            u6e.u(s, i4, cz2VarN, uu5Var, z2);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            u6e.u(s + 100, i4, ul8.N(-579579840, new ab(griVar, (byte) 13), uu5Var), uu5Var, z2);
            ayc.k(uu5Var, ttf.h(pr9Var, 26.0f));
            bb bbVar = new bb(griVar, et5Var2, et5Var, z2, (byte) 10);
            z2 = z2;
            u6e.u(c, i4, ul8.N(1539471135, bbVar, uu5Var), uu5Var, z2);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hpi(griVar, s40Var, z2, et5Var, et5Var2, i);
        }
    }

    public static final void c(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.k0(1195719611);
        int i2 = (uu5Var.e(R.drawable.ic_wetrakr_icon) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            uu5Var2 = uu5Var;
            rs6.b(ck7.O(R.drawable.ic_wetrakr_icon, i2 & 14, uu5Var), null, ttf.p(pr9.q, h), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), uu5Var2, 3512);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r8g(i, (byte) 21);
        }
    }

    public static final void d(int i, et5 et5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(1877391537);
        byte b2 = 2;
        byte b3 = 4;
        int i3 = (uu5Var.e(i) ? 4 : 2) | i2 | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            zra zraVar = (zra) a.get(i);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = gzf.a(new kf(et5Var, i, (byte) 3));
                uu5Var.t0(objT);
            }
            sr9 sr9VarO0 = bn1.o0(pr9.q, ((Boolean) ((d5g) objT).getValue()).booleanValue() ? -1.0f : 1.0f);
            boolean z = ((i3 & 112) == 32) | ((i3 & 14) == 4);
            Object objT2 = uu5Var.T();
            if (z || objT2 == jy1Var) {
                objT2 = new lf(et5Var, i, b2);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarZ = ick.Z(sr9VarO0, (gt5) objT2);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarZ);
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
            if (zraVar.b != null) {
                uu5Var.i0(86293163);
                r9g.a(zraVar.a, zraVar.b, 0.0f, uu5Var, 384, 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(86374972);
                long j = zraVar.a;
                String str = zraVar.c;
                if (str == null) {
                    str = "";
                }
                r9g.e(j, str, 0.0f, uu5Var, 384, 0);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fz0(i, et5Var, i2, b3);
        }
    }

    public static final void e(et5 et5Var, long j, uu5 uu5Var, int i) {
        uu5Var.k0(283627414);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i | (uu5Var.f(j) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            float f2 = (f * 2.0f) + 0.0f;
            sr9 sr9VarQ = ttf.q(pr9.q, f2, (0.58f * f2) + 0.0f);
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new lf2(et5Var, j, (byte) 3);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarQ, (gt5) objT, uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new eu(et5Var, j, i);
        }
    }

    public static final void f(int i, int i2, uu5 uu5Var, int i3) {
        long jC;
        uu5Var.k0(-1836300253);
        int i4 = (uu5Var.e(i) ? 4 : 2) | i3 | (uu5Var.e(i2) ? 32 : 16);
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 0.0f, 0.0f, 20.0f, 7);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new cc(xe8.H, (byte) 1)), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(208701522);
            int i5 = 0;
            while (i5 < i) {
                sr9 sr9VarG = dtk.g(ttf.p(pr9Var, i5 == i2 ? 8.0f : 6.0f), khd.a);
                if (i5 == i2) {
                    uu5Var.i0(370396406);
                    jC = ((pl8) uu5Var.k(sl8.a)).a.a;
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(370398754);
                    jC = wl2.c(0.25f, ((pl8) uu5Var.k(sl8.a)).a.q);
                    uu5Var.r(false);
                }
                tn1.a(0, uu5Var, v76.w(sr9VarG, jC, qt.e));
                i5++;
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xb(i, i2, i3, (byte) 4);
        }
    }

    public static final void g(gri griVar, List list, wv0 wv0Var, wv0 wv0Var2, gt5 gt5Var, gt5 gt5Var2, uu5 uu5Var, int i) {
        Object obj;
        String str = griVar.a;
        list.getClass();
        wv0Var.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        uu5Var.k0(1749202095);
        int i2 = i | (uu5Var.g(griVar) ? 4 : 2) | (uu5Var.g(list) ? 32 : 16) | (uu5Var.e(wv0Var.ordinal()) ? 256 : 128) | (uu5Var.e(wv0Var2 == null ? -1 : wv0Var2.ordinal()) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(gt5Var2) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            xqe xqeVarJ = i53.J(6, 2, null, uu5Var);
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            hc3 hc3Var = (hc3) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == obj2) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            boolean z = (i2 & 14) == 4;
            Object objT3 = uu5Var.T();
            if (z || objT3 == obj2) {
                List list2 = mri.b;
                if (list2 != null && list2.isEmpty()) {
                    obj = null;
                    break;
                }
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else if (((gri) it.next()).a.equals(str)) {
                        obj = list2;
                        break;
                    }
                }
                objT3 = obj == null ? bn1.N(griVar) : obj;
                uu5Var.t0(objT3);
            }
            List list3 = (List) objT3;
            boolean zG = uu5Var.g(list3);
            Object objT4 = uu5Var.T();
            if (zG || objT4 == obj2) {
                Iterator it2 = list3.iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (((gri) it2.next()).a.equals(str)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                objT4 = Integer.valueOf(i3);
                uu5Var.t0(objT4);
            }
            int iIntValue = ((Number) objT4).intValue();
            boolean zI = uu5Var.i(list3);
            Object objT5 = uu5Var.T();
            if (zI || objT5 == obj2) {
                objT5 = new px3(list3, (byte) 6);
                uu5Var.t0(objT5);
            }
            qx3 qx3VarB = w2b.b(iIntValue, (et5) objT5, uu5Var, 0, 2);
            boolean zI2 = uu5Var.i(hc3Var) | uu5Var.g(xqeVarJ);
            Object objT6 = uu5Var.T();
            if (zI2 || objT6 == obj2) {
                objT6 = new ybg(hc3Var, e4aVar, xqeVarJ);
                uu5Var.t0(objT6);
            }
            sl8.a(null, gt9.a, null, null, ul8.N(1976706332, new tnc(gt5Var2, list3, qx3VarB, xqeVarJ, e4aVar, iIntValue, (ut5) objT6, gt5Var, wv0Var, wv0Var2, list), uu5Var), uu5Var, 24576, 13);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new eqh(griVar, list, wv0Var, wv0Var2, gt5Var, gt5Var2, i);
        }
    }

    public static final double h(int i, float f2) {
        float fB = nl4.c.b(zsk.t((f2 - 1300.0f) / (d - 1300.0f), 0.0f, 1.0f));
        return Math.toRadians((((double) fB) * 360.0d) + ((((double) i) * 360.0d) / ((double) a.size())));
    }
}
