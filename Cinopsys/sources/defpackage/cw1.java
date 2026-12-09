package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cw1 {
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final Double k;
    public final Integer l;
    public final Integer m;
    public final String n;
    public final List o;
    public final List p;

    public /* synthetic */ cw1(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, String str7, String str8, Double d, Integer num3, String str9, List list, List list2, int i) {
        this(str, num, str2, num2, (i & 16) != 0 ? null : str3, str4, str5, str6, str7, str8, (i & 1024) != 0 ? null : d, (Integer) null, (i & 4096) != 0 ? null : num3, (i & 8192) != 0 ? null : str9, (i & 16384) != 0 ? mp4.q : list, (i & 32768) != 0 ? null : list2);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw1)) {
            return false;
        }
        cw1 cw1Var = (cw1) obj;
        return e77.i(this.a, cw1Var.a) && e77.i(this.b, cw1Var.b) && e77.i(this.c, cw1Var.c) && e77.i(this.d, cw1Var.d) && e77.i(this.e, cw1Var.e) && e77.i(this.f, cw1Var.f) && e77.i(this.g, cw1Var.g) && e77.i(this.h, cw1Var.h) && e77.i(this.i, cw1Var.i) && e77.i(this.j, cw1Var.j) && e77.i(this.k, cw1Var.k) && e77.i(this.l, cw1Var.l) && e77.i(this.m, cw1Var.m) && e77.i(this.n, cw1Var.n) && e77.i(this.o, cw1Var.o) && e77.i(this.p, cw1Var.p);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        Integer num2 = this.d;
        int iHashCode2 = (iE + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iE2 = bjb.e(bjb.e((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.i), 31, this.j);
        Double d = this.k;
        int iHashCode6 = (iE2 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.l;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.m;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.n;
        int iF = bjb.f((iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.o);
        List list = this.p;
        return iF + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("CalendarMovieItem(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", imdbId=", sbO);
        tb2.A(sbO, this.e, ", posterUrl=", this.f, ", fanartUrl=");
        tb2.A(sbO, this.g, ", overview=", this.h, ", releaseDate=");
        tb2.A(sbO, this.i, ", formattedReleaseDate=", this.j, ", rating=");
        sbO.append(this.k);
        sbO.append(", userRating=");
        sbO.append(this.l);
        sbO.append(", runtime=");
        fk2.v(this.m, ", certification=", this.n, ", genres=", sbO);
        sbO.append(this.o);
        sbO.append(", posterColors=");
        sbO.append(this.p);
        sbO.append(")");
        return sbO.toString();
    }

    public cw1(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, String str7, String str8, Double d, Integer num3, Integer num4, String str9, List list, List list2) {
        str.getClass();
        str2.getClass();
        str7.getClass();
        str8.getClass();
        list.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = d;
        this.l = num3;
        this.m = num4;
        this.n = str9;
        this.o = list;
        this.p = list2;
    }
}
