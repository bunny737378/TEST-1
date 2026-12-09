package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class oh1 extends ph1 {
    public final List a;
    public final List b;
    public final sch c;
    public final gfg d;
    public final Set e;
    public final boolean f;

    public oh1(gfg gfgVar, sch schVar, List list, List list2, Set set, boolean z) {
        this.a = list;
        this.b = list2;
        this.c = schVar;
        this.d = gfgVar;
        this.e = set;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oh1)) {
            return false;
        }
        oh1 oh1Var = (oh1) obj;
        return this.a.equals(oh1Var.a) && this.b.equals(oh1Var.b) && e77.i(this.c, oh1Var.c) && e77.i(this.d, oh1Var.d) && this.e.equals(oh1Var.e) && this.f == oh1Var.f;
    }

    public final int hashCode() {
        int iF = bjb.f(this.a.hashCode() * 31, 31, this.b);
        sch schVar = this.c;
        int iHashCode = (iF + (schVar == null ? 0 : schVar.hashCode())) * 31;
        gfg gfgVar = this.d;
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + ((iHashCode + (gfgVar != null ? gfgVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("Ready(tips=", ", subscriptions=", ", lifetimeProduct=", this.a, this.b);
        sbK.append(this.c);
        sbK.append(", activeSubscription=");
        sbK.append(this.d);
        sbK.append(", ownedProductIds=");
        sbK.append(this.e);
        sbK.append(", isLifetimeMember=");
        sbK.append(this.f);
        sbK.append(")");
        return sbK.toString();
    }
}
