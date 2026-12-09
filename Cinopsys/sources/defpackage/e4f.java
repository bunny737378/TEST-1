package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e4f {
    public static final zj7[] B;
    public static final d4f Companion = new d4f();
    public final List A;
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final Integer j;
    public final Integer k;
    public final String l;
    public final String m;
    public final String n;
    public final List o;
    public final u3f p;
    public final String q;
    public final List r;
    public final String s;
    public final String t;
    public final List u;
    public final iqf v;
    public final xaf w;
    public final List x;
    public final List y;
    public final List z;

    static {
        s1e s1eVar = new s1e((byte) 28);
        ip7 ip7Var = ip7.t;
        B = new zj7[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7Var, s1eVar), null, null, e77.H(ip7Var, new s1e((byte) 29)), null, null, e77.H(ip7Var, new b4f((byte) 0)), null, null, e77.H(ip7Var, new b4f((byte) 1)), e77.H(ip7Var, new b4f((byte) 2)), e77.H(ip7Var, new b4f((byte) 3)), e77.H(ip7Var, new b4f((byte) 4))};
    }

    public /* synthetic */ e4f(int i, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, Integer num2, Integer num3, String str9, String str10, String str11, List list, u3f u3fVar, String str12, List list2, String str13, String str14, List list3, iqf iqfVar, xaf xafVar, List list4, List list5, List list6, List list7) {
        if (4194305 != (i & 4194305)) {
            n7b.c0(i, 4194305, c4f.a.e());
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
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str7;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str8;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num3;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str9;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str10;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str11;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = list;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = u3fVar;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str12;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = list2;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = str13;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = str14;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = list3;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = iqfVar;
        }
        this.w = xafVar;
        if ((8388608 & i) == 0) {
            this.x = null;
        } else {
            this.x = list4;
        }
        if ((16777216 & i) == 0) {
            this.y = null;
        } else {
            this.y = list5;
        }
        if ((33554432 & i) == 0) {
            this.z = null;
        } else {
            this.z = list6;
        }
        this.A = (i & 67108864) == 0 ? mp4.q : list7;
    }

    public final u3f a() {
        return this.p;
    }

    public final String b() {
        return this.l;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.t;
    }

    public final List e() {
        return this.r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e4f)) {
            return false;
        }
        e4f e4fVar = (e4f) obj;
        return e77.i(this.a, e4fVar.a) && e77.i(this.b, e4fVar.b) && e77.i(this.c, e4fVar.c) && e77.i(this.d, e4fVar.d) && e77.i(this.e, e4fVar.e) && e77.i(this.f, e4fVar.f) && e77.i(this.g, e4fVar.g) && e77.i(this.h, e4fVar.h) && e77.i(this.i, e4fVar.i) && e77.i(this.j, e4fVar.j) && e77.i(this.k, e4fVar.k) && e77.i(this.l, e4fVar.l) && e77.i(this.m, e4fVar.m) && e77.i(this.n, e4fVar.n) && e77.i(this.o, e4fVar.o) && e77.i(this.p, e4fVar.p) && e77.i(this.q, e4fVar.q) && e77.i(this.r, e4fVar.r) && e77.i(this.s, e4fVar.s) && e77.i(this.t, e4fVar.t) && e77.i(this.u, e4fVar.u) && e77.i(this.v, e4fVar.v) && e77.i(this.w, e4fVar.w) && e77.i(this.x, e4fVar.x) && e77.i(this.y, e4fVar.y) && e77.i(this.z, e4fVar.z) && e77.i(this.A, e4fVar.A);
    }

    public final xaf f() {
        return this.w;
    }

    public final String g() {
        String str = this.h;
        return str == null ? this.g : str;
    }

    public final String h() {
        return this.i;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.j;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.k;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str8 = this.l;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.m;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.n;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List list = this.o;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        u3f u3fVar = this.p;
        int iHashCode16 = (iHashCode15 + (u3fVar == null ? 0 : u3fVar.hashCode())) * 31;
        String str11 = this.q;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List list2 = this.r;
        int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str12 = this.s;
        int iHashCode19 = (iHashCode18 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.t;
        int iHashCode20 = (iHashCode19 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List list3 = this.u;
        int iHashCode21 = (iHashCode20 + (list3 == null ? 0 : list3.hashCode())) * 31;
        iqf iqfVar = this.v;
        int iHashCode22 = (this.w.hashCode() + ((iHashCode21 + (iqfVar == null ? 0 : iqfVar.hashCode())) * 31)) * 31;
        List list4 = this.x;
        int iHashCode23 = (iHashCode22 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List list5 = this.y;
        int iHashCode24 = (iHashCode23 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List list6 = this.z;
        return this.A.hashCode() + ((iHashCode24 + (list6 != null ? list6.hashCode() : 0)) * 31);
    }

    public final String i() {
        return this.q;
    }

    public final iqf j() {
        return this.v;
    }

    public final Integer k() {
        return this.j;
    }

    public final String l() {
        return this.a;
    }

    public final Integer m() {
        return this.k;
    }

    public final String n() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklAnimeDetailDto(title=", this.a, ", type=", this.b, ", enTitle=");
        b3.v(this.d, this.c, ", year=", ", firstAired=", sbT);
        tb2.A(sbT, this.e, ", lastAired=", this.f, ", status=");
        tb2.A(sbT, this.g, ", statusAdditional=", this.h, ", network=");
        b3.v(this.j, this.i, ", runtime=", ", totalEpisodes=", sbT);
        fk2.v(this.k, ", animeType=", this.l, ", certification=", sbT);
        tb2.A(sbT, this.m, ", country=", this.n, ", studios=");
        sbT.append(this.o);
        sbT.append(", airs=");
        sbT.append(this.p);
        sbT.append(", overview=");
        b3.x(sbT, this.q, ", genres=", this.r, ", poster=");
        tb2.A(sbT, this.s, ", fanart=", this.t, ", trailers=");
        sbT.append(this.u);
        sbT.append(", ratings=");
        sbT.append(this.v);
        sbT.append(", ids=");
        sbT.append(this.w);
        sbT.append(", mappedTvdbSeasons=");
        sbT.append(this.x);
        sbT.append(", seasons=");
        b3.y(sbT, this.y, ", relations=", this.z, ", usersRecommendations=");
        return ee6.i(")", sbT, this.A);
    }
}
