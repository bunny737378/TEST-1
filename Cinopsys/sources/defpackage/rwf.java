package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rwf {
    public final rxf a;
    public final wwf b;
    public final ywf c;
    public final List d;
    public final Integer e;
    public final Integer f;
    public final Integer g;
    public final Integer h;
    public final Integer i;
    public final Integer j;
    public final Double k;
    public final Double l;
    public final List m;
    public final List n;
    public final List o;
    public final List p;
    public final boolean q;
    public final boolean r;
    public final pb7 s;

    public rwf(rxf rxfVar, wwf wwfVar, ywf ywfVar, List list, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Double d, Double d2, List list2, List list3, List list4, List list5, boolean z, boolean z2, pb7 pb7Var) {
        this.a = rxfVar;
        this.b = wwfVar;
        this.c = ywfVar;
        this.d = list;
        this.e = num;
        this.f = num2;
        this.g = num3;
        this.h = num4;
        this.i = num5;
        this.j = num6;
        this.k = d;
        this.l = d2;
        this.m = list2;
        this.n = list3;
        this.o = list4;
        this.p = list5;
        this.q = z;
        this.r = z2;
        this.s = pb7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rwf)) {
            return false;
        }
        rwf rwfVar = (rwf) obj;
        return this.a == rwfVar.a && this.b == rwfVar.b && this.c == rwfVar.c && this.d.equals(rwfVar.d) && e77.i(this.e, rwfVar.e) && e77.i(this.f, rwfVar.f) && e77.i(this.g, rwfVar.g) && e77.i(this.h, rwfVar.h) && e77.i(this.i, rwfVar.i) && e77.i(this.j, rwfVar.j) && e77.i(this.k, rwfVar.k) && e77.i(this.l, rwfVar.l) && this.m.equals(rwfVar.m) && this.n.equals(rwfVar.n) && this.o.equals(rwfVar.o) && this.p.equals(rwfVar.p) && this.q == rwfVar.q && this.r == rwfVar.r && this.s.equals(rwfVar.s);
    }

    public final int hashCode() {
        int iF = bjb.f((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
        Integer num = this.e;
        int iHashCode = (iF + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.g;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.h;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.i;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.j;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Double d = this.k;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.l;
        return this.s.q.hashCode() + tb2.d(tb2.d(bjb.f(bjb.f(bjb.f(bjb.f((iHashCode7 + (d2 != null ? d2.hashCode() : 0)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmartListFilterState(source=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", privacy=");
        sb.append(this.c);
        sb.append(", genres=");
        sb.append(this.d);
        sb.append(", yearFrom=");
        fk2.y(sb, this.e, ", yearTo=", this.f, ", runtimeFrom=");
        fk2.y(sb, this.g, ", runtimeTo=", this.h, ", traktRatingFrom=");
        fk2.y(sb, this.i, ", traktRatingTo=", this.j, ", imdbRatingFrom=");
        sb.append(this.k);
        sb.append(", imdbRatingTo=");
        sb.append(this.l);
        sb.append(", certifications=");
        b3.y(sb, this.m, ", statuses=", this.n, ", languages=");
        b3.y(sb, this.o, ", countries=", this.p, ", ignoreWatched=");
        ee6.t(sb, this.q, ", ignoreWatchlisted=", this.r, ", extra=");
        sb.append(this.s);
        sb.append(")");
        return sb.toString();
    }
}
