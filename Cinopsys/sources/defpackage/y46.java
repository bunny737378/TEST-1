package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class y46 implements oag {
    public final String a;
    public final String b;
    public final ntb c;
    public final sqb d;
    public final String e;
    public final String f;
    public final String g;
    public final xbb h;
    public final efg i;
    public final dfg j;
    public final jtb k;
    public final String l;
    public final hqb m;

    public y46(String str, String str2, ntb ntbVar, sqb sqbVar, String str3, String str4, String str5, xbb xbbVar, efg efgVar, dfg dfgVar, jtb jtbVar, hqb hqbVar) {
        str.getClass();
        ntbVar.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        String str6 = hqbVar != null ? hqbVar.q : null;
        this.a = str;
        this.b = str2;
        this.c = ntbVar;
        this.d = sqbVar;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = xbbVar;
        this.i = efgVar;
        this.j = dfgVar;
        this.k = jtbVar;
        this.l = str6;
        this.m = hqbVar;
    }

    @Override // defpackage.oag
    public final ntb a() {
        return this.c;
    }

    @Override // defpackage.oag
    public final blc b() {
        dfg dfgVar;
        return (this.c != ntb.SUBS || (dfgVar = this.j) == null) ? new n46(getId(), this.k) : dfgVar.b();
    }

    @Override // defpackage.oag
    public final hqb c() {
        return this.m;
    }

    @Override // defpackage.oag
    public final sqb d() {
        return this.d;
    }

    @Override // defpackage.oag
    public final dfg e() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y46)) {
            return false;
        }
        y46 y46Var = (y46) obj;
        return e77.i(this.a, y46Var.a) && e77.i(this.b, y46Var.b) && this.c == y46Var.c && this.d.equals(y46Var.d) && e77.i(this.e, y46Var.e) && e77.i(this.f, y46Var.f) && e77.i(this.g, y46Var.g) && e77.i(this.h, y46Var.h) && e77.i(this.i, y46Var.i) && e77.i(this.j, y46Var.j) && this.k.equals(y46Var.k) && e77.i(this.l, y46Var.l) && e77.i(this.m, y46Var.m);
    }

    @Override // defpackage.oag
    public final xbb f() {
        return this.h;
    }

    @Override // defpackage.oag
    public final efg g() {
        return this.i;
    }

    @Override // defpackage.oag
    public final String getId() {
        String str = this.b;
        String str2 = this.a;
        if (str == null) {
            return str2;
        }
        return str2 + ':' + str;
    }

    @Override // defpackage.oag
    public final String getTitle() {
        return this.f;
    }

    @Override // defpackage.oag
    public final oag h(hqb hqbVar) {
        ArrayList arrayList;
        efg efgVar = this.i;
        if (efgVar != null) {
            arrayList = new ArrayList();
            for (dfg dfgVar : efgVar.q) {
                z46 z46Var = dfgVar instanceof z46 ? (z46) dfgVar : null;
                z46 z46Var2 = z46Var != null ? new z46(z46Var, hqbVar) : null;
                if (z46Var2 != null) {
                    arrayList.add(z46Var2);
                }
            }
        } else {
            arrayList = null;
        }
        dfg dfgVar2 = this.j;
        z46 z46Var3 = dfgVar2 instanceof z46 ? (z46) dfgVar2 : null;
        return new y46(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, arrayList != null ? new efg(arrayList) : null, z46Var3 != null ? new z46(z46Var3, hqbVar) : null, this.k, hqbVar);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iE = bjb.e(bjb.e(bjb.e((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31, this.e), 31, this.f), 31, this.g);
        xbb xbbVar = this.h;
        int iHashCode2 = (iE + (xbbVar == null ? 0 : xbbVar.hashCode())) * 31;
        efg efgVar = this.i;
        int iHashCode3 = (iHashCode2 + (efgVar == null ? 0 : efgVar.hashCode())) * 31;
        dfg dfgVar = this.j;
        int iE2 = bjb.e((iHashCode3 + (dfgVar == null ? 0 : dfgVar.hashCode())) * 31, 31, this.k.a);
        String str2 = this.l;
        int iHashCode4 = (iE2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        hqb hqbVar = this.m;
        return iHashCode4 + (hqbVar != null ? hqbVar.hashCode() : 0);
    }

    public final String toString() {
        return "GoogleStoreProduct(productId=" + this.a + ", basePlanId=" + this.b + ", type=" + this.c + ", price=" + this.d + ", name=" + this.e + ", title=" + this.f + ", description=" + this.g + ", period=" + this.h + ", subscriptionOptions=" + this.i + ", defaultOption=" + this.j + ", productDetails=" + this.k + ", presentedOfferingIdentifier=" + this.l + ", presentedOfferingContext=" + this.m + ')';
    }
}
