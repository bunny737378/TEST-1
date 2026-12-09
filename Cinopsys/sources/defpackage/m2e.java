package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m2e implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ tdb u;
    public final /* synthetic */ tdb v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ gt5 x;

    public /* synthetic */ m2e(mx6 mx6Var, tdb tdbVar, tdb tdbVar2, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = tdbVar;
        this.v = tdbVar2;
        this.w = gt5Var;
        this.x = gt5Var2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.w;
        tdb tdbVar = this.v;
        mp4 mp4Var = mp4.q;
        tdb tdbVar2 = this.u;
        mx6 mx6Var = this.t;
        et5 et5Var = null;
        jy1 jy1Var = a13.a;
        gt5 gt5Var2 = this.x;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? iIntValue2 | (uu5Var.g(rl7Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    za8 za8Var = (za8) mx6Var.get(iIntValue);
                    uu5Var.i0(1455435760);
                    String str = za8Var.e;
                    int i2 = za8Var.m;
                    String str2 = za8Var.f;
                    String str3 = za8Var.g;
                    List list = (List) tdbVar2.get(za8Var.b);
                    List list2 = list == null ? mp4Var : list;
                    n58 n58VarJ = gk7.J(za8Var, tdbVar);
                    n58 n58Var = (n58VarJ == null || !za8Var.t) ? null : n58VarJ;
                    if (gt5Var == null || za8Var.p) {
                        gt5Var = null;
                    }
                    if (gt5Var == null) {
                        uu5Var.i0(1455993665);
                    } else {
                        uu5Var.i0(1455993666);
                        boolean zG = uu5Var.g(gt5Var) | uu5Var.i(za8Var);
                        Object objT = uu5Var.T();
                        if (zG || objT == jy1Var) {
                            objT = new xj3(gt5Var, za8Var, (byte) 5);
                            uu5Var.t0(objT);
                        }
                        et5Var = (et5) objT;
                    }
                    uu5Var.r(false);
                    et5 et5Var2 = et5Var;
                    boolean zG2 = uu5Var.g(gt5Var2) | uu5Var.i(za8Var);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new xj3(gt5Var2, za8Var, (byte) 6);
                        uu5Var.t0(objT2);
                    }
                    o2e.r(str, i2, str2, str3, list2, (et5) objT2, null, et5Var2, null, n58Var, uu5Var, 0, 320);
                    uu5Var.r(false);
                }
                break;
            default:
                qk7 qk7Var = (qk7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i3 = (iIntValue4 & 6) == 0 ? iIntValue4 | (uu5Var2.g(qk7Var) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i3 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    za8 za8Var2 = (za8) mx6Var.get(iIntValue3);
                    uu5Var2.i0(-276728812);
                    String str4 = za8Var2.e;
                    int i4 = za8Var2.m;
                    String str5 = za8Var2.g;
                    List list3 = (List) tdbVar2.get(za8Var2.b);
                    List list4 = list3 == null ? mp4Var : list3;
                    n58 n58VarJ2 = gk7.J(za8Var2, tdbVar);
                    n58 n58Var2 = (n58VarJ2 == null || !za8Var2.t) ? null : n58VarJ2;
                    if (gt5Var == null || za8Var2.p) {
                        gt5Var = null;
                    }
                    if (gt5Var == null) {
                        uu5Var2.i0(-276213191);
                    } else {
                        uu5Var2.i0(-276213190);
                        boolean zG3 = uu5Var2.g(gt5Var) | uu5Var2.i(za8Var2);
                        Object objT3 = uu5Var2.T();
                        if (zG3 || objT3 == jy1Var) {
                            objT3 = new xj3(gt5Var, za8Var2, (byte) 7);
                            uu5Var2.t0(objT3);
                        }
                        et5Var = (et5) objT3;
                    }
                    uu5Var2.r(false);
                    et5 et5Var3 = et5Var;
                    boolean zG4 = uu5Var2.g(gt5Var2) | uu5Var2.i(za8Var2);
                    Object objT4 = uu5Var2.T();
                    if (zG4 || objT4 == jy1Var) {
                        objT4 = new xj3(gt5Var2, za8Var2, (byte) 8);
                        uu5Var2.t0(objT4);
                    }
                    o2e.q(str4, i4, str5, list4, (et5) objT4, null, et5Var3, n58Var2, uu5Var2, 0, 32);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
