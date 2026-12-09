package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ene implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ome t;
    public final /* synthetic */ tme u;

    public /* synthetic */ ene(ome omeVar, tme tmeVar, byte b) {
        this.q = b;
        this.t = omeVar;
        this.u = tmeVar;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x026d  */
    /* JADX WARN: Code duplicated, block: B:84:0x026f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0285  */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        k3b k3bVar;
        k3b k3bVar2;
        boolean z;
        boolean zI;
        Object objT;
        k3b k3bVar3;
        byte b = this.q;
        int i = 2;
        jy1 jy1Var = a13.a;
        tme tmeVar = this.u;
        woi woiVar = woi.a;
        boolean z2 = false;
        ome omeVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    dq4.a(leg.H0(pr9.q, 16.0f, 0.0f, 2), new ee0(8.0f, true, new ds()), null, null, 0, 0, ul8.N(-1657935444, new ene(omeVar, tmeVar, (byte) 4), uu5Var), uu5Var, 1572918, 60);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    for (bz1 bz1Var : bz1.x) {
                        int iOrdinal = bz1Var.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                k3bVar = new k3b(28, 35);
                            } else {
                                if (iOrdinal != 2) {
                                    qp3.c();
                                    return null;
                                }
                                k3bVar2 = new k3b(32, 32);
                            }
                            int iIntValue3 = ((Number) k3bVar2.q).intValue();
                            int iIntValue4 = ((Number) k3bVar2.t).intValue();
                            if (omeVar.e == bz1Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            zI = uu5Var2.i(tmeVar) | uu5Var2.e(bz1Var.ordinal());
                            objT = uu5Var2.T();
                            if (zI || objT == jy1Var) {
                                objT = new ghe(tmeVar, bz1Var, (byte) 2);
                                uu5Var2.t0(objT);
                            }
                            h7e.g(z, (et5) objT, null, false, 3, null, null, ul8.N(-1915986761, new mu7(iIntValue3, iIntValue4, bz1Var, (byte) 3), uu5Var2), uu5Var2, 100663296, 220);
                        } else {
                            k3bVar = new k3b(20, 36);
                        }
                        k3bVar2 = k3bVar;
                        int iIntValue5 = ((Number) k3bVar2.q).intValue();
                        int iIntValue6 = ((Number) k3bVar2.t).intValue();
                        if (omeVar.e == bz1Var) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zI = uu5Var2.i(tmeVar) | uu5Var2.e(bz1Var.ordinal());
                        objT = uu5Var2.T();
                        if (zI) {
                            objT = new ghe(tmeVar, bz1Var, (byte) 2);
                            uu5Var2.t0(objT);
                        } else {
                            objT = new ghe(tmeVar, bz1Var, (byte) 2);
                            uu5Var2.t0(objT);
                        }
                        h7e.g(z, (et5) objT, null, false, 3, null, null, ul8.N(-1915986761, new mu7(iIntValue5, iIntValue6, bz1Var, (byte) 3), uu5Var2), uu5Var2, 100663296, 220);
                    }
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var3.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    for (nz1 nz1Var : nz1.w) {
                        int iOrdinal2 = nz1Var.ordinal();
                        if (iOrdinal2 == 0) {
                            k3bVar3 = new k3b(new wl2(-3957228247711744L), new wl2(-64427958298738688L));
                        } else if (iOrdinal2 == 1) {
                            k3bVar3 = new k3b(new wl2(-68101482481713152L), new wl2(-4294967296L));
                        } else {
                            if (iOrdinal2 != i) {
                                qp3.c();
                                return null;
                            }
                            k3bVar3 = new k3b(new wl2(-72057594037927936L), new wl2(-4294967296L));
                        }
                        long j = ((wl2) k3bVar3.q).a;
                        long j2 = ((wl2) k3bVar3.t).a;
                        boolean z3 = omeVar.f == nz1Var ? true : z2;
                        boolean zI2 = uu5Var3.i(tmeVar) | uu5Var3.e(nz1Var.ordinal());
                        Object objT2 = uu5Var3.T();
                        if (zI2 || objT2 == jy1Var) {
                            objT2 = new ghe(tmeVar, nz1Var, (byte) 4);
                            uu5Var3.t0(objT2);
                        }
                        h7e.g(z3, (et5) objT2, null, false, 3, null, new s1b(8.0f, 5.0f, 8.0f, 5.0f), ul8.N(-1352021554, new v81(j, nz1Var, j2), uu5Var3), uu5Var3, 113246208, 92);
                        i = 2;
                        z2 = false;
                    }
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var4.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    String strD0 = ual.d0(R.string.share_card_screen_five_stars, uu5Var4);
                    boolean z4 = omeVar.s;
                    tme tmeVar2 = this.u;
                    boolean zI3 = uu5Var4.i(tmeVar2);
                    Object objT3 = uu5Var4.T();
                    if (zI3 || objT3 == jy1Var) {
                        wfb wfbVar = new wfb(1, tmeVar2, tme.class, "setFiveStars", "setFiveStars(Z)V", 0, (byte) 28);
                        uu5Var4.t0(wfbVar);
                        objT3 = wfbVar;
                    }
                    a7e.n0(0, (gt5) ((fu5) objT3), uu5Var4, strD0, z4);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var5.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    for (wv0 wv0Var : omeVar.L) {
                        boolean z5 = !omeVar.M.contains(wv0Var);
                        boolean zI4 = uu5Var5.i(tmeVar) | uu5Var5.e(wv0Var.ordinal());
                        Object objT4 = uu5Var5.T();
                        if (zI4 || objT4 == jy1Var) {
                            objT4 = new ghe(tmeVar, wv0Var, (byte) 5);
                            uu5Var5.t0(objT4);
                        }
                        h7e.g(z5, (et5) objT4, null, false, 1, null, null, ul8.N(2072622253, new ine(z5, wv0Var), uu5Var5), uu5Var5, 100663296, 220);
                    }
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
        }
    }
}
