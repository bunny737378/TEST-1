package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class w8c implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ w48 v;

    public w8c(List list, w48 w48Var, gt5 gt5Var) {
        this.q = (byte) 5;
        this.t = list;
        this.v = w48Var;
        this.u = gt5Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        et5 et5Var = null;
        woi woiVar = woi.a;
        List list = this.t;
        w48 w48Var = this.v;
        jy1 jy1Var = a13.a;
        gt5 gt5Var = this.u;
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
                    kld kldVar = (kld) list.get(iIntValue);
                    uu5Var.i0(-1097518490);
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.g(kldVar);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new s8c(gt5Var, kldVar, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    boolean zG2 = uu5Var.g(w48Var) | uu5Var.g(kldVar);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new t8c(w48Var, kldVar, (byte) 0);
                        uu5Var.t0(objT2);
                    }
                    n7b.C(kldVar, et5Var2, (et5) objT2, et9.b(rl7Var, true), uu5Var, 0);
                    uu5Var.r(false);
                }
                break;
            case 1:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (uu5Var2.g(rl7Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    i38 i38Var = (i38) list.get(iIntValue3);
                    uu5Var2.i0(-1241567840);
                    boolean zG3 = uu5Var2.g(gt5Var) | uu5Var2.g(i38Var);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new o8c(gt5Var, i38Var, (byte) 0);
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var3 = (et5) objT3;
                    if (i38Var.k) {
                        uu5Var2.i0(-1241293678);
                    } else {
                        uu5Var2.i0(-1241282858);
                        boolean zG4 = uu5Var2.g(w48Var) | uu5Var2.g(i38Var);
                        Object objT4 = uu5Var2.T();
                        if (zG4 || objT4 == jy1Var) {
                            objT4 = new p8c(w48Var, i38Var, (byte) 0);
                            uu5Var2.t0(objT4);
                        }
                        et5Var = (et5) objT4;
                    }
                    uu5Var2.r(false);
                    ck7.e(i38Var, et5Var3, et5Var, null, et9.b(rl7Var2, true), 0, null, uu5Var2, 0, 104);
                    uu5Var2.r(false);
                }
                break;
            case 2:
                rl7 rl7Var3 = (rl7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                int i3 = (iIntValue6 & 6) == 0 ? iIntValue6 | (uu5Var3.g(rl7Var3) ? 4 : 2) : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i3 |= uu5Var3.e(iIntValue5) ? 32 : 16;
                }
                if (!uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    iwf iwfVar = (iwf) list.get(iIntValue5);
                    uu5Var3.i0(-2115532987);
                    boolean zG5 = uu5Var3.g(gt5Var) | uu5Var3.g(iwfVar);
                    Object objT5 = uu5Var3.T();
                    if (zG5 || objT5 == jy1Var) {
                        objT5 = new q8c(gt5Var, iwfVar, (byte) 0);
                        uu5Var3.t0(objT5);
                    }
                    et5 et5Var4 = (et5) objT5;
                    if (iwfVar.c) {
                        uu5Var3.i0(-2115342742);
                    } else {
                        uu5Var3.i0(-2115331612);
                        boolean zG6 = uu5Var3.g(w48Var) | uu5Var3.g(iwfVar);
                        Object objT6 = uu5Var3.T();
                        if (zG6 || objT6 == jy1Var) {
                            objT6 = new r8c(w48Var, iwfVar, (byte) 0);
                            uu5Var3.t0(objT6);
                        }
                        et5Var = (et5) objT6;
                    }
                    uu5Var3.r(false);
                    h7e.u(iwfVar, et5Var4, et5Var, et9.b(rl7Var3, true), uu5Var3, 0);
                    uu5Var3.r(false);
                }
                break;
            case 3:
                qk7 qk7Var = (qk7) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                int i4 = (iIntValue8 & 6) == 0 ? iIntValue8 | (uu5Var4.g(qk7Var) ? 4 : 2) : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i4 |= uu5Var4.e(iIntValue7) ? 32 : 16;
                }
                if (!uu5Var4.Y(i4 & 1, (i4 & 147) != 146)) {
                    uu5Var4.b0();
                } else {
                    iwf iwfVar2 = (iwf) list.get(iIntValue7);
                    uu5Var4.i0(-353741329);
                    boolean zG7 = uu5Var4.g(gt5Var) | uu5Var4.g(iwfVar2);
                    Object objT7 = uu5Var4.T();
                    if (zG7 || objT7 == jy1Var) {
                        objT7 = new q8c(gt5Var, iwfVar2, (byte) 1);
                        uu5Var4.t0(objT7);
                    }
                    et5 et5Var5 = (et5) objT7;
                    if (iwfVar2.c) {
                        uu5Var4.i0(-353439608);
                    } else {
                        uu5Var4.i0(-353428478);
                        boolean zG8 = uu5Var4.g(w48Var) | uu5Var4.g(iwfVar2);
                        Object objT8 = uu5Var4.T();
                        if (zG8 || objT8 == jy1Var) {
                            objT8 = new r8c(w48Var, iwfVar2, (byte) 1);
                            uu5Var4.t0(objT8);
                        }
                        et5Var = (et5) objT8;
                    }
                    uu5Var4.r(false);
                    h7e.t(iwfVar2, et5Var5, et5Var, et9.a(qk7Var, true), uu5Var4, 0);
                    uu5Var4.r(false);
                }
                break;
            case 4:
                qk7 qk7Var2 = (qk7) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                int i5 = (iIntValue10 & 6) == 0 ? (uu5Var5.g(qk7Var2) ? 4 : 2) | iIntValue10 : iIntValue10;
                if ((iIntValue10 & 48) == 0) {
                    i5 |= uu5Var5.e(iIntValue9) ? 32 : 16;
                }
                if (!uu5Var5.Y(i5 & 1, (i5 & 147) != 146)) {
                    uu5Var5.b0();
                } else {
                    kld kldVar2 = (kld) list.get(iIntValue9);
                    uu5Var5.i0(131978880);
                    boolean zG9 = uu5Var5.g(gt5Var) | uu5Var5.g(kldVar2);
                    Object objT9 = uu5Var5.T();
                    if (zG9 || objT9 == jy1Var) {
                        objT9 = new s8c(gt5Var, kldVar2, (byte) 1);
                        uu5Var5.t0(objT9);
                    }
                    et5 et5Var6 = (et5) objT9;
                    boolean zG10 = uu5Var5.g(w48Var) | uu5Var5.g(kldVar2);
                    Object objT10 = uu5Var5.T();
                    if (zG10 || objT10 == jy1Var) {
                        objT10 = new t8c(w48Var, kldVar2, (byte) 1);
                        uu5Var5.t0(objT10);
                    }
                    n7b.B(kldVar2, et5Var6, (et5) objT10, et9.a(qk7Var2, true), uu5Var5, 0);
                    uu5Var5.r(false);
                }
                break;
            default:
                qk7 qk7Var3 = (qk7) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                int i6 = (iIntValue12 & 6) == 0 ? iIntValue12 | (uu5Var6.g(qk7Var3) ? 4 : 2) : iIntValue12;
                if ((iIntValue12 & 48) == 0) {
                    i6 |= uu5Var6.e(iIntValue11) ? 32 : 16;
                }
                if (!uu5Var6.Y(i6 & 1, (i6 & 147) != 146)) {
                    uu5Var6.b0();
                } else {
                    i38 i38Var2 = (i38) list.get(iIntValue11);
                    uu5Var6.i0(-1633168274);
                    if (i38Var2.k) {
                        uu5Var6.i0(-1632890268);
                    } else {
                        uu5Var6.i0(-1632879448);
                        boolean zG11 = uu5Var6.g(w48Var) | uu5Var6.g(i38Var2);
                        Object objT11 = uu5Var6.T();
                        if (zG11 || objT11 == jy1Var) {
                            objT11 = new p8c(w48Var, i38Var2, (byte) 1);
                            uu5Var6.t0(objT11);
                        }
                        et5Var = (et5) objT11;
                    }
                    uu5Var6.r(false);
                    et5 et5Var7 = et5Var;
                    sr9 sr9VarA = et9.a(qk7Var3, true);
                    boolean zG12 = uu5Var6.g(gt5Var) | uu5Var6.g(i38Var2);
                    Object objT12 = uu5Var6.T();
                    if (zG12 || objT12 == jy1Var) {
                        objT12 = new o8c(gt5Var, i38Var2, (byte) 1);
                        uu5Var6.t0(objT12);
                    }
                    f4c.d(i38Var2, (et5) objT12, sr9VarA, et5Var7, uu5Var6, 0);
                    uu5Var6.r(false);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ w8c(List list, gt5 gt5Var, w48 w48Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = gt5Var;
        this.v = w48Var;
    }
}
