package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h2e implements wt5 {
    public final /* synthetic */ List q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ a6a u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ ut5 w;
    public final /* synthetic */ ut5 x;
    public final /* synthetic */ gt5 y;
    public final /* synthetic */ gt5 z;

    public h2e(List list, boolean z, a6a a6aVar, boolean z2, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var, gt5 gt5Var2) {
        this.q = list;
        this.t = z;
        this.u = a6aVar;
        this.v = z2;
        this.w = ut5Var;
        this.x = ut5Var2;
        this.y = gt5Var;
        this.z = gt5Var2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        qk7 qk7Var = (qk7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(qk7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            ae9 ae9Var = (ae9) this.q.get(iIntValue);
            uu5Var.i0(133732745);
            String str = ae9Var.a;
            boolean z = ae9Var.m;
            String str2 = ae9Var.b;
            String str3 = ae9Var.c;
            String str4 = ae9Var.e;
            Integer num = ae9Var.i;
            sr9 sr9VarA = et9.a(qk7Var, !this.t);
            boolean zI = uu5Var.i(this.u) | uu5Var.i(ae9Var) | uu5Var.h(this.v) | uu5Var.g(this.w) | uu5Var.g(this.x);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                ku2 ku2Var = new ku2(this.u, ae9Var, this.v, this.w, this.x, (byte) 2);
                uu5Var.t0(ku2Var);
                objT = ku2Var;
            }
            et5 et5Var = (et5) objT;
            boolean zI2 = uu5Var.i(ae9Var);
            gt5 gt5Var = this.y;
            boolean zG = zI2 | uu5Var.g(gt5Var);
            gt5 gt5Var2 = this.z;
            boolean zG2 = zG | uu5Var.g(gt5Var2);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == jy1Var) {
                objT2 = new ah0(ae9Var, gt5Var, gt5Var2, (byte) 19);
                uu5Var.t0(objT2);
            }
            o2e.m(str, z, str2, str3, str4, et5Var, (et5) objT2, sr9VarA, num, uu5Var, 0);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
