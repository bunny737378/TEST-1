package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cnh {
    public static final bnh Companion = new bnh();
    public static final zj7[] K;
    public final List A;
    public final List B;
    public final List C;
    public final String D;
    public final String E;
    public final List F;
    public final List G;
    public final fnh H;
    public final fgh I;
    public final fgh J;
    public final int a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;
    public final List f;
    public final String g;
    public final String h;
    public final Double i;
    public final Integer j;
    public final List k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final List p;
    public final Integer q;
    public final Integer r;
    public final kfh s;
    public final zfh t;
    public final keh u;
    public final ijh v;
    public final boh w;
    public final rjh x;
    public final List y;
    public final String z;

    static {
        sjh sjhVar = new sjh((byte) 17);
        ip7 ip7Var = ip7.t;
        K = new zj7[]{null, null, null, e77.H(ip7Var, sjhVar), null, e77.H(ip7Var, new sjh((byte) 18)), null, null, null, null, e77.H(ip7Var, new sjh((byte) 19)), null, null, null, null, e77.H(ip7Var, new sjh((byte) 20)), null, null, null, null, null, null, null, null, e77.H(ip7Var, new sjh((byte) 21)), null, e77.H(ip7Var, new sjh((byte) 22)), e77.H(ip7Var, new sjh((byte) 23)), e77.H(ip7Var, new sjh((byte) 24)), null, null, e77.H(ip7Var, new sjh((byte) 25)), e77.H(ip7Var, new sjh((byte) 26)), null, null, null};
    }

    public /* synthetic */ cnh(int i, int i2, int i3, String str, String str2, List list, String str3, List list2, String str4, String str5, Double d, Integer num, List list3, String str6, String str7, String str8, String str9, List list4, Integer num2, Integer num3, kfh kfhVar, zfh zfhVar, keh kehVar, ijh ijhVar, boh bohVar, rjh rjhVar, List list5, String str10, List list6, List list7, List list8, String str11, String str12, List list9, List list10, fnh fnhVar, fgh fghVar, fgh fghVar2) {
        if (3 != (i & 3)) {
            n7b.a0(new int[]{i, i2}, new int[]{3, 0}, anh.a.e());
            throw null;
        }
        this.a = i3;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = list2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = d;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = list3;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str6;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str7;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str8;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str9;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = list4;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = num2;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = num3;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = kfhVar;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = zfhVar;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = kehVar;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = ijhVar;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = bohVar;
        }
        if ((8388608 & i) == 0) {
            this.x = null;
        } else {
            this.x = rjhVar;
        }
        if ((16777216 & i) == 0) {
            this.y = null;
        } else {
            this.y = list5;
        }
        if ((33554432 & i) == 0) {
            this.z = null;
        } else {
            this.z = str10;
        }
        if ((67108864 & i) == 0) {
            this.A = null;
        } else {
            this.A = list6;
        }
        if ((134217728 & i) == 0) {
            this.B = null;
        } else {
            this.B = list7;
        }
        if ((268435456 & i) == 0) {
            this.C = null;
        } else {
            this.C = list8;
        }
        if ((536870912 & i) == 0) {
            this.D = null;
        } else {
            this.D = str11;
        }
        if ((1073741824 & i) == 0) {
            this.E = null;
        } else {
            this.E = str12;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.F = null;
        } else {
            this.F = list9;
        }
        if ((i2 & 1) == 0) {
            this.G = null;
        } else {
            this.G = list10;
        }
        if ((i2 & 2) == 0) {
            this.H = null;
        } else {
            this.H = fnhVar;
        }
        if ((i2 & 4) == 0) {
            this.I = null;
        } else {
            this.I = fghVar;
        }
        if ((i2 & 8) == 0) {
            this.J = null;
        } else {
            this.J = fghVar2;
        }
    }

    public final String a(String str) {
        List list;
        Object next;
        String str2;
        kfh kfhVar = this.s;
        if (kfhVar != null && (list = kfhVar.a) != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!e77.i(((hfh) next).a, str));
            hfh hfhVar = (hfh) next;
            if (hfhVar != null && (str2 = hfhVar.b) != null && !xcg.X0(str2)) {
                return str2;
            }
        }
        return null;
    }

    public final keh b() {
        return this.u;
    }

    public final String c() {
        return this.m;
    }

    public final zfh d() {
        return this.t;
    }

    public final List e() {
        List list = this.k;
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
        if (!(obj instanceof cnh)) {
            return false;
        }
        cnh cnhVar = (cnh) obj;
        return this.a == cnhVar.a && e77.i(this.b, cnhVar.b) && e77.i(this.c, cnhVar.c) && e77.i(this.d, cnhVar.d) && e77.i(this.e, cnhVar.e) && e77.i(this.f, cnhVar.f) && e77.i(this.g, cnhVar.g) && e77.i(this.h, cnhVar.h) && e77.i(this.i, cnhVar.i) && e77.i(this.j, cnhVar.j) && e77.i(this.k, cnhVar.k) && e77.i(this.l, cnhVar.l) && e77.i(this.m, cnhVar.m) && e77.i(this.n, cnhVar.n) && e77.i(this.o, cnhVar.o) && e77.i(this.p, cnhVar.p) && e77.i(this.q, cnhVar.q) && e77.i(this.r, cnhVar.r) && e77.i(this.s, cnhVar.s) && e77.i(this.t, cnhVar.t) && e77.i(this.u, cnhVar.u) && e77.i(this.v, cnhVar.v) && e77.i(this.w, cnhVar.w) && e77.i(this.x, cnhVar.x) && e77.i(this.y, cnhVar.y) && e77.i(this.z, cnhVar.z) && e77.i(this.A, cnhVar.A) && e77.i(this.B, cnhVar.B) && e77.i(this.C, cnhVar.C) && e77.i(this.D, cnhVar.D) && e77.i(this.E, cnhVar.E) && e77.i(this.F, cnhVar.F) && e77.i(this.G, cnhVar.G) && e77.i(this.H, cnhVar.H) && e77.i(this.I, cnhVar.I) && e77.i(this.J, cnhVar.J);
    }

    public final String f() {
        return this.b;
    }

    public final Integer g() {
        return this.r;
    }

    public final String h() {
        return this.l;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.d;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list2 = this.f;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.i;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        List list3 = this.k;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.n;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.o;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List list4 = this.p;
        int iHashCode14 = (iHashCode13 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num2 = this.q;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.r;
        int iHashCode16 = (iHashCode15 + (num3 == null ? 0 : num3.hashCode())) * 31;
        kfh kfhVar = this.s;
        int iHashCode17 = (iHashCode16 + (kfhVar == null ? 0 : kfhVar.hashCode())) * 31;
        zfh zfhVar = this.t;
        int iHashCode18 = (iHashCode17 + (zfhVar == null ? 0 : zfhVar.hashCode())) * 31;
        keh kehVar = this.u;
        int iHashCode19 = (iHashCode18 + (kehVar == null ? 0 : kehVar.hashCode())) * 31;
        ijh ijhVar = this.v;
        int iHashCode20 = (iHashCode19 + (ijhVar == null ? 0 : ijhVar.hashCode())) * 31;
        boh bohVar = this.w;
        int iHashCode21 = (iHashCode20 + (bohVar == null ? 0 : bohVar.hashCode())) * 31;
        rjh rjhVar = this.x;
        int iHashCode22 = (iHashCode21 + (rjhVar == null ? 0 : rjhVar.hashCode())) * 31;
        List list5 = this.y;
        int iHashCode23 = (iHashCode22 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str9 = this.z;
        int iHashCode24 = (iHashCode23 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List list6 = this.A;
        int iHashCode25 = (iHashCode24 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List list7 = this.B;
        int iHashCode26 = (iHashCode25 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List list8 = this.C;
        int iHashCode27 = (iHashCode26 + (list8 == null ? 0 : list8.hashCode())) * 31;
        String str10 = this.D;
        int iHashCode28 = (iHashCode27 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.E;
        int iHashCode29 = (iHashCode28 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List list9 = this.F;
        int iHashCode30 = (iHashCode29 + (list9 == null ? 0 : list9.hashCode())) * 31;
        List list10 = this.G;
        int iHashCode31 = (iHashCode30 + (list10 == null ? 0 : list10.hashCode())) * 31;
        fnh fnhVar = this.H;
        int iHashCode32 = (iHashCode31 + (fnhVar == null ? 0 : fnhVar.hashCode())) * 31;
        fgh fghVar = this.I;
        int iHashCode33 = (iHashCode32 + (fghVar == null ? 0 : fghVar.hashCode())) * 31;
        fgh fghVar2 = this.J;
        return iHashCode33 + (fghVar2 != null ? fghVar2.hashCode() : 0);
    }

    public final List i() {
        return this.G;
    }

    public final Integer j() {
        String str = this.g;
        if (str != null) {
            return edg.G0(10, xcg.x1(4, str));
        }
        return null;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbShowDetails(id=", this.a, ", name=", this.b, ", originalName=");
        b3.x(sbS, this.c, ", languages=", this.d, ", overview=");
        b3.x(sbS, this.e, ", episodeRunTime=", this.f, ", firstAirDate=");
        tb2.A(sbS, this.g, ", lastAirDate=", this.h, ", voteAverage=");
        sbS.append(this.i);
        sbS.append(", voteCount=");
        sbS.append(this.j);
        sbS.append(", genres=");
        sbS.append(this.k);
        sbS.append(", posterPath=");
        sbS.append(this.l);
        sbS.append(", backdropPath=");
        tb2.A(sbS, this.m, ", tagline=", this.n, ", status=");
        b3.x(sbS, this.o, ", networks=", this.p, ", numberOfSeasons=");
        fk2.y(sbS, this.q, ", numberOfEpisodes=", this.r, ", contentRatings=");
        sbS.append(this.s);
        sbS.append(", credits=");
        sbS.append(this.t);
        sbS.append(", aggregateCredits=");
        sbS.append(this.u);
        sbS.append(", images=");
        sbS.append(this.v);
        sbS.append(", watchProviders=");
        sbS.append(this.w);
        sbS.append(", keywords=");
        sbS.append(this.x);
        sbS.append(", productionCompanies=");
        sbS.append(this.y);
        sbS.append(", originalLanguage=");
        sbS.append(this.z);
        sbS.append(", originCountry=");
        b3.y(sbS, this.A, ", productionCountries=", this.B, ", spokenLanguages=");
        sbS.append(this.C);
        sbS.append(", homepage=");
        sbS.append(this.D);
        sbS.append(", type=");
        b3.x(sbS, this.E, ", createdBy=", this.F, ", seasons=");
        sbS.append(this.G);
        sbS.append(", externalIds=");
        sbS.append(this.H);
        sbS.append(", nextEpisodeToAir=");
        sbS.append(this.I);
        sbS.append(", lastEpisodeToAir=");
        sbS.append(this.J);
        sbS.append(")");
        return sbS.toString();
    }

    public cnh(int i, String str, String str2, List list, String str3, List list2, String str4, String str5, Double d, Integer num, List list3, String str6, String str7, String str8, String str9, List list4, Integer num2, Integer num3, kfh kfhVar, zfh zfhVar, keh kehVar, ijh ijhVar, boh bohVar, rjh rjhVar, List list5, String str10, List list6, List list7, List list8, String str11, String str12, List list9, List list10, fnh fnhVar, fgh fghVar, fgh fghVar2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = str3;
        this.f = list2;
        this.g = str4;
        this.h = str5;
        this.i = d;
        this.j = num;
        this.k = list3;
        this.l = str6;
        this.m = str7;
        this.n = str8;
        this.o = str9;
        this.p = list4;
        this.q = num2;
        this.r = num3;
        this.s = kfhVar;
        this.t = zfhVar;
        this.u = kehVar;
        this.v = ijhVar;
        this.w = bohVar;
        this.x = rjhVar;
        this.y = list5;
        this.z = str10;
        this.A = list6;
        this.B = list7;
        this.C = list8;
        this.D = str11;
        this.E = str12;
        this.F = list9;
        this.G = list10;
        this.H = fnhVar;
        this.I = fghVar;
        this.J = fghVar2;
    }
}
