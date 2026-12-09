package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class og0 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ og0(do7 do7Var, e4a e4aVar, gt5 gt5Var, bu7 bu7Var) {
        this.q = (byte) 4;
        this.w = do7Var;
        this.v = e4aVar;
        this.t = gt5Var;
        this.u = bu7Var;
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0649  */
    /* JADX WARN: Code duplicated, block: B:166:0x0674  */
    /* JADX WARN: Code duplicated, block: B:167:0x0678  */
    /* JADX WARN: Code duplicated, block: B:170:0x0691  */
    /* JADX WARN: Code duplicated, block: B:171:0x0695  */
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        mx6 mx6Var;
        String str;
        String str2;
        tme tmeVar;
        boolean z;
        int i;
        byte b = this.q;
        et5 et5Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        Object obj5 = a13.a;
        woi woiVar = woi.a;
        Object obj6 = this.v;
        Object obj7 = this.u;
        Object obj8 = this.t;
        Object obj9 = this.w;
        switch (b) {
            case 0:
                jf0 jf0Var = (jf0) obj9;
                ome omeVar = (ome) obj8;
                tme tmeVar2 = (tme) obj7;
                e4a e4aVar = (e4a) obj6;
                kf0 kf0Var = (kf0) obj2;
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                kf0Var.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var.e(kf0Var.ordinal()) ? 32 : 16;
                }
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    int iOrdinal = kf0Var.ordinal();
                    if (iOrdinal == 0) {
                        mx6Var = jf0Var.a;
                    } else {
                        if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                mx6Var = jf0Var.c;
                            } else {
                                qp3.c();
                            }
                            return null;
                        }
                        mx6Var = jf0Var.b;
                    }
                    int iOrdinal2 = kf0Var.ordinal();
                    if (iOrdinal2 == 0) {
                        str = omeVar.v;
                    } else {
                        if (iOrdinal2 != 1) {
                            if (iOrdinal2 == 2) {
                                str = omeVar.x;
                            } else {
                                qp3.c();
                            }
                            return null;
                        }
                        str = omeVar.w;
                    }
                    int iOrdinal3 = kf0Var.ordinal();
                    if (iOrdinal3 == 0) {
                        str2 = omeVar.y;
                    } else if (iOrdinal3 == 1) {
                        str2 = omeVar.z;
                    } else {
                        if (iOrdinal3 != 2) {
                            qp3.c();
                            return null;
                        }
                        str2 = omeVar.A;
                    }
                    boolean z2 = jf0Var.d;
                    boolean z3 = jf0Var.e;
                    boolean zIsEmpty = ((k0) mx6Var).isEmpty();
                    boolean zI = uu5Var.i(tmeVar2);
                    Object objT = uu5Var.T();
                    if (zI || objT == obj5) {
                        objT = new yh(0, tmeVar2, tme.class, "loadArtworkGallery", "loadArtworkGallery()V", 0, (byte) 6);
                        tmeVar = tmeVar2;
                        uu5Var.t0(objT);
                    } else {
                        tmeVar = tmeVar2;
                    }
                    o7g.p(z2, z3, zIsEmpty, (et5) ((fu5) objT), null, null, ul8.N(-1357899040, new pg0((Object) kf0Var, (Object) str2, (Object) str, (Object) e4aVar, (Object) tmeVar, (Object) mx6Var, (byte) 0), uu5Var), uu5Var, 1572864);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                ome omeVar2 = (ome) obj8;
                tme tmeVar3 = (tme) obj7;
                et5 et5Var2 = (et5) obj9;
                e4a e4aVar2 = (e4a) obj6;
                j31 j31Var = (j31) obj2;
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var2.g(j31Var) ? 32 : 16;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    uu5Var2.b0();
                } else if (j31Var == null) {
                    uu5Var2.i0(-1835202904);
                    String str3 = (String) e4aVar2.getValue();
                    boolean z4 = xcg.y1((String) e4aVar2.getValue()).toString().length() >= 2;
                    boolean zI2 = uu5Var2.i(tmeVar3);
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == obj5) {
                        objT2 = new un(1, tmeVar3, tme.class, "openBackgroundTitle", "openBackgroundTitle(Lcom/cinopsys/movieshows/data/repository/BackgroundTitle;)V", 0, (byte) 5);
                        uu5Var2.t0(objT2);
                    }
                    gt5 gt5Var = (gt5) ((fu5) objT2);
                    boolean zI3 = uu5Var2.i(tmeVar3) | uu5Var2.g(et5Var2);
                    Object objT3 = uu5Var2.T();
                    if (zI3 || objT3 == obj5) {
                        objT3 = new e5(tmeVar3, et5Var2, (byte) 20);
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var3 = (et5) objT3;
                    boolean zI4 = uu5Var2.i(tmeVar3) | uu5Var2.g(e4aVar2);
                    Object objT4 = uu5Var2.T();
                    if (zI4 || objT4 == obj5) {
                        objT4 = new qg0(tmeVar3, e4aVar2, (byte) 2);
                        uu5Var2.t0(objT4);
                    }
                    o7g.A(omeVar2, str3, z4, gt5Var, et5Var3, (et5) objT4, uu5Var2, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1834792867);
                    boolean zI5 = uu5Var2.i(tmeVar3);
                    Object objT5 = uu5Var2.T();
                    if (zI5 || objT5 == obj5) {
                        objT5 = new yh(0, tmeVar3, tme.class, "closeBackgroundTitle", "closeBackgroundTitle()V", 0, (byte) 8);
                        uu5Var2.t0(objT5);
                    }
                    et5 et5Var4 = (et5) ((fu5) objT5);
                    int i2 = iIntValue2 & 112;
                    boolean zI6 = uu5Var2.i(tmeVar3) | (i2 == 32);
                    Object objT6 = uu5Var2.T();
                    if (zI6 || objT6 == obj5) {
                        objT6 = new e5(tmeVar3, j31Var, (byte) 21);
                        uu5Var2.t0(objT6);
                    }
                    et5 et5Var5 = (et5) objT6;
                    boolean zI7 = uu5Var2.i(tmeVar3) | uu5Var2.g(et5Var2);
                    Object objT7 = uu5Var2.T();
                    if (zI7 || objT7 == obj5) {
                        objT7 = new z(tmeVar3, et5Var2, (byte) 20);
                        uu5Var2.t0(objT7);
                    }
                    o7g.r(omeVar2, j31Var, et5Var4, et5Var5, (gt5) objT7, uu5Var2, i2);
                    uu5Var2.r(false);
                }
                return woiVar;
            case 2:
                ArrayList arrayList = (ArrayList) obj9;
                fqc fqcVar = (fqc) obj8;
                String str4 = (String) obj7;
                gt5 gt5Var2 = (gt5) obj6;
                et5 et5Var6 = (et5) obj2;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                et5Var6.getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= uu5Var3.i(et5Var6) ? 32 : 16;
                }
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    uu5Var3.i0(-2061820868);
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj10 = arrayList.get(i3);
                        i3++;
                        fqc fqcVar2 = (fqc) obj10;
                        String str5 = fqcVar2.a;
                        boolean zEquals = fqcVar2.equals(fqcVar);
                        boolean zG = uu5Var3.g(gt5Var2) | uu5Var3.g(fqcVar2) | ((iIntValue3 & 112) == 32);
                        Object objT8 = uu5Var3.T();
                        if (zG || objT8 == obj5) {
                            objT8 = new u01(gt5Var2, fqcVar2, et5Var6, (byte) 16);
                            uu5Var3.t0(objT8);
                        }
                        in4.a(0, (et5) objT8, uu5Var3, str5, zEquals);
                    }
                    uu5Var3.r(false);
                    if (fqcVar != null || str4 == null) {
                        z = false;
                        uu5Var3.i0(508266297);
                    } else {
                        uu5Var3.i0(-2061815566);
                        boolean z5 = (iIntValue3 & 112) == 32;
                        Object objT9 = uu5Var3.T();
                        if (z5 || objT9 == obj5) {
                            objT9 = new ga(et5Var6, (byte) 11);
                            uu5Var3.t0(objT9);
                        }
                        in4.a(48, (et5) objT9, uu5Var3, str4, true);
                        z = false;
                    }
                    uu5Var3.r(z);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                n85 n85Var = (n85) obj9;
                gt5 gt5Var3 = (gt5) obj8;
                do7 do7Var = (do7) obj7;
                String str6 = (String) obj6;
                ((Integer) obj2).getClass();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((rl7) obj).getClass();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 129) != 128)) {
                    gq4.D(n85Var, gt5Var3, m26.n(do7Var, str6, "timeline_header", uu5Var4), uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                do7 do7Var2 = (do7) obj9;
                e4a e4aVar3 = (e4a) obj6;
                gt5 gt5Var4 = (gt5) obj8;
                bu7 bu7Var = (bu7) obj7;
                cf4 cf4Var = (cf4) obj2;
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                rg1 rg1Var = xe8.y;
                ((do2) obj).getClass();
                if ((iIntValue5 & 48) == 0) {
                    iIntValue5 |= uu5Var5.d(cf4Var.q) ? 32 : 16;
                }
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 145) != 144)) {
                    uu5Var5.b0();
                } else if (((xt7) e4aVar3.getValue()).b) {
                    uu5Var5.i0(1338009476);
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode = Long.hashCode(uu5Var5.U);
                    scb scbVarM = uu5Var5.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarD);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(et5Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(e00Var4, uu5Var5, wa9VarC);
                    tl8.P(e00Var3, uu5Var5, scbVarM);
                    tb2.x(iHashCode, uu5Var5, e00Var2, uu5Var5);
                    tl8.P(e00Var, uu5Var5, sr9VarF0);
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var5, 0, 63);
                    uu5Var5.r(true);
                    uu5Var5.r(false);
                } else if (((xt7) e4aVar3.getValue()).f) {
                    uu5Var5.i0(1338017549);
                    sr9 sr9VarF1 = leg.F0(ttf.d(pr9Var, 1.0f), 32.0f);
                    wa9 wa9VarC2 = tn1.c(rg1Var, false);
                    int iHashCode2 = Long.hashCode(uu5Var5.U);
                    scb scbVarM2 = uu5Var5.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var5, sr9VarF1);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(et5Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(e00Var4, uu5Var5, wa9VarC2);
                    tl8.P(e00Var3, uu5Var5, scbVarM2);
                    tb2.x(iHashCode2, uu5Var5, e00Var2, uu5Var5);
                    tl8.P(e00Var, uu5Var5, sr9VarF2);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var5, 48);
                    int iHashCode3 = Long.hashCode(uu5Var5.U);
                    scb scbVarM3 = uu5Var5.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var5, pr9Var);
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(et5Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(e00Var4, uu5Var5, bo2VarA);
                    tl8.P(e00Var3, uu5Var5, scbVarM3);
                    tb2.x(iHashCode3, uu5Var5, e00Var2, uu5Var5);
                    tl8.P(e00Var, uu5Var5, sr9VarF3);
                    String strD0 = ual.d0(R.string.error_generic, uu5Var5);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var5.k(zk4Var)).a.w, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var5.k(zk4Var)).b.j, uu5Var5, 0, 0, 130042);
                    ayc.k(uu5Var5, ttf.h(pr9Var, 16.0f));
                    boolean zI8 = uu5Var5.i(bu7Var);
                    Object objT10 = uu5Var5.T();
                    if (zI8 || objT10 == obj5) {
                        objT10 = new ut7(0, bu7Var, bu7.class, "retry", "retry()V", 0, (byte) 0);
                        uu5Var5.t0(objT10);
                    }
                    rpe.j((et5) ((fu5) objT10), null, false, null, null, null, null, null, null, lyb.v, uu5Var5, 805306368, 510);
                    lra.x(uu5Var5, true, true, false);
                } else if (((xt7) e4aVar3.getValue()).e) {
                    uu5Var5.i0(1338042977);
                    sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC3 = tn1.c(rg1Var, false);
                    int iHashCode4 = Long.hashCode(uu5Var5.U);
                    scb scbVarM4 = uu5Var5.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var5, sr9VarD2);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(et5Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(e00Var4, uu5Var5, wa9VarC3);
                    tl8.P(e00Var3, uu5Var5, scbVarM4);
                    tb2.x(iHashCode4, uu5Var5, e00Var2, uu5Var5);
                    tl8.P(e00Var, uu5Var5, sr9VarF4);
                    if (((xt7) e4aVar3.getValue()).e) {
                        i = R.string.profile_section_hidden_by_user;
                    } else {
                        i = R.string.profile_no_lists_yet;
                    }
                    String strD1 = ual.d0(i, uu5Var5);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strD1, leg.H0(pr9Var, 32.0f, 0.0f, 2), ((pl8) uu5Var5.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var5.k(zk4Var2)).b.j, uu5Var5, 48, 0, 131064);
                    uu5Var5.r(true);
                    uu5Var5.r(false);
                } else {
                    xt7 xt7Var = (xt7) e4aVar3.getValue();
                    if (xt7Var.b || xt7Var.f || xt7Var.e || !((k0) xt7Var.a).isEmpty()) {
                        uu5Var5.i0(-1469750245);
                        sr9 sr9VarD3 = ttf.d(pr9Var, 1.0f);
                        s1b s1bVarM = leg.M(0.0f, cf4Var.q + 8.0f + 0.0f, 0.0f, 8.0f, 5);
                        boolean zG2 = uu5Var5.g(e4aVar3) | uu5Var5.g(gt5Var4) | uu5Var5.i(bu7Var);
                        Object objT11 = uu5Var5.T();
                        if (zG2 || objT11 == obj5) {
                            objT11 = new sm4(e4aVar3, gt5Var4, bu7Var, (byte) 13);
                            uu5Var5.t0(objT11);
                        }
                        gk7.b(sr9VarD3, do7Var2, s1bVarM, null, null, null, false, null, null, (gt5) objT11, uu5Var5, 6, 0, 1016);
                        uu5Var5.r(false);
                    } else {
                        uu5Var5.i0(1338042977);
                        sr9 sr9VarD4 = ttf.d(pr9Var, 1.0f);
                        wa9 wa9VarC4 = tn1.c(rg1Var, false);
                        int iHashCode5 = Long.hashCode(uu5Var5.U);
                        scb scbVarM5 = uu5Var5.m();
                        sr9 sr9VarF5 = v7h.f0(uu5Var5, sr9VarD4);
                        u03.d.getClass();
                        uu5Var5.m0();
                        if (uu5Var5.T) {
                            uu5Var5.l(et5Var);
                        } else {
                            uu5Var5.w0();
                        }
                        tl8.P(e00Var4, uu5Var5, wa9VarC4);
                        tl8.P(e00Var3, uu5Var5, scbVarM5);
                        tb2.x(iHashCode5, uu5Var5, e00Var2, uu5Var5);
                        tl8.P(e00Var, uu5Var5, sr9VarF5);
                        if (((xt7) e4aVar3.getValue()).e) {
                            i = R.string.profile_section_hidden_by_user;
                        } else {
                            i = R.string.profile_no_lists_yet;
                        }
                        String strD2 = ual.d0(i, uu5Var5);
                        zk4 zk4Var3 = sl8.a;
                        r4h.b(strD2, leg.H0(pr9Var, 32.0f, 0.0f, 2), ((pl8) uu5Var5.k(zk4Var3)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var5.k(zk4Var3)).b.j, uu5Var5, 48, 0, 131064);
                        uu5Var5.r(true);
                        uu5Var5.r(false);
                    }
                }
                return woiVar;
            case 5:
                u3g u3gVar = (u3g) obj9;
                gce gceVar = (gce) obj8;
                do7 do7Var3 = (do7) obj7;
                e4a e4aVar4 = (e4a) obj6;
                cf4 cf4Var2 = (cf4) obj2;
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= uu5Var6.d(cf4Var2.q) ? 32 : 16;
                }
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    List list = z2g.a;
                    t3g t3gVar = (t3g) e4aVar4.getValue();
                    boolean zI9 = uu5Var6.i(u3gVar);
                    Object objT12 = uu5Var6.T();
                    if (zI9 || objT12 == obj5) {
                        Object kneVar = new kne(1, u3gVar, u3g.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/settings/spoilers/SpoilersSettingsAction;)V", 0, (byte) 13);
                        uu5Var6.t0(kneVar);
                        objT12 = kneVar;
                    }
                    h7e.p(list, new j3g(t3gVar, (gt5) ((fu5) objT12)), gceVar, null, null, do7Var3, cf4Var2.q, dok.v0, dok.w0, uu5Var6, 113246208 | ((iIntValue6 << 15) & 3670016), 24);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                Object obj11 = (dcg) obj9;
                ml7 ml7Var = (ml7) obj8;
                e4a e4aVar5 = (e4a) obj6;
                e4a e4aVar6 = (e4a) obj7;
                cf4 cf4Var3 = (cf4) obj2;
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue7 & 48) == 0) {
                    iIntValue7 |= uu5Var7.d(cf4Var3.q) ? 32 : 16;
                }
                int i4 = iIntValue7;
                if (uu5Var7.Y(i4 & 1, (i4 & 145) != 144)) {
                    boolean z6 = ((ccg) e4aVar5.getValue()).h && ((k0) ((ccg) e4aVar5.getValue()).f).isEmpty();
                    if (z6) {
                        uu5Var7.i0(-1297627318);
                        boolean zI10 = uu5Var7.i(obj11);
                        Object objT13 = uu5Var7.T();
                        if (zI10 || objT13 == obj5) {
                            objT13 = new ogb(0, obj11, dcg.class, "onRetry", "onRetry()V", 0, (byte) 23);
                            uu5Var7.t0(objT13);
                        }
                        rpe.y((et5) ((fu5) objT13), leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, cf4Var3.q, 0.0f, 0.0f, 13), false, null, null, null, f81.X, uu5Var7, 805306368, 508);
                        uu5Var7.r(false);
                    } else {
                        uu5Var7.i0(-1297334213);
                        uu5Var7.r(false);
                    }
                    ccg ccgVar = (ccg) e4aVar5.getValue();
                    String str7 = ccgVar.c;
                    boolean zX0 = xcg.X0(str7);
                    List list2 = ccgVar.f;
                    if (!zX0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj12 : list2) {
                            boolean z7 = z6;
                            if (xcg.K0(((qgc) obj12).b, str7, true)) {
                                arrayList2.add(obj12);
                            }
                            z6 = z7;
                        }
                        list2 = arrayList2;
                    }
                    boolean z8 = z6;
                    if (((ccg) e4aVar5.getValue()).g && ((k0) ((ccg) e4aVar5.getValue()).f).isEmpty()) {
                        uu5Var7.i0(-1297200851);
                        sr9 sr9VarJ0 = leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, cf4Var3.q, 0.0f, 0.0f, 13);
                        wa9 wa9VarC5 = tn1.c(xe8.y, false);
                        int iHashCode6 = Long.hashCode(uu5Var7.U);
                        scb scbVarM6 = uu5Var7.m();
                        sr9 sr9VarF6 = v7h.f0(uu5Var7, sr9VarJ0);
                        u03.d.getClass();
                        uu5Var7.m0();
                        if (uu5Var7.T) {
                            uu5Var7.l(et5Var);
                        } else {
                            uu5Var7.w0();
                        }
                        tl8.P(akd.y, uu5Var7, wa9VarC5);
                        tl8.P(akd.x, uu5Var7, scbVarM6);
                        tl8.P(akd.z, uu5Var7, Integer.valueOf(iHashCode6));
                        tl8.K(uu5Var7);
                        tl8.P(akd.w, uu5Var7, sr9VarF6);
                        r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var7, 0, 63);
                        uu5Var7.r(true);
                        uu5Var7.r(false);
                    } else {
                        uu5Var7.i0(-1296833036);
                        float fC = v8k.c(uu5Var7);
                        boolean zD = uu5Var7.d(fC);
                        Object objT14 = uu5Var7.T();
                        if (zD || objT14 == obj5) {
                            objT14 = Integer.valueOf(v8k.b(fC, 96.0f, 4));
                            uu5Var7.t0(objT14);
                        }
                        v56 v56Var = new v56(((Number) objT14).intValue());
                        sr9 sr9VarH0 = leg.H0(ttf.d(pr9Var, 1.0f), 16.0f, 0.0f, 2);
                        float f = z8 ? 0.0f : cf4Var3.q;
                        WeakHashMap weakHashMap = mak.w;
                        s1b s1bVarM2 = leg.M(0.0f, f, 0.0f, nal.c(e9e.j(uu5Var7).e, uu5Var7).a() + 16.0f + 0.0f, 5);
                        ee0 ee0Var = new ee0(12.0f, true, new ds());
                        ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                        boolean zG3 = uu5Var7.g(e4aVar5) | uu5Var7.i(obj11) | uu5Var7.i(list2);
                        Object objT15 = uu5Var7.T();
                        if (zG3 || objT15 == obj5) {
                            Object gybVar = new gyb((Object) list2, (Object) e4aVar5, obj11, (Object) e4aVar6, (byte) 13);
                            uu5Var7.t0(gybVar);
                            objT15 = gybVar;
                        }
                        jn4.n(v56Var, sr9VarH0, ml7Var, s1bVarM2, ee0Var2, ee0Var, null, false, null, null, (gt5) objT15, uu5Var7, 0, 1936);
                        uu5Var7.r(false);
                    }
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            default:
                c4b c4bVar = (c4b) obj9;
                ws4 ws4Var = (ws4) obj8;
                wv0 wv0Var = (wv0) obj7;
                qx3 qx3Var = (qx3) obj6;
                int iIntValue8 = ((Integer) obj2).intValue();
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue9 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue9 & 48) == 0) {
                    iIntValue9 |= uu5Var8.e(iIntValue8) ? 32 : 16;
                }
                int i5 = iIntValue9;
                if (uu5Var8.Y(i5 & 1, (i5 & 145) != 144)) {
                    Object objT16 = uu5Var8.T();
                    if (objT16 == obj5) {
                        objT16 = new cj(c4bVar, (byte) 9);
                        uu5Var8.t0(objT16);
                    }
                    sr9 sr9VarJ = ttf.j(d77.k(pr9Var, (gt5) objT16), ((w04) uu5Var8.k(x13.e)).h0(c4bVar.h()), 0.0f, 2);
                    wa9 wa9VarC6 = tn1.c(xe8.u, false);
                    int iHashCode7 = Long.hashCode(uu5Var8.U);
                    scb scbVarM7 = uu5Var8.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var8, sr9VarJ);
                    u03.d.getClass();
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(et5Var);
                    } else {
                        uu5Var8.w0();
                    }
                    tl8.P(akd.y, uu5Var8, wa9VarC6);
                    tl8.P(akd.x, uu5Var8, scbVarM7);
                    tl8.P(akd.z, uu5Var8, Integer.valueOf(iHashCode7));
                    tl8.K(uu5Var8);
                    tl8.P(akd.w, uu5Var8, sr9VarF7);
                    jlg.d((h66) ws4Var.get(iIntValue8), wv0Var, ((c4b) qx3Var.e.u).h() == iIntValue8, uu5Var8, 0);
                    uu5Var8.r(true);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ og0(ome omeVar, tme tmeVar, et5 et5Var, e4a e4aVar) {
        this.q = (byte) 1;
        this.t = omeVar;
        this.u = tmeVar;
        this.w = et5Var;
        this.v = e4aVar;
    }

    public /* synthetic */ og0(dcg dcgVar, ml7 ml7Var, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 6;
        this.w = dcgVar;
        this.t = ml7Var;
        this.v = e4aVar;
        this.u = e4aVar2;
    }

    public /* synthetic */ og0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.w = obj;
        this.t = obj2;
        this.u = obj3;
        this.v = obj4;
    }
}
