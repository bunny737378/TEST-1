package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wp9 {
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final Integer f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final boolean j;
    public final boolean k;
    public final Double l;
    public final boolean m;

    public wp9(String str, Integer num, String str2, Integer num2, String str3, Integer num3, boolean z, boolean z2, String str4, boolean z3, boolean z4, Double d, boolean z5) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = num3;
        this.g = z;
        this.h = z2;
        this.i = str4;
        this.j = z3;
        this.k = z4;
        this.l = d;
        this.m = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wp9)) {
            return false;
        }
        wp9 wp9Var = (wp9) obj;
        return e77.i(this.a, wp9Var.a) && e77.i(this.b, wp9Var.b) && e77.i(this.c, wp9Var.c) && e77.i(this.d, wp9Var.d) && e77.i(this.e, wp9Var.e) && e77.i(this.f, wp9Var.f) && this.g == wp9Var.g && this.h == wp9Var.h && e77.i(this.i, wp9Var.i) && this.j == wp9Var.j && this.k == wp9Var.k && e77.i(this.l, wp9Var.l) && this.m == wp9Var.m;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.d;
        int iE = bjb.e((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.e);
        Integer num3 = this.f;
        int iD = tb2.d(tb2.d((iE + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.g), 31, this.h);
        String str2 = this.i;
        int iD2 = tb2.d(tb2.d((iD + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.j), 31, this.k);
        Double d = this.l;
        return Boolean.hashCode(this.m) + ((iD2 + (d != null ? d.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MirrorTitleRow(backendId=", this.a, ", tmdbId=", this.b, ", imdbId=");
        b3.v(this.d, this.c, ", tvdbId=", ", title=", sbO);
        b3.v(this.f, this.e, ", year=", ", isAnime=", sbO);
        ee6.t(sbO, this.g, ", watched=", this.h, ", watchedMinute=");
        bvc.x(this.i, ", inWatchlist=", ", watchlistConfirmed=", sbO, this.j);
        sbO.append(this.k);
        sbO.append(", rating=");
        sbO.append(this.l);
        sbO.append(", ratingConfirmed=");
        return lra.r(sbO, this.m, ")");
    }
}
