package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t0e {
    public final v2 a;
    public final boolean b;
    public final tdb c;
    public final Integer d;
    public final boolean e;
    public final boolean f;
    public final wch g;

    public t0e(v2 v2Var, boolean z, tdb tdbVar, Integer num, boolean z2, boolean z3, wch wchVar) {
        v2Var.getClass();
        tdbVar.getClass();
        this.a = v2Var;
        this.b = z;
        this.c = tdbVar;
        this.d = num;
        this.e = z2;
        this.f = z3;
        this.g = wchVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t0e) {
            t0e t0eVar = (t0e) obj;
            return e77.i(this.a, t0eVar.a) && this.b == t0eVar.b && this.c.equals(t0eVar.c) && e77.i(this.d, t0eVar.d) && this.e == t0eVar.e && this.f == t0eVar.f && this.g == t0eVar.g;
        }
        return false;
    }

    public final int hashCode() {
        int iF = fk2.f(this.c, tb2.d(this.a.hashCode() * 31, 31, this.b), 31);
        Integer num = this.d;
        return this.g.hashCode() + tb2.d(tb2.d((iF + (num == null ? 0 : num.hashCode())) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeasonsRailState(seasons=");
        sb.append(this.a);
        sb.append(", seasonsLoading=");
        sb.append(this.b);
        sb.append(", seasonWatchProgress=");
        sb.append(this.c);
        sb.append(", markingSeasonWatched=");
        sb.append(this.d);
        sb.append(", includeSpecials=");
        ee6.t(sb, this.e, ", seasonsAscending=", this.f, ", tipSlot=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
