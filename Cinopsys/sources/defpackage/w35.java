package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w35 {
    public final String a;
    public final Integer b;
    public final wh9 c;
    public final String d;
    public final Integer e;
    public final String f;
    public final String g;
    public final Double h;
    public final Integer i;
    public final String j;
    public final String k;
    public final String l;
    public final int m;
    public final Long n;
    public final String o;
    public final String p;
    public final Integer q;
    public final Integer r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final Integer v;
    public final Double w;

    public /* synthetic */ w35(String str, Integer num, wh9 wh9Var, String str2, Integer num2, String str3, String str4, Double d, Integer num3, String str5, String str6, String str7, int i, Long l, String str8, String str9, Integer num4, Integer num5, boolean z, boolean z2, boolean z3, Integer num6, Double d2, int i2) {
        this(str, num, wh9Var, str2, num2, str3, (i2 & 64) != 0 ? null : str4, d, num3, (i2 & 512) != 0 ? null : str5, str6, str7, i, (i2 & 8192) != 0 ? null : l, (i2 & 16384) != 0 ? null : str8, (32768 & i2) != 0 ? null : str9, (65536 & i2) != 0 ? null : num4, (131072 & i2) != 0 ? null : num5, (262144 & i2) != 0 ? false : z, (524288 & i2) != 0 ? false : z2, (1048576 & i2) != 0 ? false : z3, (2097152 & i2) != 0 ? null : num6, (i2 & 4194304) != 0 ? null : d2);
    }

    public static w35 a(w35 w35Var, String str, String str2, String str3, int i) {
        String str4 = w35Var.a;
        Integer num = w35Var.b;
        wh9 wh9Var = w35Var.c;
        String str5 = w35Var.d;
        Integer num2 = w35Var.e;
        Double d = w35Var.h;
        Integer num3 = w35Var.i;
        String str6 = (i & 512) != 0 ? w35Var.j : str3;
        String str7 = w35Var.k;
        String str8 = w35Var.l;
        int i2 = w35Var.m;
        Long l = w35Var.n;
        String str9 = w35Var.o;
        String str10 = w35Var.p;
        Integer num4 = w35Var.q;
        Integer num5 = w35Var.r;
        boolean z = w35Var.s;
        boolean z2 = w35Var.t;
        boolean z3 = w35Var.u;
        Integer num6 = w35Var.v;
        Double d2 = w35Var.w;
        str4.getClass();
        wh9Var.getClass();
        str5.getClass();
        str7.getClass();
        return new w35(str4, num, wh9Var, str5, num2, str, str2, d, num3, str6, str7, str8, i2, l, str9, str10, num4, num5, z, z2, z3, num6, d2);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.g;
    }

    public final wh9 d() {
        return this.c;
    }

    public final String e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w35)) {
            return false;
        }
        w35 w35Var = (w35) obj;
        return e77.i(this.a, w35Var.a) && e77.i(this.b, w35Var.b) && this.c == w35Var.c && e77.i(this.d, w35Var.d) && e77.i(this.e, w35Var.e) && e77.i(this.f, w35Var.f) && e77.i(this.g, w35Var.g) && e77.i(this.h, w35Var.h) && e77.i(this.i, w35Var.i) && e77.i(this.j, w35Var.j) && e77.i(this.k, w35Var.k) && e77.i(this.l, w35Var.l) && this.m == w35Var.m && e77.i(this.n, w35Var.n) && e77.i(this.o, w35Var.o) && e77.i(this.p, w35Var.p) && e77.i(this.q, w35Var.q) && e77.i(this.r, w35Var.r) && this.s == w35Var.s && this.t == w35Var.t && this.u == w35Var.u && e77.i(this.v, w35Var.v) && e77.i(this.w, w35Var.w);
    }

    public final String f() {
        return this.p;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e(fk2.e(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31, this.d);
        Integer num2 = this.e;
        int iHashCode2 = (iE + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.h;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.j;
        int iE2 = bjb.e((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.k);
        String str4 = this.l;
        int iB = bjb.b(this.m, (iE2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        Long l = this.n;
        int iHashCode7 = (iB + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.o;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.p;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num4 = this.q;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.r;
        int iD = tb2.d(tb2.d(tb2.d((iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31, 31, this.s), 31, this.t), 31, this.u);
        Integer num6 = this.v;
        int iHashCode11 = (iD + (num6 == null ? 0 : num6.hashCode())) * 31;
        Double d2 = this.w;
        return iHashCode11 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("FavouriteDisplayItem(backendId=", this.a, ", tmdbId=", this.b, ", mediaType=");
        sbO.append(this.c);
        sbO.append(", title=");
        sbO.append(this.d);
        sbO.append(", year=");
        fk2.v(this.e, ", posterUrl=", this.f, ", fanartUrl=", sbO);
        fk2.z(sbO, this.g, ", rating=", this.h, ", runtime=");
        fk2.v(this.i, ", overview=", this.j, ", listedAt=", sbO);
        tb2.A(sbO, this.k, ", notes=", this.l, ", rank=");
        sbO.append(this.m);
        sbO.append(", listItemId=");
        sbO.append(this.n);
        sbO.append(", releaseDate=");
        tb2.A(sbO, this.o, ", showBackendId=", this.p, ", seasonNumber=");
        fk2.y(sbO, this.q, ", episodeNumber=", this.r, ", isWatched=");
        ee6.t(sbO, this.s, ", isWatching=", this.t, ", inWatchlist=");
        sbO.append(this.u);
        sbO.append(", userRating=");
        sbO.append(this.v);
        sbO.append(", userRatingPrecise=");
        sbO.append(this.w);
        sbO.append(")");
        return sbO.toString();
    }

    public w35(String str, Integer num, wh9 wh9Var, String str2, Integer num2, String str3, String str4, Double d, Integer num3, String str5, String str6, String str7, int i, Long l, String str8, String str9, Integer num4, Integer num5, boolean z, boolean z2, boolean z3, Integer num6, Double d2) {
        bjb.z(str, str2, str6);
        this.a = str;
        this.b = num;
        this.c = wh9Var;
        this.d = str2;
        this.e = num2;
        this.f = str3;
        this.g = str4;
        this.h = d;
        this.i = num3;
        this.j = str5;
        this.k = str6;
        this.l = str7;
        this.m = i;
        this.n = l;
        this.o = str8;
        this.p = str9;
        this.q = num4;
        this.r = num5;
        this.s = z;
        this.t = z2;
        this.u = z3;
        this.v = num6;
        this.w = d2;
    }
}
