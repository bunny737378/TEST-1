package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pb8 {
    public final long a;
    public final String b;
    public final wh9 c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final String h;
    public final Double i;
    public final String j;
    public final Integer k;
    public final Integer l;
    public final Integer m;
    public final String n;
    public final long o;
    public final String p;
    public final String q;
    public final Integer r;
    public final String s;
    public final Integer t;
    public final boolean u;
    public final String v;
    public final Integer w;
    public final String x;

    public /* synthetic */ pb8(String str, wh9 wh9Var, String str2, String str3, String str4, Integer num, String str5, Double d, String str6, Integer num2, Integer num3, Integer num4, String str7, long j, String str8, String str9, Integer num5, String str10, Integer num6, boolean z, String str11, Integer num7, String str12, int i) {
        this(0L, str, wh9Var, str2, str3, str4, num, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : d, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : num2, (i & 2048) != 0 ? null : num3, (i & 4096) != 0 ? null : num4, str7, j, (32768 & i) != 0 ? null : str8, str9, num5, (262144 & i) != 0 ? null : str10, num6, (1048576 & i) != 0 ? false : z, (2097152 & i) != 0 ? null : str11, (4194304 & i) != 0 ? null : num7, (i & 8388608) != 0 ? null : str12);
    }

    public static pb8 a(pb8 pb8Var, String str, String str2, Double d, String str3, Integer num, Integer num2, Integer num3, long j, String str4, String str5, Integer num4, String str6, Integer num5, boolean z, String str7, String str8, int i) {
        long j2 = pb8Var.a;
        String str9 = pb8Var.b;
        wh9 wh9Var = pb8Var.c;
        String str10 = pb8Var.d;
        String str11 = pb8Var.e;
        Integer num6 = pb8Var.g;
        String str12 = (i & 128) != 0 ? pb8Var.h : str2;
        Double d2 = (i & 256) != 0 ? pb8Var.i : d;
        String str13 = (i & 512) != 0 ? pb8Var.j : str3;
        Integer num7 = (i & 1024) != 0 ? pb8Var.k : num;
        Integer num8 = (i & 2048) != 0 ? pb8Var.l : num2;
        Integer num9 = (i & 4096) != 0 ? pb8Var.m : num3;
        String str14 = pb8Var.n;
        String str15 = (i & 32768) != 0 ? pb8Var.p : str4;
        String str16 = (i & 65536) != 0 ? pb8Var.q : str5;
        Integer num10 = (i & 131072) != 0 ? pb8Var.r : num4;
        String str17 = (i & 262144) != 0 ? pb8Var.s : str6;
        Integer num11 = (i & 524288) != 0 ? pb8Var.t : num5;
        boolean z2 = (i & 1048576) != 0 ? pb8Var.u : z;
        String str18 = (i & 2097152) != 0 ? pb8Var.v : str7;
        Integer num12 = pb8Var.w;
        String str19 = (i & 8388608) != 0 ? pb8Var.x : str8;
        str9.getClass();
        wh9Var.getClass();
        str10.getClass();
        str11.getClass();
        str14.getClass();
        return new pb8(j2, str9, wh9Var, str10, str11, str, num6, str12, d2, str13, num7, num8, num9, str14, j, str15, str16, num10, str17, num11, z2, str18, num12, str19);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb8)) {
            return false;
        }
        pb8 pb8Var = (pb8) obj;
        return this.a == pb8Var.a && e77.i(this.b, pb8Var.b) && this.c == pb8Var.c && e77.i(this.d, pb8Var.d) && e77.i(this.e, pb8Var.e) && e77.i(this.f, pb8Var.f) && e77.i(this.g, pb8Var.g) && e77.i(this.h, pb8Var.h) && e77.i(this.i, pb8Var.i) && e77.i(this.j, pb8Var.j) && e77.i(this.k, pb8Var.k) && e77.i(this.l, pb8Var.l) && e77.i(this.m, pb8Var.m) && e77.i(this.n, pb8Var.n) && this.o == pb8Var.o && e77.i(this.p, pb8Var.p) && e77.i(this.q, pb8Var.q) && e77.i(this.r, pb8Var.r) && e77.i(this.s, pb8Var.s) && e77.i(this.t, pb8Var.t) && this.u == pb8Var.u && e77.i(this.v, pb8Var.v) && e77.i(this.w, pb8Var.w) && e77.i(this.x, pb8Var.x);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(fk2.e(this.c, bjb.e(Long.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d), 31, this.e);
        String str = this.f;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.i;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.k;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.l;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.m;
        int iD = bjb.d(bjb.e((iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31, 31, this.n), 31, this.o);
        String str4 = this.p;
        int iHashCode8 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.q;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num5 = this.r;
        int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str6 = this.s;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num6 = this.t;
        int iD2 = tb2.d((iHashCode11 + (num6 == null ? 0 : num6.hashCode())) * 31, 31, this.u);
        String str7 = this.v;
        int iHashCode12 = (iD2 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num7 = this.w;
        int iHashCode13 = (iHashCode12 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str8 = this.x;
        return iHashCode13 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "LocalListItemEntity(id=", ", listLocalId=", this.b);
        sbJ.append(", mediaType=");
        sbJ.append(this.c);
        sbJ.append(", backendId=");
        sbJ.append(this.d);
        tb2.A(sbJ, ", title=", this.e, ", posterUrl=", this.f);
        sbJ.append(", year=");
        sbJ.append(this.g);
        sbJ.append(", overview=");
        sbJ.append(this.h);
        sbJ.append(", rating=");
        sbJ.append(this.i);
        sbJ.append(", releaseDate=");
        sbJ.append(this.j);
        sbJ.append(", runtime=");
        sbJ.append(this.k);
        sbJ.append(", seasonNumber=");
        sbJ.append(this.l);
        sbJ.append(", episodeNumber=");
        sbJ.append(this.m);
        sbJ.append(", listedAt=");
        sbJ.append(this.n);
        bjb.B(sbJ, ", rank=", this.o, ", listItemId=");
        tb2.A(sbJ, this.p, ", imdbId=", this.q, ", tmdbId=");
        fk2.v(this.r, ", slug=", this.s, ", tvdbId=", sbJ);
        sbJ.append(this.t);
        sbJ.append(", isAnime=");
        sbJ.append(this.u);
        sbJ.append(", parentShowBackendId=");
        b3.v(this.w, this.v, ", parentShowTmdbId=", ", parentShowTitle=", sbJ);
        return tb2.q(sbJ, this.x, ")");
    }

    public pb8(long j, String str, wh9 wh9Var, String str2, String str3, String str4, Integer num, String str5, Double d, String str6, Integer num2, Integer num3, Integer num4, String str7, long j2, String str8, String str9, Integer num5, String str10, Integer num6, boolean z, String str11, Integer num7, String str12) {
        str.getClass();
        wh9Var.getClass();
        str2.getClass();
        str3.getClass();
        str7.getClass();
        this.a = j;
        this.b = str;
        this.c = wh9Var;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = num;
        this.h = str5;
        this.i = d;
        this.j = str6;
        this.k = num2;
        this.l = num3;
        this.m = num4;
        this.n = str7;
        this.o = j2;
        this.p = str8;
        this.q = str9;
        this.r = num5;
        this.s = str10;
        this.t = num6;
        this.u = z;
        this.v = str11;
        this.w = num7;
        this.x = str12;
    }
}
