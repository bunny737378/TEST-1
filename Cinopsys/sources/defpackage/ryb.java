package defpackage;

import com.cinopsys.movieshows.R;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ryb {
    public static final z3g a = new z3g(4.5f, 4.5f, 4.5f, 4.5f);
    public static final z3g b = new z3g(6.0f, 6.0f, 6.0f, 6.0f);

    /* JADX WARN: Code duplicated, block: B:52:0x016b  */
    public static final void a(final syb sybVar, final et5 et5Var, sr9 sr9Var, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        String str;
        Object obj;
        boolean z;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        sybVar.getClass();
        boolean z2 = sybVar.b;
        Collection collection = sybVar.a;
        et5Var.getClass();
        uu5Var.k0(2094696737);
        int i2 = i | (uu5Var.g(sybVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | 384;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean zIsEmpty = ((k0) collection).isEmpty();
            final pr9 pr9Var = pr9.q;
            if (!zIsEmpty || z2) {
                uu5Var.i0(-1336090472);
                ArrayList arrayList = new ArrayList(rl2.t0(collection, 10));
                Iterator it = collection.iterator();
                while (true) {
                    String strR = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    pyb pybVar = (pyb) it.next();
                    String strN = e77.n(pybVar.a, uu5Var);
                    if (pybVar.c) {
                        uu5Var.i0(-1727797223);
                        x5 x5VarV = c6e.V(pybVar.d);
                        if (x5VarV == null) {
                            uu5Var.i0(-1727797224);
                        } else {
                            uu5Var.i0(-748472055);
                            strR = rpe.R(x5VarV, uu5Var);
                        }
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1727784421);
                    }
                    uu5Var.r(false);
                    String str2 = strR;
                    if (str2 != null) {
                        strN = cg5.m(strN, ", ", str2);
                    }
                    arrayList.add(strN);
                }
                uu5Var.r(false);
                k0 k0Var = (k0) collection;
                String strE0 = ual.e0(k0Var.isEmpty() ? R.string.profile_service_add_cd : R.string.profile_services_cd, new Object[]{ql2.R0(arrayList, ", ", null, null, null, 62)}, uu5Var);
                if (collection.isEmpty() || !z2) {
                    uu5Var.i0(1531194045);
                    uu5Var.r(false);
                    str = "";
                } else {
                    uu5Var.i0(-1336081833);
                    str = ". " + ual.d0(R.string.profile_service_add_cd, uu5Var);
                    uu5Var.r(false);
                }
                String strD = bjb.D(strE0, str);
                int iB = k0Var.b() + (z2 ? 1 : 0);
                sr9 sr9VarQ = ayc.q(ttf.a(pr9Var, 48.0f, 32.0f), false, null, new hgd(0), et5Var, 11);
                boolean zG = uu5Var.g(strD);
                Object objT = uu5Var.T();
                if (zG) {
                    Object bj9Var = new bj9(strD, (byte) 8);
                    uu5Var.t0(bj9Var);
                    obj = bj9Var;
                } else {
                    obj = objT;
                    if (objT == a13.a) {
                        Object bj9Var2 = new bj9(strD, (byte) 8);
                        uu5Var.t0(bj9Var2);
                        obj = bj9Var2;
                    }
                }
                sr9 sr9VarH0 = leg.H0(a8e.a(sr9VarQ, (gt5) obj), 0.0f, 4.0f, 1);
                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
                u03.d.getClass();
                uu5Var.m0();
                boolean z3 = uu5Var.T;
                et5 et5Var2 = ci7.l0;
                if (z3) {
                    uu5Var.l(et5Var2);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM);
                tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF0);
                sr9 sr9VarT = ttf.t(pr9Var, ((iB - 1) * 12.0f) + 0.0f + 18.0f + 0.0f);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarT);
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
                uu5Var.i0(-1700735114);
                int i3 = 0;
                for (Object obj2 : collection) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    b((pyb) obj2, bn1.o0(tl8.G(pr9Var, (i3 * 12.0f) + 0.0f, 0.0f, 2), iB - i3), uu5Var, 0);
                    i3 = i4;
                }
                uu5Var.r(false);
                if (z2) {
                    uu5Var.i0(-1182861990);
                    sr9 sr9VarP = ttf.p(bn1.o0(tl8.G(pr9Var, (12.0f * k0Var.b()) + 0.0f, 0.0f, 2), 0.0f), 18.0f);
                    egc egcVar = sl8.a;
                    sr9 sr9VarW = v76.w(dtk.g(leg.F0(ual.d(sr9VarP, 1.5f, ((pl8) uu5Var.k(egcVar)).a.n, b), 1.5f), a), ((pl8) uu5Var.k(egcVar)).a.H, qt.e);
                    wa9 wa9VarC2 = tn1.c(xe8.y, false);
                    int iHashCode3 = Long.hashCode(uu5Var.U);
                    scb scbVarM3 = uu5Var.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarW);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(et5Var2);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, wa9VarC2);
                    tl8.P(e00Var3, uu5Var, scbVarM3);
                    tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF2);
                    z = true;
                    rs6.a(h8e.C(), null, ttf.p(pr9Var, 11.0f), ((pl8) uu5Var.k(egcVar)).a.s, uu5Var, 432, 0);
                    uu5Var.r(true);
                    uu5Var.r(false);
                } else {
                    z = true;
                    uu5Var.i0(-1181973065);
                    uu5Var.r(false);
                }
                uu5Var.r(z);
                uu5Var.r(z);
                sr9Var2 = pr9Var;
            } else {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(sybVar, et5Var, pr9Var, i, b2) { // from class: qyb
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ syb t;
                    public final /* synthetic */ et5 u;
                    public final /* synthetic */ sr9 v;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj3, Object obj4) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        sr9 sr9Var3 = this.v;
                        et5 et5Var3 = this.u;
                        syb sybVar2 = this.t;
                        uu5 uu5Var2 = (uu5) obj3;
                        ((Integer) obj4).getClass();
                        switch (b3) {
                            case 0:
                                ryb.a(sybVar2, et5Var3, sr9Var3, uu5Var2, nal.K(1));
                                break;
                            default:
                                ryb.a(sybVar2, et5Var3, sr9Var3, uu5Var2, nal.K(1));
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5(sybVar, et5Var, sr9Var2, i, b3) { // from class: qyb
                public final /* synthetic */ byte q;
                public final /* synthetic */ syb t;
                public final /* synthetic */ et5 u;
                public final /* synthetic */ sr9 v;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    sr9 sr9Var3 = this.v;
                    et5 et5Var3 = this.u;
                    syb sybVar2 = this.t;
                    uu5 uu5Var2 = (uu5) obj3;
                    ((Integer) obj4).getClass();
                    switch (b4) {
                        case 0:
                            ryb.a(sybVar2, et5Var3, sr9Var3, uu5Var2, nal.K(1));
                            break;
                        default:
                            ryb.a(sybVar2, et5Var3, sr9Var3, uu5Var2, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void b(pyb pybVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(1877782473);
        int i2 = (uu5Var.g(pybVar) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarF0 = leg.F0(ual.d(ttf.p(sr9Var, 18.0f), 1.5f, ((pl8) uu5Var.k(sl8.a)).a.n, b), 1.5f);
            z3g z3gVar = a;
            sr9 sr9VarG = dtk.g(sr9VarF0, z3gVar);
            boolean z = pybVar.c;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK = sr9VarG.K(z ? ual.d(pr9Var, 1.5f, -2879517873930240L, z3gVar) : pr9Var);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarK);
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
            tl8.P(akd.w, uu5Var, sr9VarF1);
            dq4.d(ck7.O(e77.o(pybVar.a).d, 0, uu5Var), null, ttf.p(pr9Var, 15.0f), null, s73.a, 0.0f, null, uu5Var, 25016, 104);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(pybVar, sr9Var, i, (byte) 9);
        }
    }
}
