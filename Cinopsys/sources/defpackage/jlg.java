package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jlg {
    public static final float a = (((60.0f - 52.0f) + 0.0f) / 2.0f) + 0.0f;
    public static final List b = bn1.O(wv0.u, wv0.v, wv0.w, wv0.x);
    public static final float c = 16.0f;
    public static final float d = 56.0f;
    public static final float e = 84.0f;
    public static final float f = 48.0f;
    public static final float g = 14.0f;
    public static final float h = 24.0f;
    public static final float i = 40.0f;

    public static final void a(int i2, uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.k0(171885628);
        if (uu5Var.Y(i2 & 1, i2 != 0)) {
            yz yzVarO = o(0.36f, 7000, uu5Var);
            boolean zI = uu5Var.i(yzVarO);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new r9(yzVarO, (byte) 18);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean zG = uu5Var.g(et5Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new c4c(et5Var, (byte) 13);
                uu5Var.t0(objT2);
            }
            uu5Var2 = uu5Var;
            qt.a(ttf.d(pr9.q, 1.0f), null, ul8.N(-1735034734, new v77(et5Var, (et5) objT2, ((pl8) uu5Var.k(sl8.a)).a.a), uu5Var), uu5Var2, 3078, 6);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r8g(i2, (byte) 7);
        }
    }

    public static final void b(int i2, et5 et5Var, uu5 uu5Var, boolean z) {
        uu5Var.k0(607247331);
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2 | (uu5Var.h(z) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var)).a.A;
            long j2 = ((pl8) uu5Var.k(zk4Var)).a.a;
            sr9 sr9VarQ = ttf.q(pr9.q, i, 24.0f);
            boolean zF = ((i3 & 14) == 4) | uu5Var.f(j) | uu5Var.f(j2) | ((i3 & 112) == 32);
            Object objT = uu5Var.T();
            if (zF || objT == a13.a) {
                objT = new yf(et5Var, j, j2, z, (byte) 1);
                uu5Var.t0(objT);
            }
            tn1.a(0, uu5Var, bv3.r(sr9VarQ, (gt5) objT));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o21(et5Var, z, i2);
        }
    }

    public static final void c(hji hjiVar, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        uu5Var.k0(768682502);
        int i3 = i2 | (uu5Var.g(hjiVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new qxb(hjiVar, et5Var, et5Var2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarZ = ick.Z(pr9.q, (gt5) objT);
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
            r9g.a(hjiVar.a, hjiVar.b, 0.0f, uu5Var, 0, 4);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) hjiVar, et5Var, (Object) et5Var2, i2, (byte) 5);
        }
    }

    public static final void d(h66 h66Var, wv0 wv0Var, boolean z, uu5 uu5Var, int i2) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1012421802);
        int i3 = i2 | (uu5Var2.e(h66Var.ordinal()) ? 4 : 2) | (uu5Var2.e(wv0Var.ordinal()) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = uu5Var2.k(x13.j) == eh7.t;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarC0 = bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var2), true);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarC0);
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
            jhd jhdVar = hw7.a;
            sr9 sr9VarG = dtk.g(ttf.h(ttf.f(leg.F0(pr9Var, 12.0f), 1.0f), 256.0f), hw7.a);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarG, ((pl8) uu5Var2.k(zk4Var)).a.H, qt.e);
            Object objT = uu5Var2.T();
            byte b2 = 14;
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new f9g(b2);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarW, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarA);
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
            ul8.d(z, null, qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(150, 0, null, 6), 0.0f, 2), null, ul8.N(651853270, new t31((Object) h66Var, (Object) wv0Var, z2, (byte) 6), uu5Var2), uu5Var2, ((i3 >> 6) & 14) | 200064, 18);
            uu5Var2.r(true);
            sr9 sr9VarH0 = leg.H0(pr9Var, 24.0f, 0.0f, 2);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarH0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            ayc.k(uu5Var2, ttf.h(pr9Var, 12.0f));
            String strD0 = ual.d0(h66Var.q, uu5Var2);
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.g;
            po5 po5Var = po5.A;
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new f9g((byte) 15);
                uu5Var2.t0(objT2);
            }
            r4h.b(strD0, a8e.b(pr9Var, false, (gt5) objT2), 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131004);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            r4h.b(ual.d0(h66Var.t, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            ayc.k(uu5Var2, ttf.h(pr9Var, 20.0f));
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) h66Var, (Object) wv0Var, z, i2, (byte) 23);
        }
    }

    public static final void e(int i2, et5 et5Var, et5 et5Var2, uu5 uu5Var, sr9 sr9Var) {
        uu5Var.k0(-322305775);
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2 | (uu5Var.i(et5Var2) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            zk4 zk4Var = sl8.a;
            long jC = wl2.c(0.12f, ((pl8) uu5Var.k(zk4Var)).a.q);
            sr9 sr9VarH = ttf.h(ttf.t(sr9Var, 216.0f), 72.0f);
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new tf(et5Var, et5Var2, (byte) 2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarH0 = leg.H0(v76.w(b3.h(12.0f, 12.0f, 12.0f, 12.0f, ick.Z(sr9VarH, (gt5) objT)), ((pl8) uu5Var.k(zk4Var)).a.p, qt.e), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
            uu5Var.i0(925433733);
            for (int i4 = 0; i4 < 5; i4++) {
                tn1.a(0, uu5Var, v76.w(ttf.q(pr9.q, 30.0f, 46.0f), jC, khd.b(6.0f)));
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uf(et5Var, et5Var2, sr9Var, i2, (byte) 3);
        }
    }

    public static final void f(wv0 wv0Var, float f2, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i2) {
        et5 et5Var3;
        et5 et5Var4 = et5Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-596980872);
        int i3 = i2 | (uu5Var2.e(wv0Var.ordinal()) ? 4 : 2) | (uu5Var2.d(f2) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.i(et5Var4) ? 2048 : 1024) | (uu5Var2.g(sr9Var) ? 16384 : 8192);
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            zk4 zk4Var = sl8.a;
            cn2 cn2Var = ((pl8) uu5Var2.k(zk4Var)).a;
            long jC = wl2.c(0.12f, cn2Var.q);
            sr9 sr9VarH = ttf.h(ttf.t(sr9Var, f2), 88.0f);
            boolean z = (i3 & 896) == 256;
            Object objT = uu5Var2.T();
            boolean z2 = z;
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = new i4c(et5Var, (byte) 18);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarH0 = leg.H0(v76.w(b3.h(12.0f, 12.0f, 12.0f, 12.0f, ick.Z(sr9VarH, (gt5) objT)), cn2Var.p, qt.e), 14.0f, 0.0f, 2);
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            pr9 pr9Var = pr9.q;
            tn1.a(0, uu5Var, v76.w(ttf.q(pr9Var, 36.0f, 54.0f), jC, khd.b(6.0f)));
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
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
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(pr9Var, 72.0f), 8.0f), jC, khd.b(4.0f)));
            xhd xhdVarA2 = uhd.a(new ee0(6.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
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
            dq4.d(ck7.O(e77.o(wv0Var).d, 0, uu5Var), null, b3.h(4.0f, 4.0f, 4.0f, 4.0f, ttf.p(pr9Var, 14.0f)), null, null, 0.0f, null, uu5Var, 56, 120);
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(pr9Var, 44.0f), 8.0f), jC, khd.b(4.0f)));
            uu5Var.r(true);
            uu5Var.r(true);
            sr9 sr9VarJ = ttf.j(pr9Var, 30.0f, 0.0f, 2);
            int i4 = i3 & 7168;
            boolean z4 = i4 == 2048;
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == jy1Var) {
                et5Var3 = et5Var2;
                objT2 = new i4c(et5Var3, (byte) 19);
                uu5Var.t0(objT2);
            } else {
                et5Var3 = et5Var2;
            }
            sr9 sr9VarH1 = leg.H0(v76.w(ick.Z(sr9VarJ, (gt5) objT2), cn2Var.a, khd.a), 14.0f, 0.0f, 2);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarH1);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            String strD0 = ual.d0(R.string.needs_attention_match_action, uu5Var);
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
            long j = cn2Var.b;
            boolean z5 = i4 == 2048;
            Object objT3 = uu5Var.T();
            if (z5 || objT3 == jy1Var) {
                objT3 = new i4c(et5Var3, (byte) 20);
                uu5Var.t0(objT3);
            }
            boolean z6 = false;
            et5Var4 = et5Var2;
            r4h.b(strD0, ick.Z(pr9Var, (gt5) objT3), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131064);
            uu5Var2 = uu5Var;
            jw6 jw6VarA = ul8.A();
            long j2 = cn2Var.b;
            sr9 sr9VarP = ttf.p(pr9Var, 18.0f);
            if (i4 == 2048) {
                z6 = true;
            }
            Object objT4 = uu5Var2.T();
            if (z6 || objT4 == jy1Var) {
                objT4 = new i4c(et5Var4, (byte) 21);
                uu5Var2.t0(objT4);
            }
            rs6.a(jw6VarA, null, ick.Z(sr9VarP, (gt5) objT4), j2, uu5Var2, 48, 0);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x17(wv0Var, f2, et5Var, et5Var4, sr9Var, i2, (byte) 3);
        }
    }

    public static final void g(wv0 wv0Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-1777465832);
        int i3 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            yz yzVarO = o(0.5f, 7500, uu5Var);
            boolean zI = uu5Var.i(yzVarO);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zI || objT == obj) {
                objT = new r9(yzVarO, (byte) 17);
                uu5Var.t0(objT);
            }
            final et5 et5Var = (et5) objT;
            boolean zG = uu5Var.g(et5Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new c4c(et5Var, (byte) 8);
                uu5Var.t0(objT2);
            }
            final et5 et5Var2 = (et5) objT2;
            final long j = ((pl8) uu5Var.k(sl8.a)).a.a;
            List list = b;
            int iIndexOf = list.indexOf(wv0Var);
            int i4 = iIndexOf >= 0 ? iIndexOf : 0;
            u47 u47VarE = bn1.E(list);
            final ArrayList arrayList = new ArrayList();
            Iterator it = u47VarE.iterator();
            while (true) {
                t47 t47Var = (t47) it;
                if (!t47Var.u) {
                    break;
                }
                Object next = t47Var.next();
                if (((Number) next).intValue() != i4) {
                    arrayList.add(next);
                }
            }
            final int iIntValue = ((Number) ql2.S0(arrayList)).intValue();
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = new f9g((byte) 16);
                uu5Var.t0(objT3);
            }
            final gt5 gt5Var = (gt5) objT3;
            final float fFloatValue = ((Number) gt5Var.j(Integer.valueOf(arrayList.size() - 1))).floatValue();
            final int i5 = i4;
            qt.a(ttf.d(pr9.q, 1.0f), null, ul8.N(2091766402, new vt5() { // from class: clg
                /* JADX WARN: Code duplicated, block: B:69:0x04a5  */
                @Override // defpackage.vt5
                public final Object g(Object obj2, Object obj3, Object obj4) {
                    final gt5 gt5Var2;
                    final et5 et5Var3;
                    ArrayList arrayList2;
                    final int i6;
                    gt5 gt5Var3;
                    gt5 gt5Var4;
                    et5 et5Var4;
                    jy1 jy1Var;
                    et5 et5Var5;
                    boolean zG2;
                    Object objT4;
                    clg clgVar = this;
                    ao1 ao1Var = (ao1) obj2;
                    uu5 uu5Var2 = (uu5) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    List list2 = jlg.b;
                    ao1Var.getClass();
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= uu5Var2.g(ao1Var) ? 4 : 2;
                    }
                    if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                        float fC = (((ao1Var.c() - ((list2.size() * 52.0f) + 0.0f)) + 0.0f) / (list2.size() + 1)) + 0.0f;
                        boolean zD = uu5Var2.d(fC);
                        Object objT5 = uu5Var2.T();
                        jy1 jy1Var2 = a13.a;
                        if (zD || objT5 == jy1Var2) {
                            objT5 = new x22(fC, (byte) 22);
                            uu5Var2.t0(objT5);
                        }
                        final gt5 gt5Var5 = (gt5) objT5;
                        boolean zG3 = uu5Var2.g(gt5Var5);
                        Object objT6 = uu5Var2.T();
                        if (zG3 || objT6 == jy1Var2) {
                            objT6 = new n9c(gt5Var5, (byte) 23);
                            uu5Var2.t0(objT6);
                        }
                        gt5 gt5Var6 = (gt5) objT6;
                        float f2 = 2.0f;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((((((((((ao1Var.c() - 216.0f) + 0.0f) / 2.0f) + 0.0f) + 216.0f) + 0.0f) - 12.0f) + 0.0f) - 10.0f) + 0.0f)) << 32) | 1114636288;
                        final ArrayList arrayList3 = arrayList;
                        int i7 = 32;
                        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                        int size = arrayList3.size();
                        int i8 = 0;
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj5 = arrayList3.get(i9);
                            i9++;
                            int i10 = i8 + 1;
                            if (i8 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            float f3 = f2;
                            ArrayList arrayList5 = arrayList4;
                            long j2 = ((ef4) gt5Var6.j(Integer.valueOf(((Number) obj5).intValue()))).a;
                            float f4 = r9g.a;
                            arrayList5.add(new hji(-56138606992949248L, ul8.A(), jFloatToRawIntBits, (((long) Float.floatToRawIntBits(ef4.a(j2))) << 32) | (((long) Float.floatToRawIntBits(ef4.b(jFloatToRawIntBits))) & 4294967295L), j2, (i8 * 0.05f) + 0.04f, 0.16f));
                            arrayList4 = arrayList5;
                            size = size;
                            i8 = i10;
                            f2 = f3;
                            gt5Var6 = gt5Var6;
                        }
                        gt5 gt5Var7 = gt5Var6;
                        float f5 = f2;
                        ArrayList arrayList6 = arrayList4;
                        final float f6 = ((cf4) pv2.n0(new cf4((ao1Var.c() - 24.0f) + 0.0f), new cf4(320.0f))).q;
                        final float fC2 = (((ao1Var.c() - f6) + 0.0f) / f5) + 0.0f;
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                        et5 et5Var6 = et5Var;
                        boolean zG4 = uu5Var2.g(et5Var6) | uu5Var2.i(arrayList6);
                        et5 et5Var7 = et5Var2;
                        boolean zG5 = zG4 | uu5Var2.g(et5Var7) | uu5Var2.g(gt5Var5) | uu5Var2.i(arrayList3);
                        final int i11 = iIntValue;
                        boolean zE = zG5 | uu5Var2.e(i11);
                        final et5 et5Var8 = et5Var6;
                        final long j3 = j;
                        boolean zF = zE | uu5Var2.f(j3) | uu5Var2.d(fC2) | uu5Var2.d(f6);
                        final ArrayList arrayList7 = arrayList6;
                        Object objT7 = uu5Var2.T();
                        gt5 gt5Var8 = gt5Var;
                        if (zF || objT7 == jy1Var2) {
                            gt5Var2 = gt5Var8;
                            et5Var3 = et5Var7;
                            objT7 = new gt5() { // from class: dlg
                                @Override // defpackage.gt5
                                public final Object j(Object obj6) {
                                    long j4;
                                    ph4 ph4Var = (ph4) obj6;
                                    ph4Var.getClass();
                                    float fFloatValue2 = ((Number) et5Var8.b()).floatValue();
                                    jlg.q(ph4Var, arrayList7, fFloatValue2, ((Number) et5Var3.b()).floatValue());
                                    oh4 oh4Var = new oh4(ph4Var, gt5Var5, (byte) 1);
                                    ArrayList arrayList8 = arrayList3;
                                    int size2 = arrayList8.size();
                                    int i12 = 0;
                                    int i13 = 0;
                                    while (true) {
                                        int i14 = i11;
                                        if (i13 >= size2) {
                                            long j5 = ((rma) oh4Var.j(Integer.valueOf(i14))).a;
                                            long j6 = j3;
                                            jlg.p(ph4Var, fFloatValue2, 0.38f, j5, 10.0f, j6);
                                            long j7 = ((rma) oh4Var.j(Integer.valueOf(i14))).a;
                                            float f7 = r9g.a;
                                            jlg.p(ph4Var, fFloatValue2, 0.66f, j7, 26.0f, -56138606992949248L);
                                            jlg.p(ph4Var, fFloatValue2, 0.54f, (((long) Float.floatToRawIntBits(ph4Var.y0((((((fC2 + f6) + 0.0f) - 14.0f) + 0.0f) - 28.0f) + 0.0f))) << 32) | (((long) Float.floatToRawIntBits(ph4Var.y0(68.0f))) & 4294967295L), 10.0f, j6);
                                            return woi.a;
                                        }
                                        Object obj7 = arrayList8.get(i13);
                                        int i15 = i13 + 1;
                                        int i16 = i12 + 1;
                                        if (i12 < 0) {
                                            bn1.b0();
                                            throw null;
                                        }
                                        int iIntValue3 = ((Number) obj7).intValue();
                                        float fFloatValue3 = ((Number) gt5Var2.j(Integer.valueOf(i12))).floatValue();
                                        long j8 = ((rma) oh4Var.j(Integer.valueOf(iIntValue3))).a;
                                        if (iIntValue3 == i14) {
                                            float f8 = r9g.a;
                                            j4 = -16281396385415168L;
                                        } else {
                                            float f9 = r9g.a;
                                            j4 = -56138606992949248L;
                                        }
                                        jlg.p(ph4Var, fFloatValue2, fFloatValue3, j8, 26.0f, j4);
                                        i13 = i15;
                                        i12 = i16;
                                    }
                                }
                            };
                            arrayList2 = arrayList3;
                            i6 = i11;
                            gt5Var3 = gt5Var5;
                            uu5Var2.t0(objT7);
                        } else {
                            gt5Var2 = gt5Var8;
                            et5Var3 = et5Var7;
                            i6 = i11;
                            arrayList2 = arrayList3;
                            gt5Var3 = gt5Var5;
                        }
                        bn1.a(sr9VarD, (gt5) objT7, uu5Var2, 6);
                        float f7 = ((cf4) gt5Var3.j(Integer.valueOf(i5))).q;
                        float f8 = jlg.a;
                        sr9 sr9VarP = ttf.p(tl8.F(pr9Var, (f7 - f8) + 0.0f, (176.0f - f8) + 0.0f), 60.0f);
                        float f9 = 8.0f + f8 + 0.0f;
                        tn1.a(0, uu5Var2, ual.d(sr9VarP, f5, j3, new z3g(f9, f9, f9, f9)));
                        uu5Var2.i0(142872127);
                        final int i12 = 0;
                        for (Object obj6 : list2) {
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            h3b h3bVarO = ck7.O(e77.o((wv0) obj6).d, 0, uu5Var2);
                            sr9 sr9VarP2 = ttf.p(tl8.F(pr9Var, ((cf4) gt5Var3.j(Integer.valueOf(i12))).q, 176.0f), 52.0f);
                            boolean zE2 = uu5Var2.e(i12) | uu5Var2.e(i6) | uu5Var2.g(et5Var8);
                            final float f10 = fFloatValue;
                            boolean zD2 = zE2 | uu5Var2.d(f10);
                            Object objT8 = uu5Var2.T();
                            if (zD2 || objT8 == jy1Var2) {
                                objT8 = new gt5() { // from class: elg
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj7) {
                                        xcd xcdVar = (xcd) obj7;
                                        xcdVar.getClass();
                                        if (i12 == i6) {
                                            float fN = jlg.n(((Number) et5Var8.b()).floatValue(), f10, 0.06f);
                                            xcdVar.w((0.001f > fN || fN > 0.999f) ? 0.0f : (float) (Math.sin(((double) (6.0f * fN)) * 3.141592653589793d) * ((double) (1.0f - fN)) * ((double) (xcdVar.K.b() * 5.0f))));
                                        }
                                        return woi.a;
                                    }
                                };
                                uu5Var2.t0(objT8);
                            }
                            pr9 pr9Var2 = pr9Var;
                            uu5 uu5Var3 = uu5Var2;
                            dq4.d(h3bVarO, null, b3.h(8.0f, 8.0f, 8.0f, 8.0f, ick.Z(sr9VarP2, (gt5) objT8)), null, null, 0.0f, null, uu5Var3, 56, 120);
                            i6 = i6;
                            uu5Var2 = uu5Var3;
                            et5Var8 = et5Var8;
                            i12 = i13;
                            list2 = list2;
                            ao1Var = ao1Var;
                            pr9Var = pr9Var2;
                            jy1Var2 = jy1Var2;
                            clgVar = this;
                            arrayList7 = arrayList7;
                            i7 = i7;
                            gt5Var2 = gt5Var2;
                            gt5Var3 = gt5Var3;
                        }
                        ao1 ao1Var2 = ao1Var;
                        int i14 = i6;
                        jy1 jy1Var3 = jy1Var2;
                        pr9 pr9Var3 = pr9Var;
                        List list3 = list2;
                        gt5 gt5Var9 = gt5Var2;
                        float f11 = 0.0f;
                        gt5 gt5Var10 = gt5Var7;
                        int i15 = i7;
                        ArrayList arrayList8 = arrayList7;
                        et5 et5Var9 = et5Var8;
                        uu5Var2.r(false);
                        uu5Var2.i0(142898006);
                        int size2 = arrayList2.size();
                        int i16 = 0;
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj7 = arrayList2.get(i17);
                            int i18 = i17 + 1;
                            int i19 = i16 + 1;
                            if (i16 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            int iIntValue3 = ((Number) obj7).intValue();
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((ef4.a(((ef4) gt5Var10.j(Integer.valueOf(iIntValue3))).a) - 10.0f) + f11)) << i15) | (((long) Float.floatToRawIntBits((ef4.b(((ef4) gt5Var10.j(Integer.valueOf(iIntValue3))).a) - 10.0f) + f11)) & 4294967295L);
                            if (iIntValue3 == i14) {
                                uu5Var2.i0(1384936998);
                                float f12 = r9g.a;
                                jw6 jw6VarB = p7b.d;
                                if (jw6VarB == null) {
                                    iw6 iw6Var = new iw6("Rounded.PriorityHigh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    h1g h1gVar = new h1g(-72057594037927936L);
                                    ArrayList arrayList9 = new ArrayList(i15);
                                    arrayList9.add(new x6b(12.0f, 19.0f));
                                    arrayList9.add(new f7b(-2.0f, 0.0f));
                                    arrayList9.add(new b7b(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f));
                                    arrayList9.add(new b7b(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f));
                                    iw6.a(iw6Var, arrayList9, 0, h1gVar);
                                    h1g h1gVar2 = new h1g(-72057594037927936L);
                                    ArrayList arrayList10 = new ArrayList(32);
                                    arrayList10.add(new x6b(12.0f, 3.0f));
                                    arrayList10.add(new c7b(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f));
                                    arrayList10.add(new j7b(8.0f));
                                    arrayList10.add(new c7b(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f));
                                    arrayList10.add(new h7b(2.0f, -0.9f, 2.0f, -2.0f));
                                    arrayList10.add(new k7b(5.0f));
                                    arrayList10.add(new c7b(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f));
                                    arrayList10.add(t6b.c);
                                    iw6.a(iw6Var, arrayList10, 0, h1gVar2);
                                    jw6VarB = iw6Var.b();
                                    p7b.d = jw6VarB;
                                }
                                jw6 jw6Var = jw6VarB;
                                boolean zG6 = uu5Var2.g(et5Var9) | uu5Var2.e(i16);
                                Object objT9 = uu5Var2.T();
                                if (zG6) {
                                    jy1Var = jy1Var3;
                                } else {
                                    jy1Var = jy1Var3;
                                    if (objT9 != jy1Var) {
                                        gt5Var4 = gt5Var9;
                                    }
                                    jlg.i(-16281396385415168L, jw6Var, jFloatToRawIntBits2, (et5) objT9, uu5Var2, 0);
                                    jw6 jw6VarA = ul8.A();
                                    et5Var5 = et5Var3;
                                    zG2 = uu5Var2.g(et5Var9) | uu5Var2.g(et5Var5);
                                    objT4 = uu5Var2.T();
                                    if (zG2 || objT4 == jy1Var) {
                                        objT4 = new jf(et5Var9, et5Var5, (byte) 4);
                                        uu5Var2.t0(objT4);
                                    }
                                    et5Var4 = et5Var5;
                                    jlg.i(-56138606992949248L, jw6VarA, jFloatToRawIntBits2, (et5) objT4, uu5Var2, 0);
                                    uu5Var2.r(false);
                                }
                                gt5Var4 = gt5Var9;
                                objT9 = new s0f(et5Var9, gt5Var4, i16, (byte) 1);
                                uu5Var2.t0(objT9);
                                jlg.i(-16281396385415168L, jw6Var, jFloatToRawIntBits2, (et5) objT9, uu5Var2, 0);
                                jw6 jw6VarA2 = ul8.A();
                                et5Var5 = et5Var3;
                                zG2 = uu5Var2.g(et5Var9) | uu5Var2.g(et5Var5);
                                objT4 = uu5Var2.T();
                                if (zG2) {
                                    objT4 = new jf(et5Var9, et5Var5, (byte) 4);
                                    uu5Var2.t0(objT4);
                                } else {
                                    objT4 = new jf(et5Var9, et5Var5, (byte) 4);
                                    uu5Var2.t0(objT4);
                                }
                                et5Var4 = et5Var5;
                                jlg.i(-56138606992949248L, jw6VarA2, jFloatToRawIntBits2, (et5) objT4, uu5Var2, 0);
                                uu5Var2.r(false);
                            } else {
                                gt5Var10 = gt5Var10;
                                gt5Var4 = gt5Var9;
                                et5Var4 = et5Var3;
                                jy1Var = jy1Var3;
                                uu5Var2.i0(1385293405);
                                float f13 = r9g.a;
                                jw6 jw6VarA3 = ul8.A();
                                boolean zG7 = uu5Var2.g(et5Var9) | uu5Var2.e(i16) | uu5Var2.g(et5Var4);
                                Object objT10 = uu5Var2.T();
                                if (zG7 || objT10 == jy1Var) {
                                    objT10 = new rz4((Object) et5Var9, i16, (Object) gt5Var4, (Object) et5Var4, (byte) 5);
                                    uu5Var2.t0(objT10);
                                }
                                jlg.i(-56138606992949248L, jw6VarA3, jFloatToRawIntBits2, (et5) objT10, uu5Var2, 0);
                                uu5Var2.r(false);
                            }
                            jy1Var3 = jy1Var;
                            i17 = i18;
                            et5Var3 = et5Var4;
                            i16 = i19;
                            gt5Var10 = gt5Var10;
                            i15 = 32;
                            gt5Var9 = gt5Var4;
                            f11 = 0.0f;
                        }
                        et5 et5Var10 = et5Var3;
                        jy1 jy1Var4 = jy1Var3;
                        uu5Var2.r(false);
                        boolean zG8 = uu5Var2.g(et5Var9);
                        Object objT11 = uu5Var2.T();
                        if (zG8 || objT11 == jy1Var4) {
                            objT11 = new c4c(et5Var9, (byte) 10);
                            uu5Var2.t0(objT11);
                        }
                        rg1 rg1Var = xe8.v;
                        dg.a((et5) objT11, tl8.G(ao1Var2.a(pr9Var3, rg1Var), 0.0f, 24.0f, 1), uu5Var2, 0);
                        float f14 = r9g.a;
                        jw6 jw6VarA4 = ul8.A();
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits((ef4.a(jFloatToRawIntBits) - 10.0f) + 0.0f)) << 32) | (((long) Float.floatToRawIntBits((ef4.b(jFloatToRawIntBits) - 10.0f) + 0.0f)) & 4294967295L);
                        boolean zG9 = uu5Var2.g(et5Var9);
                        Object objT12 = uu5Var2.T();
                        if (zG9 || objT12 == jy1Var4) {
                            objT12 = new c4c(et5Var9, (byte) 11);
                            uu5Var2.t0(objT12);
                        }
                        jlg.i(-56138606992949248L, jw6VarA4, jFloatToRawIntBits3, (et5) objT12, uu5Var2, 0);
                        wv0 wv0Var2 = (wv0) list3.get(i14);
                        boolean zG10 = uu5Var2.g(et5Var9);
                        Object objT13 = uu5Var2.T();
                        if (zG10 || objT13 == jy1Var4) {
                            objT13 = new c4c(et5Var9, (byte) 12);
                            uu5Var2.t0(objT13);
                        }
                        et5 et5Var11 = (et5) objT13;
                        boolean zG11 = uu5Var2.g(et5Var9);
                        Object objT14 = uu5Var2.T();
                        if (zG11 || objT14 == jy1Var4) {
                            objT14 = new c4c(et5Var9, (byte) 9);
                            uu5Var2.t0(objT14);
                        }
                        uu5 uu5Var4 = uu5Var2;
                        jlg.f(wv0Var2, f6, et5Var11, (et5) objT14, tl8.G(ao1Var2.a(pr9Var3, rg1Var), 0.0f, 24.0f, 1), uu5Var4, 0);
                        int size3 = arrayList8.size();
                        int i20 = 0;
                        while (i20 < size3) {
                            Object obj8 = arrayList8.get(i20);
                            i20++;
                            jlg.c((hji) obj8, et5Var9, et5Var10, uu5Var4, 0);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 3078, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new alg(wv0Var, i2);
        }
    }

    public static final void h(final wv0 wv0Var, final boolean z, uu5 uu5Var, int i2) {
        uu5Var.k0(-992787710);
        byte b2 = 16;
        int i3 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i2 | (uu5Var.h(z) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            yz yzVarO = o(0.45f, 7000, uu5Var);
            boolean zI = uu5Var.i(yzVarO);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zI || objT == obj) {
                objT = new r9(yzVarO, b2);
                uu5Var.t0(objT);
            }
            final et5 et5Var = (et5) objT;
            final cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            final long j = cn2Var.a;
            final String strN = e77.n(wv0Var, uu5Var);
            boolean zG = uu5Var.g(et5Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new c4c(et5Var, (byte) 7);
                uu5Var.t0(objT2);
            }
            final et5 et5Var2 = (et5) objT2;
            final List listO = bn1.O(new iji(sy1.P(), ual.d0(R.string.settings_instant_sync, uu5Var), Float.valueOf(0.22f)), new iji(jz1.C(), ual.e0(R.string.settings_sync_deletions, new Object[]{strN}, uu5Var), Float.valueOf(0.34f)), new iji(q6e.H(), ual.d0(R.string.settings_force_sync, uu5Var), Float.valueOf(0.48f)));
            qt.a(ttf.d(pr9.q, 1.0f), null, ul8.N(1884457816, new vt5() { // from class: blg
                @Override // defpackage.vt5
                public final Object g(Object obj2, Object obj3, Object obj4) {
                    ao1 ao1Var = (ao1) obj2;
                    uu5 uu5Var2 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ao1Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var2.g(ao1Var) ? 4 : 2;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fC = ao1Var.c();
                        boolean z2 = z;
                        boolean zH = uu5Var2.h(z2) | uu5Var2.d(fC);
                        Object objT3 = uu5Var2.T();
                        jy1 jy1Var = a13.a;
                        if (zH || objT3 == jy1Var) {
                            objT3 = new flg(z2, fC, (byte) 0);
                            uu5Var2.t0(objT3);
                        }
                        final gt5 gt5Var = (gt5) objT3;
                        Object objT4 = uu5Var2.T();
                        if (objT4 == jy1Var) {
                            objT4 = new f9g((byte) 17);
                            uu5Var2.t0(objT4);
                        }
                        final gt5 gt5Var2 = (gt5) objT4;
                        l6g l6gVar = x13.j;
                        eh7 eh7Var = eh7.q;
                        eh7 eh7Var2 = eh7.t;
                        ggc ggcVarA = l6gVar.a(z2 ? eh7Var2 : eh7Var);
                        cn2 cn2Var2 = cn2Var;
                        wv0 wv0Var2 = wv0Var;
                        final et5 et5Var3 = et5Var;
                        ick.c(ggcVarA, ul8.N(-612532200, new ied(cn2Var2, wv0Var2, et5Var3, strN), uu5Var2), uu5Var2, 56);
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                        et5 et5Var4 = et5Var2;
                        boolean zG2 = uu5Var2.g(et5Var4);
                        Object objT5 = uu5Var2.T();
                        if (zG2 || objT5 == jy1Var) {
                            objT5 = new i4c(et5Var4, (byte) 14);
                            uu5Var2.t0(objT5);
                        }
                        tn1.a(0, uu5Var2, v76.w(ick.Z(sr9VarD, (gt5) objT5), wl2.c(0.25f, -72057594037927936L), qt.e));
                        if (z2) {
                            eh7Var = eh7Var2;
                        }
                        ggc ggcVarA2 = l6gVar.a(eh7Var);
                        final List list = listO;
                        ick.c(ggcVarA2, ul8.N(-540144433, new ob(et5Var4, cn2Var2, list, et5Var3, z2), uu5Var2), uu5Var2, 56);
                        sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                        boolean zG3 = uu5Var2.g(et5Var3) | uu5Var2.g(gt5Var);
                        final long j2 = j;
                        boolean zF = zG3 | uu5Var2.f(j2) | uu5Var2.g(list);
                        Object objT6 = uu5Var2.T();
                        if (zF || objT6 == jy1Var) {
                            gt5 gt5Var3 = new gt5() { // from class: glg
                                @Override // defpackage.gt5
                                public final Object j(Object obj5) {
                                    ph4 ph4Var = (ph4) obj5;
                                    ph4Var.getClass();
                                    float fFloatValue = ((Number) et5Var3.b()).floatValue();
                                    float f2 = 2.0f;
                                    float f3 = 0.0f;
                                    cf4 cf4Var = new cf4((jlg.h / 2.0f) + 0.0f + 28.0f + 0.0f);
                                    gt5 gt5Var4 = gt5Var;
                                    float fY0 = ph4Var.y0(((cf4) gt5Var4.j(cf4Var)).q);
                                    float fY1 = ph4Var.y0((jlg.d / 2.0f) + 0.0f + jlg.c + 0.0f);
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fY0)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L);
                                    long j3 = j2;
                                    jlg.p(ph4Var, fFloatValue, 0.05f, jFloatToRawIntBits, 10.0f, j3);
                                    int i4 = 0;
                                    while (true) {
                                        gt5 gt5Var5 = gt5Var2;
                                        if (i4 >= 2) {
                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) / f2;
                                            float fY2 = ph4Var.y0(((cf4) gt5Var5.j(2)).q);
                                            jlg.p(ph4Var, fFloatValue, 0.48f, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fY2)) & 4294967295L), 12.0f, j3);
                                            return woi.a;
                                        }
                                        float fY3 = ph4Var.y0(((cf4) gt5Var4.j(new cf4((jlg.i / f2) + f3 + 28.0f + f3))).q);
                                        float fY4 = ph4Var.y0(((cf4) gt5Var5.j(Integer.valueOf(i4))).q);
                                        jlg.p(ph4Var, fFloatValue, ((Number) ((iji) list.get(i4)).u).floatValue(), (((long) Float.floatToRawIntBits(fY3)) << 32) | (((long) Float.floatToRawIntBits(fY4)) & 4294967295L), 10.0f, j3);
                                        i4++;
                                        f2 = f2;
                                        f3 = 0.0f;
                                    }
                                }
                            };
                            uu5Var2.t0(gt5Var3);
                            objT6 = gt5Var3;
                        }
                        bn1.a(sr9VarD2, (gt5) objT6, uu5Var2, 6);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 3078, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ine(wv0Var, z, i2);
        }
    }

    public static final void i(long j, jw6 jw6Var, long j2, et5 et5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(636309946);
        int i3 = i2 | (uu5Var.f(j) ? 4 : 2) | (uu5Var.g(jw6Var) ? 32 : 16) | (uu5Var.f(j2) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            sr9 sr9VarF = tl8.F(pr9.q, ef4.a(j2), ef4.b(j2));
            boolean z = (i3 & 7168) == 2048;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new i4c(et5Var, (byte) 15);
                uu5Var.t0(objT);
            }
            sr9 sr9VarZ = ick.Z(sr9VarF, (gt5) objT);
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
            r9g.a(j, jw6Var, 0.0f, uu5Var, i3 & 126, 4);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fi9(j, jw6Var, j2, et5Var, i2);
        }
    }

    public static final void j(wv0 wv0Var, et5 et5Var, uu5 uu5Var, int i2) {
        et5 et5Var2;
        wv0Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-1446833621);
        int i3 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i2 | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            xqe xqeVarJ = i53.J(6, 2, null, uu5Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            hc3 hc3Var = (hc3) objT;
            ws4 ws4Var = h66.v;
            boolean zI = uu5Var.i(ws4Var);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new o34(ws4Var, (byte) 1);
                uu5Var.t0(objT2);
            }
            qx3 qx3VarB = w2b.b(0, (et5) objT2, uu5Var, 0, 3);
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT3);
            }
            e4a e4aVar = (e4a) objT3;
            int i4 = i3 & 112;
            boolean zI2 = uu5Var.i(hc3Var) | uu5Var.g(xqeVarJ) | (i4 == 32);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == obj) {
                objT4 = new t01((Object) hc3Var, (Object) e4aVar, (Object) xqeVarJ, (Object) et5Var, (byte) 20);
                e4aVar = e4aVar;
                xqeVarJ = xqeVarJ;
                uu5Var.t0(objT4);
            }
            et5 et5Var3 = (et5) objT4;
            boolean z = i4 == 32;
            Object objT5 = uu5Var.T();
            if (z || objT5 == obj) {
                objT5 = new pui(et5Var, e4aVar, (byte) 1);
                uu5Var.t0(objT5);
            }
            et5Var2 = et5Var;
            qf2.a((et5) objT5, null, xqeVarJ, 0L, null, null, null, ul8.N(280825458, new tg0((Object) ws4Var, (Object) qx3VarB, (Object) et5Var3, (Object) hc3Var, (Object) wv0Var, (byte) 21), uu5Var), uu5Var, 12779520, 90);
        } else {
            et5Var2 = et5Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(wv0Var, et5Var2, i2, (byte) 25);
        }
    }

    public static final long k(float f2, long j, long j2, long j3) {
        float f3 = 1.0f - f2;
        float f4 = f3 * f3;
        float f5 = 2.0f * f3 * f2;
        float f6 = f2 * f2;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (j3 >> 32)) * f6) + (Float.intBitsToFloat((int) (j2 >> 32)) * f5) + (Float.intBitsToFloat((int) (j >> 32)) * f4);
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (j3 & 4294967295L)) * f6) + (Float.intBitsToFloat((int) (j2 & 4294967295L)) * f5) + (Float.intBitsToFloat((int) (j & 4294967295L)) * f4);
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public static final float l(float f2, float f3) {
        return nl4.g.b(n(f2, f3, 0.06f));
    }

    public static final long m(long j, w04 w04Var) {
        float fY0 = w04Var.y0(ef4.a(j));
        float fY1 = w04Var.y0(ef4.b(j));
        return (((long) Float.floatToRawIntBits(fY0)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L);
    }

    public static final float n(float f2, float f3, float f4) {
        return ee6.b(f2, f3, f4, 0.0f, 1.0f);
    }

    public static final yz o(float f2, int i2, uu5 uu5Var) {
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = bf3.a(f2);
            uu5Var.t0(objT);
        }
        yz yzVar = (yz) objT;
        boolean zI = uu5Var.i(yzVar);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == obj) {
            objT2 = new ilg(yzVar, i2, null);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, woi.a);
        return yzVar;
    }

    public static final void p(ph4 ph4Var, float f2, float f3, long j, float f4, long j2) {
        float fN = n(f2, f3, 0.07f);
        if (0.001f > fN || fN > 0.999f) {
            return;
        }
        ph4.X0(ph4Var, wl2.c((1.0f - fN) * 0.5f, j2), (nl4.d.b(fN) * ph4Var.y0(14.0f)) + ph4Var.y0(f4), j, 0.0f, new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0, 104);
    }

    public static final void q(ph4 ph4Var, ArrayList arrayList, float f2, float f3) {
        ph4 ph4Var2 = ph4Var;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            hji hjiVar = (hji) arrayList.get(i2);
            float f4 = (f2 - hjiVar.f) / hjiVar.g;
            sh3 sh3Var = nl4.e;
            float f5 = 0.0f;
            float f6 = 1.0f;
            float fB = sh3Var.b(zsk.t(f4, 0.0f, 1.0f));
            float fB2 = sh3Var.b(zsk.t(f4 - 0.4f, 0.0f, 1.0f));
            if (f4 <= 0.0f) {
                ph4Var2 = ph4Var;
            } else if (fB > fB2) {
                long jM = m(hjiVar.c, ph4Var2);
                long jM2 = m(hjiVar.d, ph4Var2);
                long jM3 = m(hjiVar.e, ph4Var2);
                long jK = k(fB2, jM, jM2, jM3);
                float f7 = fB2;
                int i4 = 1;
                while (i4 < 21) {
                    float f8 = i4 / 20.0f;
                    long j = jM3;
                    long j2 = jM2;
                    long j3 = jM;
                    long jK2 = k(lra.c(fB, f7, f8, f7), j3, j2, j);
                    float f9 = f5;
                    float f10 = f6;
                    jM = j3;
                    jM2 = j2;
                    jM3 = j;
                    ph4.x(ph4Var2, wl2.c(0.6f * f8 * f8 * f3, hjiVar.a), jK, jK2, ph4Var2.y0((f8 * 8.0f) + f10 + f9), 1, null, 0.0f, 480);
                    i4++;
                    ph4Var2 = ph4Var;
                    jK = jK2;
                    f7 = f7;
                    f6 = f10;
                    f5 = f9;
                    fB = fB;
                }
                ph4Var2 = ph4Var;
            }
            i2 = i3;
        }
    }
}
