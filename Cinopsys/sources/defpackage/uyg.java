package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class uyg implements oag {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final sqb e;
    public final xbb f;
    public final uqb g;
    public final uqb h;
    public final hqb i;
    public final zrf j;

    public uyg(String str, String str2, String str3, String str4, sqb sqbVar, xbb xbbVar, uqb uqbVar, uqb uqbVar2, hqb hqbVar) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = sqbVar;
        this.f = xbbVar;
        this.g = uqbVar;
        this.h = uqbVar2;
        this.i = hqbVar;
        this.j = new zrf(str, a(), this);
    }

    @Override // defpackage.oag
    public final ntb a() {
        return this.f == null ? ntb.INAPP : ntb.SUBS;
    }

    @Override // defpackage.oag
    public final blc b() {
        return this.j;
    }

    @Override // defpackage.oag
    public final hqb c() {
        return this.i;
    }

    @Override // defpackage.oag
    public final sqb d() {
        return this.e;
    }

    @Override // defpackage.oag
    public final dfg e() {
        efg efgVarG = g();
        if (efgVarG != null) {
            return efgVarG.d();
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uyg)) {
            return false;
        }
        uyg uygVar = (uyg) obj;
        return e77.i(this.a, uygVar.a) && e77.i(this.b, uygVar.b) && e77.i(this.c, uygVar.c) && e77.i(this.d, uygVar.d) && this.e.equals(uygVar.e) && e77.i(this.f, uygVar.f) && e77.i(this.g, uygVar.g) && e77.i(this.h, uygVar.h) && e77.i(this.i, uygVar.i);
    }

    @Override // defpackage.oag
    public final xbb f() {
        return this.f;
    }

    @Override // defpackage.oag
    public final efg g() {
        xbb xbbVar = this.f;
        if (xbbVar == null) {
            return null;
        }
        uqb uqbVar = new uqb(xbbVar, d1d.INFINITE_RECURRING, null, this.e);
        hqb hqbVar = this.i;
        if (hqbVar == null) {
            hqbVar = new hqb("offering", null, null, null, null, null, null, null);
        }
        uqb uqbVar2 = this.g;
        uqb uqbVar3 = this.h;
        List listM0 = ze0.M0(new uqb[]{uqbVar2, uqbVar3, uqbVar});
        zrf zrfVar = this.j;
        return new efg(ze0.M0(new vyg[]{(uqbVar2 == null && uqbVar3 == null) ? null : new vyg(listM0, hqbVar, zrfVar), new vyg(bn1.N(uqbVar), hqbVar, zrfVar)}));
    }

    @Override // defpackage.oag
    public final String getId() {
        return this.a;
    }

    @Override // defpackage.oag
    public final String getTitle() {
        return this.c;
    }

    @Override // defpackage.oag
    public final oag h(hqb hqbVar) {
        return new uyg(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, hqbVar);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31;
        xbb xbbVar = this.f;
        int iHashCode2 = (iHashCode + (xbbVar == null ? 0 : xbbVar.hashCode())) * 31;
        uqb uqbVar = this.g;
        int iHashCode3 = (iHashCode2 + (uqbVar == null ? 0 : uqbVar.hashCode())) * 31;
        uqb uqbVar2 = this.h;
        int iHashCode4 = (iHashCode3 + (uqbVar2 == null ? 0 : uqbVar2.hashCode())) * 31;
        hqb hqbVar = this.i;
        return iHashCode4 + (hqbVar != null ? hqbVar.hashCode() : 0);
    }

    public final String toString() {
        return "TestStoreProduct(id=" + this.a + ", name=" + this.b + ", title=" + this.c + ", description=" + this.d + ", price=" + this.e + ", period=" + this.f + ", freeTrialPricingPhase=" + this.g + ", introPricePricingPhase=" + this.h + ", presentedOfferingContext=" + this.i + ')';
    }
}
