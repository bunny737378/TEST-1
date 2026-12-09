package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lr7 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ lr7(List list, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = list;
        this.u = gt5Var;
        this.v = gt5Var2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        et5 et5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        List list = this.t;
        gt5 gt5Var = this.u;
        jy1 jy1Var = a13.a;
        gt5 gt5Var2 = this.v;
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
                    zr7 zr7Var = (zr7) list.get(iIntValue);
                    uu5Var.i0(-603969041);
                    sr9 sr9VarB = et9.b(rl7Var, false);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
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
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.g(zr7Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new kr7(gt5Var, zr7Var, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    boolean zG2 = uu5Var.g(gt5Var2) | uu5Var.g(zr7Var);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new kr7(gt5Var2, zr7Var, (byte) 1);
                        uu5Var.t0(objT2);
                    }
                    c6e.N(zr7Var, et5Var2, (et5) objT2, uu5Var, 0);
                    uu5Var.r(true);
                    uu5Var.r(false);
                }
                break;
            case 1:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var2.g(rl7Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    qh9 qh9Var = (qh9) list.get(iIntValue3);
                    uu5Var2.i0(-775983155);
                    boolean zG3 = uu5Var2.g(gt5Var) | uu5Var2.i(qh9Var);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new kz9(gt5Var, qh9Var, (byte) 0);
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var3 = (et5) objT3;
                    boolean zG4 = uu5Var2.g(gt5Var2) | uu5Var2.i(qh9Var);
                    Object objT4 = uu5Var2.T();
                    if (zG4 || objT4 == jy1Var) {
                        objT4 = new kz9(gt5Var2, qh9Var, (byte) 1);
                        uu5Var2.t0(objT4);
                    }
                    xg7.O(qh9Var, et5Var3, (et5) objT4, null, false, uu5Var2, 0, 24);
                    uu5Var2.r(false);
                }
                break;
            case 2:
                rl7 rl7Var3 = (rl7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                int i3 = (iIntValue6 & 6) == 0 ? (uu5Var3.g(rl7Var3) ? 4 : 2) | iIntValue6 : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i3 |= uu5Var3.e(iIntValue5) ? 32 : 16;
                }
                if (!uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    if9 if9Var = (if9) list.get(iIntValue5);
                    uu5Var3.i0(-836235762);
                    sr9 sr9VarB2 = et9.b(rl7Var3, false);
                    boolean zG5 = uu5Var3.g(gt5Var) | uu5Var3.i(if9Var);
                    Object objT5 = uu5Var3.T();
                    if (zG5 || objT5 == jy1Var) {
                        objT5 = new w14(gt5Var, if9Var, (byte) 2);
                        uu5Var3.t0(objT5);
                    }
                    et5 et5Var4 = (et5) objT5;
                    boolean zG6 = uu5Var3.g(gt5Var2) | uu5Var3.i(if9Var);
                    Object objT6 = uu5Var3.T();
                    if (zG6 || objT6 == jy1Var) {
                        objT6 = new w14(gt5Var2, if9Var, (byte) 3);
                        uu5Var3.t0(objT6);
                    }
                    dbb.e(if9Var, et5Var4, sr9VarB2, (et5) objT6, uu5Var3, 0);
                    uu5Var3.r(false);
                }
                break;
            case 3:
                rl7 rl7Var4 = (rl7) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                int i4 = (iIntValue8 & 6) == 0 ? (uu5Var4.g(rl7Var4) ? 4 : 2) | iIntValue8 : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i4 |= uu5Var4.e(iIntValue7) ? 32 : 16;
                }
                if (!uu5Var4.Y(i4 & 1, (i4 & 147) != 146)) {
                    uu5Var4.b0();
                } else {
                    qh9 qh9Var2 = (qh9) list.get(iIntValue7);
                    uu5Var4.i0(-1856177070);
                    boolean zG7 = uu5Var4.g(gt5Var) | uu5Var4.i(qh9Var2);
                    Object objT7 = uu5Var4.T();
                    if (zG7 || objT7 == jy1Var) {
                        objT7 = new kz9(gt5Var, qh9Var2, (byte) 5);
                        uu5Var4.t0(objT7);
                    }
                    et5 et5Var5 = (et5) objT7;
                    boolean zG8 = uu5Var4.g(gt5Var2) | uu5Var4.i(qh9Var2);
                    Object objT8 = uu5Var4.T();
                    if (zG8 || objT8 == jy1Var) {
                        objT8 = new kz9(gt5Var2, qh9Var2, (byte) 6);
                        uu5Var4.t0(objT8);
                    }
                    c6e.i(qh9Var2, et5Var5, (et5) objT8, null, false, uu5Var4, 0, 24);
                    uu5Var4.r(false);
                }
                break;
            default:
                rl7 rl7Var5 = (rl7) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                int i5 = (iIntValue10 & 6) == 0 ? (uu5Var5.g(rl7Var5) ? 4 : 2) | iIntValue10 : iIntValue10;
                if ((iIntValue10 & 48) == 0) {
                    i5 |= uu5Var5.e(iIntValue9) ? 32 : 16;
                }
                if (!uu5Var5.Y(i5 & 1, (i5 & 147) != 146)) {
                    uu5Var5.b0();
                } else {
                    weh wehVar = (weh) list.get(iIntValue9);
                    uu5Var5.i0(746556771);
                    String str = wehVar.b;
                    String str2 = wehVar.c;
                    String str3 = wehVar.e;
                    et5 et5Var6 = null;
                    String strConcat = str3 != null ? "https://image.tmdb.org/t/p/w185".concat(str3) : null;
                    if (gt5Var == null) {
                        uu5Var5.i0(746764066);
                        uu5Var5.r(false);
                        et5Var = null;
                    } else {
                        uu5Var5.i0(746764067);
                        boolean zG9 = uu5Var5.g(gt5Var) | uu5Var5.i(wehVar);
                        Object objT9 = uu5Var5.T();
                        if (zG9 || objT9 == jy1Var) {
                            objT9 = new yeh(gt5Var, wehVar, (byte) 0);
                            uu5Var5.t0(objT9);
                        }
                        uu5Var5.r(false);
                        et5Var = (et5) objT9;
                    }
                    if (gt5Var2 == null) {
                        uu5Var5.i0(746871171);
                        uu5Var5.r(false);
                    } else {
                        uu5Var5.i0(746871172);
                        boolean zG10 = uu5Var5.g(gt5Var2) | uu5Var5.i(wehVar);
                        Object objT10 = uu5Var5.T();
                        if (zG10 || objT10 == jy1Var) {
                            objT10 = new yeh(gt5Var2, wehVar, (byte) 1);
                            uu5Var5.t0(objT10);
                        }
                        et5Var6 = (et5) objT10;
                        uu5Var5.r(false);
                    }
                    ry1.a(str, str2, strConcat, et5Var, et5Var6, null, Integer.valueOf(wehVar.a), uu5Var5, 0, 32);
                    uu5Var5.r(false);
                }
                break;
        }
        return woiVar;
    }
}
