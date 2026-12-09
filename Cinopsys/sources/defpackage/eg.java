package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eg {
    public final String a;
    public final fg b;
    public final gg c;
    public final String d;
    public final Integer e;
    public final String f;
    public final Integer g;
    public final String h;
    public final String i;
    public final Integer j;
    public final Integer k;
    public final String l;
    public final String m;
    public final String n;
    public final Integer o;
    public final mui p;

    public eg(String str, fg fgVar, gg ggVar, String str2, Integer num, String str3, Integer num2, String str4, String str5, Integer num3, Integer num4, String str6, String str7, String str8, Integer num5, mui muiVar, int i) {
        num2 = (i & 64) != 0 ? null : num2;
        String str9 = (i & 2048) != 0 ? null : str6;
        String str10 = (i & 4096) != 0 ? null : str7;
        mui muiVar2 = (i & 32768) == 0 ? muiVar : null;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str8.getClass();
        this.a = str;
        this.b = fgVar;
        this.c = ggVar;
        this.d = str2;
        this.e = num;
        this.f = str3;
        this.g = num2;
        this.h = str4;
        this.i = str5;
        this.j = num3;
        this.k = num4;
        this.l = str9;
        this.m = str10;
        this.n = str8;
        this.o = num5;
        this.p = muiVar2;
    }

    public final String a() {
        return this.d;
    }

    public final gg b() {
        return this.c;
    }

    public final fg c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eg)) {
            return false;
        }
        eg egVar = (eg) obj;
        return e77.i(this.a, egVar.a) && this.b.equals(egVar.b) && this.c == egVar.c && e77.i(this.d, egVar.d) && e77.i(this.e, egVar.e) && e77.i(this.f, egVar.f) && e77.i(this.g, egVar.g) && e77.i(this.h, egVar.h) && e77.i(this.i, egVar.i) && e77.i(this.j, egVar.j) && e77.i(this.k, egVar.k) && e77.i(this.l, egVar.l) && e77.i(this.m, egVar.m) && e77.i(this.n, egVar.n) && e77.i(this.o, egVar.o) && e77.i(this.p, egVar.p);
    }

    public final int hashCode() {
        int iE = bjb.e((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
        Integer num = this.e;
        int iE2 = bjb.e((iE + (num == null ? 0 : num.hashCode())) * 31, 31, this.f);
        Integer num2 = this.g;
        int iHashCode = (iE2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.j;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.l;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.m;
        int iE3 = bjb.e((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.n);
        Integer num5 = this.o;
        int iHashCode7 = (iE3 + (num5 == null ? 0 : num5.hashCode())) * 31;
        mui muiVar = this.p;
        return iHashCode7 + (muiVar != null ? muiVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityFeedItem(id=");
        sb.append(this.a);
        sb.append(", user=");
        sb.append(this.b);
        sb.append(", mediaType=");
        sb.append(this.c);
        sb.append(", backendId=");
        sb.append(this.d);
        sb.append(", tmdbId=");
        fk2.v(this.e, ", title=", this.f, ", year=", sb);
        fk2.v(this.g, ", posterUrl=", this.h, ", backdropUrl=", sb);
        b3.v(this.j, this.i, ", seasonNumber=", ", episodeNumber=", sb);
        fk2.v(this.k, ", episodeTitle=", this.l, ", subtitle=", sb);
        tb2.A(sb, this.m, ", watchedAt=", this.n, ", rating=");
        sb.append(this.o);
        sb.append(", raw=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
