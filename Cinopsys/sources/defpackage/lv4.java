package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lv4 {
    public final long a;
    public final String b;
    public final int c;
    public final int d;
    public final String e;
    public final Integer f;
    public final String g;
    public final String h;
    public final String i;
    public final boolean j;
    public final String k;
    public final Integer l;
    public final Double m;
    public final String n;
    public final Integer o;
    public final Double p;
    public final int q;
    public final String r;
    public final String s;
    public final String t;
    public final boolean u;
    public final boolean v;

    public /* synthetic */ lv4(String str, int i, int i2, String str2, Integer num, String str3, String str4, String str5, boolean z, String str6, Integer num2, Double d, String str7, Integer num3, Double d2, int i3, String str8, String str9, String str10, int i4) {
        this(0L, str, i, i2, (i4 & 16) != 0 ? null : str2, (i4 & 32) != 0 ? null : num, (i4 & 64) != 0 ? null : str3, (i4 & 128) != 0 ? null : str4, (i4 & 256) != 0 ? null : str5, (i4 & 512) != 0 ? false : z, (i4 & 1024) != 0 ? null : str6, (i4 & 2048) != 0 ? null : num2, (i4 & 4096) != 0 ? null : d, (i4 & 8192) != 0 ? null : str7, (i4 & 16384) != 0 ? null : num3, (32768 & i4) != 0 ? null : d2, (65536 & i4) != 0 ? 0 : i3, (131072 & i4) != 0 ? null : str8, (262144 & i4) != 0 ? null : str9, (i4 & 524288) != 0 ? null : str10, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv4)) {
            return false;
        }
        lv4 lv4Var = (lv4) obj;
        return this.a == lv4Var.a && e77.i(this.b, lv4Var.b) && this.c == lv4Var.c && this.d == lv4Var.d && e77.i(this.e, lv4Var.e) && e77.i(this.f, lv4Var.f) && e77.i(this.g, lv4Var.g) && e77.i(this.h, lv4Var.h) && e77.i(this.i, lv4Var.i) && this.j == lv4Var.j && e77.i(this.k, lv4Var.k) && e77.i(this.l, lv4Var.l) && e77.i(this.m, lv4Var.m) && e77.i(this.n, lv4Var.n) && e77.i(this.o, lv4Var.o) && e77.i(this.p, lv4Var.p) && this.q == lv4Var.q && e77.i(this.r, lv4Var.r) && e77.i(this.s, lv4Var.s) && e77.i(this.t, lv4Var.t) && this.u == lv4Var.u && this.v == lv4Var.v;
    }

    public final int hashCode() {
        int iB = bjb.b(this.d, bjb.b(this.c, bjb.e(Long.hashCode(this.a) * 31, 31, this.b), 31), 31);
        String str = this.e;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iD = tb2.d((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.j);
        String str5 = this.k;
        int iHashCode5 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.l;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.m;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        String str6 = this.n;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.o;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d2 = this.p;
        int iB2 = bjb.b(this.q, (iHashCode9 + (d2 == null ? 0 : d2.hashCode())) * 31, 31);
        String str7 = this.r;
        int iHashCode10 = (iB2 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.s;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.t;
        return Boolean.hashCode(this.v) + tb2.d((iHashCode11 + (str9 != null ? str9.hashCode() : 0)) * 31, 31, this.u);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "EpisodeEntity(id=", ", showBackendId=", this.b);
        lra.C(sbJ, ", seasonNumber=", this.c, ", episodeNumber=", this.d);
        sbJ.append(", backendId=");
        sbJ.append(this.e);
        sbJ.append(", tmdbId=");
        sbJ.append(this.f);
        tb2.A(sbJ, ", imdbId=", this.g, ", firstAired=", this.h);
        sbJ.append(", title=");
        sbJ.append(this.i);
        sbJ.append(", isWatched=");
        sbJ.append(this.j);
        sbJ.append(", watchedAt=");
        sbJ.append(this.k);
        sbJ.append(", userRating=");
        sbJ.append(this.l);
        sbJ.append(", userRatingPrecise=");
        sbJ.append(this.m);
        sbJ.append(", ratedAt=");
        sbJ.append(this.n);
        sbJ.append(", runtime=");
        sbJ.append(this.o);
        sbJ.append(", rating=");
        sbJ.append(this.p);
        sbJ.append(", plays=");
        sbJ.append(this.q);
        sbJ.append(", episodeType=");
        sbJ.append(this.r);
        tb2.A(sbJ, ", tvdbId=", this.s, ", stillUrl=", this.t);
        sbJ.append(", ratingRemoteConfirmed=");
        sbJ.append(this.u);
        sbJ.append(", watchedRemoteConfirmed=");
        sbJ.append(this.v);
        sbJ.append(")");
        return sbJ.toString();
    }

    public lv4(long j, String str, int i, int i2, String str2, Integer num, String str3, String str4, String str5, boolean z, String str6, Integer num2, Double d, String str7, Integer num3, Double d2, int i3, String str8, String str9, String str10, boolean z2, boolean z3) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = str2;
        this.f = num;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = z;
        this.k = str6;
        this.l = num2;
        this.m = d;
        this.n = str7;
        this.o = num3;
        this.p = d2;
        this.q = i3;
        this.r = str8;
        this.s = str9;
        this.t = str10;
        this.u = z2;
        this.v = z3;
    }
}
