package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qk4 {
    public final String a;
    public final String b;
    public final Double c;
    public final String d;
    public final Integer e;
    public final String f;
    public final Integer g;
    public final String h;
    public final Integer i;
    public final Integer j;
    public final Double k;
    public final Integer l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final Integer t;
    public final String u;
    public final String v;

    public qk4(String str, String str2, Double d, String str3, Integer num, String str4, Integer num2, String str5, Integer num3, Integer num4, Double d2, Integer num5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Integer num6, String str13, String str14) {
        bjb.z(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = str3;
        this.e = num;
        this.f = str4;
        this.g = num2;
        this.h = str5;
        this.i = num3;
        this.j = num4;
        this.k = d2;
        this.l = num5;
        this.m = str6;
        this.n = str7;
        this.o = str8;
        this.p = str9;
        this.q = str10;
        this.r = str11;
        this.s = str12;
        this.t = num6;
        this.u = str13;
        this.v = str14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk4)) {
            return false;
        }
        qk4 qk4Var = (qk4) obj;
        return e77.i(this.a, qk4Var.a) && e77.i(this.b, qk4Var.b) && e77.i(this.c, qk4Var.c) && e77.i(this.d, qk4Var.d) && e77.i(this.e, qk4Var.e) && e77.i(this.f, qk4Var.f) && e77.i(this.g, qk4Var.g) && e77.i(this.h, qk4Var.h) && e77.i(this.i, qk4Var.i) && e77.i(this.j, qk4Var.j) && e77.i(this.k, qk4Var.k) && e77.i(this.l, qk4Var.l) && e77.i(this.m, qk4Var.m) && e77.i(this.n, qk4Var.n) && e77.i(this.o, qk4Var.o) && e77.i(this.p, qk4Var.p) && e77.i(this.q, qk4Var.q) && e77.i(this.r, qk4Var.r) && e77.i(this.s, qk4Var.s) && e77.i(this.t, qk4Var.t) && e77.i(this.u, qk4Var.u) && e77.i(this.v, qk4Var.v);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Double d = this.c;
        int iE2 = bjb.e((iE + (d == null ? 0 : d.hashCode())) * 31, 31, this.d);
        Integer num = this.e;
        int iHashCode = (iE2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.j;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d2 = this.k;
        int iHashCode7 = (iHashCode6 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num5 = this.l;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str3 = this.m;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.n;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.o;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.p;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.q;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.r;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.s;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num6 = this.t;
        int iHashCode16 = (iHashCode15 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str10 = this.u;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.v;
        return iHashCode17 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("DroppedShowRow(backendId=", this.a, ", hiddenAt=", this.b, ", hiddenRating=");
        sbT.append(this.c);
        sbT.append(", hiddenSection=");
        sbT.append(this.d);
        sbT.append(", tmdbId=");
        fk2.v(this.e, ", title=", this.f, ", year=", sbT);
        fk2.v(this.g, ", imdbId=", this.h, ", userRating=", sbT);
        fk2.y(sbT, this.i, ", runtime=", this.j, ", rating=");
        sbT.append(this.k);
        sbT.append(", airedEpisodes=");
        sbT.append(this.l);
        sbT.append(", cachedTitle=");
        tb2.A(sbT, this.m, ", posterUrl=", this.n, ", fanartUrl=");
        tb2.A(sbT, this.o, ", posterColors=", this.p, ", overview=");
        tb2.A(sbT, this.q, ", certification=", this.r, ", genres=");
        b3.v(this.t, this.s, ", cachedRuntime=", ", network=", sbT);
        return cg5.r(sbT, this.u, ", englishTitle=", this.v, ")");
    }
}
