package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xt0 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ Object v;

    public /* synthetic */ xt0(boolean z, mx3 mx3Var, gt5 gt5Var) {
        this.q = (byte) 2;
        this.t = z;
        this.v = mx3Var;
        this.u = gt5Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        byte b = this.q;
        boolean z2 = this.t;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        gt5 gt5Var = this.u;
        Object obj5 = this.v;
        switch (b) {
            case 0:
                List list = (List) obj5;
                int iIntValue = ((Integer) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((qk7) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    bu0 bu0Var = (bu0) list.get(iIntValue);
                    String strD0 = ual.d0(R.string.avatar_picker_item, uu5Var);
                    String strD1 = ual.d0(R.string.avatar_picker_supporter, uu5Var);
                    boolean zC = bu0Var.c(z2);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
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
                    sr9 sr9VarG = dtk.g(ttf.f(pr9Var, 1.0f), khd.a);
                    boolean zG = uu5Var.g(strD0) | uu5Var.i(bu0Var) | uu5Var.h(zC) | uu5Var.g(strD1);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        z = zC;
                        objT = new mn(strD0, bu0Var, z, strD1, (byte) 2);
                        uu5Var.t0(objT);
                    } else {
                        z = zC;
                    }
                    sr9 sr9VarB = a8e.b(sr9VarG, false, (gt5) objT);
                    hgd hgdVar = new hgd(0);
                    boolean zG2 = uu5Var.g(gt5Var) | uu5Var.i(bu0Var);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new nt0(gt5Var, bu0Var, (byte) 1);
                        uu5Var.t0(objT2);
                    }
                    d77.a(bu0Var, ayc.q(sr9VarB, false, null, hgdVar, (et5) objT2, 11), null, uu5Var, 0, 4);
                    if (z) {
                        uu5Var.i0(1039759985);
                        au0.d(0, uu5Var, yn1.a.a(pr9Var, xe8.C));
                    } else {
                        uu5Var.i0(-2127134625);
                    }
                    uu5Var.r(false);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                break;
            case 1:
                nv9 nv9Var = (nv9) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= uu5Var2.h(zBooleanValue) ? 32 : 16;
                }
                if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    xg7.t(nv9Var, null, uu5Var2, 0);
                    boolean zG3 = uu5Var2.g(gt5Var);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new py9(gt5Var, (byte) 8);
                        uu5Var2.t0(objT3);
                    }
                    xg7.B(nv9Var, this.t, zBooleanValue, (et5) objT3, null, uu5Var2, (iIntValue3 << 3) & 896);
                } else {
                    uu5Var2.b0();
                }
                break;
            default:
                mx3 mx3Var = (mx3) obj5;
                et5 et5Var = (et5) obj2;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                et5Var.getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= uu5Var3.i(et5Var) ? 32 : 16;
                }
                int i = iIntValue4;
                if (uu5Var3.Y(i & 1, (i & 145) != 144)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj6 : mx3.w) {
                        if (((mx3) obj6) != mx3.u || z2) {
                            arrayList.add(obj6);
                        }
                    }
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj7 = arrayList.get(i2);
                        i2++;
                        mx3 mx3Var2 = (mx3) obj7;
                        String strF0 = a7e.F0(mx3Var2, uu5Var3);
                        boolean z3 = mx3Var == mx3Var2;
                        boolean zG4 = uu5Var3.g(gt5Var) | uu5Var3.e(mx3Var2.ordinal()) | ((i & 112) == 32);
                        Object objT4 = uu5Var3.T();
                        if (zG4 || objT4 == jy1Var) {
                            objT4 = new etd((Object) gt5Var, (Object) mx3Var2, et5Var, (byte) 8);
                            uu5Var3.t0(objT4);
                        }
                        uu5 uu5Var4 = uu5Var3;
                        a7e.T(0, 24, (et5) objT4, uu5Var4, null, strF0, null, z3);
                        uu5Var3 = uu5Var4;
                    }
                } else {
                    uu5Var3.b0();
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ xt0(Object obj, boolean z, gt5 gt5Var, byte b) {
        this.q = b;
        this.v = obj;
        this.t = z;
        this.u = gt5Var;
    }
}
