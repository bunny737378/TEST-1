package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m0f implements u4c {
    public final String A;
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
    public final String l;
    public final String m;
    public final Double n;
    public final Integer o;
    public final Integer p;
    public final int q;
    public final String r;
    public final List s;
    public final Integer t;
    public final ArrayList u;
    public final boolean v;
    public final String w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    public /* synthetic */ m0f(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Double d, Integer num3, Integer num4, int i, String str12, List list, Integer num5, ArrayList arrayList, boolean z, String str13, boolean z2, boolean z3, int i2) {
        this(str, num, str2, num2, (i2 & 16) != 0 ? null : str3, str4, (i2 & 64) != 0 ? null : str5, str6, str7, str8, str9, (i2 & 2048) != 0 ? null : str10, (i2 & 4096) != 0 ? null : str11, d, num3, num4, (65536 & i2) != 0 ? 0 : i, str12, list, num5, arrayList, z, (4194304 & i2) != 0 ? null : str13, (8388608 & i2) != 0 ? false : z2, (i2 & 16777216) != 0 ? false : z3, false, null);
    }

    public static m0f f(m0f m0fVar, String str, String str2, String str3, String str4, Integer num, String str5, ArrayList arrayList, boolean z, int i) {
        String str6 = m0fVar.a;
        Integer num2 = m0fVar.b;
        String str7 = (i & 4) != 0 ? m0fVar.c : str;
        Integer num3 = m0fVar.d;
        String str8 = str7;
        String str9 = m0fVar.e;
        String str10 = (i & 32) != 0 ? m0fVar.f : str2;
        String str11 = m0fVar.g;
        String str12 = (i & 128) != 0 ? m0fVar.h : str3;
        String str13 = (i & 256) != 0 ? m0fVar.i : str4;
        String str14 = m0fVar.j;
        String str15 = str10;
        String str16 = str12;
        String str17 = str13;
        String str18 = m0fVar.k;
        String str19 = m0fVar.l;
        String str20 = m0fVar.m;
        Double d = m0fVar.n;
        Integer num4 = m0fVar.o;
        Integer num5 = (i & 32768) != 0 ? m0fVar.p : num;
        int i2 = m0fVar.q;
        String str21 = (i & 131072) != 0 ? m0fVar.r : str5;
        List list = m0fVar.s;
        Integer num6 = m0fVar.t;
        ArrayList arrayList2 = (i & 1048576) != 0 ? m0fVar.u : arrayList;
        String str22 = m0fVar.w;
        boolean z2 = m0fVar.x;
        boolean z3 = m0fVar.y;
        boolean z4 = m0fVar.z;
        String str23 = m0fVar.A;
        m0fVar.getClass();
        str6.getClass();
        str8.getClass();
        list.getClass();
        return new m0f(str6, num2, str8, num3, str9, str15, str11, str16, str17, str14, str18, str19, str20, d, num4, num5, i2, str21, list, num6, arrayList2, z, str22, z2, z3, z4, str23);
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
        return this.n;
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
        if (!(obj instanceof m0f)) {
            return false;
        }
        m0f m0fVar = (m0f) obj;
        return e77.i(this.a, m0fVar.a) && e77.i(this.b, m0fVar.b) && e77.i(this.c, m0fVar.c) && e77.i(this.d, m0fVar.d) && e77.i(this.e, m0fVar.e) && e77.i(this.f, m0fVar.f) && e77.i(this.g, m0fVar.g) && e77.i(this.h, m0fVar.h) && e77.i(this.i, m0fVar.i) && e77.i(this.j, m0fVar.j) && e77.i(this.k, m0fVar.k) && e77.i(this.l, m0fVar.l) && e77.i(this.m, m0fVar.m) && e77.i(this.n, m0fVar.n) && e77.i(this.o, m0fVar.o) && e77.i(this.p, m0fVar.p) && this.q == m0fVar.q && e77.i(this.r, m0fVar.r) && e77.i(this.s, m0fVar.s) && e77.i(this.t, m0fVar.t) && e77.i(this.u, m0fVar.u) && this.v == m0fVar.v && e77.i(this.w, m0fVar.w) && this.x == m0fVar.x && this.y == m0fVar.y && this.z == m0fVar.z && e77.i(this.A, m0fVar.A);
    }

    public final Integer g() {
        return this.p;
    }

    @Override // defpackage.u4c
    public final String getTitle() {
        return this.c;
    }

    public final boolean h() {
        return this.v;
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
        String str8 = this.l;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.m;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Double d = this.n;
        int iHashCode12 = (iHashCode11 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.o;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.p;
        int iB = bjb.b(this.q, (iHashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31, 31);
        String str10 = this.r;
        int iF = bjb.f((iB + (str10 == null ? 0 : str10.hashCode())) * 31, 31, this.s);
        Integer num5 = this.t;
        int iHashCode14 = (iF + (num5 == null ? 0 : num5.hashCode())) * 31;
        ArrayList arrayList = this.u;
        int iD = tb2.d((iHashCode14 + (arrayList == null ? 0 : arrayList.hashCode())) * 31, 31, this.v);
        String str11 = this.w;
        int iD2 = tb2.d(tb2.d(tb2.d((iD + (str11 == null ? 0 : str11.hashCode())) * 31, 31, this.x), 31, this.y), 31, this.z);
        String str12 = this.A;
        return iD2 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("ShowProgressItem(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", imdbId=", sbO);
        tb2.A(sbO, this.e, ", posterUrl=", this.f, ", fanartUrl=");
        tb2.A(sbO, this.g, ", overview=", this.h, ", network=");
        tb2.A(sbO, this.i, ", firstAired=", this.j, ", lastWatchedAt=");
        tb2.A(sbO, this.k, ", watchlistedAt=", this.l, ", latestAiredAt=");
        fk2.z(sbO, this.m, ", rating=", this.n, ", userRating=");
        fk2.y(sbO, this.o, ", runtime=", this.p, ", plays=");
        fk2.u(this.q, ", certification=", this.r, ", genres=", sbO);
        sbO.append(this.s);
        sbO.append(", airedEpisodes=");
        sbO.append(this.t);
        sbO.append(", posterColors=");
        sbO.append(this.u);
        sbO.append(", isExtendedInfoLoaded=");
        sbO.append(this.v);
        sbO.append(", englishTitle=");
        bvc.x(this.w, ", isAnime=", ", isAnimeFilm=", sbO, this.x);
        ee6.t(sbO, this.y, ", isCaughtUp=", this.z, ", status=");
        return tb2.q(sbO, this.A, ")");
    }

    public m0f(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Double d, Integer num3, Integer num4, int i, String str12, List list, Integer num5, ArrayList arrayList, boolean z, String str13, boolean z2, boolean z3, boolean z4, String str14) {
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
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = str10;
        this.m = str11;
        this.n = d;
        this.o = num3;
        this.p = num4;
        this.q = i;
        this.r = str12;
        this.s = list;
        this.t = num5;
        this.u = arrayList;
        this.v = z;
        this.w = str13;
        this.x = z2;
        this.y = z3;
        this.z = z4;
        this.A = str14;
    }
}
