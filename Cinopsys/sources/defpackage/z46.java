package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class z46 implements dfg {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;
    public final jtb f;
    public final String g;
    public final hqb h;
    public final e46 i;

    public z46(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, jtb jtbVar, String str4, hqb hqbVar, e46 e46Var) {
        str.getClass();
        str2.getClass();
        arrayList.getClass();
        arrayList2.getClass();
        jtbVar.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = jtbVar;
        this.g = str4;
        this.h = hqbVar;
        this.i = e46Var;
    }

    @Override // defpackage.dfg
    public final List a() {
        return this.e;
    }

    @Override // defpackage.dfg
    public final blc b() {
        Object obj;
        String id = getId();
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (((uqb) obj).t != d1d.INFINITE_RECURRING);
        uqb uqbVar = (uqb) obj;
        if (uqbVar == null) {
            uqbVar = (uqb) ql2.T0(arrayList);
        }
        return new o46(this.a, id, this.f, this.g, uqbVar != null ? uqbVar.q : null);
    }

    @Override // defpackage.dfg
    public final hqb c() {
        return this.h;
    }

    @Override // defpackage.dfg
    public final List d() {
        return this.d;
    }

    @Override // defpackage.dfg
    public final String e() {
        hqb hqbVar = this.h;
        if (hqbVar != null) {
            return hqbVar.q;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z46)) {
            return false;
        }
        z46 z46Var = (z46) obj;
        return e77.i(this.a, z46Var.a) && e77.i(this.b, z46Var.b) && e77.i(this.c, z46Var.c) && e77.i(this.d, z46Var.d) && e77.i(this.e, z46Var.e) && e77.i(this.f, z46Var.f) && e77.i(this.g, z46Var.g) && e77.i(this.h, z46Var.h) && e77.i(this.i, z46Var.i);
    }

    @Override // defpackage.dfg
    public final String getId() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        String str = this.c;
        sb.append((str == null || xcg.X0(str)) ? "" : bjb.p(":", str));
        return sb.toString();
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iE2 = bjb.e(bjb.e(ee6.g(this.e, ee6.g(this.d, (iE + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31, this.f.a), 31, this.g);
        hqb hqbVar = this.h;
        int iHashCode = (iE2 + (hqbVar == null ? 0 : hqbVar.hashCode())) * 31;
        e46 e46Var = this.i;
        return iHashCode + (e46Var != null ? e46Var.hashCode() : 0);
    }

    public final String toString() {
        return "GoogleSubscriptionOption(productId=" + this.a + ", basePlanId=" + this.b + ", offerId=" + this.c + ", pricingPhases=" + this.d + ", tags=" + this.e + ", productDetails=" + this.f + ", offerToken=" + this.g + ", presentedOfferingContext=" + this.h + ", installmentsInfo=" + this.i + ')';
    }

    public z46(z46 z46Var, hqb hqbVar) {
        this(z46Var.a, z46Var.b, z46Var.c, z46Var.d, z46Var.e, z46Var.f, z46Var.g, hqbVar, z46Var.i);
    }
}
