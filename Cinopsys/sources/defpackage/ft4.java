package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ft4 {
    public static final et4 Companion = new et4();
    public final String a;
    public final Integer b;
    public final int c;
    public final int d;
    public final String e;
    public final Integer f;
    public final Integer g;
    public final String h;
    public final boolean i;
    public final String j;
    public final Integer k;
    public final Double l;
    public final String m;
    public final boolean n;
    public final int o;
    public final String p;
    public final String q;
    public final Integer r;
    public final Double s;
    public final String t;

    public /* synthetic */ ft4(int i, String str, Integer num, int i2, int i3, String str2, Integer num2, Integer num3, String str3, boolean z, String str4, Integer num4, Double d, String str5, boolean z2, int i4, String str6, String str7, Integer num5, Double d2, String str8) {
        if (12 != (i & 12)) {
            n7b.c0(i, 12, dt4.a.e());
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
        this.c = i2;
        this.d = i3;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str3;
        }
        if ((i & 256) == 0) {
            this.i = false;
        } else {
            this.i = z;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str4;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num4;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = d;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str5;
        }
        if ((i & 8192) == 0) {
            this.n = false;
        } else {
            this.n = z2;
        }
        if ((i & 16384) == 0) {
            this.o = 0;
        } else {
            this.o = i4;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str6;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str7;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = num5;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = d2;
        }
        if ((i & 524288) == 0) {
            this.t = null;
        } else {
            this.t = str8;
        }
    }

    public final int a() {
        return this.d;
    }

    public final int b() {
        return this.o;
    }

    public final String c() {
        return this.m;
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
            ds.r("EpisodeBackup has neither showBackendId nor showTraktId");
        }
        return str;
    }

    public final int e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ft4)) {
            return false;
        }
        ft4 ft4Var = (ft4) obj;
        return e77.i(this.a, ft4Var.a) && e77.i(this.b, ft4Var.b) && this.c == ft4Var.c && this.d == ft4Var.d && e77.i(this.e, ft4Var.e) && e77.i(this.f, ft4Var.f) && e77.i(this.g, ft4Var.g) && e77.i(this.h, ft4Var.h) && this.i == ft4Var.i && e77.i(this.j, ft4Var.j) && e77.i(this.k, ft4Var.k) && e77.i(this.l, ft4Var.l) && e77.i(this.m, ft4Var.m) && this.n == ft4Var.n && this.o == ft4Var.o && e77.i(this.p, ft4Var.p) && e77.i(this.q, ft4Var.q) && e77.i(this.r, ft4Var.r) && e77.i(this.s, ft4Var.s) && e77.i(this.t, ft4Var.t);
    }

    public final Integer f() {
        return this.k;
    }

    public final Double g() {
        return this.l;
    }

    public final String h() {
        return this.j;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iB = bjb.b(this.d, bjb.b(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31);
        String str2 = this.e;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.g;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.h;
        int iD = tb2.d((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.i);
        String str4 = this.j;
        int iHashCode5 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d = this.l;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        String str5 = this.m;
        int iB2 = bjb.b(this.o, tb2.d((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.n), 31);
        String str6 = this.p;
        int iHashCode8 = (iB2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.q;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num5 = this.r;
        int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Double d2 = this.s;
        int iHashCode11 = (iHashCode10 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str8 = this.t;
        return iHashCode11 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean i() {
        return this.i;
    }

    public final String toString() {
        StringBuilder sbO = b3.o("EpisodeBackup(showBackendId=", this.a, ", showTraktId=", this.b, ", seasonNumber=");
        lra.B(sbO, this.c, ", episodeNumber=", this.d, ", backendId=");
        b3.v(this.f, this.e, ", traktId=", ", tmdbId=", sbO);
        fk2.v(this.g, ", imdbId=", this.h, ", isWatched=", sbO);
        bjb.A(", watchedAt=", this.j, ", userRating=", sbO, this.i);
        fk2.x(sbO, this.k, ", userRatingPrecise=", this.l, ", ratedAt=");
        bvc.x(this.m, ", ratingRemoteConfirmed=", ", plays=", sbO, this.n);
        fk2.u(this.o, ", title=", this.p, ", firstAired=", sbO);
        b3.v(this.r, this.q, ", runtime=", ", rating=", sbO);
        sbO.append(this.s);
        sbO.append(", episodeType=");
        sbO.append(this.t);
        sbO.append(")");
        return sbO.toString();
    }

    public ft4(String str, int i, int i2, String str2, Integer num, String str3, boolean z, String str4, Integer num2, Double d, String str5, boolean z2, int i3, String str6, String str7, Integer num3, Double d2, String str8) {
        this.a = str;
        this.b = null;
        this.c = i;
        this.d = i2;
        this.e = str2;
        this.f = null;
        this.g = num;
        this.h = str3;
        this.i = z;
        this.j = str4;
        this.k = num2;
        this.l = d;
        this.m = str5;
        this.n = z2;
        this.o = i3;
        this.p = str6;
        this.q = str7;
        this.r = num3;
        this.s = d2;
        this.t = str8;
    }
}
