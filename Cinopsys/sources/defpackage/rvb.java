package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rvb {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final Double h;
    public final Integer i;
    public final String j;
    public final Integer k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final String o;
    public final List p;

    public /* synthetic */ rvb(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Double d, Integer num3, String str6, Integer num4, boolean z, boolean z2, boolean z3, String str7, List list, int i) {
        this(str, str2, num, str3, (i & 16) != 0 ? null : str4, str5, num2, d, num3, str6, (i & 1024) != 0 ? null : num4, z, (i & 4096) != 0 ? false : z2, (i & 8192) != 0 ? false : z3, str7, (i & 32768) != 0 ? mp4.q : list);
    }

    public static rvb a(rvb rvbVar, String str, String str2, String str3, String str4, int i) {
        String str5 = rvbVar.a;
        String str6 = (i & 2) != 0 ? rvbVar.b : str;
        Integer num = rvbVar.c;
        String str7 = (i & 32) != 0 ? rvbVar.f : str4;
        Integer num2 = rvbVar.g;
        Double d = rvbVar.h;
        Integer num3 = rvbVar.i;
        String str8 = rvbVar.j;
        Integer num4 = rvbVar.k;
        boolean z = rvbVar.l;
        boolean z2 = rvbVar.m;
        boolean z3 = rvbVar.n;
        String str9 = rvbVar.o;
        List list = rvbVar.p;
        rvbVar.getClass();
        str5.getClass();
        str6.getClass();
        list.getClass();
        return new rvb(str5, str6, num, str2, str3, str7, num2, d, num3, str8, num4, z, z2, z3, str9, list);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.f;
    }

    public final String e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rvb)) {
            return false;
        }
        rvb rvbVar = (rvb) obj;
        return e77.i(this.a, rvbVar.a) && e77.i(this.b, rvbVar.b) && e77.i(this.c, rvbVar.c) && e77.i(this.d, rvbVar.d) && e77.i(this.e, rvbVar.e) && e77.i(this.f, rvbVar.f) && e77.i(this.g, rvbVar.g) && e77.i(this.h, rvbVar.h) && e77.i(this.i, rvbVar.i) && e77.i(this.j, rvbVar.j) && e77.i(this.k, rvbVar.k) && this.l == rvbVar.l && this.m == rvbVar.m && this.n == rvbVar.n && e77.i(this.o, rvbVar.o) && e77.i(this.p, rvbVar.p);
    }

    public final boolean f() {
        return this.l;
    }

    public final l1i g() {
        yyh yyhVar = new yyh(ul8.c0(this.a), 114, this.i, null, this.j);
        List list = this.p;
        List list2 = !list.isEmpty() ? list : null;
        String str = this.d;
        return new l1i(this.b, this.c, yyhVar, this.f, this.g, this.h, list2, str != null ? new bzh(125, null, bn1.N(xcg.f1(str, "https://")), null) : null, this.o, 128842696);
    }

    public final hai h() {
        yyh yyhVar = new yyh(ul8.c0(this.a), 114, this.i, null, this.j);
        List list = this.p;
        List list2 = !list.isEmpty() ? list : null;
        String str = this.d;
        return new hai(this.b, this.c, yyhVar, this.f, this.g, this.h, list2, str != null ? new bzh(125, null, bn1.N(xcg.f1(str, "https://")), null) : null, this.o, this.k, 254671816);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.h;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.k;
        int iD = tb2.d(tb2.d(tb2.d((iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31, 31, this.l), 31, this.m), 31, this.n);
        String str5 = this.o;
        return this.p.hashCode() + ((iD + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ProfileMediaItem(backendId=", this.a, ", title=", this.b, ", year=");
        fk2.v(this.c, ", posterUrl=", this.d, ", fanartUrl=", sbT);
        tb2.A(sbT, this.e, ", overview=", this.f, ", runtime=");
        fk2.x(sbT, this.g, ", rating=", this.h, ", tmdbId=");
        fk2.v(this.i, ", imdbId=", this.j, ", airedEpisodes=", sbT);
        sbT.append(this.k);
        sbT.append(", isShow=");
        sbT.append(this.l);
        sbT.append(", isAnime=");
        ee6.t(sbT, this.m, ", isAnimeFilm=", this.n, ", releaseDate=");
        sbT.append(this.o);
        sbT.append(", genres=");
        sbT.append(this.p);
        sbT.append(")");
        return sbT.toString();
    }

    public rvb(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Double d, Integer num3, String str6, Integer num4, boolean z, boolean z2, boolean z3, String str7, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = num2;
        this.h = d;
        this.i = num3;
        this.j = str6;
        this.k = num4;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = str7;
        this.p = list;
    }
}
