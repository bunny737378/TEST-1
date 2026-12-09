package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rb9 {
    public final long a;
    public final String b;
    public final Integer c;
    public final String d;
    public final Integer e;
    public final wh9 f;
    public final String g;
    public final Integer h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final Integer o;
    public final String p;
    public final String q;
    public final String r;
    public final long s;
    public final long t;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ rb9(String str, Integer num, String str2, Integer num2, wh9 wh9Var, String str3, Integer num3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num4, String str10, String str11, String str12, long j, int i) {
        String str13 = (i & 8) != 0 ? null : str2;
        Integer num5 = (i & 16) != 0 ? null : num2;
        Integer num6 = (i & 128) != 0 ? null : num3;
        String str14 = (i & 256) != 0 ? null : str4;
        String str15 = (i & 512) != 0 ? null : str5;
        String str16 = (i & 1024) != 0 ? null : str6;
        String str17 = (i & 2048) != 0 ? null : str7;
        String str18 = (i & 8192) != 0 ? null : str9;
        Integer num7 = (i & 16384) != 0 ? null : num4;
        String str19 = (32768 & i) != 0 ? null : str10;
        String str20 = (65536 & i) != 0 ? null : str11;
        String str21 = (i & 131072) != 0 ? null : str12;
        gu3 gu3Var = gu3.a;
        this(0L, str, num, str13, num5, wh9Var, str3, num6, str14, str15, str16, str17, str8, str18, num7, str19, str20, str21, j, gu3.A());
    }

    public static rb9 a(rb9 rb9Var, String str, int i) {
        wh9 wh9Var = wh9.u;
        long j = rb9Var.a;
        String str2 = rb9Var.b;
        Integer num = rb9Var.c;
        String str3 = rb9Var.d;
        Integer num2 = rb9Var.e;
        if ((i & 32) != 0) {
            wh9Var = rb9Var.f;
        }
        wh9 wh9Var2 = wh9Var;
        String str4 = (i & 64) != 0 ? rb9Var.g : null;
        Integer num3 = rb9Var.h;
        String str5 = rb9Var.i;
        String str6 = rb9Var.j;
        String str7 = rb9Var.k;
        String str8 = (i & 2048) != 0 ? rb9Var.l : str;
        String str9 = rb9Var.m;
        String str10 = rb9Var.n;
        Integer num4 = rb9Var.o;
        String str11 = rb9Var.p;
        String str12 = rb9Var.q;
        String str13 = rb9Var.r;
        long j2 = (i & 262144) != 0 ? rb9Var.s : 0L;
        long j3 = rb9Var.t;
        rb9Var.getClass();
        str2.getClass();
        wh9Var2.getClass();
        return new rb9(j, str2, num, str3, num2, wh9Var2, str4, num3, str5, str6, str7, str8, str9, str10, num4, str11, str12, str13, j2, j3);
    }

    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.s;
    }

    public final String d() {
        return this.q;
    }

    public final String e() {
        return this.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb9)) {
            return false;
        }
        rb9 rb9Var = (rb9) obj;
        return this.a == rb9Var.a && e77.i(this.b, rb9Var.b) && e77.i(this.c, rb9Var.c) && e77.i(this.d, rb9Var.d) && e77.i(this.e, rb9Var.e) && this.f == rb9Var.f && e77.i(this.g, rb9Var.g) && e77.i(this.h, rb9Var.h) && e77.i(this.i, rb9Var.i) && e77.i(this.j, rb9Var.j) && e77.i(this.k, rb9Var.k) && e77.i(this.l, rb9Var.l) && e77.i(this.m, rb9Var.m) && e77.i(this.n, rb9Var.n) && e77.i(this.o, rb9Var.o) && e77.i(this.p, rb9Var.p) && e77.i(this.q, rb9Var.q) && e77.i(this.r, rb9Var.r) && this.s == rb9Var.s && this.t == rb9Var.t;
    }

    public final String f() {
        return this.l;
    }

    public final String g() {
        return this.p;
    }

    public final long h() {
        return this.a;
    }

    public final int hashCode() {
        int iE = bjb.e(Long.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.e;
        int iE2 = fk2.e(this.f, (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31, 31);
        String str2 = this.g;
        int iHashCode3 = (iE2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.h;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.m;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.n;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num4 = this.o;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str9 = this.p;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.q;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.r;
        return Long.hashCode(this.t) + bjb.d((iHashCode13 + (str11 != null ? str11.hashCode() : 0)) * 31, 31, this.s);
    }

    public final String i() {
        return this.d;
    }

    public final wh9 j() {
        return this.f;
    }

    public final String k() {
        return this.j;
    }

    public final String l() {
        return this.i;
    }

    public final String m() {
        return this.r;
    }

    public final String n() {
        return this.m;
    }

    public final String o() {
        return this.k;
    }

    public final Integer p() {
        return this.o;
    }

    public final String q() {
        return this.g;
    }

    public final Integer r() {
        return this.c;
    }

    public final Integer s() {
        return this.e;
    }

    public final long t() {
        return this.t;
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "MediaCacheEntity(id=", ", backendId=", this.b);
        sbJ.append(", tmdbId=");
        sbJ.append(this.c);
        sbJ.append(", imdbId=");
        sbJ.append(this.d);
        sbJ.append(", tvdbId=");
        sbJ.append(this.e);
        sbJ.append(", mediaType=");
        sbJ.append(this.f);
        sbJ.append(", title=");
        sbJ.append(this.g);
        sbJ.append(", year=");
        sbJ.append(this.h);
        tb2.A(sbJ, ", overview=", this.i, ", network=", this.j);
        tb2.A(sbJ, ", releaseDate=", this.k, ", firstAired=", this.l);
        tb2.A(sbJ, ", posterUrl=", this.m, ", fanartUrl=", this.n);
        sbJ.append(", runtime=");
        sbJ.append(this.o);
        sbJ.append(", genres=");
        sbJ.append(this.p);
        tb2.A(sbJ, ", certification=", this.q, ", posterColors=", this.r);
        bjb.B(sbJ, ", cachedAt=", this.s, ", updatedAt=");
        return cg5.q(sbJ, this.t, ")");
    }

    public final Integer u() {
        return this.h;
    }

    public rb9(long j, String str, Integer num, String str2, Integer num2, wh9 wh9Var, String str3, Integer num3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num4, String str10, String str11, String str12, long j2, long j3) {
        str.getClass();
        wh9Var.getClass();
        this.a = j;
        this.b = str;
        this.c = num;
        this.d = str2;
        this.e = num2;
        this.f = wh9Var;
        this.g = str3;
        this.h = num3;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = str7;
        this.m = str8;
        this.n = str9;
        this.o = num4;
        this.p = str10;
        this.q = str11;
        this.r = str12;
        this.s = j2;
        this.t = j3;
    }
}
