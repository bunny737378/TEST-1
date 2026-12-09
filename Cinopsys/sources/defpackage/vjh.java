package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vjh {
    public static final zj7[] B;
    public static final ujh Companion = new ujh();
    public final Long A;
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final String g;
    public final Double h;
    public final Integer i;
    public final List j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final amh o;
    public final zfh p;
    public final ijh q;
    public final boh r;
    public final ojh s;
    public final List t;
    public final String u;
    public final List v;
    public final List w;
    public final List x;
    public final String y;
    public final Long z;

    static {
        bdh bdhVar = new bdh((byte) 28);
        ip7 ip7Var = ip7.t;
        B = new zj7[]{null, null, null, null, null, null, null, null, null, e77.H(ip7Var, bdhVar), null, null, null, null, null, null, null, null, null, e77.H(ip7Var, new bdh((byte) 29)), null, e77.H(ip7Var, new sjh((byte) 0)), e77.H(ip7Var, new sjh((byte) 1)), e77.H(ip7Var, new sjh((byte) 2)), null, null, null};
    }

    public /* synthetic */ vjh(int i, int i2, String str, String str2, String str3, String str4, Integer num, String str5, Double d, Integer num2, List list, String str6, String str7, String str8, String str9, amh amhVar, zfh zfhVar, ijh ijhVar, boh bohVar, ojh ojhVar, List list2, String str10, List list3, List list4, List list5, String str11, Long l, Long l2) {
        if (5 != (i & 5)) {
            n7b.c0(i, 5, tjh.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        this.c = str2;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = d;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = list;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str6;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str7;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str8;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str9;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = amhVar;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = zfhVar;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = ijhVar;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = bohVar;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = ojhVar;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = list2;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = str10;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = list3;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = list4;
        }
        if ((8388608 & i) == 0) {
            this.x = null;
        } else {
            this.x = list5;
        }
        if ((16777216 & i) == 0) {
            this.y = null;
        } else {
            this.y = str11;
        }
        if ((33554432 & i) == 0) {
            this.z = null;
        } else {
            this.z = l;
        }
        if ((i & 67108864) == 0) {
            this.A = null;
        } else {
            this.A = l2;
        }
    }

    public static vjh b(vjh vjhVar, String str, String str2) {
        int i = vjhVar.a;
        String str3 = vjhVar.b;
        String str4 = vjhVar.d;
        Integer num = vjhVar.f;
        String str5 = vjhVar.g;
        Double d = vjhVar.h;
        Integer num2 = vjhVar.i;
        List list = vjhVar.j;
        String str6 = vjhVar.k;
        String str7 = vjhVar.l;
        String str8 = vjhVar.m;
        String str9 = vjhVar.n;
        amh amhVar = vjhVar.o;
        zfh zfhVar = vjhVar.p;
        ijh ijhVar = vjhVar.q;
        boh bohVar = vjhVar.r;
        ojh ojhVar = vjhVar.s;
        List list2 = vjhVar.t;
        String str10 = vjhVar.u;
        List list3 = vjhVar.v;
        List list4 = vjhVar.w;
        List list5 = vjhVar.x;
        String str11 = vjhVar.y;
        Long l = vjhVar.z;
        Long l2 = vjhVar.A;
        str.getClass();
        return new vjh(i, str3, str, str4, str2, num, str5, d, num2, list, str6, str7, str8, str9, amhVar, zfhVar, ijhVar, bohVar, ojhVar, list2, str10, list3, list4, list5, str11, l, l2);
    }

    public final String a(String str) {
        List list;
        Object next;
        List list2;
        Object next2;
        amh amhVar = this.o;
        if (amhVar != null && (list = amhVar.a) != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!e77.i(((tfh) next).a, str));
            tfh tfhVar = (tfh) next;
            if (tfhVar != null && (list2 = tfhVar.b) != null) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    String str2 = ((xlh) next2).a;
                    if (str2 != null && (!xcg.X0(str2))) {
                        break;
                    }
                }
                xlh xlhVar = (xlh) next2;
                if (xlhVar != null) {
                    return xlhVar.a;
                }
            }
        }
        return null;
    }

    public final String c() {
        return this.l;
    }

    public final zfh d() {
        return this.p;
    }

    public final List e() {
        List list = this.j;
        if (list == null) {
            return mp4.q;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((lih) it.next()).b);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vjh)) {
            return false;
        }
        vjh vjhVar = (vjh) obj;
        return this.a == vjhVar.a && e77.i(this.b, vjhVar.b) && e77.i(this.c, vjhVar.c) && e77.i(this.d, vjhVar.d) && e77.i(this.e, vjhVar.e) && e77.i(this.f, vjhVar.f) && e77.i(this.g, vjhVar.g) && e77.i(this.h, vjhVar.h) && e77.i(this.i, vjhVar.i) && e77.i(this.j, vjhVar.j) && e77.i(this.k, vjhVar.k) && e77.i(this.l, vjhVar.l) && e77.i(this.m, vjhVar.m) && e77.i(this.n, vjhVar.n) && e77.i(this.o, vjhVar.o) && e77.i(this.p, vjhVar.p) && e77.i(this.q, vjhVar.q) && e77.i(this.r, vjhVar.r) && e77.i(this.s, vjhVar.s) && e77.i(this.t, vjhVar.t) && e77.i(this.u, vjhVar.u) && e77.i(this.v, vjhVar.v) && e77.i(this.w, vjhVar.w) && e77.i(this.x, vjhVar.x) && e77.i(this.y, vjhVar.y) && e77.i(this.z, vjhVar.z) && e77.i(this.A, vjhVar.A);
    }

    public final String f() {
        return this.b;
    }

    public final String g() {
        return this.k;
    }

    public final Integer h() {
        return this.f;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iE = bjb.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.h;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List list = this.j;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.m;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.n;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        amh amhVar = this.o;
        int iHashCode13 = (iHashCode12 + (amhVar == null ? 0 : amhVar.hashCode())) * 31;
        zfh zfhVar = this.p;
        int iHashCode14 = (iHashCode13 + (zfhVar == null ? 0 : zfhVar.hashCode())) * 31;
        ijh ijhVar = this.q;
        int iHashCode15 = (iHashCode14 + (ijhVar == null ? 0 : ijhVar.hashCode())) * 31;
        boh bohVar = this.r;
        int iHashCode16 = (iHashCode15 + (bohVar == null ? 0 : bohVar.hashCode())) * 31;
        ojh ojhVar = this.s;
        int iHashCode17 = (iHashCode16 + (ojhVar == null ? 0 : ojhVar.hashCode())) * 31;
        List list2 = this.t;
        int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str9 = this.u;
        int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List list3 = this.v;
        int iHashCode20 = (iHashCode19 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.w;
        int iHashCode21 = (iHashCode20 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List list5 = this.x;
        int iHashCode22 = (iHashCode21 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str10 = this.y;
        int iHashCode23 = (iHashCode22 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Long l = this.z;
        int iHashCode24 = (iHashCode23 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.A;
        return iHashCode24 + (l2 != null ? l2.hashCode() : 0);
    }

    public final Integer i() {
        String str = this.g;
        if (str != null) {
            return edg.G0(10, xcg.x1(4, str));
        }
        return null;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbMovieDetails(id=", this.a, ", imdbId=", this.b, ", title=");
        tb2.A(sbS, this.c, ", originalTitle=", this.d, ", overview=");
        b3.v(this.f, this.e, ", runtime=", ", releaseDate=", sbS);
        fk2.z(sbS, this.g, ", voteAverage=", this.h, ", voteCount=");
        sbS.append(this.i);
        sbS.append(", genres=");
        sbS.append(this.j);
        sbS.append(", posterPath=");
        tb2.A(sbS, this.k, ", backdropPath=", this.l, ", tagline=");
        tb2.A(sbS, this.m, ", status=", this.n, ", releaseDates=");
        sbS.append(this.o);
        sbS.append(", credits=");
        sbS.append(this.p);
        sbS.append(", images=");
        sbS.append(this.q);
        sbS.append(", watchProviders=");
        sbS.append(this.r);
        sbS.append(", keywords=");
        sbS.append(this.s);
        sbS.append(", productionCompanies=");
        sbS.append(this.t);
        sbS.append(", originalLanguage=");
        b3.x(sbS, this.u, ", originCountry=", this.v, ", productionCountries=");
        b3.y(sbS, this.w, ", spokenLanguages=", this.x, ", homepage=");
        sbS.append(this.y);
        sbS.append(", budget=");
        sbS.append(this.z);
        sbS.append(", revenue=");
        sbS.append(this.A);
        sbS.append(")");
        return sbS.toString();
    }

    public vjh(int i, String str, String str2, String str3, String str4, Integer num, String str5, Double d, Integer num2, List list, String str6, String str7, String str8, String str9, amh amhVar, zfh zfhVar, ijh ijhVar, boh bohVar, ojh ojhVar, List list2, String str10, List list3, List list4, List list5, String str11, Long l, Long l2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = num;
        this.g = str5;
        this.h = d;
        this.i = num2;
        this.j = list;
        this.k = str6;
        this.l = str7;
        this.m = str8;
        this.n = str9;
        this.o = amhVar;
        this.p = zfhVar;
        this.q = ijhVar;
        this.r = bohVar;
        this.s = ojhVar;
        this.t = list2;
        this.u = str10;
        this.v = list3;
        this.w = list4;
        this.x = list5;
        this.y = str11;
        this.z = l;
        this.A = l2;
    }
}
