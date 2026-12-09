package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class gc5 {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final List g;
    public final Integer h;
    public final String i;
    public final boolean j;
    public final String k;
    public final Integer l;
    public final boolean m;
    public final String n;
    public final Double o;
    public final Integer p;
    public final String q;
    public final List r;
    public final List s;
    public final boolean t;
    public final ybe u;

    public gc5(String str, String str2, Integer num, String str3, String str4, String str5, List list, Integer num2, String str6, boolean z, String str7, Integer num3, boolean z2, String str8, Double d, Integer num4, String str9, List list2, List list3, boolean z3) {
        str.getClass();
        str2.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = list;
        this.h = num2;
        this.i = str6;
        this.j = z;
        this.k = str7;
        this.l = num3;
        this.m = z2;
        this.n = str8;
        this.o = d;
        this.p = num4;
        this.q = str9;
        this.r = list2;
        this.s = list3;
        this.t = z3;
        ybe ybeVar = new ybe();
        if (z3 || str5 != null) {
            ybeVar.add(qhb.w);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str10 = (String) it.next();
                qhb.q.getClass();
                str10.getClass();
                String lowerCase = xcg.y1(str10).toString().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                qhb qhbVar = qhb.t.contains(lowerCase) ? qhb.x : qhb.u.contains(lowerCase) ? qhb.y : qhb.v.contains(lowerCase) ? qhb.z : null;
                if (qhbVar != null) {
                    ybeVar.add(qhbVar);
                }
            }
        }
        this.u = ual.f(ybeVar);
    }

    public static gc5 a(gc5 gc5Var, String str, String str2, List list, boolean z, boolean z2, int i) {
        String str3 = (i & 1) != 0 ? gc5Var.a : str;
        String str4 = gc5Var.b;
        Integer num = gc5Var.c;
        String str5 = gc5Var.d;
        String str6 = gc5Var.e;
        String str7 = (i & 32) != 0 ? gc5Var.f : str2;
        List list2 = (i & 64) != 0 ? gc5Var.g : list;
        Integer num2 = gc5Var.h;
        String str8 = gc5Var.i;
        boolean z3 = gc5Var.j;
        String str9 = gc5Var.k;
        Integer num3 = gc5Var.l;
        boolean z4 = (i & 4096) != 0 ? gc5Var.m : z;
        String str10 = gc5Var.n;
        Double d = gc5Var.o;
        Integer num4 = gc5Var.p;
        String str11 = gc5Var.q;
        List list3 = gc5Var.r;
        List list4 = gc5Var.s;
        boolean z5 = (i & 524288) != 0 ? gc5Var.t : z2;
        gc5Var.getClass();
        str3.getClass();
        str4.getClass();
        list3.getClass();
        return new gc5(str3, str4, num, str5, str6, str7, list2, num2, str8, z3, str9, num3, z4, str10, d, num4, str11, list3, list4, z5);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final Integer d() {
        return this.l;
    }

    public final Integer e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc5)) {
            return false;
        }
        gc5 gc5Var = (gc5) obj;
        return e77.i(this.a, gc5Var.a) && e77.i(this.b, gc5Var.b) && e77.i(this.c, gc5Var.c) && e77.i(this.d, gc5Var.d) && e77.i(this.e, gc5Var.e) && e77.i(this.f, gc5Var.f) && e77.i(this.g, gc5Var.g) && e77.i(this.h, gc5Var.h) && e77.i(this.i, gc5Var.i) && this.j == gc5Var.j && e77.i(this.k, gc5Var.k) && e77.i(this.l, gc5Var.l) && this.m == gc5Var.m && e77.i(this.n, gc5Var.n) && e77.i(this.o, gc5Var.o) && e77.i(this.p, gc5Var.p) && e77.i(this.q, gc5Var.q) && e77.i(this.r, gc5Var.r) && e77.i(this.s, gc5Var.s) && this.t == gc5Var.t;
    }

    public final boolean f() {
        return this.j;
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
        List list = this.g;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.i;
        int iD = tb2.d((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.j);
        String str5 = this.k;
        int iHashCode7 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.l;
        int iD2 = tb2.d((iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.m);
        String str6 = this.n;
        int iHashCode8 = (iD2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d = this.o;
        int iHashCode9 = (iHashCode8 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num4 = this.p;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.q;
        int iF = bjb.f((iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.r);
        List list2 = this.s;
        return Boolean.hashCode(this.t) + ((iF + (list2 != null ? list2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("FilmographyItem(backendId=", this.a, ", title=", this.b, ", year=");
        fk2.v(this.c, ", posterUrl=", this.d, ", fanartUrl=", sbT);
        tb2.A(sbT, this.e, ", character=", this.f, ", jobs=");
        sbT.append(this.g);
        sbT.append(", episodeCount=");
        sbT.append(this.h);
        sbT.append(", network=");
        bvc.x(this.i, ", isMovie=", ", releaseDate=", sbT, this.j);
        b3.v(this.l, this.k, ", tmdbId=", ", isAnime=", sbT);
        bjb.A(", overview=", this.n, ", rating=", sbT, this.m);
        sbT.append(this.o);
        sbT.append(", runtime=");
        sbT.append(this.p);
        sbT.append(", certification=");
        b3.x(sbT, this.q, ", genres=", this.r, ", posterColors=");
        sbT.append(this.s);
        sbT.append(", acted=");
        sbT.append(this.t);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ gc5(String str, String str2, Integer num, String str3, String str4, String str5, List list, Integer num2, String str6, boolean z, String str7, Integer num3, String str8, Double d, Integer num4, String str9, List list2, List list3, boolean z2, int i) {
        this(str, str2, num, str3, (i & 16) != 0 ? null : str4, str5, list, num2, str6, z, str7, num3, false, str8, (i & 16384) != 0 ? null : d, (32768 & i) != 0 ? null : num4, (65536 & i) != 0 ? null : str9, (131072 & i) != 0 ? mp4.q : list2, (262144 & i) != 0 ? null : list3, (i & 524288) != 0 ? false : z2);
    }
}
