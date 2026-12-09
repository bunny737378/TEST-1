package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rre {
    public static final qre Companion = new qre();
    public final String A;
    public final boolean B;
    public final String C;
    public final String a;
    public final Integer b;
    public final Integer c;
    public final String d;
    public final Integer e;
    public final String f;
    public final String g;
    public final Integer h;
    public final boolean i;
    public final Integer j;
    public final Double k;
    public final Integer l;
    public final int m;
    public final String n;
    public final String o;
    public final String p;
    public final boolean q;
    public final boolean r;
    public final int s;
    public final String t;
    public final Integer u;
    public final Integer v;
    public final Double w;
    public final Long x;
    public final Long y;
    public final String z;

    public /* synthetic */ rre(int i, String str, Integer num, Integer num2, String str2, Integer num3, String str3, String str4, Integer num4, boolean z, Integer num5, Double d, Integer num6, int i2, String str5, String str6, String str7, boolean z2, boolean z3, int i3, String str8, Integer num7, Integer num8, Double d2, Long l, Long l2, String str9, String str10, boolean z4, String str11) {
        if (64 != (i & 64)) {
            n7b.c0(i, 64, pre.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        this.g = str4;
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num4;
        }
        if ((i & 256) == 0) {
            this.i = false;
        } else {
            this.i = z;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num5;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = d;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = num6;
        }
        if ((i & 4096) == 0) {
            this.m = 0;
        } else {
            this.m = i2;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str5;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str6;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str7;
        }
        if ((65536 & i) == 0) {
            this.q = false;
        } else {
            this.q = z2;
        }
        if ((131072 & i) == 0) {
            this.r = false;
        } else {
            this.r = z3;
        }
        if ((262144 & i) == 0) {
            this.s = 0;
        } else {
            this.s = i3;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = str8;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = num7;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = num8;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = d2;
        }
        if ((8388608 & i) == 0) {
            this.x = null;
        } else {
            this.x = l;
        }
        if ((16777216 & i) == 0) {
            this.y = null;
        } else {
            this.y = l2;
        }
        if ((33554432 & i) == 0) {
            this.z = null;
        } else {
            this.z = str9;
        }
        if ((67108864 & i) == 0) {
            this.A = null;
        } else {
            this.A = str10;
        }
        if ((134217728 & i) == 0) {
            this.B = false;
        } else {
            this.B = z4;
        }
        if ((i & 268435456) == 0) {
            this.C = null;
        } else {
            this.C = str11;
        }
    }

    public final Integer a() {
        return this.l;
    }

    public final int b() {
        return this.s;
    }

    public final String c() {
        return this.p;
    }

    public final String d() {
        String str = this.a;
        if (str == null) {
            str = null;
            Integer num = this.b;
            String strValueOf = num != null ? String.valueOf(num.intValue()) : null;
            if (strValueOf != null) {
                return strValueOf;
            }
            ds.r("ShowBackup has neither backendId nor traktId");
        }
        return str;
    }

    public final Integer e() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rre)) {
            return false;
        }
        rre rreVar = (rre) obj;
        return e77.i(this.a, rreVar.a) && e77.i(this.b, rreVar.b) && e77.i(this.c, rreVar.c) && e77.i(this.d, rreVar.d) && e77.i(this.e, rreVar.e) && e77.i(this.f, rreVar.f) && e77.i(this.g, rreVar.g) && e77.i(this.h, rreVar.h) && this.i == rreVar.i && e77.i(this.j, rreVar.j) && e77.i(this.k, rreVar.k) && e77.i(this.l, rreVar.l) && this.m == rreVar.m && e77.i(this.n, rreVar.n) && e77.i(this.o, rreVar.o) && e77.i(this.p, rreVar.p) && this.q == rreVar.q && this.r == rreVar.r && this.s == rreVar.s && e77.i(this.t, rreVar.t) && e77.i(this.u, rreVar.u) && e77.i(this.v, rreVar.v) && e77.i(this.w, rreVar.w) && e77.i(this.x, rreVar.x) && e77.i(this.y, rreVar.y) && e77.i(this.z, rreVar.z) && e77.i(this.A, rreVar.A) && this.B == rreVar.B && e77.i(this.C, rreVar.C);
    }

    public final Double f() {
        return this.k;
    }

    public final String g() {
        return this.o;
    }

    public final boolean h() {
        return this.i;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.e;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.f;
        int iE = bjb.e((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.g);
        Integer num4 = this.h;
        int iD = tb2.d((iE + (num4 == null ? 0 : num4.hashCode())) * 31, 31, this.i);
        Integer num5 = this.j;
        int iHashCode6 = (iD + (num5 == null ? 0 : num5.hashCode())) * 31;
        Double d = this.k;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num6 = this.l;
        int iB = bjb.b(this.m, (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31, 31);
        String str4 = this.n;
        int iHashCode8 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.o;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.p;
        int iB2 = bjb.b(this.s, tb2.d(tb2.d((iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.q), 31, this.r), 31);
        String str7 = this.t;
        int iHashCode10 = (iB2 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num7 = this.u;
        int iHashCode11 = (iHashCode10 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.v;
        int iHashCode12 = (iHashCode11 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Double d2 = this.w;
        int iHashCode13 = (iHashCode12 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Long l = this.x;
        int iHashCode14 = (iHashCode13 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.y;
        int iHashCode15 = (iHashCode14 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str8 = this.z;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.A;
        int iD2 = tb2.d((iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31, 31, this.B);
        String str10 = this.C;
        return iD2 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("ShowBackup(backendId=", this.a, ", traktId=", this.b, ", tmdbId=");
        fk2.v(this.c, ", imdbId=", this.d, ", tvdbId=", sbO);
        fk2.v(this.e, ", slug=", this.f, ", title=", sbO);
        b3.v(this.h, this.g, ", year=", ", isInWatchlist=", sbO);
        sbO.append(this.i);
        sbO.append(", userRating=");
        sbO.append(this.j);
        sbO.append(", userRatingPrecise=");
        sbO.append(this.k);
        sbO.append(", completedEpisodes=");
        sbO.append(this.l);
        sbO.append(", specialsCompleted=");
        fk2.u(this.m, ", lastWatchedAt=", this.n, ", watchlistedAt=", sbO);
        tb2.A(sbO, this.o, ", ratedAt=", this.p, ", watchlistRemoteConfirmed=");
        ee6.t(sbO, this.q, ", ratingRemoteConfirmed=", this.r, ", plays=");
        fk2.u(this.s, ", firstAired=", this.t, ", airedEpisodes=", sbO);
        fk2.y(sbO, this.u, ", runtime=", this.v, ", rating=");
        sbO.append(this.w);
        sbO.append(", updatedAt=");
        sbO.append(this.x);
        sbO.append(", metadataRefreshedAt=");
        sbO.append(this.y);
        sbO.append(", backendLastUpdatedAt=");
        sbO.append(this.z);
        sbO.append(", traktLastUpdatedAt=");
        bvc.x(this.A, ", isAnime=", ", animeType=", sbO, this.B);
        return tb2.q(sbO, this.C, ")");
    }

    public rre(String str, Integer num, String str2, Integer num2, String str3, String str4, Integer num3, boolean z, Integer num4, Double d, Integer num5, int i, String str5, String str6, String str7, boolean z2, boolean z3, int i2, String str8, Integer num6, Integer num7, Double d2, Long l, Long l2, String str9, boolean z4, String str10) {
        str4.getClass();
        this.a = str;
        this.b = null;
        this.c = num;
        this.d = str2;
        this.e = num2;
        this.f = str3;
        this.g = str4;
        this.h = num3;
        this.i = z;
        this.j = num4;
        this.k = d;
        this.l = num5;
        this.m = i;
        this.n = str5;
        this.o = str6;
        this.p = str7;
        this.q = z2;
        this.r = z3;
        this.s = i2;
        this.t = str8;
        this.u = num6;
        this.v = num7;
        this.w = d2;
        this.x = l;
        this.y = l2;
        this.z = str9;
        this.A = null;
        this.B = z4;
        this.C = str10;
    }
}
