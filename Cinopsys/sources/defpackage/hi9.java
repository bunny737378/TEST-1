package defpackage;

import com.cinopsys.movieshows.R;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hi9 {
    public static final float c;
    public static final float d;
    public static final List a = bn1.O(new o35(-4.0f, -2.0f, 2.0f), new o35(2.0f, -1.0f, -5.0f), new o35(5.0f, -2.0f, -10.0f));
    public static final float b = 4.0f;
    public static final float e = 48.0f;
    public static final float f = 30.0f;
    public static final float g = 14.0f;
    public static final float h = 36.0f;
    public static final float i = 18.0f;
    public static final float j = (16.0f - ((((48.0f - 36.0f) + 0.0f) / 2.0f) + 0.0f)) + 0.0f;

    static {
        float f2 = (112.0f - ((4.0f * 2.0f) + 0.0f)) + 0.0f;
        c = f2;
        d = (f2 * 0.5625f) + 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0105  */
    public static final void a(nj9 nj9Var, oid oidVar, v30 v30Var, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i2) {
        String strJ;
        String strT;
        String strT2;
        o37 o37VarE;
        uu5 uu5Var2 = uu5Var;
        oidVar.getClass();
        v30Var.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var2.k0(82584682);
        int i3 = i2 | (uu5Var2.i(nj9Var) ? 4 : 2) | (uu5Var2.g(oidVar) ? 32 : 16) | (uu5Var2.e(v30Var.ordinal()) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192);
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            Object[] objArr = new Object[0];
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new d79((byte) 19);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var2, 48);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT2);
            }
            e4a e4aVar2 = (e4a) objT2;
            List list = nj9Var.a;
            String strC0 = xg7.C0((ne6) ql2.K0(list), v30Var, uu5Var2);
            String strV = ual.V(R.plurals.streak_episode_count, list.size(), new Object[]{Integer.valueOf(list.size())}, uu5Var2);
            int i4 = oidVar.b;
            Integer numValueOf = Integer.valueOf(i4);
            if (i4 <= 0) {
                numValueOf = null;
            }
            o37 o37Var = oidVar.c;
            if (o37Var != null) {
                String string = o37Var.toString();
                gu3 gu3Var = gu3.a;
                if (gu3.s(string) || gu3.p(string) || (o37VarE = gu3.E(string)) == null) {
                    strJ = null;
                } else {
                    strJ = gu3.j(o37VarE, gu3.c ? "HH:mm" : gu3.u("h:mm a", "hmm"));
                }
            } else {
                strJ = null;
            }
            if (numValueOf == null) {
                uu5Var2.i0(-735198756);
                uu5Var2.r(false);
                strT = null;
            } else {
                uu5Var2.i0(-735198755);
                strT = lyb.t(numValueOf.intValue(), 2, 0, uu5Var2, true);
                uu5Var2.r(false);
            }
            String strR0 = ql2.R0(ze0.M0(new String[]{strT, strJ}), " · ", null, null, null, 62);
            if (strR0.length() == 0) {
                strR0 = null;
            }
            if (numValueOf == null) {
                uu5Var2.i0(-735047414);
                uu5Var2.r(false);
                strT2 = null;
            } else {
                uu5Var2.i0(-735047413);
                strT2 = lyb.t(numValueOf.intValue(), 2, 4, uu5Var2, false);
                uu5Var2.r(false);
            }
            String strD0 = ual.d0(((Boolean) e4aVar.getValue()).booleanValue() ? R.string.collapse : R.string.expand, uu5Var2);
            pr9 pr9Var = pr9.q;
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
            u03.d.getClass();
            za7 za7Var = ci7.l0;
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            String str = oidVar.a;
            xg7.r(strC0, str, strR0, xg7.G0(new String[]{strC0, strV, str, strT2, strJ}, uu5Var2), et5Var, ul8.N(791845835, new kz0(strD0, strC0, strV, e4aVar, e4aVar2), uu5Var2), ul8.N(1718600588, new kj4(list, e4aVar, (byte) 24), uu5Var2), uu5Var2, ((i3 << 3) & 57344) | 1769472, 0);
            ul8.f(((Boolean) e4aVar.getValue()).booleanValue(), null, qr4.d(ayc.o0(200, 0, null, 6), 14).a(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2)), qr4.m(ayc.o0(200, 0, null, 6), 14).a(qr4.g(ayc.o0(150, 0, null, 6), 0.0f, 2)), null, ul8.N(453094108, new vh((Object) list, (Object) oidVar, (Object) gt5Var, e4aVar2, (byte) 19), uu5Var2), uu5Var, 1572870, 18);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0(nj9Var, oidVar, v30Var, et5Var, gt5Var, i2);
        }
    }

    public static final void b(int i2, et5 et5Var, uu5 uu5Var, String str, boolean z) {
        uu5Var.k0(-1077634017);
        int i3 = (uu5Var.h(z) ? 4 : 2) | i2 | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            zz zzVarB = b00.b(z ? 180.0f : 0.0f, ayc.o0(200, 0, null, 6), "runExpand", null, uu5Var, 3072, 20);
            sr9 sr9VarJ0 = leg.J0(pr9.q, 0.0f, 0.0f, j, 0.0f, 11);
            boolean z2 = ((i3 & 14) == 4) | ((i3 & 896) == 256);
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new ep2((byte) 2, et5Var, z);
                uu5Var.t0(objT);
            }
            ick.g(et5Var, a8e.b(sr9VarJ0, false, (gt5) objT), false, null, null, null, ul8.N(-789003331, new kj4(str, zzVarB, (byte) 23), uu5Var), uu5Var, ((i3 >> 6) & 14) | 1572864, 60);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mv1(i2, et5Var, str, z);
        }
    }

    public static final void c(ne6 ne6Var, boolean z, boolean z2, sr9 sr9Var, et5 et5Var, uu5 uu5Var, int i2) {
        String strE0;
        cn2 cn2Var;
        boolean z3;
        zk4 zk4Var;
        uu5 uu5Var2;
        o37 o37VarE;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(1929914164);
        int i3 = i2 | (uu5Var3.i(ne6Var) ? 4 : 2) | (uu5Var3.h(z) ? 32 : 16) | (uu5Var3.h(z2) ? 256 : 128) | (uu5Var3.g(sr9Var) ? 2048 : 1024) | (uu5Var3.i(et5Var) ? 16384 : 8192);
        if (uu5Var3.Y(i3 & 1, (i3 & 9363) != 9362)) {
            zk4 zk4Var2 = sl8.a;
            cn2 cn2Var2 = ((pl8) uu5Var3.k(zk4Var2)).a;
            String strJ0 = xg7.j0(ne6Var, uu5Var3);
            Integer num = ne6Var.n;
            String strJ = null;
            if (num == null || z) {
                num = null;
            }
            if (num == null) {
                uu5Var3.i0(1640940757);
                uu5Var3.r(false);
                strE0 = null;
            } else {
                uu5Var3.i0(1640940758);
                strE0 = ual.e0(R.string.chart_point_episode, new Object[]{Integer.valueOf(num.intValue())}, uu5Var3);
                uu5Var3.r(false);
            }
            String str = strE0 == null ? strJ0 : strE0;
            String str2 = ne6Var.g;
            if (str2 == null || xcg.X0(str2)) {
                str2 = null;
            }
            if (z2) {
                String str3 = ne6Var.b;
                str3.getClass();
                gu3 gu3Var = gu3.a;
                if (!gu3.s(str3) && !gu3.p(str3) && (o37VarE = gu3.E(str3)) != null) {
                    strJ = gu3.j(o37VarE, gu3.c ? "HH:mm" : gu3.u("h:mm a", "hmm"));
                }
            }
            t5h t5hVarA = t5h.a(((pl8) uu5Var3.k(zk4Var2)).b.l, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151);
            String strG0 = xg7.G0(new String[]{strJ0, str2, strJ}, uu5Var3);
            String str4 = str2;
            String str5 = strJ;
            sr9 sr9VarQ = ayc.q(ttf.j(ttf.f(sr9Var, 1.0f), e, 0.0f, 2), false, null, null, et5Var, 15);
            boolean zG = uu5Var3.g(strG0);
            Object objT = uu5Var3.T();
            if (zG || objT == a13.a) {
                objT = new bf6(strG0, (byte) 28);
                uu5Var3.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarQ, (gt5) objT);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var3, 48);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarA);
            u03.d.getClass();
            za7 za7Var = ci7.l0;
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(akd.y, uu5Var3, xhdVarA);
            tl8.P(akd.x, uu5Var3, scbVarM);
            tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
            tl8.K(uu5Var3);
            tl8.P(akd.w, uu5Var3, sr9VarF0);
            if (str == null) {
                uu5Var3.i0(-2045321971);
                uu5Var3.r(false);
                uu5Var2 = uu5Var3;
                zk4Var = zk4Var2;
                z3 = false;
                cn2Var = cn2Var2;
            } else {
                uu5Var3.i0(-2045321970);
                cn2Var = cn2Var2;
                z3 = false;
                zk4Var = zk4Var2;
                r4h.b(str, ttf.v(pr9.q, f, 0.0f, 2), cn2Var2.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var3, 48, 0, 131064);
                uu5Var2 = uu5Var3;
                uu5Var2.r(false);
            }
            r4h.b(str4 == null ? "" : str4, new xj7(1.0f, true), cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 2, false, h9g.n(uu5Var) ? Integer.MAX_VALUE : 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 384, 110584);
            uu5Var3 = uu5Var;
            if (str5 == null) {
                uu5Var3.i0(-2044873649);
            } else {
                uu5Var3.i0(-2044873648);
                r4h.b(str5, null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var3, 0, 0, 131066);
            }
            uu5Var3.r(z3);
            uu5Var3.r(true);
        } else {
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zf(ne6Var, z, z2, sr9Var, et5Var, i2, (byte) 3);
        }
    }

    public static final void d(List list, boolean z, boolean z2, gt5 gt5Var, uu5 uu5Var, int i2) {
        int i3;
        ne6 ne6Var;
        float f2;
        float f3;
        pr9 pr9Var;
        sr9 sr9Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-164868797);
        boolean z3 = z;
        int i4 = i2 | (uu5Var2.g(list) ? 4 : 2) | (uu5Var2.h(z3) ? 32 : 16) | (uu5Var2.h(z2) ? 256 : 128) | (uu5Var2.i(gt5Var) ? 2048 : 1024);
        byte b2 = 0;
        if (uu5Var2.Y(i4 & 1, (i4 & 1171) != 1170)) {
            t8g t8gVar = (t8g) uu5Var2.k(w8g.a);
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(((ne6) it.next()).m);
            }
            boolean z4 = hashSet.size() > 1;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF = ttf.f(leg.J0(pr9Var2, 16.0f, 0.0f, 16.0f, 6.0f, 2), 1.0f);
            long j2 = t8gVar.q;
            float f4 = g;
            sr9 sr9VarH0 = leg.H0(v76.w(sr9VarF, j2, new z3g(f4, f4, f4, f4)), 12.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            Iterator itP = b3.p(uu5Var2, sr9VarF0, akd.w, 459891061, list);
            int i5 = 0;
            while (itP.hasNext()) {
                Object next = itP.next();
                int i6 = i5 + 1;
                boolean z5 = false;
                if (i5 < 0) {
                    bn1.b0();
                    throw null;
                }
                ne6 ne6Var2 = (ne6) next;
                if (i5 > 0) {
                    uu5Var2.i0(-813834383);
                    f3 = 0.0f;
                    ne6Var = ne6Var2;
                    i3 = i5;
                    f2 = 1.0f;
                    jz1.l(null, 1.0f, t8gVar.b, uu5Var, 48, 1);
                    uu5Var2 = uu5Var;
                } else {
                    i3 = i5;
                    ne6Var = ne6Var2;
                    f2 = 1.0f;
                    f3 = 0.0f;
                    uu5Var2.i0(541001331);
                }
                uu5Var2.r(false);
                zk4 zk4Var = ki9.a;
                uu5Var2.i0(975001337);
                boolean zBooleanValue = ((Boolean) uu5Var2.k(e37.a)).booleanValue();
                jy1 jy1Var = a13.a;
                if (zBooleanValue || !z2) {
                    pr9Var = pr9Var2;
                    uu5Var2.r(false);
                    sr9Var = pr9Var;
                } else {
                    Object objT = uu5Var2.T();
                    if (objT == jy1Var) {
                        objT = bf3.a(f3);
                        uu5Var2.t0(objT);
                    }
                    yz yzVar = (yz) objT;
                    boolean zI = uu5Var2.i(yzVar) | uu5Var2.e(i3);
                    Object objT2 = uu5Var2.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new ji9(yzVar, i3, z5, b2);
                        uu5Var2.t0(objT2);
                    }
                    jn4.h((ut5) objT2, uu5Var2, woi.a);
                    float f5 = uu5Var2.k(x13.j) == eh7.t ? f2 : -1.0f;
                    boolean zI2 = uu5Var2.i(yzVar) | uu5Var2.d(f5);
                    Object objT3 = uu5Var2.T();
                    if (zI2 || objT3 == jy1Var) {
                        objT3 = new fw7(yzVar, f5, (byte) 1);
                        uu5Var2.t0(objT3);
                    }
                    pr9Var = pr9Var2;
                    sr9 sr9VarZ = ick.Z(pr9Var, (gt5) objT3);
                    uu5Var2.r(false);
                    sr9Var = sr9VarZ;
                }
                ne6 ne6Var3 = ne6Var;
                boolean zI3 = ((i4 & 7168) == 2048) | uu5Var2.i(ne6Var3);
                Object objT4 = uu5Var2.T();
                if (zI3 || objT4 == jy1Var) {
                    objT4 = new ik5(gt5Var, ne6Var3, (byte) 27);
                    uu5Var2.t0(objT4);
                }
                c(ne6Var3, z4, z3, sr9Var, (et5) objT4, uu5Var2, (i4 << 3) & 896);
                z3 = z;
                pr9Var2 = pr9Var;
                i5 = i6;
                t8gVar = t8gVar;
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new za0(list, z, z2, gt5Var, i2, (byte) 2);
        }
    }

    public static final void e(ne6 ne6Var, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        uu5Var.k0(1577503224);
        int i3 = (uu5Var.i(ne6Var) ? 4 : 2) | i2 | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var2 = uu5Var;
            xg7.s(3072, 6, null, ul8.N(-1186536358, new k08((Object) ne6Var, (Object) cz2Var, (byte) 5), uu5Var), uu5Var2, ttf.q(sr9Var, c, d), null);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((byte) 1, i2, (qt5) cz2Var, (Object) ne6Var, (Object) sr9Var);
        }
    }

    public static final void f(List list, boolean z, uu5 uu5Var, int i2) {
        Object obj;
        List list2;
        yn1 yn1Var;
        rg1 rg1Var = xe8.A;
        uu5Var.k0(643632594);
        byte b2 = 4;
        int i3 = (uu5Var.g(list) ? 4 : 2) | i2 | (uu5Var.h(z) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            t8g t8gVar = (t8g) uu5Var.k(w8g.a);
            int iU = zsk.u(list.size() - 1, 0, 2);
            zz zzVarB = b00.b(z ? 1.0f : 0.0f, ayc.e0(0.55f, 380.0f, null, 4), "runFan", null, uu5Var, 3120, 20);
            boolean z2 = uu5Var.k(x13.j) == eh7.t;
            float f2 = b;
            float f3 = (2.0f * f2) + 0.0f + d + 0.0f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = ttf.q(pr9Var, 112.0f, f3);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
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
            uu5Var.i0(301934559);
            while (true) {
                obj = a13.a;
                list2 = a;
                yn1Var = yn1.a;
                if (iU <= 0) {
                    break;
                }
                ne6 ne6Var = (ne6) list.get(iU);
                float f4 = iU;
                sr9 sr9VarF = tl8.F(yn1Var.a(pr9Var, rg1Var), (f2 * f4) + 0.0f, (((-f2) + 0.0f) * f4) + 0.0f);
                o35 o35Var = (o35) list2.get(iU);
                boolean zG = uu5Var.g(zzVarB);
                Object objT = uu5Var.T();
                if (zG || objT == obj) {
                    objT = new e6(zzVarB, (byte) 3);
                    uu5Var.t0(objT);
                }
                e(ne6Var, ick.Z(sr9VarF, new qt0(objT, z2, (Object) o35Var, (byte) 4)), ul8.N(-389703338, new t6((Object) t8gVar, (byte) 22), uu5Var), uu5Var, 384);
                iU--;
            }
            uu5Var.r(false);
            ne6 ne6Var2 = (ne6) ql2.K0(list);
            sr9 sr9VarA = yn1Var.a(pr9Var, rg1Var);
            o35 o35Var2 = (o35) list2.get(0);
            boolean zG2 = uu5Var.g(zzVarB);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                b2 = 4;
                objT2 = new e6(zzVarB, (byte) 4);
                uu5Var.t0(objT2);
            } else {
                b2 = 4;
            }
            e(ne6Var2, ick.Z(sr9VarA, new qt0((et5) objT2, z2, o35Var2, b2)), ul8.N(294133240, new k08(list, t8gVar, b2), uu5Var), uu5Var, 384);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uh(list, z, i2, b2);
        }
    }

    public static final void g(ne6 ne6Var, a6a a6aVar, ut5 ut5Var) {
        ne6Var.getClass();
        a6aVar.getClass();
        ut5Var.getClass();
        String str = ne6Var.i;
        if (str == null) {
            return;
        }
        wh9 wh9Var = wh9.u;
        String str2 = ne6Var.k;
        if (str2 == null) {
            str2 = "";
        }
        rh9.a(a6aVar, str, wh9Var, str2, ne6Var.t, null, ne6Var.q, ne6Var.r, null, null, ne6Var.o, null, null, null, null, null, ne6Var.j, null, null, true, 228752);
        ut5Var.p(str, Boolean.valueOf(ne6Var.t));
    }
}
