package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pz7 {
    public final String a;
    public final wh9 b;
    public final boolean c;
    public final String d;
    public final Integer e;
    public final String f;
    public final String g;
    public final String h;
    public final Double i;
    public final String j;
    public final Long k;
    public final String l;
    public final Integer m;
    public final vth n;
    public final String o;
    public final Integer p;
    public final String q;
    public final Integer r;
    public final Integer s;
    public final Integer t;
    public final String u;
    public final Integer v;
    public final String w;

    public /* synthetic */ pz7(String str, wh9 wh9Var, boolean z, String str2, Integer num, String str3, String str4, String str5, Double d, String str6, Long l, String str7, Integer num2, vth vthVar, String str8, Integer num3, String str9, Integer num4, Integer num5, Integer num6, String str10, Integer num7, String str11, int i) {
        this(str, wh9Var, (i & 4) != 0 ? false : z, str2, num, str3, (i & 64) != 0 ? null : str4, str5, d, str6, (i & 1024) != 0 ? null : l, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? null : num2, (i & 8192) != 0 ? null : vthVar, str8, num3, (65536 & i) != 0 ? null : str9, (131072 & i) != 0 ? null : num4, (262144 & i) != 0 ? null : num5, (524288 & i) != 0 ? null : num6, (1048576 & i) != 0 ? null : str10, (2097152 & i) != 0 ? null : num7, (i & 4194304) != 0 ? null : str11);
    }

    public final String a() {
        return this.a;
    }

    public final wh9 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz7)) {
            return false;
        }
        pz7 pz7Var = (pz7) obj;
        return e77.i(this.a, pz7Var.a) && this.b == pz7Var.b && this.c == pz7Var.c && e77.i(this.d, pz7Var.d) && e77.i(this.e, pz7Var.e) && e77.i(this.f, pz7Var.f) && e77.i(this.g, pz7Var.g) && e77.i(this.h, pz7Var.h) && e77.i(this.i, pz7Var.i) && e77.i(this.j, pz7Var.j) && e77.i(this.k, pz7Var.k) && e77.i(this.l, pz7Var.l) && e77.i(this.m, pz7Var.m) && e77.i(this.n, pz7Var.n) && e77.i(this.o, pz7Var.o) && e77.i(this.p, pz7Var.p) && e77.i(this.q, pz7Var.q) && e77.i(this.r, pz7Var.r) && e77.i(this.s, pz7Var.s) && e77.i(this.t, pz7Var.t) && e77.i(this.u, pz7Var.u) && e77.i(this.v, pz7Var.v) && e77.i(this.w, pz7Var.w);
    }

    public final int hashCode() {
        int iE = bjb.e(tb2.d(fk2.e(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
        Integer num = this.e;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.i;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.k;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.m;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        vth vthVar = this.n;
        int iHashCode10 = (iHashCode9 + (vthVar == null ? 0 : vthVar.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.p;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str7 = this.q;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num4 = this.r;
        int iHashCode14 = (iHashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.s;
        int iHashCode15 = (iHashCode14 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.t;
        int iHashCode16 = (iHashCode15 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str8 = this.u;
        int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num7 = this.v;
        int iHashCode18 = (iHashCode17 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str9 = this.w;
        return iHashCode18 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListDetailItem(backendId=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", isAnime=");
        bjb.A(", title=", this.d, ", year=", sb, this.c);
        fk2.v(this.e, ", posterUrl=", this.f, ", fanartUrl=", sb);
        tb2.A(sb, this.g, ", overview=", this.h, ", rating=");
        sb.append(this.i);
        sb.append(", releaseDate=");
        sb.append(this.j);
        sb.append(", rank=");
        sb.append(this.k);
        sb.append(", listedAt=");
        sb.append(this.l);
        sb.append(", runtimeMinutes=");
        sb.append(this.m);
        sb.append(", colors=");
        sb.append(this.n);
        sb.append(", imdbId=");
        b3.v(this.p, this.o, ", tmdbId=", ", slug=", sb);
        b3.v(this.r, this.q, ", tvdbId=", ", seasonNumber=", sb);
        fk2.y(sb, this.s, ", episodeNumber=", this.t, ", parentShowBackendId=");
        b3.v(this.v, this.u, ", parentShowTmdbId=", ", parentShowTitle=", sb);
        return tb2.q(sb, this.w, ")");
    }

    public pz7(String str, wh9 wh9Var, boolean z, String str2, Integer num, String str3, String str4, String str5, Double d, String str6, Long l, String str7, Integer num2, vth vthVar, String str8, Integer num3, String str9, Integer num4, Integer num5, Integer num6, String str10, Integer num7, String str11) {
        str.getClass();
        wh9Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = wh9Var;
        this.c = z;
        this.d = str2;
        this.e = num;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = d;
        this.j = str6;
        this.k = l;
        this.l = str7;
        this.m = num2;
        this.n = vthVar;
        this.o = str8;
        this.p = num3;
        this.q = str9;
        this.r = num4;
        this.s = num5;
        this.t = num6;
        this.u = str10;
        this.v = num7;
        this.w = str11;
    }
}
