package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class lv2 {
    public final String a;
    public final ntb b;
    public final String c;
    public final String d;
    public final xbb e;
    public final sqb f;
    public final String g;
    public final xbb h;
    public final hqb i;

    public lv2(zn znVar) {
        String str = znVar.a;
        ntb ntbVar = znVar.b;
        String str2 = znVar.d;
        String str3 = znVar.e;
        xbb xbbVar = znVar.f;
        sqb sqbVar = znVar.g;
        String str4 = znVar.h;
        xbb xbbVar2 = znVar.i;
        hqb hqbVar = znVar.k;
        ntbVar.getClass();
        this.a = str;
        this.b = ntbVar;
        this.c = str2;
        this.d = str3;
        this.e = xbbVar;
        this.f = sqbVar;
        this.g = str4;
        this.h = xbbVar2;
        this.i = hqbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv2)) {
            return false;
        }
        lv2 lv2Var = (lv2) obj;
        return this.a.equals(lv2Var.a) && this.b == lv2Var.b && this.c.equals(lv2Var.c) && this.d.equals(lv2Var.d) && e77.i(this.e, lv2Var.e) && this.f.equals(lv2Var.f) && this.g.equals(lv2Var.g) && e77.i(this.h, lv2Var.h) && e77.i(this.i, lv2Var.i);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d);
        xbb xbbVar = this.e;
        int iE2 = bjb.e((this.f.hashCode() + ((iE + (xbbVar == null ? 0 : xbbVar.hashCode())) * 31)) * 29791, 31, this.g);
        xbb xbbVar2 = this.h;
        int iHashCode = (iE2 + (xbbVar2 == null ? 0 : xbbVar2.hashCode())) * 31;
        hqb hqbVar = this.i;
        return iHashCode + (hqbVar != null ? hqbVar.hashCode() : 0);
    }

    public final String toString() {
        return "ComparableData(id=" + this.a + ", type=" + this.b + ", title=" + this.c + ", description=" + this.d + ", period=" + this.e + ", price=" + this.f + ", subscriptionOptions=null, defaultOption=null, iconUrl=" + this.g + ", freeTrialPeriod=" + this.h + ", presentedOfferingContext=" + this.i + ')';
    }
}
