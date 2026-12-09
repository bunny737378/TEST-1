package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mj3 {
    public static final lj3 Companion = new lj3();
    public static final zj7[] u = {null, e77.H(ip7.t, new k23(11)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final String a;
    public final wh9 b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final Integer g;
    public final String h;
    public final String i;
    public final String j;
    public final Integer k;
    public final String l;
    public final Double m;
    public final String n;
    public final Integer o;
    public final Integer p;
    public final String q;
    public final long r;
    public final String s;
    public final boolean t;

    public /* synthetic */ mj3(int i, String str, wh9 wh9Var, String str2, Integer num, Integer num2, String str3, Integer num3, String str4, String str5, String str6, Integer num4, String str7, Double d, String str8, Integer num5, Integer num6, String str9, long j, String str10, boolean z) {
        if (65795 != (i & 65795)) {
            n7b.c0(i, 65795, kj3.a.e());
            throw null;
        }
        this.a = str;
        this.b = wh9Var;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
        this.i = str5;
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str6;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num4;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str7;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = d;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str8;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num5;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = num6;
        }
        this.q = str9;
        this.r = (131072 & i) == 0 ? 0L : j;
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = str10;
        }
        this.t = (i & 524288) == 0 ? false : z;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj3)) {
            return false;
        }
        mj3 mj3Var = (mj3) obj;
        return e77.i(this.a, mj3Var.a) && this.b == mj3Var.b && e77.i(this.c, mj3Var.c) && e77.i(this.d, mj3Var.d) && e77.i(this.e, mj3Var.e) && e77.i(this.f, mj3Var.f) && e77.i(this.g, mj3Var.g) && e77.i(this.h, mj3Var.h) && e77.i(this.i, mj3Var.i) && e77.i(this.j, mj3Var.j) && e77.i(this.k, mj3Var.k) && e77.i(this.l, mj3Var.l) && e77.i(this.m, mj3Var.m) && e77.i(this.n, mj3Var.n) && e77.i(this.o, mj3Var.o) && e77.i(this.p, mj3Var.p) && e77.i(this.q, mj3Var.q) && this.r == mj3Var.r && e77.i(this.s, mj3Var.s) && this.t == mj3Var.t;
    }

    public final int hashCode() {
        int iE = fk2.e(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.g;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.h;
        int iE2 = bjb.e((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.i);
        String str4 = this.j;
        int iHashCode6 = (iE2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d = this.m;
        int iHashCode9 = (iHashCode8 + (d == null ? 0 : d.hashCode())) * 31;
        String str6 = this.n;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num5 = this.o;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.p;
        int iD = bjb.d(bjb.e((iHashCode11 + (num6 == null ? 0 : num6.hashCode())) * 31, 31, this.q), 31, this.r);
        String str7 = this.s;
        return Boolean.hashCode(this.t) + ((iD + (str7 != null ? str7.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomListItemBackup(listLocalId=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", backendId=");
        b3.v(this.d, this.c, ", traktId=", ", tmdbId=", sb);
        fk2.v(this.e, ", imdbId=", this.f, ", tvdbId=", sb);
        fk2.v(this.g, ", slug=", this.h, ", title=", sb);
        tb2.A(sb, this.i, ", posterUrl=", this.j, ", year=");
        fk2.v(this.k, ", overview=", this.l, ", rating=", sb);
        sb.append(this.m);
        sb.append(", releaseDate=");
        sb.append(this.n);
        sb.append(", seasonNumber=");
        fk2.y(sb, this.o, ", episodeNumber=", this.p, ", listedAt=");
        sb.append(this.q);
        sb.append(", rank=");
        sb.append(this.r);
        sb.append(", listItemId=");
        sb.append(this.s);
        sb.append(", isAnime=");
        sb.append(this.t);
        sb.append(")");
        return sb.toString();
    }

    public mj3(String str, wh9 wh9Var, String str2, Integer num, String str3, Integer num2, String str4, String str5, String str6, Integer num3, String str7, Double d, String str8, Integer num4, Integer num5, String str9, long j, String str10, boolean z) {
        str.getClass();
        wh9Var.getClass();
        str5.getClass();
        str9.getClass();
        this.a = str;
        this.b = wh9Var;
        this.c = str2;
        this.d = null;
        this.e = num;
        this.f = str3;
        this.g = num2;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = num3;
        this.l = str7;
        this.m = d;
        this.n = str8;
        this.o = num4;
        this.p = num5;
        this.q = str9;
        this.r = j;
        this.s = str10;
        this.t = z;
    }
}
