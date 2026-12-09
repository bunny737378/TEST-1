package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t25 {
    public final wh9 a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final Double g;
    public final String h;
    public final Integer i;
    public final String j;
    public final Integer k;
    public final String l;
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final String p;
    public final Integer q;
    public final String r;

    public t25(wh9 wh9Var, String str, String str2, Integer num, String str3, String str4, Double d, String str5, Integer num2, String str6, Integer num3, String str7, Integer num4, Integer num5, Integer num6, String str8, Integer num7, String str9, int i) {
        Integer num8 = (i & 256) != 0 ? null : num2;
        Integer num9 = (i & 4096) != 0 ? null : num4;
        Integer num10 = (i & 8192) != 0 ? null : num5;
        Integer num11 = (i & 16384) != 0 ? null : num6;
        String str10 = (32768 & i) != 0 ? null : str8;
        Integer num12 = (65536 & i) != 0 ? null : num7;
        String str11 = (i & 131072) == 0 ? str9 : null;
        str.getClass();
        str2.getClass();
        this.a = wh9Var;
        this.b = str;
        this.c = str2;
        this.d = num;
        this.e = str3;
        this.f = str4;
        this.g = d;
        this.h = str5;
        this.i = num8;
        this.j = str6;
        this.k = num3;
        this.l = str7;
        this.m = num9;
        this.n = num10;
        this.o = num11;
        this.p = str10;
        this.q = num12;
        this.r = str11;
    }

    public final String a() {
        return this.b;
    }

    public final Integer b() {
        return this.o;
    }

    public final String c() {
        return this.j;
    }

    public final wh9 d() {
        return this.a;
    }

    public final String e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t25)) {
            return false;
        }
        t25 t25Var = (t25) obj;
        return this.a == t25Var.a && e77.i(this.b, t25Var.b) && e77.i(this.c, t25Var.c) && e77.i(this.d, t25Var.d) && e77.i(this.e, t25Var.e) && e77.i(this.f, t25Var.f) && e77.i(this.g, t25Var.g) && e77.i(this.h, t25Var.h) && e77.i(this.i, t25Var.i) && e77.i(this.j, t25Var.j) && e77.i(this.k, t25Var.k) && e77.i(this.l, t25Var.l) && e77.i(this.m, t25Var.m) && e77.i(this.n, t25Var.n) && e77.i(this.o, t25Var.o) && e77.i(this.p, t25Var.p) && e77.i(this.q, t25Var.q) && e77.i(this.r, t25Var.r);
    }

    public final String f() {
        return this.p;
    }

    public final String g() {
        return this.r;
    }

    public final Integer h() {
        return this.q;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.g;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.k;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num4 = this.m;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.n;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.o;
        int iHashCode12 = (iHashCode11 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str6 = this.p;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num7 = this.q;
        int iHashCode14 = (iHashCode13 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str7 = this.r;
        return iHashCode14 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String i() {
        return this.e;
    }

    public final Double j() {
        return this.g;
    }

    public final String k() {
        return this.h;
    }

    public final Integer l() {
        return this.i;
    }

    public final Integer m() {
        return this.n;
    }

    public final String n() {
        return this.l;
    }

    public final String o() {
        return this.c;
    }

    public final Integer p() {
        return this.k;
    }

    public final Integer q() {
        return this.m;
    }

    public final Integer r() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListItemData(mediaType=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", title=");
        b3.v(this.d, this.c, ", year=", ", posterUrl=", sb);
        tb2.A(sb, this.e, ", overview=", this.f, ", rating=");
        sb.append(this.g);
        sb.append(", releaseDate=");
        sb.append(this.h);
        sb.append(", runtime=");
        fk2.v(this.i, ", imdbId=", this.j, ", tmdbId=", sb);
        fk2.v(this.k, ", slug=", this.l, ", tvdbId=", sb);
        fk2.y(sb, this.m, ", seasonNumber=", this.n, ", episodeNumber=");
        fk2.v(this.o, ", parentShowBackendId=", this.p, ", parentShowTmdbId=", sb);
        sb.append(this.q);
        sb.append(", parentShowTitle=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }
}
