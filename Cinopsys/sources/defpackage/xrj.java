package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xrj {
    public final wh9 a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;
    public final String i;
    public final Integer j;
    public final Integer k;
    public final Integer l;
    public final String m;
    public final String n;
    public final String o;
    public final long p;
    public final String q;
    public final Integer r;

    public xrj(wh9 wh9Var, String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, String str6, Integer num3, Integer num4, Integer num5, String str7, String str8, String str9, long j, String str10, Integer num6) {
        str.getClass();
        this.a = wh9Var;
        this.b = str;
        this.c = str2;
        this.d = num;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = num2;
        this.i = str6;
        this.j = num3;
        this.k = num4;
        this.l = num5;
        this.m = str7;
        this.n = str8;
        this.o = str9;
        this.p = j;
        this.q = str10;
        this.r = num6;
    }

    public final Integer a() {
        return this.l;
    }

    public final String b() {
        return this.i;
    }

    public final String c() {
        return this.a + ":" + this.b;
    }

    public final String d() {
        return this.o;
    }

    public final String e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xrj)) {
            return false;
        }
        xrj xrjVar = (xrj) obj;
        return this.a == xrjVar.a && e77.i(this.b, xrjVar.b) && this.c.equals(xrjVar.c) && e77.i(this.d, xrjVar.d) && e77.i(this.e, xrjVar.e) && e77.i(this.f, xrjVar.f) && e77.i(this.g, xrjVar.g) && e77.i(this.h, xrjVar.h) && e77.i(this.i, xrjVar.i) && e77.i(this.j, xrjVar.j) && e77.i(this.k, xrjVar.k) && e77.i(this.l, xrjVar.l) && e77.i(this.m, xrjVar.m) && e77.i(this.n, xrjVar.n) && e77.i(this.o, xrjVar.o) && this.p == xrjVar.p && e77.i(this.q, xrjVar.q) && e77.i(this.r, xrjVar.r);
    }

    public final String f() {
        return this.m;
    }

    public final String g() {
        return this.n;
    }

    public final String h() {
        return this.e;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.j;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.l;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.n;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.o;
        int iD = bjb.d((iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.p);
        String str8 = this.q;
        int iHashCode12 = (iD + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num6 = this.r;
        return iHashCode12 + (num6 != null ? num6.hashCode() : 0);
    }

    public final long i() {
        return this.p;
    }

    public final String j() {
        return this.g;
    }

    public final Integer k() {
        return this.r;
    }

    public final Integer l() {
        return this.k;
    }

    public final Integer m() {
        return this.h;
    }

    public final Integer n() {
        return this.j;
    }

    public final pb8 o(String str, String str2) {
        str.getClass();
        String str3 = this.q;
        return new pb8(str, this.a, this.b, this.c, this.e, this.d, this.f, (Double) null, this.g, this.r, this.k, this.l, str3 == null ? str2 : str3, this.p, this.o, this.i, this.h, (String) null, this.j, false, this.m, (Integer) null, this.n, 5505281);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrMember(mediaType=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", title=");
        b3.v(this.d, this.c, ", year=", ", posterUrl=", sb);
        tb2.A(sb, this.e, ", overview=", this.f, ", releaseDate=");
        b3.v(this.h, this.g, ", tmdbId=", ", imdbId=", sb);
        b3.v(this.j, this.i, ", tvdbId=", ", seasonNumber=", sb);
        fk2.y(sb, this.k, ", episodeNumber=", this.l, ", parentShowBackendId=");
        tb2.A(sb, this.m, ", parentShowTitle=", this.n, ", listItemId=");
        sb.append(this.o);
        sb.append(", rank=");
        sb.append(this.p);
        sb.append(", listedAt=");
        sb.append(this.q);
        sb.append(", runtime=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }
}
