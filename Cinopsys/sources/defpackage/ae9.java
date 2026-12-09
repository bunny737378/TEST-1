package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ae9 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final Integer g;
    public final Double h;
    public final Integer i;
    public final String j;
    public final Integer k;
    public final String l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final String p;
    public final List q;

    public ae9(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Double d, Integer num3, String str6, Integer num4, String str7, boolean z, boolean z2, boolean z3, String str8, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = num;
        this.g = num2;
        this.h = d;
        this.i = num3;
        this.j = str6;
        this.k = num4;
        this.l = str7;
        this.m = z;
        this.n = z2;
        this.o = z3;
        this.p = str8;
        this.q = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ae9)) {
            return false;
        }
        ae9 ae9Var = (ae9) obj;
        return e77.i(this.a, ae9Var.a) && e77.i(this.b, ae9Var.b) && e77.i(this.c, ae9Var.c) && e77.i(this.d, ae9Var.d) && e77.i(this.e, ae9Var.e) && e77.i(this.f, ae9Var.f) && e77.i(this.g, ae9Var.g) && e77.i(this.h, ae9Var.h) && e77.i(this.i, ae9Var.i) && e77.i(this.j, ae9Var.j) && e77.i(this.k, ae9Var.k) && e77.i(this.l, ae9Var.l) && this.m == ae9Var.m && this.n == ae9Var.n && this.o == ae9Var.o && e77.i(this.p, ae9Var.p) && e77.i(this.q, ae9Var.q);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.h;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.l;
        int iD = tb2.d(tb2.d(tb2.d((iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.m), 31, this.n), 31, this.o);
        String str6 = this.p;
        return this.q.hashCode() + ((iD + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MediaGridItem(id=", this.a, ", title=", this.b, ", posterUrl=");
        tb2.A(sbT, this.c, ", fanartUrl=", this.d, ", subtitle=");
        b3.v(this.f, this.e, ", year=", ", runtime=", sbT);
        fk2.x(sbT, this.g, ", rating=", this.h, ", tmdbId=");
        fk2.v(this.i, ", imdbId=", this.j, ", airedEpisodes=", sbT);
        fk2.v(this.k, ", overview=", this.l, ", isShow=", sbT);
        ee6.t(sbT, this.m, ", isAnime=", this.n, ", isAnimeFilm=");
        bjb.A(", releaseDate=", this.p, ", genres=", sbT, this.o);
        return ee6.i(")", sbT, this.q);
    }
}
