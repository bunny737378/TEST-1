package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k1f {
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final oba h;
    public final String i;
    public final Double j;
    public final Integer k;
    public final String l;
    public final List m;
    public final Integer n;
    public final String o;
    public final jsh p;
    public final boolean q;

    public k1f(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, oba obaVar, String str6, Double d, Integer num3, String str7, List list, Integer num4, String str8, jsh jshVar, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = obaVar;
        this.i = str6;
        this.j = d;
        this.k = num3;
        this.l = str7;
        this.m = list;
        this.n = num4;
        this.o = str8;
        this.p = jshVar;
        this.q = z;
    }

    public static k1f a(k1f k1fVar, String str, String str2, String str3, oba obaVar, Integer num, String str4, String str5, boolean z, int i) {
        String str6 = k1fVar.a;
        Integer num2 = k1fVar.b;
        String str7 = (i & 4) != 0 ? k1fVar.c : str;
        Integer num3 = k1fVar.d;
        k1fVar.getClass();
        String str8 = (i & 32) != 0 ? k1fVar.e : str2;
        String str9 = k1fVar.f;
        String str10 = (i & 128) != 0 ? k1fVar.g : str3;
        oba obaVar2 = (i & 256) != 0 ? k1fVar.h : obaVar;
        String str11 = k1fVar.i;
        String str12 = str7;
        String str13 = str8;
        String str14 = str10;
        oba obaVar3 = obaVar2;
        Double d = k1fVar.j;
        Integer num4 = (i & 2048) != 0 ? k1fVar.k : num;
        String str15 = (i & 4096) != 0 ? k1fVar.l : str4;
        List list = k1fVar.m;
        Integer num5 = num4;
        String str16 = str15;
        Integer num6 = k1fVar.n;
        String str17 = (i & 32768) != 0 ? k1fVar.o : str5;
        jsh jshVar = k1fVar.p;
        boolean z2 = (i & 131072) != 0 ? k1fVar.q : z;
        k1fVar.getClass();
        k1fVar.getClass();
        str6.getClass();
        str12.getClass();
        return new k1f(str6, num2, str12, num3, str13, str9, str14, obaVar3, str11, d, num5, str16, list, num6, str17, jshVar, z2);
    }

    public final String b() {
        return this.a;
    }

    public final oba c() {
        return this.h;
    }

    public final Integer d() {
        return this.k;
    }

    public final String e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1f)) {
            return false;
        }
        k1f k1fVar = (k1f) obj;
        return e77.i(this.a, k1fVar.a) && e77.i(this.b, k1fVar.b) && e77.i(this.c, k1fVar.c) && e77.i(this.d, k1fVar.d) && e77.i(this.e, k1fVar.e) && e77.i(this.f, k1fVar.f) && e77.i(this.g, k1fVar.g) && e77.i(this.h, k1fVar.h) && e77.i(this.i, k1fVar.i) && e77.i(this.j, k1fVar.j) && e77.i(this.k, k1fVar.k) && e77.i(this.l, k1fVar.l) && this.m.equals(k1fVar.m) && e77.i(this.n, k1fVar.n) && e77.i(this.o, k1fVar.o) && this.p == k1fVar.p && this.q == k1fVar.q;
    }

    public final boolean f() {
        return this.q;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        Integer num2 = this.d;
        int iHashCode2 = (iE + (num2 == null ? 0 : num2.hashCode())) * 961;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        oba obaVar = this.h;
        int iHashCode6 = (iHashCode5 + (obaVar == null ? 0 : obaVar.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.j;
        int iHashCode8 = (iHashCode7 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.k;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.l;
        int iF = bjb.f((iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.m);
        Integer num4 = this.n;
        int iHashCode10 = (iF + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str6 = this.o;
        return ((Boolean.hashCode(this.q) + ((this.p.hashCode() + ((iHashCode10 + (str6 != null ? str6.hashCode() : 0)) * 31)) * 31)) * 31) + 1237;
    }

    public final String toString() {
        StringBuilder sbO = b3.o("ShowUpcomingItem(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", imdbId=null, posterUrl=", sbO);
        tb2.A(sbO, this.e, ", fanartUrl=", this.f, ", overview=");
        sbO.append(this.g);
        sbO.append(", nextEpisode=");
        sbO.append(this.h);
        sbO.append(", airDate=");
        fk2.z(sbO, this.i, ", rating=", this.j, ", runtime=");
        fk2.v(this.k, ", certification=", this.l, ", genres=", sbO);
        sbO.append(this.m);
        sbO.append(", airedEpisodes=");
        sbO.append(this.n);
        sbO.append(", network=");
        sbO.append(this.o);
        sbO.append(", trackingStatus=");
        sbO.append(this.p);
        sbO.append(", isExtendedInfoLoaded=");
        return lra.r(sbO, this.q, ", isAnime=false)");
    }
}
