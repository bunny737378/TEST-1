package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes.dex */
public abstract class gjg {
    public static final zk4 a = new zk4(new w9e((byte) 17), (byte) 0);

    public static final void a(sr9 sr9Var, fje fjeVar, final long j, long j2, float f, float f2, ll1 ll1Var, final ut5 ut5Var, uu5 uu5Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            sr9Var = pr9.q;
        }
        if ((i2 & 2) != 0) {
            fjeVar = qt.e;
        }
        if ((i2 & 8) != 0) {
            j2 = dn2.b(j, uu5Var);
        }
        if ((i2 & 16) != 0) {
            f = 0.0f;
        }
        if ((i2 & 32) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 64) != 0) {
            ll1Var = null;
        }
        zk4 zk4Var = a;
        final float f3 = f + ((cf4) uu5Var.k(zk4Var)).q;
        final fje fjeVar2 = fjeVar;
        final ll1 ll1Var2 = ll1Var;
        final float f4 = f2;
        final sr9 sr9Var2 = sr9Var;
        ick.d(new ggc[]{lra.j(j2, a73.a), zk4Var.a(new cf4(f3))}, ul8.N(421772006, new ut5() { // from class: djg
            @Override // defpackage.ut5
            public final Object p(Object obj, Object obj2) {
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                boolean zY = uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2);
                woi woiVar = woi.a;
                if (!zY) {
                    uu5Var2.b0();
                    return woiVar;
                }
                sr9 sr9VarD = gjg.d(sr9Var2, fjeVar2, gjg.e(j, f3, uu5Var2), ll1Var2, ((w04) uu5Var2.k(x13.e)).y0(f4));
                Object objT = uu5Var2.T();
                jy1 jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = new hnd((byte) 23);
                    uu5Var2.t0(objT);
                }
                sr9 sr9VarB = a8e.b(sr9VarD, false, (gt5) objT);
                Object objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = fjg.q;
                    uu5Var2.t0(objT2);
                }
                sr9 sr9VarB2 = rjg.b(sr9VarB, woiVar, (PointerInputEventHandler) objT2);
                wa9 wa9VarC = tn1.c(xe8.u, true);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarB2);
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
                ut5Var.p(uu5Var2, 0);
                uu5Var2.r(true);
                return woiVar;
            }
        }, uu5Var), uu5Var, 48);
    }

    public static final void b(boolean z, et5 et5Var, sr9 sr9Var, boolean z2, fje fjeVar, long j, long j2, float f, ll1 ll1Var, c3a c3aVar, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        boolean z3 = (i2 & 8) != 0 ? true : z2;
        long jB = (i2 & 64) != 0 ? dn2.b(j, uu5Var) : j2;
        float f2 = (i2 & 256) != 0 ? 0.0f : f;
        ll1 ll1Var2 = (i2 & 512) != 0 ? null : ll1Var;
        c3a c3aVar2 = (i2 & 1024) == 0 ? c3aVar : null;
        if (c3aVar2 == null) {
            uu5Var.i0(1528105640);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3aVar2 = (c3a) objT;
        } else {
            uu5Var.i0(-227801585);
        }
        uu5Var.r(false);
        zk4 zk4Var = a;
        float f3 = ((cf4) uu5Var.k(zk4Var)).q + 0.0f;
        ick.d(new ggc[]{lra.j(jB, a73.a), zk4Var.a(new cf4(f3))}, ul8.N(1508735219, new cjg(sr9Var, c3aVar2, fjeVar, j, f3, ll1Var2, z, z3, et5Var, f2, cz2Var, (byte) 0), uu5Var), uu5Var, 48);
    }

    public static final void c(final et5 et5Var, sr9 sr9Var, boolean z, final fje fjeVar, final long j, long j2, float f, float f2, ll1 ll1Var, c3a c3aVar, final cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        final sr9 sr9Var2 = (i2 & 2) != 0 ? pr9.q : sr9Var;
        final boolean z2 = (i2 & 4) != 0 ? true : z;
        long jB = (i2 & 32) != 0 ? dn2.b(j, uu5Var) : j2;
        float f3 = (i2 & 64) != 0 ? 0.0f : f;
        final float f4 = (i2 & 128) != 0 ? 0.0f : f2;
        final ll1 ll1Var2 = (i2 & 256) != 0 ? null : ll1Var;
        c3a c3aVar2 = (i2 & 512) == 0 ? c3aVar : null;
        if (c3aVar2 == null) {
            uu5Var.i0(-1701074900);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3aVar2 = (c3a) objT;
        } else {
            uu5Var.i0(2023335947);
        }
        uu5Var.r(false);
        zk4 zk4Var = a;
        final float f5 = ((cf4) uu5Var.k(zk4Var)).q + f3;
        final c3a c3aVar3 = c3aVar2;
        ick.d(new ggc[]{lra.j(jB, a73.a), zk4Var.a(new cf4(f5))}, ul8.N(849208527, new ut5() { // from class: ejg
            @Override // defpackage.ut5
            public final Object p(Object obj, Object obj2) {
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    yk6 yk6Var = x57.a;
                    sr9 sr9VarK = sr9Var2.K(lm9.q);
                    zk4 zk4Var2 = sfd.a;
                    ((ggd) uu5Var2.k(zk4Var2)).getClass();
                    sr9 sr9VarK2 = sr9VarK.K(pr9.q);
                    long jE = gjg.e(j, f5, uu5Var2);
                    float fY0 = ((w04) uu5Var2.k(x13.e)).y0(f4);
                    fje fjeVar2 = fjeVar;
                    sr9 sr9VarD = gjg.d(sr9VarK2, fjeVar2, jE, ll1Var2, fY0);
                    ((ggd) uu5Var2.k(zk4Var2)).getClass();
                    sr9 sr9VarM = v7h.M(ayc.p(sr9VarD, c3aVar3, sfd.a(false, 0.0f, 0L, fjeVar2, 215), z2, null, null, et5Var, 24));
                    wa9 wa9VarC = tn1.c(xe8.u, true);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarM);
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
                    fk2.t(0, cz2Var, uu5Var2, true);
                } else {
                    uu5Var2.b0();
                }
                return woi.a;
            }
        }, uu5Var), uu5Var, 48);
    }

    public static final sr9 d(sr9 sr9Var, fje fjeVar, long j, ll1 ll1Var, float f) {
        fje fjeVar2;
        sr9 sr9VarA0;
        sr9 sr9VarE = pr9.q;
        if (f > 0.0f) {
            fjeVar2 = fjeVar;
            sr9VarA0 = ick.a0(sr9VarE, 0.0f, 0.0f, 0.0f, f, 0.0f, fjeVar2, false, 1042399);
        } else {
            fjeVar2 = fjeVar;
            sr9VarA0 = sr9VarE;
        }
        sr9 sr9VarK = sr9Var.K(sr9VarA0);
        if (ll1Var != null) {
            sr9VarE = ual.e(sr9VarE, ll1Var.b(), ll1Var.a(), fjeVar2);
        }
        return dtk.g(v76.w(sr9VarK.K(sr9VarE), j, fjeVar2), fjeVar2);
    }

    public static final long e(long j, float f, uu5 uu5Var) {
        cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
        boolean zBooleanValue = ((Boolean) uu5Var.k(dn2.a)).booleanValue();
        long j2 = cn2Var.p;
        if (ili.a(j, j2) && zBooleanValue) {
            return cf4.c(f, 0.0f) ? j2 : rn3.u(wl2.c(((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f, cn2Var.t), j2);
        }
        return j;
    }
}
