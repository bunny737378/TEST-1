package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class jk4 {
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final Double i;
    public final Integer j;
    public final Integer k;
    public final String l;
    public final List m;
    public final String n;
    public final String o;
    public final ArrayList p;
    public final boolean q;

    public jk4(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, Double d, Integer num3, Integer num4, String str7, List list, String str8, String str9, ArrayList arrayList, boolean z) {
        bjb.z(str, str2, str9);
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = d;
        this.j = num3;
        this.k = num4;
        this.l = str7;
        this.m = list;
        this.n = str8;
        this.o = str9;
        this.p = arrayList;
        this.q = z;
    }

    public static jk4 a(jk4 jk4Var, String str, Integer num, String str2, String str3, Double d, Integer num2, String str4, ArrayList arrayList, boolean z, int i) {
        String str5 = jk4Var.a;
        Integer num3 = jk4Var.b;
        String str6 = (i & 4) != 0 ? jk4Var.c : str;
        Integer num4 = (i & 8) != 0 ? jk4Var.d : num;
        String str7 = jk4Var.e;
        String str8 = (i & 32) != 0 ? jk4Var.f : str2;
        String str9 = jk4Var.g;
        String str10 = (i & 128) != 0 ? jk4Var.h : str3;
        Double d2 = (i & 256) != 0 ? jk4Var.i : d;
        Integer num5 = jk4Var.j;
        Integer num6 = (i & 1024) != 0 ? jk4Var.k : num2;
        String str11 = (i & 2048) != 0 ? jk4Var.l : str4;
        List list = jk4Var.m;
        String str12 = str6;
        Integer num7 = num4;
        String str13 = str8;
        String str14 = str10;
        Double d3 = d2;
        Integer num8 = num6;
        String str15 = str11;
        String str16 = jk4Var.n;
        String str17 = jk4Var.o;
        ArrayList arrayList2 = (i & 32768) != 0 ? jk4Var.p : arrayList;
        boolean z2 = (i & 65536) != 0 ? jk4Var.q : z;
        jk4Var.getClass();
        str5.getClass();
        str12.getClass();
        str17.getClass();
        return new jk4(str5, num3, str12, num7, str7, str13, str9, str14, d3, num5, num8, str15, list, str16, str17, arrayList2, z2);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean d() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk4)) {
            return false;
        }
        jk4 jk4Var = (jk4) obj;
        return e77.i(this.a, jk4Var.a) && e77.i(this.b, jk4Var.b) && e77.i(this.c, jk4Var.c) && e77.i(this.d, jk4Var.d) && e77.i(this.e, jk4Var.e) && e77.i(this.f, jk4Var.f) && e77.i(this.g, jk4Var.g) && e77.i(this.h, jk4Var.h) && e77.i(this.i, jk4Var.i) && e77.i(this.j, jk4Var.j) && e77.i(this.k, jk4Var.k) && e77.i(this.l, jk4Var.l) && this.m.equals(jk4Var.m) && e77.i(this.n, jk4Var.n) && e77.i(this.o, jk4Var.o) && e77.i(this.p, jk4Var.p) && this.q == jk4Var.q;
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
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.i;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.j;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.l;
        int iF = bjb.f((iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.m);
        String str6 = this.n;
        int iE2 = bjb.e((iF + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.o);
        ArrayList arrayList = this.p;
        return Boolean.hashCode(this.q) + ((iE2 + (arrayList != null ? arrayList.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("DroppedMovieItem(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", imdbId=", sbO);
        tb2.A(sbO, this.e, ", posterUrl=", this.f, ", fanartUrl=");
        tb2.A(sbO, this.g, ", overview=", this.h, ", rating=");
        sbO.append(this.i);
        sbO.append(", userRating=");
        sbO.append(this.j);
        sbO.append(", runtime=");
        fk2.v(this.k, ", certification=", this.l, ", genres=", sbO);
        sbO.append(this.m);
        sbO.append(", releaseDate=");
        sbO.append(this.n);
        sbO.append(", hiddenAt=");
        sbO.append(this.o);
        sbO.append(", posterColors=");
        sbO.append(this.p);
        sbO.append(", isExtendedInfoLoaded=");
        return lra.r(sbO, this.q, ")");
    }
}
