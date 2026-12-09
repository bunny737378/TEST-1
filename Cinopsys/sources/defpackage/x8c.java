package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x8c implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ v58 v;
    public final /* synthetic */ w48 w;

    public /* synthetic */ x8c(List list, gt5 gt5Var, v58 v58Var, w48 w48Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = gt5Var;
        this.v = v58Var;
        this.w = w48Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        et5 et5Var;
        boolean z;
        et5 et5Var2;
        byte b = this.q;
        woi woiVar = woi.a;
        v58 v58Var = v58.z;
        v58 v58Var2 = this.v;
        List list = this.t;
        gt5 gt5Var = this.u;
        jy1 jy1Var = a13.a;
        w48 w48Var = this.w;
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
                    kt7 kt7Var = (kt7) list.get(iIntValue);
                    uu5Var.i0(-1518763898);
                    String str = kt7Var.a;
                    i38 i38Var = new i38(str, str, kt7Var.d, kt7Var.e, kt7Var.f, kt7Var.g, null, null, null, kt7Var.i, false, null, kt7Var.j, false, 60544);
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.g(kt7Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new u8c(gt5Var, kt7Var, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var3 = (et5) objT;
                    if (v58Var2 == v58Var) {
                        uu5Var.i0(-1517983970);
                        boolean zG2 = uu5Var.g(w48Var) | uu5Var.g(kt7Var);
                        Object objT2 = uu5Var.T();
                        if (zG2 || objT2 == jy1Var) {
                            z = false;
                            objT2 = new v8c(w48Var, kt7Var, (byte) 0);
                            uu5Var.t0(objT2);
                        } else {
                            z = false;
                        }
                        uu5Var.r(z);
                        et5Var = (et5) objT2;
                    } else {
                        uu5Var.i0(-1517936572);
                        uu5Var.r(false);
                        et5Var = null;
                    }
                    String str2 = kt7Var.c;
                    if (str2 == null) {
                        str2 = kt7Var.b;
                    }
                    ck7.e(i38Var, et5Var3, et5Var, str2, et9.b(rl7Var, true), kt7Var.k, kt7Var.l, uu5Var, 0, 0);
                    uu5Var.r(false);
                }
                break;
            default:
                qk7 qk7Var = (qk7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (uu5Var2.g(qk7Var) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    kt7 kt7Var2 = (kt7) list.get(iIntValue3);
                    uu5Var2.i0(379429049);
                    boolean zG3 = uu5Var2.g(gt5Var) | uu5Var2.g(kt7Var2);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new u8c(gt5Var, kt7Var2, (byte) 1);
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var4 = (et5) objT3;
                    sr9 sr9VarA = et9.a(qk7Var, true);
                    if (v58Var2 == v58Var) {
                        uu5Var2.i0(379677916);
                        boolean zG4 = uu5Var2.g(w48Var) | uu5Var2.g(kt7Var2);
                        Object objT4 = uu5Var2.T();
                        if (zG4 || objT4 == jy1Var) {
                            objT4 = new v8c(w48Var, kt7Var2, (byte) 1);
                            uu5Var2.t0(objT4);
                        }
                        uu5Var2.r(false);
                        et5Var2 = (et5) objT4;
                    } else {
                        uu5Var2.i0(379725314);
                        uu5Var2.r(false);
                        et5Var2 = null;
                    }
                    f4c.c(kt7Var2, et5Var4, sr9VarA, et5Var2, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
