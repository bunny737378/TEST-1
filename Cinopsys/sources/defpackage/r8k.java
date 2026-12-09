package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r8k implements wt5 {
    public final /* synthetic */ List q;
    public final /* synthetic */ l7k t;
    public final /* synthetic */ boolean u;

    public r8k(List list, l7k l7kVar, boolean z) {
        this.q = list;
        this.t = l7kVar;
        this.u = z;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        sn7 sn7Var = (sn7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = ((iIntValue2 & 8) == 0 ? uu5Var.g(sn7Var) : uu5Var.i(sn7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if ((i & 147) == 146 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            d8k d8kVar = (d8k) this.q.get(iIntValue);
            uu5Var.i0(-2092595820);
            boolean z = d8kVar instanceof a8k;
            l7k l7kVar = this.t;
            if (z) {
                uu5Var.i0(-2145711483);
                xuh.l((a8k) d8kVar, l7kVar, uu5Var, 64);
                uu5Var.r(false);
            } else {
                boolean z2 = d8kVar instanceof c8k;
                boolean z3 = this.u;
                if (z2) {
                    uu5Var.i0(-2145709140);
                    xuh.j((c8k) d8kVar, l7kVar, z3, uu5Var, 64);
                    uu5Var.r(false);
                } else if (d8kVar instanceof z7k) {
                    uu5Var.i0(-2145706349);
                    xuh.d((z7k) d8kVar, l7kVar, z3, uu5Var, 64);
                    uu5Var.r(false);
                } else {
                    if (!(d8kVar instanceof b8k)) {
                        throw q8k.g(-2145713073, uu5Var, false);
                    }
                    uu5Var.i0(-2145703671);
                    xuh.h((b8k) d8kVar, l7kVar, z3, uu5Var, 64);
                    uu5Var.r(false);
                }
            }
            uu5Var.r(false);
        }
        return woi.a;
    }
}
