package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l1f implements j7j {
    public final int A;
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final oba i;
    public final int j;
    public final int k;
    public final Double l;
    public final Integer m;
    public final Integer n;
    public final int o;
    public final String p;
    public final List q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final ArrayList v;
    public final boolean w;
    public final String x;
    public final boolean y;
    public final boolean z;

    public l1f(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, oba obaVar, int i, int i2, Double d, Integer num3, Integer num4, int i3, String str7, List list, String str8, String str9, String str10, String str11, ArrayList arrayList, boolean z, String str12, boolean z2, boolean z3, int i4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = obaVar;
        this.j = i;
        this.k = i2;
        this.l = d;
        this.m = num3;
        this.n = num4;
        this.o = i3;
        this.p = str7;
        this.q = list;
        this.r = str8;
        this.s = str9;
        this.t = str10;
        this.u = str11;
        this.v = arrayList;
        this.w = z;
        this.x = str12;
        this.y = z2;
        this.z = z3;
        this.A = i4;
    }

    public static l1f j(l1f l1fVar, String str, String str2, String str3, oba obaVar, Integer num, String str4, String str5, ArrayList arrayList, boolean z, int i) {
        String str6 = l1fVar.a;
        Integer num2 = l1fVar.b;
        String str7 = (i & 4) != 0 ? l1fVar.c : str;
        Integer num3 = l1fVar.d;
        String str8 = str7;
        String str9 = l1fVar.e;
        String str10 = (i & 32) != 0 ? l1fVar.f : str2;
        String str11 = l1fVar.g;
        String str12 = (i & 128) != 0 ? l1fVar.h : str3;
        oba obaVar2 = (i & 256) != 0 ? l1fVar.i : obaVar;
        int i2 = l1fVar.j;
        String str13 = str10;
        String str14 = str12;
        oba obaVar3 = obaVar2;
        int i3 = l1fVar.k;
        Double d = l1fVar.l;
        Integer num4 = l1fVar.m;
        Integer num5 = (i & 8192) != 0 ? l1fVar.n : num;
        int i4 = l1fVar.o;
        String str15 = (i & 32768) != 0 ? l1fVar.p : str4;
        List list = l1fVar.q;
        String str16 = (i & 131072) != 0 ? l1fVar.r : str5;
        String str17 = l1fVar.s;
        String str18 = l1fVar.t;
        String str19 = l1fVar.u;
        ArrayList arrayList2 = (i & 2097152) != 0 ? l1fVar.v : arrayList;
        boolean z2 = (i & 4194304) != 0 ? l1fVar.w : z;
        String str20 = l1fVar.x;
        boolean z3 = l1fVar.y;
        boolean z4 = l1fVar.z;
        int i5 = l1fVar.A;
        l1fVar.getClass();
        str6.getClass();
        str8.getClass();
        return new l1f(str6, num2, str8, num3, str9, str13, str11, str14, obaVar3, i2, i3, d, num4, num5, i4, str15, list, str16, str17, str18, str19, arrayList2, z2, str20, z3, z4, i5);
    }

    @Override // defpackage.j7j
    public final int a() {
        return p();
    }

    @Override // defpackage.j7j
    public final String b() {
        return this.u;
    }

    @Override // defpackage.j7j
    public final String c() {
        return this.c;
    }

    @Override // defpackage.j7j
    public final Double d() {
        return this.l;
    }

    @Override // defpackage.j7j
    public final String e() {
        return this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1f)) {
            return false;
        }
        l1f l1fVar = (l1f) obj;
        return e77.i(this.a, l1fVar.a) && e77.i(this.b, l1fVar.b) && e77.i(this.c, l1fVar.c) && e77.i(this.d, l1fVar.d) && e77.i(this.e, l1fVar.e) && e77.i(this.f, l1fVar.f) && e77.i(this.g, l1fVar.g) && e77.i(this.h, l1fVar.h) && e77.i(this.i, l1fVar.i) && this.j == l1fVar.j && this.k == l1fVar.k && e77.i(this.l, l1fVar.l) && e77.i(this.m, l1fVar.m) && e77.i(this.n, l1fVar.n) && this.o == l1fVar.o && e77.i(this.p, l1fVar.p) && this.q.equals(l1fVar.q) && e77.i(this.r, l1fVar.r) && e77.i(this.s, l1fVar.s) && e77.i(this.t, l1fVar.t) && e77.i(this.u, l1fVar.u) && e77.i(this.v, l1fVar.v) && this.w == l1fVar.w && e77.i(this.x, l1fVar.x) && this.y == l1fVar.y && this.z == l1fVar.z && this.A == l1fVar.A;
    }

    @Override // defpackage.j7j
    public final int f() {
        return this.o;
    }

    @Override // defpackage.j7j
    public final Integer g() {
        return this.m;
    }

    @Override // defpackage.j7j
    public final String h() {
        oba obaVar = this.i;
        if (obaVar != null) {
            return obaVar.d;
        }
        return null;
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
        oba obaVar = this.i;
        int iB = bjb.b(this.k, bjb.b(this.j, (iHashCode6 + (obaVar == null ? 0 : obaVar.hashCode())) * 31, 31), 31);
        Double d = this.l;
        int iHashCode7 = (iB + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.m;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.n;
        int iB2 = bjb.b(this.o, (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31, 31);
        String str5 = this.p;
        int iF = bjb.f((iB2 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.q);
        String str6 = this.r;
        int iHashCode9 = (iF + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.s;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.t;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.u;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ArrayList arrayList = this.v;
        int iD = tb2.d((iHashCode12 + (arrayList == null ? 0 : arrayList.hashCode())) * 31, 31, this.w);
        String str10 = this.x;
        return Integer.hashCode(this.A) + tb2.d(tb2.d((iD + (str10 != null ? str10.hashCode() : 0)) * 31, 31, this.y), 31, this.z);
    }

    @Override // defpackage.j7j
    public final String i() {
        return this.s;
    }

    public final String k() {
        return this.a;
    }

    public final String l() {
        return this.x;
    }

    public final String m() {
        return this.e;
    }

    public final oba n() {
        return this.i;
    }

    public final String o() {
        return this.f;
    }

    public final int p() {
        int i = this.k - this.j;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final Integer q() {
        return this.n;
    }

    public final String r() {
        return this.c;
    }

    public final Integer s() {
        return this.b;
    }

    public final Integer t() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sbO = b3.o("ShowWatchingItem(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", imdbId=", sbO);
        tb2.A(sbO, this.e, ", posterUrl=", this.f, ", fanartUrl=");
        tb2.A(sbO, this.g, ", overview=", this.h, ", nextEpisode=");
        sbO.append(this.i);
        sbO.append(", completedEpisodes=");
        sbO.append(this.j);
        sbO.append(", totalEpisodes=");
        sbO.append(this.k);
        sbO.append(", rating=");
        sbO.append(this.l);
        sbO.append(", userRating=");
        fk2.y(sbO, this.m, ", runtime=", this.n, ", plays=");
        fk2.u(this.o, ", certification=", this.p, ", genres=", sbO);
        sbO.append(this.q);
        sbO.append(", network=");
        sbO.append(this.r);
        sbO.append(", lastWatchedAt=");
        tb2.A(sbO, this.s, ", firstAired=", this.t, ", latestAiredAt=");
        sbO.append(this.u);
        sbO.append(", posterColors=");
        sbO.append(this.v);
        sbO.append(", isExtendedInfoLoaded=");
        bjb.A(", englishTitle=", this.x, ", isAnime=", sbO, this.w);
        ee6.t(sbO, this.y, ", isAnimeFilm=", this.z, ", unairedEpisodes=");
        return bjb.r(sbO, this.A, ")");
    }

    public final boolean u() {
        return this.w;
    }

    public final boolean v() {
        int i = this.j;
        int i2 = this.k;
        return i >= i2 && i2 > 0;
    }
}
