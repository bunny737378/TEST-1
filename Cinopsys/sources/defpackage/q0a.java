package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class q0a implements u4c {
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
    public final String k;
    public final Double l;
    public final Integer m;
    public final Integer n;
    public final int o;
    public final String p;
    public final List q;
    public final List r;
    public final boolean s;

    public q0a(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Double d, Integer num3, Integer num4, int i, String str10, List list, List list2, boolean z) {
        str.getClass();
        str2.getClass();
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
        this.k = str9;
        this.l = d;
        this.m = num3;
        this.n = num4;
        this.o = i;
        this.p = str10;
        this.q = list;
        this.r = list2;
        this.s = z;
    }

    public static q0a f(q0a q0aVar, String str, String str2, String str3, String str4, Integer num, String str5, ArrayList arrayList, boolean z, int i) {
        String str6 = q0aVar.a;
        Integer num2 = q0aVar.b;
        String str7 = (i & 4) != 0 ? q0aVar.c : str;
        Integer num3 = q0aVar.d;
        String str8 = str7;
        String str9 = q0aVar.e;
        String str10 = (i & 32) != 0 ? q0aVar.f : str2;
        String str11 = q0aVar.g;
        String str12 = (i & 128) != 0 ? q0aVar.h : str3;
        String str13 = (i & 256) != 0 ? q0aVar.i : str4;
        String str14 = q0aVar.j;
        String str15 = str10;
        String str16 = str12;
        String str17 = str13;
        String str18 = q0aVar.k;
        Double d = q0aVar.l;
        Integer num4 = q0aVar.m;
        Integer num5 = (i & 8192) != 0 ? q0aVar.n : num;
        int i2 = q0aVar.o;
        String str19 = (i & 32768) != 0 ? q0aVar.p : str5;
        List list = q0aVar.q;
        List list2 = (i & 131072) != 0 ? q0aVar.r : arrayList;
        q0aVar.getClass();
        str6.getClass();
        str8.getClass();
        list.getClass();
        return new q0a(str6, num2, str8, num3, str9, str15, str11, str16, str17, str14, str18, d, num4, num5, i2, str19, list, list2, z);
    }

    @Override // defpackage.u4c
    public final String a() {
        return this.f;
    }

    @Override // defpackage.u4c
    public final String b() {
        return this.h;
    }

    @Override // defpackage.u4c
    public final Double c() {
        return this.l;
    }

    @Override // defpackage.u4c
    public final Integer d() {
        return this.b;
    }

    @Override // defpackage.u4c
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0a)) {
            return false;
        }
        q0a q0aVar = (q0a) obj;
        return e77.i(this.a, q0aVar.a) && e77.i(this.b, q0aVar.b) && e77.i(this.c, q0aVar.c) && e77.i(this.d, q0aVar.d) && e77.i(this.e, q0aVar.e) && e77.i(this.f, q0aVar.f) && e77.i(this.g, q0aVar.g) && e77.i(this.h, q0aVar.h) && e77.i(this.i, q0aVar.i) && e77.i(this.j, q0aVar.j) && e77.i(this.k, q0aVar.k) && e77.i(this.l, q0aVar.l) && e77.i(this.m, q0aVar.m) && e77.i(this.n, q0aVar.n) && this.o == q0aVar.o && e77.i(this.p, q0aVar.p) && e77.i(this.q, q0aVar.q) && e77.i(this.r, q0aVar.r) && this.s == q0aVar.s;
    }

    public final Integer g() {
        return this.n;
    }

    @Override // defpackage.u4c
    public final String getTitle() {
        return this.c;
    }

    public final boolean h() {
        return this.s;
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
        String str5 = this.i;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d = this.l;
        int iHashCode10 = (iHashCode9 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.m;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.n;
        int iB = bjb.b(this.o, (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31, 31);
        String str8 = this.p;
        int iF = bjb.f((iB + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.q);
        List list = this.r;
        return Boolean.hashCode(this.s) + ((iF + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MovieProgressItem(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", imdbId=", sbO);
        tb2.A(sbO, this.e, ", posterUrl=", this.f, ", fanartUrl=");
        tb2.A(sbO, this.g, ", overview=", this.h, ", releaseDate=");
        tb2.A(sbO, this.i, ", watchedAt=", this.j, ", watchlistedAt=");
        fk2.z(sbO, this.k, ", rating=", this.l, ", userRating=");
        fk2.y(sbO, this.m, ", runtime=", this.n, ", plays=");
        fk2.u(this.o, ", certification=", this.p, ", genres=", sbO);
        b3.y(sbO, this.q, ", posterColors=", this.r, ", isExtendedInfoLoaded=");
        return lra.r(sbO, this.s, ")");
    }

    public /* synthetic */ q0a(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, Double d, Integer num3, Integer num4, String str6, List list, List list2, boolean z) {
        this(str, num, str2, num2, null, str3, null, str4, str5, null, null, d, num3, num4, 0, str6, list, list2, z);
    }
}
