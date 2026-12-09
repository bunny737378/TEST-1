package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nj3 {
    public final r48 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Double g;
    public final String h;
    public final String i;
    public final Integer j;
    public final String k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final String o;
    public final Integer p;
    public final String q;
    public final Integer r;

    public nj3(r48 r48Var, String str, String str2, String str3, String str4, String str5, Double d, String str6, String str7, Integer num, String str8, Integer num2, Integer num3, Integer num4, String str9, Integer num5, String str10, Integer num6, int i) {
        String str11 = (i & 32) != 0 ? null : str5;
        Double d2 = (i & 64) != 0 ? null : d;
        String str12 = (i & 128) != 0 ? null : str6;
        String str13 = (i & 256) != 0 ? null : str7;
        String str14 = (i & 1024) != 0 ? null : str8;
        Integer num7 = (i & 2048) != 0 ? null : num2;
        Integer num8 = (i & 4096) != 0 ? null : num3;
        Integer num9 = (i & 8192) != 0 ? null : num4;
        String str15 = (i & 16384) != 0 ? null : str9;
        Integer num10 = (32768 & i) != 0 ? null : num5;
        String str16 = (65536 & i) != 0 ? null : str10;
        Integer num11 = (i & 131072) == 0 ? num6 : null;
        str.getClass();
        str2.getClass();
        this.a = r48Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str11;
        this.g = d2;
        this.h = str12;
        this.i = str13;
        this.j = num;
        this.k = str14;
        this.l = num7;
        this.m = num8;
        this.n = num9;
        this.o = str15;
        this.p = num10;
        this.q = str16;
        this.r = num11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nj3)) {
            return false;
        }
        nj3 nj3Var = (nj3) obj;
        return this.a == nj3Var.a && e77.i(this.b, nj3Var.b) && e77.i(this.c, nj3Var.c) && e77.i(this.d, nj3Var.d) && e77.i(this.e, nj3Var.e) && e77.i(this.f, nj3Var.f) && e77.i(this.g, nj3Var.g) && e77.i(this.h, nj3Var.h) && e77.i(this.i, nj3Var.i) && e77.i(this.j, nj3Var.j) && e77.i(this.k, nj3Var.k) && e77.i(this.l, nj3Var.l) && e77.i(this.m, nj3Var.m) && e77.i(this.n, nj3Var.n) && e77.i(this.o, nj3Var.o) && e77.i(this.p, nj3Var.p) && e77.i(this.q, nj3Var.q) && e77.i(this.r, nj3Var.r);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.g;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.k;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.l;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.m;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.n;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.o;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num5 = this.p;
        int iHashCode13 = (iHashCode12 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str8 = this.q;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num6 = this.r;
        return iHashCode14 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomListSheetData(mediaType=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", title=");
        tb2.A(sb, this.c, ", subtitle=", this.d, ", posterUrl=");
        tb2.A(sb, this.e, ", overview=", this.f, ", rating=");
        sb.append(this.g);
        sb.append(", releaseDate=");
        sb.append(this.h);
        sb.append(", imdbId=");
        b3.v(this.j, this.i, ", tmdbId=", ", slug=", sb);
        b3.v(this.l, this.k, ", tvdbId=", ", seasonNumber=", sb);
        fk2.y(sb, this.m, ", episodeNumber=", this.n, ", parentShowBackendId=");
        b3.v(this.p, this.o, ", parentShowTmdbId=", ", parentShowTitle=", sb);
        sb.append(this.q);
        sb.append(", releaseYear=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }
}
