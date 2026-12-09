package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mhg {
    public static final Set a = ze0.f1(new String[]{"app_icon", "icon_lapsed"});
    public static final List b;
    public static final x3g c;

    static {
        h85 h85Var = new h85(dbg.S(), R.string.support_feature_new);
        h85 h85Var2 = new h85(o7g.c0(), R.string.support_feature_icons);
        jw6 jw6VarB = hoe.D;
        if (jw6VarB == null) {
            iw6 iw6Var = new iw6("Filled.Block", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            h1g h1gVar = new h1g(-72057594037927936L);
            q6b q6bVarI = tb2.i(12.0f, 2.0f);
            q6bVarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
            q6bVarI.m(4.48f, 10.0f, 10.0f, 10.0f);
            q6bVarI.m(10.0f, -4.48f, 10.0f, -10.0f);
            q6bVarI.l(17.52f, 2.0f, 12.0f, 2.0f);
            q6bVarI.c();
            q6bVarI.j(4.0f, 12.0f);
            q6bVarI.e(0.0f, -4.42f, 3.58f, -8.0f, 8.0f, -8.0f);
            q6bVarI.e(1.85f, 0.0f, 3.55f, 0.63f, 4.9f, 1.69f);
            q6bVarI.h(5.69f, 16.9f);
            q6bVarI.d(4.63f, 15.55f, 4.0f, 13.85f, 4.0f, 12.0f);
            q6bVarI.c();
            q6bVarI.j(12.0f, 20.0f);
            q6bVarI.e(-1.85f, 0.0f, -3.55f, -0.63f, -4.9f, -1.69f);
            q6bVarI.h(18.31f, 7.1f);
            q6bVarI.d(19.37f, 8.45f, 20.0f, 10.15f, 20.0f, 12.0f);
            q6bVarI.e(0.0f, 4.42f, -3.58f, 8.0f, -8.0f, 8.0f);
            q6bVarI.c();
            iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
            jw6VarB = iw6Var.b();
            hoe.D = jw6VarB;
        }
        b = bn1.O(h85Var, h85Var2, new h85(jw6VarB, R.string.support_feature_adfree));
        c = ayc.e0(0.5f, 1500.0f, null, 4);
    }

    public static final void a(String str, String str2, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        String str3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-2044481905);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.g(sr9Var) ? 2048 : 1024);
        byte b2 = 1;
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            hc2 hc2Var = (hc2) uu5Var2.k(p6h.g);
            z3g z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = bf3.a(0.6f);
                uu5Var2.t0(objT);
            }
            yz yzVar = (yz) objT;
            boolean zI = uu5Var2.i(yzVar);
            Object objT2 = uu5Var2.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new q01(yzVar, null, b2);
                uu5Var2.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var2, woi.a);
            sr9 sr9VarG = dtk.g(ttf.f(sr9Var, 1.0f), z3gVar);
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.p;
            dl6 dl6Var = qt.e;
            sr9 sr9VarF0 = leg.F0(ual.d(v76.w(v76.w(sr9VarG, j, dl6Var), wl2.c(0.07f, ((pl8) uu5Var2.k(zk4Var)).a.a), dl6Var), 2.0f, wl2.c(0.6f, hc2Var.i), z3gVar), 16.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            boolean zI2 = uu5Var2.i(yzVar);
            Object objT3 = uu5Var2.T();
            if (zI2 || objT3 == jy1Var) {
                objT3 = new gb0(yzVar, (byte) 22);
                uu5Var2.t0(objT3);
            }
            sr9 sr9VarW = v76.w(dtk.g(ttf.p(ick.Z(pr9Var, (gt5) objT3), 56.0f), khd.a), t(uu5Var2), dl6Var);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarW);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            jw6 jw6VarB = c2i.a;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Filled.Verified", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarJ = b3.j(23.0f, 12.0f, -2.44f, -2.79f);
                q6bVarJ.i(0.34f, -3.69f);
                q6bVarJ.i(-3.61f, -0.82f);
                q6bVarJ.h(15.4f, 1.5f);
                q6bVarJ.h(12.0f, 2.96f);
                q6bVarJ.h(8.6f, 1.5f);
                q6bVarJ.h(6.71f, 4.69f);
                q6bVarJ.h(3.1f, 5.5f);
                q6bVarJ.h(3.44f, 9.2f);
                q6bVarJ.h(1.0f, 12.0f);
                q6bVarJ.i(2.44f, 2.79f);
                q6bVarJ.i(-0.34f, 3.7f);
                q6bVarJ.i(3.61f, 0.82f);
                q6bVarJ.h(8.6f, 22.5f);
                q6bVarJ.i(3.4f, -1.47f);
                q6bVarJ.i(3.4f, 1.46f);
                q6bVarJ.i(1.89f, -3.19f);
                q6bVarJ.i(3.61f, -0.82f);
                bvc.t(q6bVarJ, -0.34f, -3.69f, 23.0f, 12.0f);
                q6bVarJ.j(10.09f, 16.72f);
                q6bVarJ.i(-3.8f, -3.81f);
                q6bVarJ.i(1.48f, -1.48f);
                q6bVarJ.i(2.32f, 2.33f);
                q6bVarJ.i(5.85f, -5.87f);
                bvc.t(q6bVarJ, 1.48f, 1.48f, 10.09f, 16.72f);
                iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                c2i.a = jw6VarB;
            }
            rs6.a(jw6VarB, null, ttf.p(pr9Var, 32.0f), hc2Var.i, uu5Var, 432, 0);
            uu5Var.r(true);
            ayc.k(uu5Var, ttf.t(pr9Var, 16.0f));
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            str3 = str2;
            dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(4.0f, true, new ds()), qg1Var, 0, 0, ul8.N(-1519830332, new kvb(str, str3, (byte) 1), uu5Var), uu5Var, 1575936, 49);
            r4h.b(ual.d0(R.string.support_screen_active_thanks, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
            if (et5Var != null) {
                bvc.p(16.0f, 741863090, uu5Var2, uu5Var2, pr9Var);
                rpe.l(et5Var, ttf.f(pr9Var, 1.0f), false, null, null, null, null, d77.n0, uu5Var2, ((i2 >> 6) & 14) | 805306416, 508);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(742119677);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            str3 = str2;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 25, i, str, str3, et5Var, sr9Var, false);
        }
    }

    public static final void b(int i, uu5 uu5Var) {
        uu5Var.k0(-1642250160);
        if (uu5Var.Y(i & 1, i != 0)) {
            c30 c30VarC = et9.c(3, 2600, 700L, false, uu5Var, 438, 8);
            t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.c;
            boolean zG = uu5Var.g(c30VarC);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new b24(c30VarC, (byte) 10);
                uu5Var.t0(objT);
            }
            r4h.b("❤️", ick.Z(pr9.q, (gt5) objT), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 6, 0, 131068);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r8g(i, (byte) 5);
        }
    }

    public static final void c(String str, et5 et5Var, uu5 uu5Var, int i) {
        et5 et5Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1211999360);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 200.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, i2 & 14, 0, 130042);
            uu5Var2 = uu5Var;
            et5Var2 = et5Var;
            r(fk2.l(16.0f, R.string.support_sheet_retry, uu5Var2, uu5Var2, pr9Var), et5Var2, uu5Var2, i2 & 112);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            et5Var2 = et5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xz5(str, et5Var2, i, (byte) 6);
        }
    }

    public static final void d(h85 h85Var, boolean z, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        int i3;
        boolean z2;
        h85 h85Var2 = h85Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(436568374);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.g(h85Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            hc2 hc2Var = (hc2) uu5Var2.k(p6h.g);
            String strD0 = ual.d0(R.string.support_feature_unlocked, uu5Var2);
            pg1 pg1Var = xe8.H;
            boolean zG = ((i2 & 112) == 32) | uu5Var2.g(strD0);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                objT = new u2g((byte) 1, strD0, z);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9Var, true, (gt5) objT);
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarB);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            rg1 rg1Var = xe8.y;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            sr9 sr9VarP = ttf.p(pr9Var, 40.0f);
            jhd jhdVar = khd.a;
            sr9 sr9VarG = dtk.g(sr9VarP, jhdVar);
            long jT = t(uu5Var2);
            dl6 dl6Var = qt.e;
            sr9 sr9VarW = v76.w(sr9VarG, jT, dl6Var);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarW);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            rs6.a(h85Var2.a, null, ttf.p(pr9Var, 20.0f), hc2Var.i, uu5Var2, 48, 0);
            uu5Var2.r(true);
            if (z) {
                uu5Var2.i0(-1225090406);
                sr9 sr9VarW2 = v76.w(dtk.g(ttf.p(tl8.F(yn1.a.a(pr9Var, xe8.C), 4.0f, 4.0f), 18.0f), jhdVar), hc2Var.i, dl6Var);
                zk4 zk4Var = sl8.a;
                sr9 sr9VarD = ual.d(sr9VarW2, 1.5f, ((pl8) uu5Var2.k(zk4Var)).a.n, jhdVar);
                wa9 wa9VarC3 = tn1.c(rg1Var, false);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarD);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC3);
                tl8.P(e00Var2, uu5Var2, scbVarM4);
                tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF3);
                rs6.a(ez1.t(), null, ttf.p(pr9Var, 11.0f), ((pl8) uu5Var2.k(zk4Var)).a.n, uu5Var2, 432, 0);
                z2 = true;
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                z2 = true;
                uu5Var2.i0(-1224215896);
                uu5Var2.r(false);
            }
            b3.t(uu5Var2, z2, pr9Var, 8.0f, uu5Var2);
            h85Var2 = h85Var;
            String strD1 = ual.d0(h85Var2.b, uu5Var2);
            zk4 zk4Var2 = sl8.a;
            i3 = i;
            r4h.b(strD1, null, ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.o, uu5Var, 0, 0, 130042);
            uu5Var2 = uu5Var;
            uu5Var2.r(z2);
        } else {
            i3 = i;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rt0(h85Var2, z, sr9Var, i3);
        }
    }

    public static final void e(int i, uu5 uu5Var, sr9 sr9Var, boolean z) {
        uu5Var.k0(-482678449);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var, 0);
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
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(141986274);
            Iterator it = b.iterator();
            while (it.hasNext()) {
                d((h85) it.next(), z, new xj7(1.0f, true), uu5Var, (i2 << 3) & 112);
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gu(z, sr9Var, i, (byte) 9);
        }
    }

    public static final void f(boolean z, boolean z2, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(125775588);
        int i3 = i | (uu5Var2.h(z) ? 4 : 2) | (uu5Var2.h(z2) ? 32 : 16) | (uu5Var2.g(sr9Var) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            b(0, uu5Var2);
            pr9 pr9Var = pr9.q;
            String strL = fk2.l(12.0f, R.string.support_sheet_title, uu5Var2, uu5Var2, pr9Var);
            zk4 zk4Var = sl8.a;
            r4h.b(strL, null, 0L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.f, uu5Var, 1572864, 0, 129982);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            if (z) {
                i2 = R.string.support_screen_hero_subtitle_premium;
            } else {
                i2 = z2 ? R.string.support_screen_hero_subtitle_icons : R.string.support_screen_hero_subtitle;
            }
            r4h.b(ual.d0(i2, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 130042);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new wt2(z, z2, sr9Var, i);
        }
    }

    public static final void g(sch schVar, et5 et5Var, uu5 uu5Var, int i) {
        et5 et5Var2;
        uu5 uu5Var2;
        uu5Var.k0(2760794);
        int i2 = (uu5Var.i(schVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            et5Var2 = et5Var;
            uu5Var2 = uu5Var;
            m(et5Var2, ttf.f(pr9.q, 1.0f), true, ul8.N(-2109525493, new ihg(schVar, b2), uu5Var), uu5Var2, ((i2 >> 3) & 14) | 3504, 0);
        } else {
            et5Var2 = et5Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(schVar, et5Var2, i, (byte) 23);
        }
    }

    public static final void h(int i, uu5 uu5Var) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(206342391);
        if (uu5Var2.Y(i & 1, i != 0)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 200.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            r4c.a(null, ((hc2) uu5Var2.k(p6h.g)).i, 0.0f, 0L, 0, 0.0f, uu5Var2, 0, 61);
            String strL = fk2.l(16.0f, R.string.support_sheet_loading, uu5Var2, uu5Var2, pr9Var);
            zk4 zk4Var = sl8.a;
            r4h.b(strL, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r8g(i, (byte) 3);
        }
    }

    public static final void i(int i, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, sr9 sr9Var) {
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var.k0(630138873);
        int i2 = i | (uu5Var.g(sr9Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            float fR0 = ((w04) uu5Var.k(x13.e)).r0();
            pr9 pr9Var = pr9.q;
            za7 za7Var = ci7.l0;
            if (fR0 >= 1.5f) {
                uu5Var.i0(-834687460);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, bo2VarA);
                tl8.P(e00Var3, uu5Var, scbVarM);
                tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF0);
                cz2Var.g(ttf.f(pr9Var, 1.0f), uu5Var, 54);
                sr9 sr9VarD = cg5.d(pr9Var, 12.0f, uu5Var, pr9Var, 1.0f);
                wa9 wa9VarC = tn1.c(xe8.z, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarD);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, wa9VarC);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF1);
                cz2Var2.p(uu5Var, 6);
                uu5Var.r(true);
                uu5Var.r(true);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-834416024);
                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9Var);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
                cz2Var.g(bvc.h(uu5Var, sr9VarF2, e00Var, 1.0f, true), uu5Var, 48);
                ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
                cz2Var2.p(uu5Var, 6);
                uu5Var.r(true);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new u81(cz2Var, cz2Var2, sr9Var, i, (byte) 2);
        }
    }

    public static final void j(boolean z, String str, Set set, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1555655668);
        int i2 = i | (uu5Var2.h(z) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.g(set) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024);
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z2 = z && set.contains(str);
            hc2 hc2Var = (hc2) uu5Var2.k(p6h.g);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = bf3.a(0.6f);
                uu5Var2.t0(objT);
            }
            yz yzVar = (yz) objT;
            boolean zI = uu5Var2.i(yzVar);
            Object objT2 = uu5Var2.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new om1(yzVar, null, (byte) 13);
                uu5Var2.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var2, woi.a);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 24.0f, 1);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            boolean zI2 = uu5Var2.i(yzVar);
            Object objT3 = uu5Var2.T();
            if (zI2 || objT3 == jy1Var) {
                objT3 = new gb0(yzVar, (byte) 20);
                uu5Var2.t0(objT3);
            }
            sr9 sr9VarW = v76.w(dtk.g(ttf.p(ick.Z(pr9Var, (gt5) objT3), 72.0f), khd.a), t(uu5Var2), qt.e);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            rs6.a(ez1.t(), null, ttf.p(pr9Var, 40.0f), hc2Var.i, uu5Var2, 432, 0);
            b3.t(uu5Var2, true, pr9Var, 16.0f, uu5Var2);
            String strD0 = ual.d0(R.string.support_sheet_thank_you, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.f, uu5Var, 1572864, 0, 131006);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            r4h.b(ual.d0(z2 ? R.string.support_sheet_premium_unlocked : R.string.support_sheet_thank_you_message, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 130042);
            uu5Var2 = uu5Var;
            r(fk2.l(16.0f, R.string.cd_done, uu5Var2, uu5Var2, pr9Var), et5Var, uu5Var2, (i2 >> 6) & 112);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9(z, (Object) str, (Object) set, (Object) et5Var, i, (byte) 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x028e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r16v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r43v0 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v4, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v5, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v7, types: [uu5] */
    public static final void k(oh1 oh1Var, boolean z, Set set, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, uu5 uu5Var, int i) {
        int i2;
        int i3;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        List list;
        be0 be0Var;
        pr9 pr9Var;
        za7 za7Var;
        int i4;
        boolean z2;
        ?? r15;
        String strL;
        String str;
        pg1 pg1Var;
        e00 e00Var4;
        uu5 uu5Var2;
        boolean z3;
        e00 e00Var5;
        e00 e00Var6;
        ?? r6;
        boolean z4;
        uu5 uu5Var3;
        Object next;
        Object next2;
        e00 e00Var7;
        za7 za7Var2;
        final gt5 gt5Var4;
        jy1 jy1Var;
        float f;
        int i5;
        boolean z5;
        Object obj;
        uu5 uu5Var4 = uu5Var;
        e00 e00Var8 = akd.w;
        e00 e00Var9 = akd.z;
        e00 e00Var10 = akd.x;
        e00 e00Var11 = akd.y;
        List list2 = oh1Var.a;
        gfg gfgVar = oh1Var.d;
        pg1 pg1Var2 = xe8.G;
        be0 be0Var2 = jn4.c;
        uu5Var4.k0(1432362402);
        if ((i & 6) == 0) {
            i2 = (uu5Var4.i(oh1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i3 = i2 | (uu5Var4.h(z) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? uu5Var4.g(set) : uu5Var4.i(set) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var4.i(gt5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var4.i(gt5Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= uu5Var4.i(gt5Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= uu5Var4.i(et5Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var4.i(et5Var2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= uu5Var4.i(et5Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= uu5Var4.i(et5Var4) ? 536870912 : 268435456;
        }
        int i6 = i3;
        if (uu5Var4.Y(i6 & 1, (i6 & 306783379) != 306783378)) {
            List list3 = oh1Var.b;
            boolean z6 = gfgVar != null;
            boolean z7 = oh1Var.f;
            pr9 pr9Var2 = pr9.q;
            za7 za7Var3 = ci7.l0;
            Integer num = null;
            if (z7 || z6) {
                e00Var = e00Var8;
                boolean z8 = z6;
                e00Var2 = e00Var9;
                e00Var3 = e00Var11;
                list = list2;
                be0Var = be0Var2;
                pr9Var = pr9Var2;
                za7Var = za7Var3;
                i4 = i6;
                z2 = true;
                r15 = 0;
                uu5Var4.i0(1008764928);
                String strL2 = z7 ? cg5.l(uu5Var4, 1008810281, R.string.support_screen_lifetime_member, uu5Var4, false) : cg5.l(uu5Var4, 1008902537, R.string.support_sheet_subscribe_active, uu5Var4, false);
                if (z7) {
                    uu5Var4.i0(1009121180);
                    uu5Var4.r(false);
                    str = null;
                } else {
                    uu5Var4.i0(1009187396);
                    String str2 = gfgVar != null ? gfgVar.e : null;
                    if (e77.i(str2, "P1Y")) {
                        strL = cg5.l(uu5Var4, 2110766704, R.string.support_screen_yearly, uu5Var4, false);
                    } else if (e77.i(str2, "P1M")) {
                        strL = cg5.l(uu5Var4, 2110769137, R.string.support_screen_monthly, uu5Var4, false);
                    } else {
                        uu5Var4.i0(1009407867);
                        uu5Var4.r(false);
                        strL = null;
                    }
                    uu5Var4.r(false);
                    str = strL;
                }
                pg1Var = pg1Var2;
                e00Var4 = e00Var10;
                a(strL2, str, (!z8 || z7) ? null : et5Var, u(2, uu5Var4, pr9Var), uu5Var, 0);
                uu5 uu5Var5 = uu5Var;
                uu5Var5.r(false);
                uu5Var2 = uu5Var5;
            } else {
                uu5Var4.i0(1009679490);
                sr9 sr9VarU = u(2, uu5Var4, pr9Var2);
                bo2 bo2VarA = zn2.a(be0Var2, pg1Var2, uu5Var4, 0);
                int iHashCode = Long.hashCode(uu5Var4.U);
                scb scbVarM = uu5Var4.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarU);
                u03.d.getClass();
                uu5Var4.m0();
                if (uu5Var4.T) {
                    uu5Var4.l(za7Var3);
                } else {
                    uu5Var4.w0();
                }
                tl8.P(e00Var11, uu5Var4, bo2VarA);
                tl8.P(e00Var10, uu5Var4, scbVarM);
                tb2.x(iHashCode, uu5Var4, e00Var9, uu5Var4);
                tl8.P(e00Var8, uu5Var4, sr9VarF0);
                list = list2;
                e00Var = e00Var8;
                i4 = i6;
                e00 e00Var12 = e00Var10;
                pr9Var = pr9Var2;
                pg1 pg1Var3 = pg1Var2;
                r4h.b(ual.d0(R.string.support_screen_choose_plan, uu5Var4), ttf.f(pr9Var2, 1.0f), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var4.k(sl8.a)).b.h, uu5Var, 1572912, 0, 131004);
                uu5 uu5Var6 = uu5Var;
                ayc.k(uu5Var6, ttf.h(pr9Var, 12.0f));
                sch schVar = oh1Var.c;
                jy1 jy1Var2 = a13.a;
                if (schVar == null) {
                    uu5Var6.i0(-41103779);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.i0(-41103778);
                    boolean zI = ((i4 & 7168) == 2048) | uu5Var6.i(schVar);
                    Object objT = uu5Var6.T();
                    Object obj2 = objT;
                    if (zI || objT == jy1Var2) {
                        fhg fhgVar = new fhg(gt5Var, schVar, (byte) 0);
                        uu5Var6.t0(fhgVar);
                        obj2 = fhgVar;
                    }
                    g(schVar, (et5) obj2, uu5Var6, 0);
                    uu5Var6.r(false);
                }
                uu5Var6.r(true);
                if (list3.isEmpty()) {
                    i4 = i4;
                    z4 = false;
                    e00Var3 = e00Var11;
                    e00Var2 = e00Var9;
                    be0Var = be0Var2;
                    z2 = true;
                    pg1Var3 = pg1Var3;
                    za7Var = za7Var3;
                    uu5Var6.i0(1012101024);
                    uu5Var6.r(false);
                    uu5Var3 = uu5Var6;
                } else {
                    uu5Var6.i0(1010263592);
                    Iterator it = list3.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!e77.i(((gfg) next).e, "P1M"));
                    final gfg gfgVar2 = (gfg) next;
                    Iterator it2 = list3.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!e77.i(((gfg) next2).e, "P1Y"));
                    final gfg gfgVar3 = (gfg) next2;
                    if (gfgVar2 == null || gfgVar3 == null) {
                        e00Var7 = e00Var11;
                    } else {
                        long j = gfgVar2.d * 12;
                        if (j > 0) {
                            e00Var7 = e00Var11;
                            int i7 = (int) (((j - gfgVar3.d) * 100) / j);
                            Integer numValueOf = Integer.valueOf(i7);
                            if (i7 > 0) {
                                num = numValueOf;
                            }
                        } else {
                            e00Var7 = e00Var11;
                        }
                    }
                    sr9 sr9VarU2 = u(3, uu5Var6, pr9Var);
                    be0Var = be0Var2;
                    bo2 bo2VarA2 = zn2.a(be0Var, pg1Var3, uu5Var6, 0);
                    int iHashCode2 = Long.hashCode(uu5Var6.U);
                    scb scbVarM2 = uu5Var6.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var6, sr9VarU2);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        za7Var2 = za7Var3;
                        uu5Var6.l(za7Var2);
                    } else {
                        za7Var2 = za7Var3;
                        uu5Var6.w0();
                    }
                    za7Var = za7Var2;
                    e00 e00Var13 = e00Var7;
                    tl8.P(e00Var13, uu5Var6, bo2VarA2);
                    e00Var12 = e00Var12;
                    tl8.P(e00Var12, uu5Var6, scbVarM2);
                    e00Var2 = e00Var9;
                    tb2.x(iHashCode2, uu5Var6, e00Var2, uu5Var6);
                    e00Var = e00Var;
                    tl8.P(e00Var, uu5Var6, sr9VarF1);
                    ayc.k(uu5Var6, ttf.h(pr9Var, 12.0f));
                    if (gfgVar3 != null) {
                        i5 = 57344;
                        uu5Var6.i0(-2051555717);
                        String strD0 = ual.d0(R.string.support_screen_yearly, uu5Var6);
                        String strD1 = ual.d0(R.string.support_screen_yearly_billed, uu5Var6);
                        boolean zI2 = ((i4 & 57344) == 16384) | uu5Var6.i(gfgVar3);
                        Object objT2 = uu5Var6.T();
                        if (zI2 || objT2 == jy1Var2) {
                            gt5Var4 = gt5Var2;
                            z5 = false;
                            final boolean z9 = false ? 1 : 0;
                            et5 et5Var5 = new et5() { // from class: ghg
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b2 = z9;
                                    woi woiVar = woi.a;
                                    gfg gfgVar4 = gfgVar3;
                                    gt5 gt5Var5 = gt5Var4;
                                    switch (b2) {
                                        case 0:
                                            gt5Var5.j(gfgVar4);
                                            break;
                                        default:
                                            gt5Var5.j(gfgVar4);
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var6.t0(et5Var5);
                            obj = et5Var5;
                        } else {
                            gt5Var4 = gt5Var2;
                            z5 = false;
                            obj = objT2;
                        }
                        e00Var3 = e00Var13;
                        jy1Var = jy1Var2;
                        f = 12.0f;
                        l(gfgVar3, strD0, strD1, num, (et5) obj, uu5Var6, 0);
                        bvc.s(pr9Var, 12.0f, uu5Var6, z5);
                    } else {
                        gt5Var4 = gt5Var2;
                        jy1Var = jy1Var2;
                        f = 12.0f;
                        e00Var3 = e00Var13;
                        i5 = 57344;
                        uu5Var6.i0(-2051069451);
                        uu5Var6.r(false);
                    }
                    if (gfgVar2 != null) {
                        uu5Var6.i0(-2051010737);
                        String strD2 = ual.d0(R.string.support_screen_monthly, uu5Var6);
                        String strD3 = ual.d0(R.string.support_screen_monthly_billed, uu5Var6);
                        boolean zI3 = ((i4 & i5) == 16384) | uu5Var6.i(gfgVar2);
                        Object objT3 = uu5Var6.T();
                        Object obj3 = objT3;
                        if (zI3 || objT3 == jy1Var) {
                            final byte b2 = 1;
                            et5 et5Var6 = new et5() { // from class: ghg
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b3 = b2;
                                    woi woiVar = woi.a;
                                    gfg gfgVar4 = gfgVar2;
                                    gt5 gt5Var5 = gt5Var4;
                                    switch (b3) {
                                        case 0:
                                            gt5Var5.j(gfgVar4);
                                            break;
                                        default:
                                            gt5Var5.j(gfgVar4);
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var6.t0(et5Var6);
                            obj3 = et5Var6;
                        }
                        l(gfgVar2, strD2, strD3, null, (et5) obj3, uu5Var6, 3072);
                        uu5Var6.r(false);
                    } else {
                        uu5Var6.i0(-2050605195);
                        uu5Var6.r(false);
                    }
                    String strL3 = fk2.l(f, R.string.support_screen_renewal_note, uu5Var6, uu5Var6, pr9Var);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strL3, ttf.f(pr9Var, 1.0f), ((pl8) uu5Var6.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var6.k(zk4Var)).b.l, uu5Var, 48, 0, 131064);
                    uu5 uu5Var7 = uu5Var;
                    z2 = true;
                    uu5Var7.r(true);
                    z4 = false;
                    uu5Var7.r(false);
                    uu5Var3 = uu5Var7;
                }
                uu5Var3.r(z4);
                pg1Var = pg1Var3;
                e00Var4 = e00Var12;
                uu5Var2 = uu5Var3;
                r15 = z4;
            }
            if (list.isEmpty()) {
                uu5 uu5Var8 = uu5Var2;
                z3 = z2;
                ?? r7 = uu5Var8;
                e00Var5 = e00Var;
                e00Var6 = e00Var2;
                r7.i0(1012479968);
                r7.r(r15);
                r6 = r7;
            } else {
                uu5Var2.i0(1012152267);
                sr9 sr9VarU3 = u(4, uu5Var2, pr9Var);
                bo2 bo2VarA3 = zn2.a(be0Var, pg1Var, uu5Var2, r15);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarU3);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var3, uu5Var2, bo2VarA3);
                tl8.P(e00Var4, uu5Var2, scbVarM3);
                e00 e00Var14 = e00Var2;
                tb2.x(iHashCode3, uu5Var2, e00Var14, uu5Var2);
                e00 e00Var15 = e00Var;
                tl8.P(e00Var15, uu5Var2, sr9VarF2);
                ayc.k(uu5Var2, ttf.h(pr9Var, 24.0f));
                int i8 = i4;
                int i9 = (i8 & 1008) | ((i8 >> 6) & 7168);
                uu5 uu5Var9 = uu5Var2;
                z3 = z2;
                ?? r8 = uu5Var9;
                e00Var5 = e00Var15;
                e00Var6 = e00Var14;
                q(list, z, set, gt5Var3, r8, i9);
                r8.r(z3);
                r8.r(r15);
                r6 = r8;
            }
            sr9 sr9VarU4 = u(5, r6, pr9Var);
            bo2 bo2VarA4 = zn2.a(be0Var, xe8.H, r6, 48);
            int iHashCode4 = Long.hashCode(r6.U);
            scb scbVarM4 = r6.m();
            sr9 sr9VarF3 = v7h.f0(r6, sr9VarU4);
            u03.d.getClass();
            r6.m0();
            if (r6.T) {
                r6.l(za7Var);
            } else {
                r6.w0();
            }
            tl8.P(e00Var3, r6, bo2VarA4);
            tl8.P(e00Var4, r6, scbVarM4);
            tb2.x(iHashCode4, r6, e00Var6, r6);
            tl8.P(e00Var5, r6, sr9VarF3);
            ayc.k(r6, ttf.h(pr9Var, 16.0f));
            e00 e00Var16 = e00Var3;
            et5 et5Var7 = za7Var;
            boolean z10 = z3;
            ?? r16 = r6;
            e00 e00Var17 = e00Var4;
            rpe.y(et5Var2, null, false, null, null, null, d77.k0, r16, ((i4 >> 21) & 14) | 805306368, 510);
            xhd xhdVarA = uhd.a(new ee0(8.0f, z10, new ds()), xe8.D, r16, r15 == true ? 1 : 0);
            int iHashCode5 = Long.hashCode(r16.U);
            scb scbVarM5 = r16.m();
            sr9 sr9VarF4 = v7h.f0(r16, pr9Var);
            r16.m0();
            if (r16.T) {
                r16.l(et5Var7);
            } else {
                r16.w0();
            }
            tl8.P(e00Var16, r16, xhdVarA);
            tl8.P(e00Var17, r16, scbVarM5);
            tb2.x(iHashCode5, r16, e00Var6, r16);
            tl8.P(e00Var5, r16, sr9VarF4);
            rpe.y(et5Var3, null, false, null, null, null, d77.l0, uu5Var, ((i4 >> 24) & 14) | 805306368, 510);
            rpe.y(et5Var4, null, false, null, null, null, d77.m0, uu5Var, ((i4 >> 27) & 14) | 805306368, 510);
            uu5Var4 = uu5Var;
            uu5Var4.r(z10);
            uu5Var4.r(z10);
        } else {
            uu5Var4.b0();
        }
        f0d f0dVarW = uu5Var4.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xa3(oh1Var, z, set, gt5Var, gt5Var2, gt5Var3, et5Var, et5Var2, et5Var3, et5Var4, i);
        }
    }

    public static final void l(gfg gfgVar, String str, String str2, Integer num, et5 et5Var, uu5 uu5Var, int i) {
        Integer num2;
        String strL;
        String str3 = gfgVar.e;
        uu5Var.k0(939155982);
        int i2 = (uu5Var.i(gfgVar) ? 4 : 2) | i | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128);
        if ((i & 3072) == 0) {
            num2 = num;
            i2 |= uu5Var.g(num2) ? 2048 : 1024;
        } else {
            num2 = num;
        }
        int i3 = i2 | (uu5Var.i(et5Var) ? 16384 : 8192);
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            String strL2 = "";
            if (e77.i(str3, "P1M")) {
                strL = cg5.l(uu5Var, 585773983, R.string.support_screen_per_month, uu5Var, false);
            } else if (e77.i(str3, "P1Y")) {
                strL = cg5.l(uu5Var, 585776126, R.string.support_screen_per_year, uu5Var, false);
            } else {
                uu5Var.i0(979253776);
                uu5Var.r(false);
                strL = "";
            }
            if (e77.i(str3, "P1M")) {
                strL2 = cg5.l(uu5Var, 585780966, R.string.support_screen_per_month_spoken, uu5Var, false);
            } else if (e77.i(str3, "P1Y")) {
                strL2 = cg5.l(uu5Var, 585783333, R.string.support_screen_per_year_spoken, uu5Var, false);
            } else {
                uu5Var.i0(979483920);
                uu5Var.r(false);
            }
            m(et5Var, ttf.f(pr9.q, 1.0f), false, ul8.N(-1051592387, new pg0(str2, str, num2, gfgVar, strL2, strL), uu5Var), uu5Var, ((i3 >> 12) & 14) | 3120, 4);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lz0(gfgVar, str, str2, num, et5Var, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00db  */
    /* JADX WARN: Code duplicated, block: B:50:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:52:0x0104  */
    /* JADX WARN: Code duplicated, block: B:55:0x0136  */
    /* JADX WARN: Code duplicated, block: B:56:0x0138  */
    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    /* JADX WARN: Code duplicated, block: B:64:0x017f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0185  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void m(et5 et5Var, sr9 sr9Var, boolean z, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        f0d f0dVarW;
        l76 l76Var;
        hc2 hc2Var;
        egc egcVar;
        dl6 dl6Var;
        sr9 sr9VarW;
        boolean z5;
        long jC;
        int i4;
        float f;
        boolean z6;
        boolean z7;
        Object objT;
        int i5;
        uu5Var.k0(-616653577);
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= uu5Var.h(z2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                if (i6 != 0) {
                    z2 = false;
                }
                k3b k3bVarD0 = qgl.d0(0, 1, uu5Var);
                c3a c3aVar = (c3a) k3bVarD0.q;
                sr9 sr9Var2 = (sr9) k3bVarD0.t;
                l76Var = (l76) uu5Var.k(x13.h);
                hc2Var = (hc2) uu5Var.k(p6h.g);
                z3g z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
                sr9 sr9VarG = dtk.g(sr9Var.K(sr9Var2), z3gVar);
                egcVar = sl8.a;
                long j = ((pl8) uu5Var.k(egcVar)).a.p;
                dl6Var = qt.e;
                sr9 sr9VarW2 = v76.w(sr9VarG, j, dl6Var);
                sr9VarW = pr9.q;
                if (z2) {
                    uu5Var.i0(101416417);
                    sr9VarW = v76.w(sr9VarW, wl2.c(0.07f, ((pl8) uu5Var.k(egcVar)).a.a), dl6Var);
                    z5 = false;
                } else {
                    z5 = false;
                    uu5Var.i0(101418911);
                }
                uu5Var.r(z5);
                sr9 sr9VarK = sr9VarW2.K(sr9VarW);
                if (z2) {
                    uu5Var.i0(101424405);
                    uu5Var.r(z5);
                    jC = wl2.c(0.6f, hc2Var.i);
                    f = 2.0f;
                    i4 = 0;
                } else {
                    uu5Var.i0(101426373);
                    jC = ((pl8) uu5Var.k(egcVar)).a.B;
                    i4 = 0;
                    uu5Var.r(false);
                    f = 1.0f;
                }
                sr9 sr9VarD = ual.d(sr9VarK, f, jC, z3gVar);
                tz6 tz6Var = (tz6) uu5Var.k(pz6.a);
                hgd hgdVar = new hgd(i4);
                boolean zI = uu5Var.i(l76Var);
                if ((i3 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zI | z6;
                objT = uu5Var.T();
                if (z7 || objT == a13.a) {
                    objT = new vg0(l76Var, et5Var, (byte) 22);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarP = ayc.p(sr9VarD, c3aVar, tz6Var, false, null, hgdVar, (et5) objT, 12);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarP);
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
                fk2.t((i3 >> 9) & 14, cz2Var, uu5Var, true);
            } else {
                uu5Var.b0();
            }
            z4 = z2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new xge(et5Var, sr9Var, z4, cz2Var, i, i2);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if (uu5Var.i(cz2Var)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i3 & 1, z3)) {
            if (i6 != 0) {
                z2 = false;
            }
            k3b k3bVarD1 = qgl.d0(0, 1, uu5Var);
            c3a c3aVar2 = (c3a) k3bVarD1.q;
            sr9 sr9Var3 = (sr9) k3bVarD1.t;
            l76Var = (l76) uu5Var.k(x13.h);
            hc2Var = (hc2) uu5Var.k(p6h.g);
            z3g z3gVar2 = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
            sr9 sr9VarG2 = dtk.g(sr9Var.K(sr9Var3), z3gVar2);
            egcVar = sl8.a;
            long j2 = ((pl8) uu5Var.k(egcVar)).a.p;
            dl6Var = qt.e;
            sr9 sr9VarW3 = v76.w(sr9VarG2, j2, dl6Var);
            sr9VarW = pr9.q;
            if (z2) {
                uu5Var.i0(101416417);
                sr9VarW = v76.w(sr9VarW, wl2.c(0.07f, ((pl8) uu5Var.k(egcVar)).a.a), dl6Var);
                z5 = false;
            } else {
                z5 = false;
                uu5Var.i0(101418911);
            }
            uu5Var.r(z5);
            sr9 sr9VarK2 = sr9VarW3.K(sr9VarW);
            if (z2) {
                uu5Var.i0(101424405);
                uu5Var.r(z5);
                jC = wl2.c(0.6f, hc2Var.i);
                f = 2.0f;
                i4 = 0;
            } else {
                uu5Var.i0(101426373);
                jC = ((pl8) uu5Var.k(egcVar)).a.B;
                i4 = 0;
                uu5Var.r(false);
                f = 1.0f;
            }
            sr9 sr9VarD2 = ual.d(sr9VarK2, f, jC, z3gVar2);
            tz6 tz6Var2 = (tz6) uu5Var.k(pz6.a);
            hgd hgdVar2 = new hgd(i4);
            boolean zI2 = uu5Var.i(l76Var);
            if ((i3 & 14) == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = zI2 | z6;
            objT = uu5Var.T();
            if (z7) {
                objT = new vg0(l76Var, et5Var, (byte) 22);
                uu5Var.t0(objT);
            } else {
                objT = new vg0(l76Var, et5Var, (byte) 22);
                uu5Var.t0(objT);
            }
            sr9 sr9VarP2 = ayc.p(sr9VarD2, c3aVar2, tz6Var2, false, null, hgdVar2, (et5) objT, 12);
            wa9 wa9VarC2 = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarP2);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC2);
            tl8.P(akd.x, uu5Var, scbVarM2);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            fk2.t((i3 >> 9) & 14, cz2Var, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        z4 = z2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xge(et5Var, sr9Var, z4, cz2Var, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void n(final ph1 ph1Var, final boolean z, final boolean z2, final Set set, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final et5 et5Var4, final et5 et5Var5, et5 et5Var6, uu5 uu5Var, final int i) {
        uu5 uu5Var2;
        ja3 ja3Var;
        boolean z3;
        ea6 ea6Var;
        Object obj;
        sch schVar;
        final et5 et5Var7 = et5Var6;
        ph1Var.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        gt5Var3.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        et5Var4.getClass();
        et5Var5.getClass();
        et5Var7.getClass();
        uu5Var.k0(-1061321731);
        int i2 = i | (uu5Var.i(ph1Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.g(set) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(gt5Var2) ? 131072 : 65536) | (uu5Var.i(gt5Var3) ? 1048576 : 524288) | (uu5Var.i(et5Var) ? 8388608 : 4194304) | (uu5Var.i(et5Var2) ? 67108864 : 33554432) | (uu5Var.i(et5Var3) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && ((((uu5Var.i(et5Var4) ? (char) 4 : (char) 2) | (uu5Var.i(et5Var5) ? ' ' : (char) 16)) | (uu5Var.i(et5Var7) ? (char) 256 : (char) 128)) & 147) == 146) ? false : true)) {
            ea6 ea6VarQ = n86.q(uu5Var);
            oh1 oh1Var = ph1Var instanceof oh1 ? (oh1) ph1Var : null;
            boolean z4 = oh1Var != null && (oh1Var.f || oh1Var.d != null);
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = tl8.B(null);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            boolean zI = uu5Var.i(oh1Var);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj2) {
                ja3Var = null;
                objT2 = new lhg((byte) 0, ja3Var, oh1Var, e4aVar);
                uu5Var.t0(objT2);
            } else {
                ja3Var = null;
            }
            jn4.h((ut5) objT2, uu5Var, oh1Var);
            if (z4) {
                z3 = true;
            } else {
                nh1 nh1Var = ph1Var instanceof nh1 ? (nh1) ph1Var : ja3Var;
                if (nh1Var != 0) {
                    oh1 oh1Var2 = (oh1) e4aVar.getValue();
                    if (!nh1Var.b) {
                        if (oh1Var2 == null) {
                            obj = ja3Var;
                        } else if (!oh1Var2.f) {
                            obj = oh1Var2.d;
                        }
                        if (obj == null) {
                            if (!e77.i(nh1Var.a, (oh1Var2 == null || (schVar = oh1Var2.c) == null) ? ja3Var : schVar.a)) {
                            }
                        }
                    }
                    z3 = true;
                }
                z3 = false;
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarX = hoe.X(ttf.d(pr9Var, 1.0f));
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarX);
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
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            if (((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                uu5Var.i0(1663061834);
                ea6Var = ea6VarQ;
                tn1.a(0, uu5Var, v76.w(n86.l(yn1.a.b(pr9Var), ea6Var, -2.0f, uu5Var), ((pl8) uu5Var.k(sl8.a)).a.n, qt.e));
                uu5Var.r(false);
            } else {
                ea6Var = ea6VarQ;
                uu5Var.i0(1663297279);
                uu5Var.r(false);
            }
            sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(n86.l(ttf.d(pr9Var, 1.0f), ea6Var, 0.0f, uu5Var), bf3.a0(uu5Var), true), 24.0f, 0.0f, 2), 0.0f, 32.0f, 0.0f, 0.0f, 13);
            pg1 pg1Var = xe8.H;
            be0 be0Var = jn4.c;
            ea6 ea6Var2 = ea6Var;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 48);
            boolean z6 = z3;
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            sr9 sr9VarV = ttf.v(pr9Var, 0.0f, ((ih) uu5Var.k(v8k.e)).c, 1);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, 48);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarV);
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
            f(z, z2, u(0, uu5Var, pr9Var), uu5Var, (i2 >> 3) & 126);
            ayc.k(uu5Var, ttf.h(pr9Var, 24.0f));
            e(0, uu5Var, u(1, uu5Var, pr9Var), z6);
            sr9 sr9VarD = cg5.d(pr9Var, 24.0f, uu5Var, pr9Var, 1.0f);
            Object objT3 = uu5Var.T();
            if (objT3 == obj2) {
                objT3 = new f9g((byte) 8);
                uu5Var.t0(objT3);
            }
            gt5 gt5Var4 = (gt5) objT3;
            Object objT4 = uu5Var.T();
            if (objT4 == obj2) {
                objT4 = new f9g((byte) 9);
                uu5Var.t0(objT4);
            }
            et5Var7 = et5Var6;
            rn3.b(ph1Var, sr9VarD, gt5Var4, null, "supportState", (gt5) objT4, ul8.N(1786487646, new wt5() { // from class: dhg
                @Override // defpackage.wt5
                public final Object n(Object obj3, Object obj4, Object obj5, Object obj6) {
                    ph1 ph1Var2 = (ph1) obj4;
                    uu5 uu5Var3 = (uu5) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    ((m00) obj3).getClass();
                    ph1Var2.getClass();
                    sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.H, uu5Var3, 48);
                    int iHashCode4 = Long.hashCode(uu5Var3.U);
                    scb scbVarM4 = uu5Var3.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarF);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(ci7.l0);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, bo2VarA3);
                    tl8.P(akd.x, uu5Var3, scbVarM4);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode4));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF3);
                    if ((ph1Var2 instanceof mh1) || (ph1Var2 instanceof jh1)) {
                        uu5Var3.i0(-1116519932);
                        mhg.h(0, uu5Var3);
                        uu5Var3.r(false);
                    } else {
                        boolean z7 = ph1Var2 instanceof oh1;
                        boolean z8 = z;
                        Set set2 = set;
                        if (z7) {
                            uu5Var3.i0(-1116517071);
                            mhg.k((oh1) ph1Var2, z8, set2, gt5Var, gt5Var2, gt5Var3, et5Var, et5Var2, et5Var4, et5Var5, uu5Var3, (iIntValue >> 3) & 14);
                            uu5Var3.r(false);
                        } else if (ph1Var2 instanceof nh1) {
                            uu5Var3.i0(-1116495941);
                            mhg.j(z8, ((nh1) ph1Var2).a, set2, et5Var7, uu5Var3, 0);
                            uu5Var3.r(false);
                        } else {
                            boolean z9 = ph1Var2 instanceof lh1;
                            et5 et5Var8 = et5Var3;
                            if (z9) {
                                uu5Var3.i0(-1116484980);
                                mhg.c(((lh1) ph1Var2).a, et5Var8, uu5Var3, 0);
                                uu5Var3.r(false);
                            } else {
                                if (!(ph1Var2 instanceof kh1)) {
                                    throw q8k.g(-1116522345, uu5Var3, false);
                                }
                                uu5Var3.i0(-1116481079);
                                mhg.c(ual.d0(R.string.support_sheet_error, uu5Var3), et5Var8, uu5Var3, 0);
                                uu5Var3.r(false);
                            }
                        }
                    }
                    uu5Var3.r(true);
                    return woi.a;
                }
            }, uu5Var), uu5Var, (i2 & 14) | 1794480, 8);
            uu5Var2 = uu5Var;
            ayc.k(uu5Var2, ttf.h(pr9Var, 32.0f));
            uu5Var2.r(true);
            uu5Var2.r(true);
            m26.h(ea6Var2, false, ul8.N(156519298, new dhe(et5Var7, (byte) 3), uu5Var2), uu5Var2, 432, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final et5 et5Var8 = et5Var7;
            f0dVarW.d = new ut5(z, z2, set, gt5Var, gt5Var2, gt5Var3, et5Var, et5Var2, et5Var3, et5Var4, et5Var5, et5Var8, i) { // from class: ehg
                public final /* synthetic */ et5 A;
                public final /* synthetic */ et5 B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ et5 E;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ Set v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ gt5 x;
                public final /* synthetic */ gt5 y;
                public final /* synthetic */ et5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(1);
                    mhg.n(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, (uu5) obj3, iK);
                    return woi.a;
                }
            };
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v0 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void o(final defpackage.ohg r19, defpackage.et5 r20, defpackage.uu5 r21, int r22) {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhg.o(ohg, et5, uu5, int):void");
    }

    public static final void p(final sch schVar, final boolean z, final boolean z2, sr9 sr9Var, et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        uu5Var.k0(-1879588558);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(schVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            sr9Var2 = sr9Var;
            i2 |= uu5Var.g(sr9Var2) ? 2048 : 1024;
        } else {
            sr9Var2 = sr9Var;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(et5Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            final long j = ((hc2) uu5Var.k(p6h.g)).i;
            m(et5Var, sr9Var2, false, ul8.N(1352061283, new ut5() { // from class: jhg
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    boolean z3;
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarF0 = leg.F0(ttf.d(pr9Var, 1.0f), 12.0f);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(ci7.l0);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(akd.y, uu5Var2, bo2VarA);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF1);
                        sch schVar2 = schVar;
                        String str = schVar2.e;
                        zk4 zk4Var = sl8.a;
                        r4h.b(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.e, uu5Var2, 0, 0, 131070);
                        ayc.k(uu5Var2, ttf.h(pr9Var, 4.0f));
                        r4h.b(schVar2.b, null, 0L, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var2, 0, 0, 130046);
                        String str2 = schVar2.c;
                        t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.l;
                        po5 po5Var = po5.z;
                        xyg xygVar = new xyg(3);
                        long j2 = j;
                        r4h.b(str2, null, j2, null, 0L, null, po5Var, 0L, null, xygVar, 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 1572864, 0, 129978);
                        uu5 uu5Var3 = uu5Var2;
                        if (z) {
                            uu5Var3.i0(-1168466729);
                            boolean z4 = z2;
                            String strD0 = ual.d0(z4 ? R.string.support_sheet_unlocks_premium : R.string.support_sheet_support_only, uu5Var3);
                            t5h t5hVar2 = ((pl8) uu5Var3.k(zk4Var)).b.o;
                            if (z4) {
                                uu5Var3.i0(-1977339369);
                                z3 = false;
                            } else {
                                z3 = false;
                                uu5Var3.i0(-1977338019);
                                j2 = ((pl8) uu5Var3.k(zk4Var)).a.s;
                            }
                            uu5Var3.r(z3);
                            r4h.b(strD0, null, j2, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, t5hVar2, uu5Var3, 0, 0, 130042);
                            uu5Var3 = uu5Var3;
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(-1167839723);
                            uu5Var3.r(false);
                        }
                        uu5Var3.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i2 >> 12) & 14) | 3072 | ((i2 >> 6) & 112), 4);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pa3(schVar, z, z2, sr9Var, et5Var, i);
        }
    }

    public static final void q(List list, boolean z, Set set, gt5 gt5Var, uu5 uu5Var, int i) {
        int i2;
        gt5 gt5Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(338059943);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var2.g(list) : uu5Var2.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var2.g(set) : uu5Var2.i(set) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.i(gt5Var) ? 2048 : 1024;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            String strD0 = ual.d0(R.string.support_screen_tip_section_title, uu5Var2);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.h;
            po5 po5Var = po5.A;
            pr9 pr9Var = pr9.q;
            r4h.b(strD0, ttf.f(pr9Var, 1.0f), 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572912, 0, 131004);
            r4h.b(fk2.l(4.0f, R.string.support_screen_tip_subtitle, uu5Var, uu5Var, pr9Var), ttf.f(pr9Var, 1.0f), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 48, 0, 131064);
            uu5Var2 = uu5Var;
            sr9 sr9VarW = lyb.w(cg5.d(pr9Var, 12.0f, uu5Var2, pr9Var, 1.0f), y67.t);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var2, 0);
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
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            Iterator itP = b3.p(uu5Var2, sr9VarF0, akd.w, -1697930615, list);
            while (itP.hasNext()) {
                sch schVar = (sch) itP.next();
                boolean zContains = set.contains(schVar.a);
                sr9 sr9VarC = ttf.c(new xj7(1.0f, true), 1.0f);
                boolean zI = ((i2 & 7168) == 2048) | uu5Var2.i(schVar);
                Object objT = uu5Var2.T();
                if (zI || objT == a13.a) {
                    objT = new fhg(gt5Var, schVar, (byte) 1);
                    uu5Var2.t0(objT);
                }
                p(schVar, z, zContains, sr9VarC, (et5) objT, uu5Var2, i2 & 112);
            }
            gt5Var2 = gt5Var;
            uu5Var2.r(false);
            uu5Var2.r(true);
        } else {
            gt5Var2 = gt5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sg2(list, z, set, gt5Var2, i, (byte) 8);
        }
    }

    public static final void r(String str, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(652985849);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            rpe.l(et5Var, null, false, null, null, null, null, ul8.N(-1583599897, new df2(str, (byte) 17), uu5Var), uu5Var, ((i2 >> 3) & 14) | 805306368, 510);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xz5(str, et5Var, i, (byte) 7);
        }
    }

    public static final void s(int i, uu5 uu5Var, sr9 sr9Var, String str) {
        String str2;
        sr9 sr9Var2;
        uu5Var.k0(-1454329129);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | 48;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            hc2 hc2Var = (hc2) uu5Var.k(p6h.g);
            t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.o;
            po5 po5Var = po5.A;
            long j = hc2Var.i;
            jhd jhdVarB = khd.b(4.0f);
            pr9 pr9Var = pr9.q;
            str2 = str;
            r4h.b(str2, leg.G0(v76.w(dtk.g(pr9Var, jhdVarB), t(uu5Var), qt.e), 8.0f, 4.0f), j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, (i2 & 14) | 1572864, 0, 131000);
            sr9Var2 = pr9Var;
        } else {
            str2 = str;
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new md(str2, sr9Var2, i, (byte) 10);
        }
    }

    public static final long t(uu5 uu5Var) {
        return wl2.c(0.12f, ((pl8) uu5Var.k(sl8.a)).a.a);
    }

    public static final sr9 u(int i, uu5 uu5Var, sr9 sr9Var) {
        Object[] objArr = new Object[0];
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = new neg((byte) 3);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
        Object objT2 = uu5Var.T();
        if (objT2 == obj) {
            objT2 = bf3.a(((Boolean) e4aVar.getValue()).booleanValue() ? 1.0f : 0.0f);
            uu5Var.t0(objT2);
        }
        yz yzVar = (yz) objT2;
        boolean zG = uu5Var.g(e4aVar) | uu5Var.i(yzVar);
        Object objT3 = uu5Var.T();
        if (zG || objT3 == obj) {
            objT3 = new lb1(yzVar, i, e4aVar, (ja3) null);
            uu5Var.t0(objT3);
        }
        jn4.h((ut5) objT3, uu5Var, woi.a);
        boolean zI = uu5Var.i(yzVar);
        Object objT4 = uu5Var.T();
        if (zI || objT4 == obj) {
            objT4 = new gb0(yzVar, (byte) 21);
            uu5Var.t0(objT4);
        }
        return ick.Z(sr9Var, (gt5) objT4);
    }
}
