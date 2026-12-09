package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class tb implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ tb(Object obj, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        et5 et5Var;
        String strValueOf;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        za7 za7Var = ci7.l0;
        byte b2 = 14;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj5 = this.t;
        Object obj6 = this.u;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    qb1 qb1Var = (qb1) ((List) obj6).get(iIntValue);
                    uu5Var.i0(-1303849479);
                    u6e.n(qb1Var, (nb1) obj5, uu5Var, 0);
                    uu5Var.r(false);
                }
                break;
            case 1:
                qk7 qk7Var = (qk7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var2.g(qk7Var) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    qb1 qb1Var2 = (qb1) ((v2) obj6).get(iIntValue3);
                    uu5Var2.i0(-1550125682);
                    ac.d(qb1Var2, (nb1) obj5, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                break;
            case 2:
                sr9 sr9Var = (sr9) obj;
                long j = ((wl2) obj2).a;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue5 = ((Number) obj4).intValue();
                nu2 nu2Var = (nu2) obj6;
                gt5 gt5Var = (gt5) obj5;
                sr9Var.getClass();
                int i3 = (iIntValue5 & 6) == 0 ? (uu5Var3.g(sr9Var) ? 4 : 2) | iIntValue5 : iIntValue5;
                if ((iIntValue5 & 48) == 0) {
                    i3 |= uu5Var3.f(j) ? 32 : 16;
                }
                if (!uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    ry1 ry1Var = nu2Var.y;
                    int i4 = i3;
                    String str = nu2Var.z;
                    boolean z = nu2Var.A;
                    boolean z2 = nu2Var.F;
                    boolean z3 = nu2Var.q;
                    boolean z4 = nu2Var.M;
                    boolean z5 = nu2Var.N;
                    boolean zG = uu5Var3.g(gt5Var);
                    Object objT = uu5Var3.T();
                    if (zG || objT == jy1Var) {
                        objT = new ln(gt5Var, (byte) 23);
                        uu5Var3.t0(objT);
                    }
                    gt5 gt5Var2 = (gt5) objT;
                    boolean zG2 = uu5Var3.g(gt5Var);
                    Object objT2 = uu5Var3.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new ln(gt5Var, (byte) 24);
                        uu5Var3.t0(objT2);
                    }
                    gt5 gt5Var3 = (gt5) objT2;
                    boolean zG3 = uu5Var3.g(gt5Var);
                    Object objT3 = uu5Var3.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new ab0(gt5Var, (byte) 24);
                        uu5Var3.t0(objT3);
                    }
                    et5 et5Var2 = (et5) objT3;
                    boolean zG4 = uu5Var3.g(gt5Var);
                    Object objT4 = uu5Var3.T();
                    if (zG4 || objT4 == jy1Var) {
                        objT4 = new ab0(gt5Var, (byte) 25);
                        uu5Var3.t0(objT4);
                    }
                    et5 et5Var3 = (et5) objT4;
                    boolean zG5 = uu5Var3.g(gt5Var);
                    Object objT5 = uu5Var3.T();
                    if (zG5 || objT5 == jy1Var) {
                        objT5 = new ab0(gt5Var, (byte) 26);
                        uu5Var3.t0(objT5);
                    }
                    et5 et5Var4 = (et5) objT5;
                    boolean zG6 = uu5Var3.g(gt5Var);
                    Object objT6 = uu5Var3.T();
                    if (zG6 || objT6 == jy1Var) {
                        objT6 = new ab0(gt5Var, (byte) 27);
                        uu5Var3.t0(objT6);
                    }
                    et5 et5Var5 = (et5) objT6;
                    boolean zG7 = uu5Var3.g(gt5Var);
                    Object objT7 = uu5Var3.T();
                    if (zG7 || objT7 == jy1Var) {
                        objT7 = new ab0(gt5Var, (byte) 28);
                        uu5Var3.t0(objT7);
                    }
                    et5 et5Var6 = (et5) objT7;
                    euh euhVar = nu2Var.C;
                    if (nu2Var.D) {
                        uu5Var3.i0(654239867);
                        boolean zG8 = uu5Var3.g(gt5Var);
                        Object objT8 = uu5Var3.T();
                        if (zG8 || objT8 == jy1Var) {
                            objT8 = new ab0(gt5Var, (byte) 29);
                            uu5Var3.t0(objT8);
                        }
                        uu5Var3.r(false);
                        et5Var = (et5) objT8;
                    } else {
                        uu5Var3.i0(654318049);
                        uu5Var3.r(false);
                        et5Var = null;
                    }
                    boolean zG9 = uu5Var3.g(gt5Var);
                    Object objT9 = uu5Var3.T();
                    if (zG9 || objT9 == jy1Var) {
                        objT9 = new hu2(gt5Var, (byte) 0);
                        uu5Var3.t0(objT9);
                    }
                    jz1.f(ry1Var, str, z, z2, z3, z4, z5, gt5Var2, gt5Var3, et5Var2, et5Var3, et5Var4, et5Var5, et5Var6, sr9Var, j, euhVar, et5Var, (et5) objT9, uu5Var3, 0, (i4 << 12) & 516096);
                }
                break;
            case 3:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue6 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue7 = ((Number) obj4).intValue();
                int i5 = (iIntValue7 & 6) == 0 ? (uu5Var4.g(rl7Var2) ? 4 : 2) | iIntValue7 : iIntValue7;
                if ((iIntValue7 & 48) == 0) {
                    i5 |= uu5Var4.e(iIntValue6) ? 32 : 16;
                }
                if (!uu5Var4.Y(i5 & 1, (i5 & 147) != 146)) {
                    uu5Var4.b0();
                } else {
                    w35 w35Var = (w35) ((v2) obj6).get(iIntValue6);
                    uu5Var4.i0(1891542885);
                    q7b.q(rl7Var2, (h9d) obj5, w35Var.c + "_" + w35Var.a, null, false, null, ul8.N(1225912785, new c75(rl7Var2, w35Var, iIntValue6), uu5Var4), uu5Var4, (i5 & 14) | 1572864);
                    uu5Var4.r(false);
                }
                break;
            case 4:
                qk7 qk7Var2 = (qk7) obj;
                int iIntValue8 = ((Number) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue9 = ((Number) obj4).intValue();
                e4a e4aVar = (e4a) obj5;
                int i6 = (iIntValue9 & 6) == 0 ? (uu5Var5.g(qk7Var2) ? 4 : 2) | iIntValue9 : iIntValue9;
                if ((iIntValue9 & 48) == 0) {
                    i6 |= uu5Var5.e(iIntValue8) ? 32 : 16;
                }
                if (!uu5Var5.Y(i6 & 1, (i6 & 147) != 146)) {
                    uu5Var5.b0();
                } else {
                    ac4 ac4Var = (ac4) ((mx6) obj6).get(iIntValue8);
                    uu5Var5.i0(1246245740);
                    qgc qgcVar = new qgc(ac4Var.a, ac4Var.b, ac4Var.c);
                    boolean zContains = ((Set) e4aVar.getValue()).contains(Integer.valueOf(ac4Var.a));
                    boolean zG10 = uu5Var5.g(e4aVar) | uu5Var5.i(ac4Var);
                    Object objT10 = uu5Var5.T();
                    if (zG10 || objT10 == jy1Var) {
                        objT10 = new zh(ac4Var, e4aVar, (byte) 15);
                        uu5Var5.t0(objT10);
                    }
                    q7b.h(qgcVar, zContains, (et5) objT10, uu5Var5, 0);
                    uu5Var5.r(false);
                }
                break;
            case 5:
                rl7 rl7Var3 = (rl7) obj;
                int iIntValue10 = ((Number) obj2).intValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue11 = ((Number) obj4).intValue();
                gt5 gt5Var4 = (gt5) obj5;
                int i7 = (iIntValue11 & 6) == 0 ? iIntValue11 | (uu5Var6.g(rl7Var3) ? 4 : 2) : iIntValue11;
                if ((iIntValue11 & 48) == 0) {
                    i7 |= uu5Var6.e(iIntValue10) ? 32 : 16;
                }
                if (!uu5Var6.Y(i7 & 1, (i7 & 147) != 146)) {
                    uu5Var6.b0();
                } else {
                    qw5 qw5Var = (qw5) ((v2) obj6).get(iIntValue10);
                    uu5Var6.i0(2056914470);
                    rg1 rg1Var = xe8.A;
                    sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.q(pr9Var, 112.0f, 64.0f));
                    zk4 zk4Var = sl8.a;
                    sr9 sr9VarW = v76.w(sr9VarH, qf2.g(((pl8) uu5Var6.k(zk4Var)).a.G, uu5Var6), qt.e);
                    String str2 = qw5Var.a;
                    boolean zG11 = uu5Var6.g(gt5Var4) | uu5Var6.i(qw5Var);
                    Object objT11 = uu5Var6.T();
                    if (zG11 || objT11 == jy1Var) {
                        objT11 = new zh(gt5Var4, qw5Var, (byte) 17);
                        uu5Var6.t0(objT11);
                    }
                    sr9 sr9VarQ = ayc.q(sr9VarW, false, str2, null, (et5) objT11, 13);
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode = Long.hashCode(uu5Var6.U);
                    scb scbVarM = uu5Var6.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var6, sr9VarQ);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(akd.y, uu5Var6, wa9VarC);
                    tl8.P(akd.x, uu5Var6, scbVarM);
                    tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var6);
                    tl8.P(akd.w, uu5Var6, sr9VarF0);
                    qgl.a(qw5Var.c, null, ttf.d(pr9Var, 1.0f), s73.a, uu5Var6, 1573296, 1976);
                    tn1.a(6, uu5Var6, v76.v(ttf.d(pr9Var, 1.0f), pp6.B(new k3b[]{new k3b(Float.valueOf(0.4f), new wl2(0L)), new k3b(Float.valueOf(1.0f), new wl2(wl2.c(0.6f, -72057594037927936L)))}), null, 6));
                    r4h.b(qw5Var.a, leg.G0(pr9Var, 12.0f, 8.0f), -4294967296L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var6.k(zk4Var)).b.n, uu5Var6, 384, 24960, 110584);
                    uu5Var6.r(true);
                    uu5Var6.r(false);
                }
                break;
            case 6:
                qk7 qk7Var3 = (qk7) obj;
                int iIntValue12 = ((Number) obj2).intValue();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue13 = ((Number) obj4).intValue();
                int i8 = (iIntValue13 & 6) == 0 ? (uu5Var7.g(qk7Var3) ? 4 : 2) | iIntValue13 : iIntValue13;
                if ((iIntValue13 & 48) == 0) {
                    i8 |= uu5Var7.e(iIntValue12) ? 32 : 16;
                }
                if (!uu5Var7.Y(i8 & 1, (i8 & 147) != 146)) {
                    uu5Var7.b0();
                } else {
                    pz7 pz7Var = (pz7) ((List) obj6).get(iIntValue12);
                    uu5Var7.i0(-327312941);
                    p7b.q(qk7Var3, (d9d) obj5, pz7Var.b + "_" + pz7Var.a, null, false, null, ul8.N(708142613, new z08(iIntValue12, pz7Var), uu5Var7), uu5Var7, (i8 & 14) | 1572864);
                    uu5Var7.r(false);
                }
                break;
            case 7:
                rl7 rl7Var4 = (rl7) obj;
                int iIntValue14 = ((Number) obj2).intValue();
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue15 = ((Number) obj4).intValue();
                ut5 ut5Var = (ut5) obj5;
                int i9 = (iIntValue15 & 6) == 0 ? (uu5Var8.g(rl7Var4) ? 4 : 2) | iIntValue15 : iIntValue15;
                if ((iIntValue15 & 48) == 0) {
                    i9 |= uu5Var8.e(iIntValue14) ? 32 : 16;
                }
                if (!uu5Var8.Y(i9 & 1, (i9 & 147) != 146)) {
                    uu5Var8.b0();
                } else {
                    ce9 ce9Var = (ce9) ((ArrayList) obj6).get(iIntValue14);
                    uu5Var8.i0(-1692437497);
                    Integer numH0 = edg.H0(ce9Var.a);
                    if (numH0 == null || (strValueOf = String.valueOf(numH0.intValue())) == null) {
                        strValueOf = ce9Var.a;
                    }
                    boolean zG12 = uu5Var8.g(ut5Var) | uu5Var8.g(strValueOf) | uu5Var8.i(ce9Var);
                    Object objT12 = uu5Var8.T();
                    if (zG12 || objT12 == jy1Var) {
                        objT12 = new ah0(ut5Var, strValueOf, ce9Var, b2);
                        uu5Var8.t0(objT12);
                    }
                    wj7.a(ce9Var, (et5) objT12, ttf.t(pr9Var, 160.0f), uu5Var8, 384);
                    uu5Var8.r(false);
                }
                break;
            default:
                qk7 qk7Var4 = (qk7) obj;
                int iIntValue16 = ((Number) obj2).intValue();
                uu5 uu5Var9 = (uu5) obj3;
                int iIntValue17 = ((Number) obj4).intValue();
                int i10 = (iIntValue17 & 6) == 0 ? (uu5Var9.g(qk7Var4) ? 4 : 2) | iIntValue17 : iIntValue17;
                if ((iIntValue17 & 48) == 0) {
                    i10 |= uu5Var9.e(iIntValue16) ? 32 : 16;
                }
                if (!uu5Var9.Y(i10 & 1, (i10 & 147) != 146)) {
                    uu5Var9.b0();
                } else {
                    cmd cmdVar = (cmd) ((List) obj6).get(iIntValue16);
                    uu5Var9.i0(-1849435254);
                    sr9 sr9VarA = et9.a(qk7Var4, true);
                    wa9 wa9VarC2 = tn1.c(xe8.u, false);
                    int iHashCode2 = Long.hashCode(uu5Var9.U);
                    scb scbVarM2 = uu5Var9.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var9, sr9VarA);
                    u03.d.getClass();
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(akd.y, uu5Var9, wa9VarC2);
                    tl8.P(akd.x, uu5Var9, scbVarM2);
                    tl8.P(akd.z, uu5Var9, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var9);
                    tl8.P(akd.w, uu5Var9, sr9VarF1);
                    ((cz2) obj5).g(cmdVar, uu5Var9, 0);
                    uu5Var9.r(true);
                    uu5Var9.r(false);
                }
                break;
        }
        return woiVar;
    }
}
