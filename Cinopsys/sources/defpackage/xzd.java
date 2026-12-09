package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xzd {
    public final long a;
    public final String b;
    public final int c;
    public final String d;
    public final Integer e;
    public final Integer f;
    public final Integer g;
    public final boolean h;
    public final String i;
    public final String j;
    public final Integer k;
    public final Double l;
    public final String m;
    public final String n;
    public final boolean o;

    public /* synthetic */ xzd(long j, String str, int i, String str2, Integer num, Integer num2, Integer num3, boolean z, String str3, String str4, Integer num4, Double d, String str5, int i2) {
        this((i2 & 1) != 0 ? 0L : j, str, i, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2, (i2 & 64) != 0 ? null : num3, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? null : str3, (i2 & 512) != 0 ? null : str4, (i2 & 1024) != 0 ? null : num4, (i2 & 2048) != 0 ? null : d, (i2 & 4096) != 0 ? null : str5, null, false);
    }

    public final Integer a() {
        return this.f;
    }

    public final String b() {
        return this.d;
    }

    public final Integer c() {
        return this.g;
    }

    public final long d() {
        return this.a;
    }

    public final String e() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xzd)) {
            return false;
        }
        xzd xzdVar = (xzd) obj;
        return this.a == xzdVar.a && e77.i(this.b, xzdVar.b) && this.c == xzdVar.c && e77.i(this.d, xzdVar.d) && e77.i(this.e, xzdVar.e) && e77.i(this.f, xzdVar.f) && e77.i(this.g, xzdVar.g) && this.h == xzdVar.h && e77.i(this.i, xzdVar.i) && e77.i(this.j, xzdVar.j) && e77.i(this.k, xzdVar.k) && e77.i(this.l, xzdVar.l) && e77.i(this.m, xzdVar.m) && e77.i(this.n, xzdVar.n) && this.o == xzdVar.o;
    }

    public final String f() {
        return this.m;
    }

    public final boolean g() {
        return this.o;
    }

    public final int h() {
        return this.c;
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.e(Long.hashCode(this.a) * 31, 31, this.b), 31);
        String str = this.d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.g;
        int iD = tb2.d((iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.h);
        String str2 = this.i;
        int iHashCode4 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d = this.l;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        String str4 = this.m;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.n;
        return Boolean.hashCode(this.o) + ((iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String i() {
        return this.b;
    }

    public final Integer j() {
        return this.e;
    }

    public final String k() {
        return this.n;
    }

    public final Integer l() {
        return this.k;
    }

    public final Double m() {
        return this.l;
    }

    public final String n() {
        return this.i;
    }

    public final boolean o() {
        return this.h;
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "SeasonEntity(id=", ", showBackendId=", this.b);
        sbJ.append(", seasonNumber=");
        sbJ.append(this.c);
        sbJ.append(", backendId=");
        sbJ.append(this.d);
        sbJ.append(", tmdbId=");
        sbJ.append(this.e);
        sbJ.append(", airedEpisodes=");
        sbJ.append(this.f);
        sbJ.append(", completedEpisodes=");
        sbJ.append(this.g);
        sbJ.append(", isInWatchlist=");
        sbJ.append(this.h);
        tb2.A(sbJ, ", watchlistedAt=", this.i, ", lastWatchedAt=", this.j);
        sbJ.append(", userRating=");
        sbJ.append(this.k);
        sbJ.append(", userRatingPrecise=");
        sbJ.append(this.l);
        tb2.A(sbJ, ", ratedAt=", this.m, ", tvdbId=", this.n);
        sbJ.append(", ratingRemoteConfirmed=");
        sbJ.append(this.o);
        sbJ.append(")");
        return sbJ.toString();
    }

    public xzd(long j, String str, int i, String str2, Integer num, Integer num2, Integer num3, boolean z, String str3, String str4, Integer num4, Double d, String str5, String str6, boolean z2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = num;
        this.f = num2;
        this.g = num3;
        this.h = z;
        this.i = str3;
        this.j = str4;
        this.k = num4;
        this.l = d;
        this.m = str5;
        this.n = str6;
        this.o = z2;
    }
}
