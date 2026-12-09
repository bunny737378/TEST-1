package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ngf {
    public static final mgf Companion = new mgf();
    public static final zj7[] q;
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final Integer e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final List j;
    public final String k;
    public final String l;
    public final List m;
    public final iqf n;
    public final xaf o;
    public final List p;

    static {
        b4f b4fVar = new b4f((byte) 21);
        ip7 ip7Var = ip7.t;
        q = new zj7[]{null, null, null, null, null, null, null, null, null, e77.H(ip7Var, b4fVar), null, null, e77.H(ip7Var, new b4f((byte) 22)), null, null, e77.H(ip7Var, new b4f((byte) 23))};
    }

    public /* synthetic */ ngf(int i, String str, String str2, Integer num, String str3, Integer num2, String str4, String str5, String str6, String str7, List list, String str8, String str9, List list2, iqf iqfVar, xaf xafVar, List list3) {
        if (16385 != (i & 16385)) {
            n7b.c0(i, 16385, lgf.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = list;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str8;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str9;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = list2;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = iqfVar;
        }
        this.o = xafVar;
        this.p = (i & 32768) == 0 ? mp4.q : list3;
    }

    public final xaf a() {
        return this.o;
    }

    public final iqf b() {
        return this.n;
    }

    public final String c() {
        return this.d;
    }

    public final Integer d() {
        return this.e;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ngf)) {
            return false;
        }
        ngf ngfVar = (ngf) obj;
        return e77.i(this.a, ngfVar.a) && e77.i(this.b, ngfVar.b) && e77.i(this.c, ngfVar.c) && e77.i(this.d, ngfVar.d) && e77.i(this.e, ngfVar.e) && e77.i(this.f, ngfVar.f) && e77.i(this.g, ngfVar.g) && e77.i(this.h, ngfVar.h) && e77.i(this.i, ngfVar.i) && e77.i(this.j, ngfVar.j) && e77.i(this.k, ngfVar.k) && e77.i(this.l, ngfVar.l) && e77.i(this.m, ngfVar.m) && e77.i(this.n, ngfVar.n) && e77.i(this.o, ngfVar.o) && e77.i(this.p, ngfVar.p);
    }

    public final String f() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List list = this.j;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.l;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List list2 = this.m;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        iqf iqfVar = this.n;
        return this.p.hashCode() + ((this.o.hashCode() + ((iHashCode13 + (iqfVar != null ? iqfVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklMovieDetailDto(title=", this.a, ", type=", this.b, ", year=");
        fk2.v(this.c, ", released=", this.d, ", runtime=", sbT);
        fk2.v(this.e, ", status=", this.f, ", certification=", sbT);
        tb2.A(sbT, this.g, ", country=", this.h, ", overview=");
        b3.x(sbT, this.i, ", genres=", this.j, ", poster=");
        tb2.A(sbT, this.k, ", fanart=", this.l, ", trailers=");
        sbT.append(this.m);
        sbT.append(", ratings=");
        sbT.append(this.n);
        sbT.append(", ids=");
        sbT.append(this.o);
        sbT.append(", usersRecommendations=");
        sbT.append(this.p);
        sbT.append(")");
        return sbT.toString();
    }
}
