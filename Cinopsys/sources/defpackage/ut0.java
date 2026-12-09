package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ut0 implements wt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ ut0(List list, int i, gt5 gt5Var, gt5 gt5Var2) {
        this.v = list;
        this.t = i;
        this.u = gt5Var;
        this.w = gt5Var2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        long j;
        float f;
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        Object obj5 = this.w;
        Object obj6 = this.v;
        switch (b) {
            case 0:
                int[] iArr = (int[]) obj6;
                int[] iArr2 = (int[]) obj5;
                int iIntValue = ((Integer) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((rl7) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    uu5Var.b0();
                } else {
                    xo1 fv7Var = iArr != null ? new fv7(bn1.O(new wl2(((long) iArr2[iIntValue]) << 32), new wl2(((long) iArr[iIntValue]) << 32)), null, 0L, 2139095040L) : new h1g(((long) iArr2[iIntValue]) << 32);
                    sr9 sr9VarP = ttf.p(pr9.q, 36.0f);
                    jhd jhdVar = khd.a;
                    sr9 sr9VarV = v76.v(dtk.g(sr9VarP, jhdVar), fv7Var, null, 6);
                    int i = this.t;
                    if (i == iIntValue) {
                        uu5Var.i0(-2136459366);
                        j = ((pl8) uu5Var.k(sl8.a)).a.q;
                        f = 2.0f;
                    } else {
                        uu5Var.i0(-2136457409);
                        j = ((pl8) uu5Var.k(sl8.a)).a.B;
                        f = 1.0f;
                    }
                    ll1 ll1VarC = h8e.c(f, j);
                    uu5Var.r(false);
                    sr9 sr9VarE = ual.e(sr9VarV, ll1VarC.a, ll1VarC.b, jhdVar);
                    boolean z = i == iIntValue;
                    hgd hgdVar = new hgd(3);
                    gt5 gt5Var = this.u;
                    boolean zG = uu5Var.g(gt5Var) | ((iIntValue2 & 112) == 32);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new pf(gt5Var, iIntValue, (byte) 2);
                        uu5Var.t0(objT);
                    }
                    tn1.a(0, uu5Var, u6e.i0(sr9VarE, z, false, hgdVar, (et5) objT, 10));
                }
                break;
            default:
                List list = (List) obj6;
                gt5 gt5Var2 = (gt5) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= uu5Var2.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    uu5Var2.b0();
                } else if (!zBooleanValue) {
                    uu5Var2.i0(2107266512);
                    s1b s1bVarL = leg.L(2, 16.0f);
                    ee0 ee0Var = new ee0(16.0f, true, new ds());
                    boolean zI = uu5Var2.i(list);
                    int i2 = this.t;
                    boolean zE = zI | uu5Var2.e(i2);
                    gt5 gt5Var3 = this.u;
                    boolean zG2 = zE | uu5Var2.g(gt5Var3) | uu5Var2.g(gt5Var2);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == jy1Var) {
                        w6 w6Var = new w6((Object) list, i2, (Object) gt5Var3, (Object) gt5Var2, (byte) 5);
                        uu5Var2.t0(w6Var);
                        objT2 = w6Var;
                    }
                    gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT2, uu5Var2, 24576, 0, 1003);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(2106811897);
                    s1b s1bVarL2 = leg.L(2, 16.0f);
                    ee0 ee0Var2 = new ee0(16.0f, true, new ds());
                    Object objT3 = uu5Var2.T();
                    if (objT3 == jy1Var) {
                        objT3 = new j4h((byte) 21);
                        uu5Var2.t0(objT3);
                    }
                    gk7.d(null, null, s1bVarL2, ee0Var2, null, null, false, null, null, (gt5) objT3, uu5Var2, 12607488, 6, 875);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ut0(int[] iArr, int[] iArr2, int i, gt5 gt5Var) {
        this.v = iArr;
        this.w = iArr2;
        this.t = i;
        this.u = gt5Var;
    }
}
