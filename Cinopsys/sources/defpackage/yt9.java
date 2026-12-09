package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yt9 {
    public static final xt9 Companion = new xt9();
    public static final zj7[] v = {null, null, null, null, null, null, null, e77.H(ip7.t, new gq9(2)), null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final String a;
    public final Integer b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final d3j h;
    public final Integer i;
    public final Double j;
    public final String k;
    public final String l;
    public final String m;
    public final boolean n;
    public final boolean o;
    public final int p;
    public final Integer q;
    public final Double r;
    public final String s;
    public final Long t;
    public final Long u;

    public /* synthetic */ yt9(int i, String str, Integer num, Integer num2, String str2, String str3, String str4, Integer num3, d3j d3jVar, Integer num4, Double d, String str5, String str6, String str7, boolean z, boolean z2, int i2, Integer num5, Double d2, String str8, Long l, Long l2) {
        if (32 != (i & 32)) {
            n7b.c0(i, 32, wt9.a.e());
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
            this.e = str3;
        }
        this.f = str4;
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num3;
        }
        if ((i & 128) == 0) {
            this.h = d3j.q;
        } else {
            this.h = d3jVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num4;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = d;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str5;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str6;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str7;
        }
        if ((i & 8192) == 0) {
            this.n = false;
        } else {
            this.n = z;
        }
        if ((i & 16384) == 0) {
            this.o = false;
        } else {
            this.o = z2;
        }
        if ((32768 & i) == 0) {
            this.p = 0;
        } else {
            this.p = i2;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = num5;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = d2;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = str8;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = l;
        }
        if ((i & 1048576) == 0) {
            this.u = null;
        } else {
            this.u = l2;
        }
    }

    public final int a() {
        return this.p;
    }

    public final String b() {
        return this.m;
    }

    public final String c() {
        String str = this.a;
        if (str == null) {
            str = null;
            Integer num = this.b;
            String strValueOf = num != null ? String.valueOf(num.intValue()) : null;
            if (strValueOf != null) {
                return strValueOf;
            }
            ds.r("MovieBackup has neither backendId nor traktId");
        }
        return str;
    }

    public final Integer d() {
        return this.i;
    }

    public final Double e() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt9)) {
            return false;
        }
        yt9 yt9Var = (yt9) obj;
        return e77.i(this.a, yt9Var.a) && e77.i(this.b, yt9Var.b) && e77.i(this.c, yt9Var.c) && e77.i(this.d, yt9Var.d) && e77.i(this.e, yt9Var.e) && e77.i(this.f, yt9Var.f) && e77.i(this.g, yt9Var.g) && this.h == yt9Var.h && e77.i(this.i, yt9Var.i) && e77.i(this.j, yt9Var.j) && e77.i(this.k, yt9Var.k) && e77.i(this.l, yt9Var.l) && e77.i(this.m, yt9Var.m) && this.n == yt9Var.n && this.o == yt9Var.o && this.p == yt9Var.p && e77.i(this.q, yt9Var.q) && e77.i(this.r, yt9Var.r) && e77.i(this.s, yt9Var.s) && e77.i(this.t, yt9Var.t) && e77.i(this.u, yt9Var.u);
    }

    public final d3j f() {
        return this.h;
    }

    public final String g() {
        return this.k;
    }

    public final String h() {
        return this.l;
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
        String str3 = this.e;
        int iE = bjb.e((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f);
        Integer num3 = this.g;
        int iHashCode5 = (this.h.hashCode() + ((iE + (num3 == null ? 0 : num3.hashCode())) * 31)) * 31;
        Integer num4 = this.i;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d = this.j;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        int iB = bjb.b(this.p, tb2.d(tb2.d((iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.n), 31, this.o), 31);
        Integer num5 = this.q;
        int iHashCode10 = (iB + (num5 == null ? 0 : num5.hashCode())) * 31;
        Double d2 = this.r;
        int iHashCode11 = (iHashCode10 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str7 = this.s;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l = this.t;
        int iHashCode13 = (iHashCode12 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.u;
        return iHashCode13 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MovieBackup(backendId=", this.a, ", traktId=", this.b, ", tmdbId=");
        fk2.v(this.c, ", imdbId=", this.d, ", slug=", sbO);
        tb2.A(sbO, this.e, ", title=", this.f, ", year=");
        sbO.append(this.g);
        sbO.append(", watchState=");
        sbO.append(this.h);
        sbO.append(", userRating=");
        fk2.x(sbO, this.i, ", userRatingPrecise=", this.j, ", watchedAt=");
        tb2.A(sbO, this.k, ", watchlistedAt=", this.l, ", ratedAt=");
        bvc.x(this.m, ", watchlistRemoteConfirmed=", ", ratingRemoteConfirmed=", sbO, this.n);
        sbO.append(this.o);
        sbO.append(", plays=");
        sbO.append(this.p);
        sbO.append(", runtime=");
        fk2.x(sbO, this.q, ", rating=", this.r, ", releaseDate=");
        sbO.append(this.s);
        sbO.append(", updatedAt=");
        sbO.append(this.t);
        sbO.append(", metadataRefreshedAt=");
        sbO.append(this.u);
        sbO.append(")");
        return sbO.toString();
    }

    public yt9(String str, Integer num, String str2, String str3, String str4, Integer num2, d3j d3jVar, Integer num3, Double d, String str5, String str6, String str7, boolean z, boolean z2, int i, Integer num4, Double d2, String str8, Long l, Long l2) {
        str4.getClass();
        d3jVar.getClass();
        this.a = str;
        this.b = null;
        this.c = num;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = num2;
        this.h = d3jVar;
        this.i = num3;
        this.j = d;
        this.k = str5;
        this.l = str6;
        this.m = str7;
        this.n = z;
        this.o = z2;
        this.p = i;
        this.q = num4;
        this.r = d2;
        this.s = str8;
        this.t = l;
        this.u = l2;
    }
}
