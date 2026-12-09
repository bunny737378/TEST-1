package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d8j {
    public final String a;
    public final String b;
    public final Integer c;
    public final Integer d;
    public final String e;
    public final Integer f;
    public final String g;
    public final Double h;
    public final String i;
    public final boolean j;
    public final String k;
    public final String l;

    public d8j(String str, String str2, Integer num, Integer num2, String str3, Integer num3, String str4, Double d, String str5, boolean z, String str6, String str7) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = num2;
        this.e = str3;
        this.f = num3;
        this.g = str4;
        this.h = d;
        this.i = str5;
        this.j = z;
        this.k = str6;
        this.l = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d8j)) {
            return false;
        }
        d8j d8jVar = (d8j) obj;
        return e77.i(this.a, d8jVar.a) && e77.i(this.b, d8jVar.b) && e77.i(this.c, d8jVar.c) && e77.i(this.d, d8jVar.d) && e77.i(this.e, d8jVar.e) && e77.i(this.f, d8jVar.f) && e77.i(this.g, d8jVar.g) && e77.i(this.h, d8jVar.h) && e77.i(this.i, d8jVar.i) && this.j == d8jVar.j && e77.i(this.k, d8jVar.k) && e77.i(this.l, d8jVar.l);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.h;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.i;
        int iD = tb2.d((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.j);
        String str4 = this.k;
        int iHashCode7 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.l;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("WatchlistTitleRow(backendId=", this.a, ", title=", this.b, ", year=");
        fk2.y(sbT, this.c, ", tmdbId=", this.d, ", imdbId=");
        b3.v(this.f, this.e, ", tvdbId=", ", slug=", sbT);
        fk2.z(sbT, this.g, ", rating=", this.h, ", releaseDate=");
        bvc.x(this.i, ", isAnime=", ", posterUrl=", sbT, this.j);
        return cg5.r(sbT, this.k, ", overview=", this.l, ")");
    }
}
