package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pk4 {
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
    public final Integer n;
    public final String o;
    public final String p;
    public final ArrayList q;
    public final boolean r;

    public pk4(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, Double d, Integer num3, Integer num4, String str7, List list, Integer num5, String str8, String str9, ArrayList arrayList, boolean z) {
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
        this.n = num5;
        this.o = str8;
        this.p = str9;
        this.q = arrayList;
        this.r = z;
    }

    public static pk4 a(pk4 pk4Var, String str, Integer num, String str2, String str3, Double d, Integer num2, String str4, String str5, ArrayList arrayList, boolean z, int i) {
        String str6 = pk4Var.a;
        Integer num3 = pk4Var.b;
        String str7 = (i & 4) != 0 ? pk4Var.c : str;
        Integer num4 = (i & 8) != 0 ? pk4Var.d : num;
        String str8 = pk4Var.e;
        String str9 = (i & 32) != 0 ? pk4Var.f : str2;
        String str10 = pk4Var.g;
        String str11 = (i & 128) != 0 ? pk4Var.h : str3;
        Double d2 = (i & 256) != 0 ? pk4Var.i : d;
        Integer num5 = pk4Var.j;
        Integer num6 = (i & 1024) != 0 ? pk4Var.k : num2;
        String str12 = (i & 2048) != 0 ? pk4Var.l : str4;
        List list = pk4Var.m;
        String str13 = str7;
        Integer num7 = num4;
        String str14 = str9;
        String str15 = str11;
        Double d3 = d2;
        Integer num8 = num6;
        String str16 = str12;
        Integer num9 = pk4Var.n;
        String str17 = (i & 16384) != 0 ? pk4Var.o : str5;
        String str18 = pk4Var.p;
        ArrayList arrayList2 = (i & 65536) != 0 ? pk4Var.q : arrayList;
        boolean z2 = (i & 131072) != 0 ? pk4Var.r : z;
        pk4Var.getClass();
        str6.getClass();
        str13.getClass();
        str18.getClass();
        return new pk4(str6, num3, str13, num7, str8, str14, str10, str15, d3, num5, num8, str16, list, num9, str17, str18, arrayList2, z2);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean d() {
        return this.r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk4)) {
            return false;
        }
        pk4 pk4Var = (pk4) obj;
        return e77.i(this.a, pk4Var.a) && e77.i(this.b, pk4Var.b) && e77.i(this.c, pk4Var.c) && e77.i(this.d, pk4Var.d) && e77.i(this.e, pk4Var.e) && e77.i(this.f, pk4Var.f) && e77.i(this.g, pk4Var.g) && e77.i(this.h, pk4Var.h) && e77.i(this.i, pk4Var.i) && e77.i(this.j, pk4Var.j) && e77.i(this.k, pk4Var.k) && e77.i(this.l, pk4Var.l) && this.m.equals(pk4Var.m) && e77.i(this.n, pk4Var.n) && e77.i(this.o, pk4Var.o) && e77.i(this.p, pk4Var.p) && e77.i(this.q, pk4Var.q) && this.r == pk4Var.r;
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
        Integer num5 = this.n;
        int iHashCode10 = (iF + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str6 = this.o;
        int iE2 = bjb.e((iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.p);
        ArrayList arrayList = this.q;
        return Boolean.hashCode(this.r) + ((iE2 + (arrayList != null ? arrayList.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("DroppedShowItem(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", imdbId=", sbO);
        tb2.A(sbO, this.e, ", posterUrl=", this.f, ", fanartUrl=");
        tb2.A(sbO, this.g, ", overview=", this.h, ", rating=");
        sbO.append(this.i);
        sbO.append(", userRating=");
        sbO.append(this.j);
        sbO.append(", runtime=");
        fk2.v(this.k, ", certification=", this.l, ", genres=", sbO);
        sbO.append(this.m);
        sbO.append(", airedEpisodes=");
        sbO.append(this.n);
        sbO.append(", network=");
        tb2.A(sbO, this.o, ", hiddenAt=", this.p, ", posterColors=");
        sbO.append(this.q);
        sbO.append(", isExtendedInfoLoaded=");
        sbO.append(this.r);
        sbO.append(")");
        return sbO.toString();
    }
}
