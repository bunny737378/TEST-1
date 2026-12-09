package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v35 {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final int f;
    public final Integer g;
    public final String h;
    public final String i;
    public final int j;
    public final Long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final Integer o;
    public final Double p;

    public v35(String str, String str2, String str3, Integer num, Integer num2, int i, Integer num3, String str4, String str5, int i2, Long l, boolean z, boolean z2, boolean z3, Integer num4, Double d) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = num2;
        this.f = i;
        this.g = num3;
        this.h = str4;
        this.i = str5;
        this.j = i2;
        this.k = l;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = num4;
        this.p = d;
    }

    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v35)) {
            return false;
        }
        v35 v35Var = (v35) obj;
        return e77.i(this.a, v35Var.a) && e77.i(this.b, v35Var.b) && e77.i(this.c, v35Var.c) && e77.i(this.d, v35Var.d) && e77.i(this.e, v35Var.e) && this.f == v35Var.f && e77.i(this.g, v35Var.g) && e77.i(this.h, v35Var.h) && e77.i(this.i, v35Var.i) && this.j == v35Var.j && e77.i(this.k, v35Var.k) && this.l == v35Var.l && this.m == v35Var.m && this.n == v35Var.n && e77.i(this.o, v35Var.o) && e77.i(this.p, v35Var.p);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iB = bjb.b(this.f, (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31, 31);
        Integer num3 = this.g;
        int iE2 = bjb.e((iB + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.h);
        String str = this.i;
        int iB2 = bjb.b(this.j, (iE2 + (str == null ? 0 : str.hashCode())) * 31, 31);
        Long l = this.k;
        int iD = tb2.d(tb2.d(tb2.d((iB2 + (l == null ? 0 : l.hashCode())) * 31, 31, this.l), 31, this.m), 31, this.n);
        Integer num4 = this.o;
        int iHashCode2 = (iD + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d = this.p;
        return iHashCode2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("FavouriteChildRow(backendId=", this.a, ", showBackendId=", this.b, ", showTitle=");
        b3.v(this.d, this.c, ", showYear=", ", showTmdbId=", sbT);
        sbT.append(this.e);
        sbT.append(", seasonNumber=");
        sbT.append(this.f);
        sbT.append(", episodeNumber=");
        fk2.v(this.g, ", listedAt=", this.h, ", notes=", sbT);
        cg5.w(this.j, this.i, ", rank=", ", listItemId=", sbT);
        sbT.append(this.k);
        sbT.append(", isWatched=");
        sbT.append(this.l);
        sbT.append(", isWatching=");
        ee6.t(sbT, this.m, ", inWatchlist=", this.n, ", userRating=");
        sbT.append(this.o);
        sbT.append(", userRatingPrecise=");
        sbT.append(this.p);
        sbT.append(")");
        return sbT.toString();
    }
}
