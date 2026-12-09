package defpackage;

import com.cinopsys.movieshows.R;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d8g {
    public static final long a;
    public static final long b;
    public static final long c;
    public static final mx6 d;
    public static final v2 e;

    static {
        Float fValueOf = Float.valueOf(6.0f);
        Float fValueOf2 = Float.valueOf(7.0f);
        Float fValueOf3 = Float.valueOf(4.0f);
        Float fValueOf4 = Float.valueOf(5.0f);
        a = qt.D(8);
        b = qt.D(22);
        c = qt.D(13);
        ArrayList arrayList = new ArrayList(42);
        for (int i = 0; i < 42; i++) {
            arrayList.add(new cb6(((i / 3) + (i * 7)) % 5, null));
        }
        d = ayc.h0(arrayList);
        e = ayc.W(Float.valueOf(3.0f), fValueOf4, fValueOf3, fValueOf2, fValueOf, Float.valueOf(9.0f), fValueOf4, Float.valueOf(8.0f), fValueOf, fValueOf3, fValueOf2, fValueOf4);
    }

    public static final void a(ob6 ob6Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1168289651);
        int i2 = i | (uu5Var2.g(ob6Var) ? 4 : 2) | (uu5Var2.g(sr9Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            cn2 cn2Var = ((pl8) uu5Var2.k(zk4Var)).a;
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
            r4h.b(ob6Var.a, null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var, 0, 0, 131066);
            t5h t5hVarA = t5h.a(((pl8) uu5Var.k(zk4Var)).b.h, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777147);
            String strT = lyb.t(ob6Var.b, 2, 0, uu5Var, false);
            long j = cn2Var.q;
            io0 io0Var = new io0(c, t5hVarA.a.c, qt.C(0.25d));
            pr9 pr9Var = pr9.q;
            r4h.b(strT, leg.H0(pr9Var, 0.0f, 4.0f, 1), j, io0Var, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, t5hVarA, uu5Var, 0, 24576, 114672);
            r4h.b(ob6Var.c, null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            g(ob6Var.d, 0, uu5Var2, leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13));
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(ob6Var, sr9Var, i, (byte) 15);
        }
    }

    public static final void b(kg7 kg7Var, t8g t8gVar, k9g k9gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        t8gVar.getClass();
        k9gVar.getClass();
        uu5Var.k0(1242512247);
        int i2 = i | (uu5Var.g(kg7Var) ? 4 : 2) | (uu5Var.g(t8gVar) ? 32 : 16) | (uu5Var.g(k9gVar) ? 256 : 128) | 3072;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            String strD0 = ual.d0(R.string.stats_card_lately, uu5Var);
            cz2 cz2VarN = ul8.N(1340776742, new a8g(kg7Var, t8gVar, k9gVar, (byte) 0), uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(196656, 28, null, cz2VarN, uu5Var, pr9Var, strD0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 13, i, kg7Var, t8gVar, k9gVar, sr9Var2);
        }
    }

    public static final void c(final int i, final int i2, final int i3, final t8g t8gVar, final k9g k9gVar, final sr9 sr9Var, uu5 uu5Var, final int i4) {
        n32 n32Var;
        String str;
        String strG;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-660348855);
        int i5 = i4 | (uu5Var2.e(i) ? 4 : 2) | (uu5Var2.e(i2) ? 32 : 16) | (uu5Var2.e(i3) ? 256 : 128) | (uu5Var2.g(t8gVar) ? 2048 : 1024) | (uu5Var2.g(k9gVar) ? 16384 : 8192) | (uu5Var2.g(sr9Var) ? 131072 : 65536);
        if (uu5Var2.Y(i5 & 1, (74899 & i5) != 74898)) {
            cn2 cn2Var = ((pl8) uu5Var2.k(sl8.a)).a;
            String strE0 = null;
            if (i3 <= 0) {
                n32Var = null;
            } else {
                n32Var = new n32(i2 >= i3, ((double) i2) / ((double) i3));
            }
            String strD0 = ual.d0(i, uu5Var2);
            String strT = lyb.t(i2, 2, 0, uu5Var2, true);
            if (n32Var != null) {
                double dAbs = n32Var.b;
                if (dAbs >= 10.0d) {
                    if (dAbs < 10.0d) {
                        dAbs = Math.abs(dAbs - 1.0d) * 100.0d;
                    }
                    strG = bjb.j(ul8.Q(dAbs), "×");
                } else {
                    if (dAbs < 10.0d) {
                        dAbs = Math.abs(dAbs - 1.0d) * 100.0d;
                    }
                    strG = x7g.g(ul8.Q(dAbs) / 100.0f);
                }
                str = strG;
            } else {
                str = null;
            }
            boolean z = false;
            String strT2 = lyb.t(i2, 3, 0, uu5Var2, false);
            if (n32Var == null) {
                uu5Var2.i0(-1501927277);
            } else {
                uu5Var2.i0(-1501927276);
                int i6 = n32Var.a ? R.string.stats_change_up : R.string.stats_change_down;
                str.getClass();
                strE0 = ual.e0(i6, new Object[]{str}, uu5Var2);
                z = false;
            }
            uu5Var2.r(z);
            String strR0 = ql2.R0(ze0.M0(new String[]{strD0, strT2, strE0}), ual.d0(R.string.stats_list_separator, uu5Var2), null, null, null, 62);
            float f = h9g.a;
            String str2 = str;
            sr9 sr9VarF0 = leg.F0(v76.w(dtk.g(sr9Var, new z3g(f, f, f, f)), t8gVar.q, qt.e), 12.0f);
            boolean zG = uu5Var2.g(strR0);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                objT = new b5f(strR0, (byte) 8);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarF0, (gt5) objT);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarA);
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
            h9g.e(strD0, k9gVar, null, uu5Var2, (i5 >> 9) & 112, 4);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            qg1 qg1Var = xe8.F;
            cz2 cz2VarN = ul8.N(60806606, new mi9((Object) k9gVar, (Object) cn2Var, (Object) strT, (Object) n32Var, (Object) str2, (Object) t8gVar, (byte) 11), uu5Var2);
            uu5Var2 = uu5Var2;
            dq4.a(null, ee0Var, null, qg1Var, 0, 0, cz2VarN, uu5Var2, 1575936, 53);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(i, i2, i3, t8gVar, k9gVar, sr9Var, i4) { // from class: z7g
                public final /* synthetic */ int q;
                public final /* synthetic */ int t;
                public final /* synthetic */ int u;
                public final /* synthetic */ t8g v;
                public final /* synthetic */ k9g w;
                public final /* synthetic */ sr9 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    d8g.c(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void d(mx6 mx6Var, t8g t8gVar, k9g k9gVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        mx6Var.getClass();
        t8gVar.getClass();
        k9gVar.getClass();
        et5Var.getClass();
        uu5Var.k0(-432439786);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(t8gVar) ? 32 : 16) | (uu5Var.g(k9gVar) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | 24576;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            String strD0 = ual.d0(R.string.stats_paywall_cta, uu5Var);
            cz2 cz2VarN = ul8.N(533008213, new mi9(t8gVar, cn2Var, strD0, et5Var, k9gVar, mx6Var), uu5Var);
            int i3 = 24582 | ((i2 >> 6) & 112);
            pr9 pr9Var = pr9.q;
            h9g.g(pr9Var, et5Var, strD0, cz2VarN, uu5Var, i3, 8);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((Object) mx6Var, (Object) t8gVar, (Object) k9gVar, et5Var, sr9Var2, i, (byte) 17);
        }
    }

    public static final void e(t8g t8gVar, uu5 uu5Var, int i) {
        byte b2;
        t8g t8gVar2 = t8gVar;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(183213106);
        int i2 = i | (uu5Var2.g(t8gVar2) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                long j = t8gVar2.c;
                wl2 wl2Var = new wl2(j);
                long j2 = t8gVar2.e;
                objT = t8g.a(t8gVar2, j, 0L, ayc.W(wl2Var, new wl2(j2), new wl2(j2), new wl2(j2)), 31735);
                uu5Var2.t0(objT);
            }
            t8g t8gVar3 = (t8g) objT;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new k0g((byte) 18);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarA = a8e.a(sr9VarH0, (gt5) objT2);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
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
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = new anf((byte) 20);
                uu5Var2.t0(objT3);
            }
            as4.j(d, 14, t8gVar3, (et5) objT3, null, 0.0f, 4.0f, null, null, null, null, null, null, null, null, uu5Var, 3126, 32688);
            uu5Var2 = uu5Var;
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = new anf((byte) 21);
                uu5Var2.t0(objT4);
            }
            yy1.g(e, "", t8gVar, (et5) objT4, null, eo2.t, null, null, null, null, null, null, 0.0f, 48.0f, uu5Var2, ((i2 << 6) & 896) | 199734, 24576, 16336);
            t8gVar2 = t8gVar;
            b2 = 1;
            uu5Var2.r(true);
        } else {
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d7g(t8gVar2, i, b2);
        }
    }

    public static final void f(int i, t8g t8gVar, sr9 sr9Var, et5 et5Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        sr9 sr9Var2;
        sr9 sr9VarQ;
        pr9 pr9Var;
        et5 et5Var2;
        t8gVar.getClass();
        sr9Var.getClass();
        uu5Var.k0(1676918398);
        int i3 = i2 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.g(t8gVar) ? 32 : 16) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            String strD0 = ual.d0(R.string.stats_mosaic_see_all, uu5Var);
            sr9 sr9VarF = d26.f(0.6666667f, sr9Var, false);
            float f = h9g.a;
            sr9 sr9VarW = v76.w(dtk.g(sr9VarF, new z3g(f, f, f, f)), t8gVar.c, qt.e);
            pr9 pr9Var2 = pr9.q;
            if (et5Var == null) {
                sr9Var2 = sr9VarW;
                pr9Var = pr9Var2;
                et5Var2 = et5Var;
                sr9VarQ = pr9Var;
            } else {
                sr9Var2 = sr9VarW;
                sr9VarQ = ayc.q(pr9Var2, false, null, new hgd(0), et5Var, 11);
                pr9Var = pr9Var2;
                et5Var2 = et5Var;
            }
            sr9 sr9VarK = sr9Var2.K(sr9VarQ);
            boolean zG = ((i3 & 7168) == 2048) | uu5Var.g(strD0);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new qb(et5Var2, strD0);
                uu5Var.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarK, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarA);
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
            zk4 zk4Var = sl8.a;
            t5h t5hVarA = t5h.a(((pl8) uu5Var.k(zk4Var)).b.n, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
            z1d z1dVar = x7g.a;
            r4h.b(ual.e0(R.string.stats_mosaic_more, new Object[]{x7g.b(i, v7g.z, new k0g((byte) 17))}, uu5Var), leg.H0(pr9Var, 4.0f, 0.0f, 2), ((pl8) uu5Var.k(zk4Var)).a.s, new io0(a, t5hVarA.a.c, qt.C(0.25d)), 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, t5hVarA, uu5Var, 0, 24576, 114672);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu(i, t8gVar, sr9Var, et5Var, i2);
        }
    }

    public static final void g(int i, int i2, uu5 uu5Var, sr9 sr9Var) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1206848587);
        int i3 = (uu5Var2.e(i) ? 4 : 2) | i2 | (uu5Var.g(sr9Var) ? 32 : 16);
        if (!uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var2.b0();
        } else {
            if (i <= 0) {
                f0d f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new b58((byte) 1, i, i2, sr9Var);
                    return;
                }
                return;
            }
            zk4 zk4Var = sl8.a;
            cn2 cn2Var = ((pl8) uu5Var2.k(zk4Var)).a;
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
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
            r4h.b(ual.d0(R.string.stats_rewatches, uu5Var2), null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
            r4h.b(x7g.d(i), null, cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var.k(zk4Var)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777147), uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new b58((byte) 2, i, i2, sr9Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r33v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v40, types: [mp4] */
    /* JADX WARN: Type inference failed for: r7v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v2, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v4, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    public static final void h(ecb ecbVar, y9h y9hVar, final zd9 zd9Var, final k9g k9gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        ?? r7;
        pw7 pw7Var;
        String strB;
        boolean z;
        ?? r14;
        String strI;
        ?? arrayList;
        int i2;
        boolean z2;
        boolean z3;
        y9hVar.getClass();
        k9gVar.getClass();
        uu5Var.k0(779845011);
        int i3 = i | (uu5Var.g(ecbVar) ? 4 : 2) | (uu5Var.g(y9hVar) ? 32 : 16) | (uu5Var.e(zd9Var.ordinal()) ? 256 : 128) | (uu5Var.g(k9gVar) ? 2048 : 1024) | 24576;
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            final cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            h3j h3jVar = ecbVar.a;
            int i4 = h3jVar.b;
            int i5 = h3jVar.c;
            int i6 = i4 + i5;
            float fR = i6 == 0 ? 0.0f : ul8.R((i4 * 100.0f) / i6) / 100.0f;
            int i7 = h3jVar.d;
            int i8 = h3jVar.g;
            int i9 = h3jVar.f;
            uu5Var.i0(809859454);
            pw7 pw7VarW = bn1.w();
            if (i7 > 0 || h3jVar.b > 0) {
                uu5Var.i0(226216752);
                pw7Var = pw7VarW;
                pw7Var.add(new pb6(true, ual.d0(R.string.stats_movie_time, uu5Var), h3jVar.b, fR, bn1.N(ual.V(R.plurals.stats_movies_plural, i7, new Object[]{x7g.d(i7)}, uu5Var))));
                uu5Var.r(false);
            } else {
                uu5Var.i0(226489676);
                uu5Var.r(false);
                pw7Var = pw7VarW;
            }
            if (i8 > 0 || i9 > 0 || i5 > 0) {
                uu5Var.i0(226571640);
                long j = i8;
                if (j < 10000) {
                    strB = x7g.d(j);
                } else {
                    z1d z1dVar = x7g.a;
                    strB = x7g.b(j, w7g.z, new k0g((byte) 16));
                }
                String strV = ual.V(R.plurals.stats_episodes_plural, i8, new Object[]{strB}, uu5Var);
                Integer numValueOf = Integer.valueOf(i9);
                String strV2 = null;
                if (i9 <= 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    uu5Var.i0(226758383);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(226758384);
                    int iIntValue = numValueOf.intValue();
                    strV2 = ual.V(R.plurals.stats_shows_plural, iIntValue, new Object[]{x7g.d(iIntValue)}, uu5Var);
                    uu5Var.r(false);
                }
                pw7Var.add(new pb6(false, ual.d0(R.string.stats_tv_time, uu5Var), h3jVar.c, 1.0f - fR, ze0.M0(new String[]{strV, strV2})));
                z = false;
                uu5Var.r(false);
            } else {
                uu5Var.i0(227021388);
                uu5Var.r(false);
                z = false;
            }
            final pw7 pw7VarN = bn1.n(pw7Var);
            uu5Var.r(z);
            dt5 dt5Var = ecbVar.z;
            iwa iwaVar = ecbVar.H;
            boolean z4 = y9hVar instanceof v9h;
            zd9 zd9Var2 = zd9.q;
            boolean z5 = z4 && zd9Var == zd9Var2 && iwaVar != null;
            if (z5) {
                r14 = 0;
                strI = cg5.l(uu5Var, 2106760767, R.string.ov_total_watch_time, uu5Var, false);
            } else {
                r14 = 0;
                uu5Var.i0(2106762348);
                strI = i(y9hVar, zd9Var, uu5Var);
                uu5Var.r(false);
            }
            final String strT = lyb.t(h3jVar.a, 2, r14, uu5Var, r14);
            if (zd9Var == zd9Var2) {
                if (!z5) {
                    uu5Var.i0(885600285);
                    uu5Var.r(false);
                    arrayList = new ArrayList(rl2.t0(pw7VarN, 10));
                    ListIterator listIterator = pw7VarN.listIterator(0);
                    while (true) {
                        ow7 ow7Var = (ow7) listIterator;
                        if (!ow7Var.hasNext()) {
                            break;
                        }
                        pb6 pb6Var = (pb6) ow7Var.next();
                        arrayList.add(new ob6(pb6Var.c, pb6Var.a ? dt5Var.h : dt5Var.i, pb6Var.b, ql2.R0(pb6Var.e, " · ", null, null, null, 62)));
                    }
                } else {
                    uu5Var.i0(885339916);
                    String strD0 = ual.d0(R.string.ov_this_month, uu5Var);
                    ybb ybbVar = iwaVar.d;
                    int i10 = ybbVar.a;
                    int i11 = ybbVar.b + ybbVar.c;
                    ob6 ob6Var = new ob6(i10, 0, strD0, ual.V(R.plurals.stats_plays_plural, i11, new Object[]{x7g.d(i11)}, uu5Var));
                    String strD1 = ual.d0(R.string.ov_this_year, uu5Var);
                    ybb ybbVar2 = iwaVar.e;
                    int i12 = ybbVar2.a;
                    int i13 = ybbVar2.b + ybbVar2.c;
                    arrayList = bn1.O(ob6Var, new ob6(i12, 0, strD1, ual.V(R.plurals.stats_plays_plural, i13, new Object[]{x7g.d(i13)}, uu5Var)));
                    uu5Var.r(false);
                }
            } else {
                uu5Var.i0(885287092);
                uu5Var.r(r14);
                arrayList = mp4.q;
            }
            ?? r1 = arrayList;
            if (zd9Var == zd9.t) {
                i2 = dt5Var.h;
            } else if (zd9Var == zd9.u) {
                i2 = dt5Var.i;
            } else {
                i2 = z5 ? dt5Var.g : 0;
            }
            final String strM = cg5.m(strI, ". ", strT);
            float f = c44.b;
            ee0 ee0Var = new ee0(f, true, new ds());
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(ee0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            final int i14 = i2;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z6 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z6) {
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
            final boolean z7 = z5;
            final String str = strI;
            ?? r8 = uu5Var;
            h9g.g(null, null, null, ul8.N(1246981064, new vt5() { // from class: b8g
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    boolean z8;
                    List list;
                    uu5 uu5Var2;
                    int i15;
                    uu5 uu5Var3 = (uu5) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarH0 = leg.H0(pr9Var2, 16.0f, 0.0f, 2);
                        String str2 = strM;
                        boolean zG = uu5Var3.g(str2);
                        Object objT = uu5Var3.T();
                        if (zG || objT == a13.a) {
                            objT = new b5f(str2, (byte) 9);
                            uu5Var3.t0(objT);
                        }
                        sr9 sr9VarA = a8e.a(sr9VarH0, (gt5) objT);
                        bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarA);
                        u03.d.getClass();
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(ci7.l0);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(akd.y, uu5Var3, bo2VarA2);
                        tl8.P(akd.x, uu5Var3, scbVarM2);
                        tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode2));
                        tl8.K(uu5Var3);
                        tl8.P(akd.w, uu5Var3, sr9VarF1);
                        t5h t5hVar = ((pl8) uu5Var3.k(sl8.a)).b.k;
                        cn2 cn2Var2 = cn2Var;
                        r4h.b(str, null, cn2Var2.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var3, 0, 0, 131066);
                        t5h t5hVar2 = k9gVar.d;
                        r4h.b(strT, null, cn2Var2.q, new io0(d8g.b, t5hVar2.a.c, qt.C(0.25d)), 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, t5hVar2, uu5Var3, 0, 24576, 114674);
                        uu5 uu5Var4 = uu5Var3;
                        zd9 zd9Var3 = zd9.q;
                        zd9 zd9Var4 = zd9Var;
                        pw7 pw7Var2 = pw7VarN;
                        List arrayList2 = mp4.q;
                        if (zd9Var4 != zd9Var3) {
                            pb6 pb6Var2 = (pb6) ql2.l1(pw7Var2);
                            List list2 = pb6Var2 != null ? pb6Var2.e : null;
                            list = list2 == null ? arrayList2 : list2;
                            z8 = false;
                        } else {
                            if (z7) {
                                arrayList2 = new ArrayList();
                                z8 = false;
                                ListIterator listIterator2 = pw7Var2.listIterator(0);
                                while (true) {
                                    ow7 ow7Var2 = (ow7) listIterator2;
                                    if (!ow7Var2.hasNext()) {
                                        break;
                                    }
                                    vl2.x0(arrayList2, ((pb6) ow7Var2.next()).e);
                                }
                            } else {
                                z8 = false;
                            }
                            list = arrayList2;
                        }
                        if (list.isEmpty()) {
                            boolean z9 = z8;
                            uu5Var4.i0(1014696772);
                            uu5Var4.r(z9);
                            i15 = z9;
                            uu5Var2 = uu5Var4;
                        } else {
                            uu5Var4.i0(1014398304);
                            boolean z10 = z8;
                            r4h.b(ql2.R0(list, " · ", null, null, null, 62), leg.J0(pr9Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13), cn2Var2.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var4.k(sl8.a)).b.k, uu5Var4, 0, 0, 131064);
                            uu5 uu5Var5 = uu5Var4;
                            uu5Var5.r(z10);
                            i15 = z10;
                            uu5Var2 = uu5Var5;
                        }
                        d8g.g(i14, i15, uu5Var2, leg.J0(pr9Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13));
                        uu5Var2.r(true);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), r8, 24576, 15);
            if (r1.isEmpty()) {
                z2 = true;
                r8.i0(-1433482663);
                r8.r(false);
            } else {
                r8.i0(-1434313928);
                if (h9g.n(r8)) {
                    r8.i0(-1434189866);
                    bo2 bo2VarA2 = zn2.a(new ee0(f, true, new ds()), pg1Var, r8, 0);
                    int iHashCode2 = Long.hashCode(r8.U);
                    scb scbVarM2 = r8.m();
                    sr9 sr9VarF1 = v7h.f0(r8, pr9Var);
                    r8.m0();
                    if (r8.T) {
                        r8.l(za7Var);
                    } else {
                        r8.w0();
                    }
                    tl8.P(e00Var, r8, bo2VarA2);
                    tl8.P(e00Var2, r8, scbVarM2);
                    tb2.x(iHashCode2, r8, e00Var3, r8);
                    Iterator itP = b3.p(r8, sr9VarF1, e00Var4, -1081459319, r1);
                    while (itP.hasNext()) {
                        final ob6 ob6Var2 = (ob6) itP.next();
                        final byte b2 = 0;
                        h9g.g(null, null, null, ul8.N(416634949, new vt5() { // from class: c8g
                            @Override // defpackage.vt5
                            public final Object g(Object obj, Object obj2, Object obj3) {
                                byte b3 = b2;
                                woi woiVar = woi.a;
                                pr9 pr9Var2 = pr9.q;
                                ob6 ob6Var3 = ob6Var2;
                                do2 do2Var = (do2) obj;
                                uu5 uu5Var2 = (uu5) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                switch (b3) {
                                    case 0:
                                        do2Var.getClass();
                                        if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                            uu5Var2.b0();
                                        } else {
                                            d8g.a(ob6Var3, leg.H0(pr9Var2, 16.0f, 0.0f, 2), uu5Var2, 0);
                                        }
                                        break;
                                    default:
                                        do2Var.getClass();
                                        if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                            uu5Var2.b0();
                                        } else {
                                            d8g.a(ob6Var3, leg.H0(pr9Var2, 16.0f, 0.0f, 2), uu5Var2, 0);
                                        }
                                        break;
                                }
                                return woiVar;
                            }
                        }, r8), r8, 24576, 15);
                    }
                    lra.x(r8, false, true, false);
                    z3 = false;
                    z2 = true;
                } else {
                    r8.i0(-1433891398);
                    sr9 sr9VarW = lyb.w(pr9Var, y67.q);
                    xhd xhdVarA = uhd.a(new ee0(f, true, new ds()), xe8.D, r8, 0);
                    int iHashCode3 = Long.hashCode(r8.U);
                    scb scbVarM3 = r8.m();
                    sr9 sr9VarF2 = v7h.f0(r8, sr9VarW);
                    r8.m0();
                    if (r8.T) {
                        r8.l(za7Var);
                    } else {
                        r8.w0();
                    }
                    tl8.P(e00Var, r8, xhdVarA);
                    tl8.P(e00Var2, r8, scbVarM3);
                    tb2.x(iHashCode3, r8, e00Var3, r8);
                    Iterator itP2 = b3.p(r8, sr9VarF2, e00Var4, -1900151655, r1);
                    while (itP2.hasNext()) {
                        final ob6 ob6Var3 = (ob6) itP2.next();
                        final byte b3 = 1;
                        h9g.g(ttf.c(new xj7(1.0f, true), 1.0f), null, null, ul8.N(-1881003844, new vt5() { // from class: c8g
                            @Override // defpackage.vt5
                            public final Object g(Object obj, Object obj2, Object obj3) {
                                byte b4 = b3;
                                woi woiVar = woi.a;
                                pr9 pr9Var2 = pr9.q;
                                ob6 ob6Var4 = ob6Var3;
                                do2 do2Var = (do2) obj;
                                uu5 uu5Var2 = (uu5) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                switch (b4) {
                                    case 0:
                                        do2Var.getClass();
                                        if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                            uu5Var2.b0();
                                        } else {
                                            d8g.a(ob6Var4, leg.H0(pr9Var2, 16.0f, 0.0f, 2), uu5Var2, 0);
                                        }
                                        break;
                                    default:
                                        do2Var.getClass();
                                        if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                            uu5Var2.b0();
                                        } else {
                                            d8g.a(ob6Var4, leg.H0(pr9Var2, 16.0f, 0.0f, 2), uu5Var2, 0);
                                        }
                                        break;
                                }
                                return woiVar;
                            }
                        }, r8), r8, 24576, 14);
                    }
                    z2 = true;
                    z3 = false;
                    lra.x(r8, false, true, false);
                }
                r8.r(z3);
            }
            r8.r(z2);
            sr9Var2 = pr9Var;
            r7 = r8;
        } else {
            ?? r9 = uu5Var;
            r9.b0();
            sr9Var2 = sr9Var;
            r7 = r9;
        }
        f0d f0dVarW = r7.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((Object) ecbVar, (Object) y9hVar, (Object) zd9Var, (Object) k9gVar, sr9Var2, i, (byte) 18);
        }
    }

    public static final String i(y9h y9hVar, zd9 zd9Var, uu5 uu5Var) {
        String strValueOf;
        String strH;
        y9hVar.getClass();
        if (y9hVar.equals(v9h.a)) {
            strValueOf = cg5.l(uu5Var, 806075229, R.string.stats_card_your_all_time, uu5Var, false);
        } else if (y9hVar instanceof w9h) {
            uu5Var.i0(806078084);
            uu5Var.r(false);
            if (zd9Var == zd9.q) {
                strH = x7g.k(((w9h) y9hVar).b, TextStyle.FULL_STANDALONE);
            } else {
                w9h w9hVar = (w9h) y9hVar;
                strH = x7g.h(new ea8(w9hVar.a, w9hVar.b, 1));
            }
            strValueOf = x7g.a(strH);
        } else {
            if (!(y9hVar instanceof x9h)) {
                throw q8k.g(806074146, uu5Var, false);
            }
            uu5Var.i0(806087222);
            uu5Var.r(false);
            strValueOf = String.valueOf(((x9h) y9hVar).a);
        }
        int iOrdinal = zd9Var.ordinal();
        if (iOrdinal == 0) {
            uu5Var.i0(806089488);
            uu5Var.r(false);
            return strValueOf;
        }
        if (iOrdinal == 1) {
            uu5Var.i0(806090660);
            String str = ual.d0(R.string.stats_movie_time, uu5Var) + " · " + strValueOf;
            uu5Var.r(false);
            return str;
        }
        if (iOrdinal != 2) {
            throw q8k.g(806088331, uu5Var, false);
        }
        uu5Var.i0(806093409);
        String str2 = ual.d0(R.string.stats_tv_time, uu5Var) + " · " + strValueOf;
        uu5Var.r(false);
        return str2;
    }
}
