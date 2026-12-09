package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tne {
    public static final List a = bn1.O(new bu0(28, 1, 3, 4, 1, 4, true), new bu0(24, 6, 6, 2, 1, 3, true), new bu0(21, 0, 0, 0, 0, 1, true));

    public static final void a(xn1 xn1Var, int i, et5 et5Var, uu5 uu5Var, int i2) {
        int i3;
        et5Var.getClass();
        uu5Var.k0(-1020266055);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(xn1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            String strD0 = ual.d0(i, uu5Var);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
            po5 po5Var = po5.z;
            long j = ((hc2) uu5Var.k(p6h.g)).i;
            sr9 sr9VarJ0 = leg.J0(xn1Var.a(pr9.q, xe8.B), 0.0f, 0.0f, 0.0f, 18.0f, 7);
            boolean z = (i3 & 896) == 256;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new i4c(et5Var, (byte) 8);
                uu5Var.t0(objT);
            }
            r4h.b(strD0, leg.G0(v76.w(dtk.g(ick.Z(sr9VarJ0, (gt5) objT), khd.a), wl2.c(0.12f, ((pl8) uu5Var.k(zk4Var)).a.a), qt.e), 12.0f, 5.0f), j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131000);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a20((Object) xn1Var, i, (Object) et5Var, i2, (byte) 4);
        }
    }

    public static final void b(final float f, final float f2, uu5 uu5Var, final int i) {
        int i2;
        uu5Var.k0(-985748028);
        if ((i & 6) == 0) {
            i2 = (uu5Var.d(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            tn1.a(0, uu5Var, v76.w(ttf.q(aab.n0(tl8.F(pr9.q, f2, 6.0f), f), 108.0f, 148.0f), wl2.c(0.08f, ((pl8) uu5Var.k(sl8.a)).a.q), new z3g(16.0f, 16.0f, 16.0f, 16.0f)));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: sne
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    tne.b(f, f2, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void c(int i, uu5 uu5Var) {
        uu5Var.k0(858926256);
        if (uu5Var.Y(i & 1, i != 0)) {
            long j = ((pl8) uu5Var.k(sl8.a)).a.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(v76.v(b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.q(pr9Var, 108.0f, 148.0f)), new fv7(bn1.O(new wl2(j), new wl2(wl2.c(0.62f, j))), null, 0L, 2139095040L), null, 6), 10.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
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
            tl8.P(akd.w, uu5Var, sr9VarF1);
            tn1.a(0, uu5Var, v76.w(b3.i(1.0f, ttf.f(pr9Var, 1.0f), true), wl2.c(0.22f, -4294967296L), new z3g(10.0f, 10.0f, 10.0f, 10.0f)));
            ayc.k(uu5Var, ttf.h(pr9Var, 10.0f));
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(pr9Var, 64.0f), 8.0f), wl2.c(0.9f, -4294967296L), khd.b(4.0f)));
            ayc.k(uu5Var, ttf.h(pr9Var, 6.0f));
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(pr9Var, 40.0f), 6.0f), wl2.c(0.55f, -4294967296L), khd.b(3.0f)));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lnd(i, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x0201  */
    /* JADX WARN: Code duplicated, block: B:69:0x0242  */
    /* JADX WARN: Code duplicated, block: B:72:0x027f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0283  */
    /* JADX WARN: Code duplicated, block: B:77:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x030f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0315  */
    /* JADX WARN: Code duplicated, block: B:86:0x033e  */
    /* JADX WARN: Code duplicated, block: B:90:0x035d  */
    /* JADX WARN: Code duplicated, block: B:94:0x037b  */
    public static final void d(int i, uu5 uu5Var, sr9 sr9Var) {
        jy1 jy1Var;
        za7 za7Var;
        boolean zI;
        Object objT;
        boolean zI2;
        Object objT2;
        boolean zI3;
        Object objT3;
        boolean zI4;
        Object objT4;
        boolean zI5;
        Object objT5;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        rg1 rg1Var = xe8.y;
        rg1 rg1Var2 = xe8.u;
        uu5Var2.k0(2099249540);
        int i2 = i | (uu5Var.g(sr9Var) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            Object objT6 = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (objT6 == jy1Var2) {
                objT6 = bf3.a(0.16666667f);
                uu5Var2.t0(objT6);
            }
            yz yzVar = (yz) objT6;
            boolean zI6 = uu5Var2.i(yzVar);
            Object objT7 = uu5Var2.T();
            if (zI6 || objT7 == jy1Var2) {
                objT7 = new eb(yzVar, null, (byte) 2);
                uu5Var2.t0(objT7);
            }
            jn4.h((ut5) objT7, uu5Var2, woi.a);
            d5g d5gVarO = d77.o(48, 1, uu5Var2);
            sr9 sr9VarD = ttf.d(sr9Var, 1.0f);
            wa9 wa9VarC = tn1.c(rg1Var2, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, wa9VarC);
            tl8.P(e00Var3, uu5Var2, scbVarM);
            tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF0);
            yn1 yn1Var = yn1.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = tl8.G(yn1Var.a(pr9Var, rg1Var), 0.0f, -14.0f, 1);
            boolean zI7 = uu5Var2.i(yzVar);
            Object objT8 = uu5Var2.T();
            if (zI7 || objT8 == jy1Var2) {
                objT8 = new gb0(yzVar, (byte) 18);
                uu5Var2.t0(objT8);
            }
            sr9 sr9VarZ = ick.Z(sr9VarG, (gt5) objT8);
            xhd xhdVarA = uhd.a(new ee0(-10.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarZ);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, xhdVarA);
            tl8.P(e00Var3, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
            e00 e00Var5 = e00Var;
            tl8.P(e00Var5, uu5Var2, sr9VarF1);
            uu5Var2.i0(1055987842);
            Iterator it = a.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    bn1.b0();
                    throw null;
                }
                bu0 bu0Var = (bu0) next;
                boolean z2 = i3 == 1;
                Iterator it2 = it;
                sr9 sr9VarP = ttf.p(tl8.G(bn1.o0(pr9Var, z2 ? 1.0f : 0.0f), 0.0f, z2 ? -8.0f : 4.0f, 1), z2 ? 108.0f : 84.0f);
                long j = ((pl8) uu5Var2.k(sl8.a)).a.H;
                jhd jhdVar = khd.a;
                d77.a(bu0Var, dtk.g(ual.d(sr9VarP, 3.0f, j, jhdVar), jhdVar), d5gVarO, uu5Var2, 0, 0);
                za7Var2 = za7Var2;
                i3 = i4;
                e00Var5 = e00Var5;
                it = it2;
                jy1Var2 = jy1Var2;
            }
            jy1 jy1Var3 = jy1Var2;
            za7 za7Var3 = za7Var2;
            e00 e00Var6 = e00Var5;
            uu5Var2.r(false);
            uu5Var2.r(true);
            sr9 sr9VarG2 = tl8.G(yn1Var.a(pr9Var, rg1Var), 0.0f, -14.0f, 1);
            boolean zI8 = uu5Var2.i(yzVar);
            Object objT9 = uu5Var2.T();
            if (zI8) {
                jy1Var = jy1Var3;
            } else {
                jy1Var = jy1Var3;
                if (objT9 == jy1Var) {
                }
                sr9 sr9VarZ2 = ick.Z(sr9VarG2, (gt5) objT9);
                wa9 wa9VarC2 = tn1.c(rg1Var2, false);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarZ2);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    za7Var = za7Var3;
                    uu5Var2.l(za7Var);
                } else {
                    za7Var = za7Var3;
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, wa9VarC2);
                tl8.P(e00Var3, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
                tl8.P(e00Var6, uu5Var2, sr9VarF2);
                b(-9.0f, -58.0f, uu5Var2, 48);
                b(9.0f, 58.0f, uu5Var2, 54);
                c(0, uu5Var2);
                sr9 sr9VarF = tl8.F(yn1Var.a(pr9Var, xe8.C), 14.0f, 14.0f);
                zI = uu5Var2.i(yzVar);
                objT = uu5Var2.T();
                if (zI || objT == jy1Var) {
                    objT = new gb0(yzVar, (byte) 16);
                    uu5Var2.t0(objT);
                }
                sr9 sr9VarW = v76.w(ttf.p(ick.Z(sr9VarF, (gt5) objT), 40.0f), -4294967296L, khd.a);
                wa9 wa9VarC3 = tn1.c(rg1Var, false);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarW);
                uu5Var2.m0();
                jy1 jy1Var4 = jy1Var;
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, wa9VarC3);
                tl8.P(e00Var3, uu5Var2, scbVarM4);
                tb2.x(iHashCode4, uu5Var2, e00Var2, uu5Var2);
                tl8.P(e00Var6, uu5Var2, sr9VarF3);
                rs6.a(as4.L(), null, ttf.p(pr9Var, 22.0f), ((pl8) uu5Var2.k(sl8.a)).a.a, uu5Var, 432, 0);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                uu5Var2.r(true);
                sr9 sr9VarG3 = tl8.G(yn1Var.a(pr9Var, rg1Var), 0.0f, -14.0f, 1);
                zI2 = uu5Var2.i(yzVar);
                objT2 = uu5Var2.T();
                if (zI2 || objT2 == jy1Var4) {
                    objT2 = new gb0(yzVar, (byte) 17);
                    uu5Var2.t0(objT2);
                }
                sr9 sr9VarZ3 = ick.Z(sr9VarG3, (gt5) objT2);
                wa9 wa9VarC4 = tn1.c(rg1Var2, false);
                int iHashCode5 = Long.hashCode(uu5Var2.U);
                scb scbVarM5 = uu5Var2.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarZ3);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, wa9VarC4);
                tl8.P(e00Var3, uu5Var2, scbVarM5);
                tb2.x(iHashCode5, uu5Var2, e00Var2, uu5Var2);
                tl8.P(e00Var6, uu5Var2, sr9VarF4);
                f(0, uu5Var2);
                uu5Var2.r(true);
                zI3 = uu5Var2.i(yzVar);
                objT3 = uu5Var2.T();
                if (zI3 || objT3 == jy1Var4) {
                    objT3 = new r9(yzVar, (byte) 10);
                    uu5Var2.t0(objT3);
                }
                a(yn1Var, R.string.whats_new_avatars_title, (et5) objT3, uu5Var2, 6);
                zI4 = uu5Var2.i(yzVar);
                objT4 = uu5Var2.T();
                if (zI4 || objT4 == jy1Var4) {
                    objT4 = new r9(yzVar, (byte) 11);
                    uu5Var2.t0(objT4);
                }
                a(yn1Var, R.string.whats_new_share_cards_title, (et5) objT4, uu5Var2, 6);
                zI5 = uu5Var2.i(yzVar);
                objT5 = uu5Var2.T();
                if (zI5 || objT5 == jy1Var4) {
                    objT5 = new r9(yzVar, (byte) 12);
                    uu5Var2.t0(objT5);
                }
                a(yn1Var, R.string.settings_tips_features, (et5) objT5, uu5Var2, 6);
                uu5Var2.r(true);
            }
            objT9 = new gb0(yzVar, (byte) 19);
            uu5Var2.t0(objT9);
            sr9 sr9VarZ4 = ick.Z(sr9VarG2, (gt5) objT9);
            wa9 wa9VarC5 = tn1.c(rg1Var2, false);
            int iHashCode6 = Long.hashCode(uu5Var2.U);
            scb scbVarM6 = uu5Var2.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarZ4);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                za7Var = za7Var3;
                uu5Var2.l(za7Var);
            } else {
                za7Var = za7Var3;
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, wa9VarC5);
            tl8.P(e00Var3, uu5Var2, scbVarM6);
            tb2.x(iHashCode6, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var6, uu5Var2, sr9VarF5);
            b(-9.0f, -58.0f, uu5Var2, 48);
            b(9.0f, 58.0f, uu5Var2, 54);
            c(0, uu5Var2);
            sr9 sr9VarF6 = tl8.F(yn1Var.a(pr9Var, xe8.C), 14.0f, 14.0f);
            zI = uu5Var2.i(yzVar);
            objT = uu5Var2.T();
            if (zI) {
                objT = new gb0(yzVar, (byte) 16);
                uu5Var2.t0(objT);
            } else {
                objT = new gb0(yzVar, (byte) 16);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarW2 = v76.w(ttf.p(ick.Z(sr9VarF6, (gt5) objT), 40.0f), -4294967296L, khd.a);
            wa9 wa9VarC6 = tn1.c(rg1Var, false);
            int iHashCode7 = Long.hashCode(uu5Var2.U);
            scb scbVarM7 = uu5Var2.m();
            sr9 sr9VarF7 = v7h.f0(uu5Var2, sr9VarW2);
            uu5Var2.m0();
            jy1 jy1Var5 = jy1Var;
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, wa9VarC6);
            tl8.P(e00Var3, uu5Var2, scbVarM7);
            tb2.x(iHashCode7, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var6, uu5Var2, sr9VarF7);
            rs6.a(as4.L(), null, ttf.p(pr9Var, 22.0f), ((pl8) uu5Var2.k(sl8.a)).a.a, uu5Var, 432, 0);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
            sr9 sr9VarG4 = tl8.G(yn1Var.a(pr9Var, rg1Var), 0.0f, -14.0f, 1);
            zI2 = uu5Var2.i(yzVar);
            objT2 = uu5Var2.T();
            if (zI2) {
                objT2 = new gb0(yzVar, (byte) 17);
                uu5Var2.t0(objT2);
            } else {
                objT2 = new gb0(yzVar, (byte) 17);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarZ5 = ick.Z(sr9VarG4, (gt5) objT2);
            wa9 wa9VarC7 = tn1.c(rg1Var2, false);
            int iHashCode8 = Long.hashCode(uu5Var2.U);
            scb scbVarM8 = uu5Var2.m();
            sr9 sr9VarF8 = v7h.f0(uu5Var2, sr9VarZ5);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, wa9VarC7);
            tl8.P(e00Var3, uu5Var2, scbVarM8);
            tb2.x(iHashCode8, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var6, uu5Var2, sr9VarF8);
            f(0, uu5Var2);
            uu5Var2.r(true);
            zI3 = uu5Var2.i(yzVar);
            objT3 = uu5Var2.T();
            if (zI3) {
                objT3 = new r9(yzVar, (byte) 10);
                uu5Var2.t0(objT3);
            } else {
                objT3 = new r9(yzVar, (byte) 10);
                uu5Var2.t0(objT3);
            }
            a(yn1Var, R.string.whats_new_avatars_title, (et5) objT3, uu5Var2, 6);
            zI4 = uu5Var2.i(yzVar);
            objT4 = uu5Var2.T();
            if (zI4) {
                objT4 = new r9(yzVar, (byte) 11);
                uu5Var2.t0(objT4);
            } else {
                objT4 = new r9(yzVar, (byte) 11);
                uu5Var2.t0(objT4);
            }
            a(yn1Var, R.string.whats_new_share_cards_title, (et5) objT4, uu5Var2, 6);
            zI5 = uu5Var2.i(yzVar);
            objT5 = uu5Var2.T();
            if (zI5) {
                objT5 = new r9(yzVar, (byte) 12);
                uu5Var2.t0(objT5);
            } else {
                objT5 = new r9(yzVar, (byte) 12);
                uu5Var2.t0(objT5);
            }
            a(yn1Var, R.string.settings_tips_features, (et5) objT5, uu5Var2, 6);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i, (byte) 25);
        }
    }

    public static final void e(gri griVar, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        boolean z2;
        boolean z3 = z;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(731762145);
        int i2 = i | (uu5Var.g(griVar) ? 4 : 2) | (uu5Var.h(z3) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            zz zzVarB = b00.b(z3 ? 1.0f : 0.0f, ayc.o0(300, 0, null, 6), "shareTipsStage", null, uu5Var, 3120, 20);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var), true), 0.0f, 0.0f, 0.0f, 24.0f, 7);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z4 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z4) {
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
            jhd jhdVar = hw7.a;
            sr9 sr9VarW = v76.w(dtk.g(ttf.h(ttf.f(leg.F0(pr9Var, 12.0f), 1.0f), 256.0f), hw7.a), ((pl8) uu5Var.k(sl8.a)).a.H, qt.e);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                z2 = false;
                objT = new rne((byte) 0);
                uu5Var.t0(objT);
            } else {
                z2 = false;
            }
            sr9 sr9VarA = a8e.a(sr9VarW, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.u, z2);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarA);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            ick.c(x13.j.a(eh7.q), ul8.N(42065949, new wa(zzVarB, (byte) 3), uu5Var), uu5Var, 56);
            uu5Var.r(true);
            sr9 sr9VarH0 = leg.H0(pr9Var, 24.0f, 0.0f, 2);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarH0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            ayc.k(uu5Var, ttf.h(pr9Var, 12.0f));
            int i3 = ((i2 >> 3) & 14) | 432;
            u6e.u(120, i3, ul8.N(-2010535719, new ab(griVar, (byte) 10), uu5Var), uu5Var, z);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            u6e.u(180, i3, ul8.N(2081941264, new ab(griVar, (byte) 11), uu5Var), uu5Var, z);
            ayc.k(uu5Var, ttf.h(pr9Var, 20.0f));
            z3 = z;
            u6e.u(240, i3, ul8.N(-153103535, new bb(griVar, et5Var2, et5Var, z, (byte) 8), uu5Var), uu5Var, z3);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bb(griVar, z3, et5Var, et5Var2, i, (byte) 9);
        }
    }

    public static final void f(int i, uu5 uu5Var) {
        za7 za7Var;
        uu5Var.k0(-34159892);
        if (uu5Var.Y(i & 1, i != 0)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var)).a.a;
            long j2 = ((pl8) uu5Var.k(zk4Var)).a.q;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(v76.w(b3.h(22.0f, 22.0f, 22.0f, 22.0f, ttf.q(pr9Var, 236.0f, 84.0f)), ((pl8) uu5Var.k(zk4Var)).a.p, qt.e), 14.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var2 = ci7.l0;
            if (z) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            sr9 sr9VarW = v76.w(ttf.p(pr9Var, 40.0f), wl2.c(0.14f, j), khd.a);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarW);
            uu5Var.m0();
            if (uu5Var.T) {
                za7Var = za7Var2;
                uu5Var.l(za7Var);
            } else {
                za7Var = za7Var2;
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            rs6.a(yg7.G(), null, ttf.p(pr9Var, 22.0f), ((hc2) uu5Var.k(p6h.g)).i, uu5Var, 432, 0);
            uu5Var.r(true);
            bo2 bo2VarA = zn2.a(new ee0(7.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(pr9Var, 110.0f), 9.0f), wl2.c(0.7f, j2), khd.b(5.0f)));
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(pr9Var, 138.0f), 7.0f), wl2.c(0.25f, j2), khd.b(4.0f)));
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(pr9Var, 50.0f), 12.0f), wl2.c(0.2f, j), khd.b(6.0f)));
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lnd(i, (byte) 16);
        }
    }

    public static final float g(int i, float f) {
        float f2 = f * 3.0f;
        int i2 = (int) f2;
        if ((i2 > 2 ? 2 : i2) != i) {
            return 1.0f;
        }
        sh3 sh3Var = nl4.g;
        if (i2 > 2) {
            i2 = 2;
        }
        return sh3Var.b(zsk.t(((f2 - i2) - 0.0f) / 0.34f, 0.0f, 1.0f));
    }

    public static final float h(int i, float f) {
        float f2 = f * 3.0f;
        int i2 = (int) f2;
        int i3 = i2 > 2 ? 2 : i2;
        if (i2 > 2) {
            i2 = 2;
        }
        float fT = zsk.t(((f2 - i2) - 0.0f) / 0.16f, 0.0f, 1.0f);
        if (i == i3) {
            return fT;
        }
        if (i == (i3 + 2) % 3) {
            return 1.0f - fT;
        }
        return 0.0f;
    }
}
