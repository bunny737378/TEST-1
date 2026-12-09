package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dnf {
    public static final cnf Companion = new cnf();
    public static final zj7[] v;
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;
    public final Integer i;
    public final String j;
    public final String k;
    public final u3f l;
    public final String m;
    public final List n;
    public final String o;
    public final String p;
    public final List q;
    public final iqf r;
    public final xaf s;
    public final List t;
    public final List u;

    static {
        b4f b4fVar = new b4f((byte) 28);
        ip7 ip7Var = ip7.t;
        v = new zj7[]{null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7Var, b4fVar), null, null, e77.H(ip7Var, new b4f((byte) 29)), null, null, e77.H(ip7Var, new anf((byte) 0)), e77.H(ip7Var, new anf((byte) 1))};
    }

    public /* synthetic */ dnf(int i, String str, String str2, Integer num, String str3, String str4, String str5, String str6, Integer num2, Integer num3, String str7, String str8, u3f u3fVar, String str9, List list, String str10, String str11, List list2, iqf iqfVar, xaf xafVar, List list3, List list4) {
        if (262145 != (i & 262145)) {
            n7b.c0(i, 262145, bnf.a.e());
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
            this.h = num2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str7;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str8;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = u3fVar;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str9;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = list;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str10;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str11;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = list2;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = iqfVar;
        }
        this.s = xafVar;
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = list3;
        }
        this.u = (i & 1048576) == 0 ? mp4.q : list4;
    }

    public final u3f a() {
        return this.l;
    }

    public final String b() {
        return this.p;
    }

    public final List c() {
        return this.n;
    }

    public final xaf d() {
        return this.s;
    }

    public final String e() {
        String str = this.f;
        return str == null ? this.e : str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dnf)) {
            return false;
        }
        dnf dnfVar = (dnf) obj;
        return e77.i(this.a, dnfVar.a) && e77.i(this.b, dnfVar.b) && e77.i(this.c, dnfVar.c) && e77.i(this.d, dnfVar.d) && e77.i(this.e, dnfVar.e) && e77.i(this.f, dnfVar.f) && e77.i(this.g, dnfVar.g) && e77.i(this.h, dnfVar.h) && e77.i(this.i, dnfVar.i) && e77.i(this.j, dnfVar.j) && e77.i(this.k, dnfVar.k) && e77.i(this.l, dnfVar.l) && e77.i(this.m, dnfVar.m) && e77.i(this.n, dnfVar.n) && e77.i(this.o, dnfVar.o) && e77.i(this.p, dnfVar.p) && e77.i(this.q, dnfVar.q) && e77.i(this.r, dnfVar.r) && e77.i(this.s, dnfVar.s) && e77.i(this.t, dnfVar.t) && e77.i(this.u, dnfVar.u);
    }

    public final String f() {
        return this.g;
    }

    public final String g() {
        return this.m;
    }

    public final iqf h() {
        return this.r;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        u3f u3fVar = this.l;
        int iHashCode12 = (iHashCode11 + (u3fVar == null ? 0 : u3fVar.hashCode())) * 31;
        String str8 = this.m;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List list = this.n;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        String str9 = this.o;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.p;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List list2 = this.q;
        int iHashCode17 = (iHashCode16 + (list2 == null ? 0 : list2.hashCode())) * 31;
        iqf iqfVar = this.r;
        int iHashCode18 = (this.s.hashCode() + ((iHashCode17 + (iqfVar == null ? 0 : iqfVar.hashCode())) * 31)) * 31;
        List list3 = this.t;
        return this.u.hashCode() + ((iHashCode18 + (list3 != null ? list3.hashCode() : 0)) * 31);
    }

    public final Integer i() {
        return this.h;
    }

    public final String j() {
        return this.a;
    }

    public final Integer k() {
        return this.i;
    }

    public final String l() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklShowDetailDto(title=", this.a, ", type=", this.b, ", year=");
        fk2.v(this.c, ", firstAired=", this.d, ", status=", sbT);
        tb2.A(sbT, this.e, ", statusAdditional=", this.f, ", network=");
        b3.v(this.h, this.g, ", runtime=", ", totalEpisodes=", sbT);
        fk2.v(this.i, ", certification=", this.j, ", country=", sbT);
        sbT.append(this.k);
        sbT.append(", airs=");
        sbT.append(this.l);
        sbT.append(", overview=");
        b3.x(sbT, this.m, ", genres=", this.n, ", poster=");
        tb2.A(sbT, this.o, ", fanart=", this.p, ", trailers=");
        sbT.append(this.q);
        sbT.append(", ratings=");
        sbT.append(this.r);
        sbT.append(", ids=");
        sbT.append(this.s);
        sbT.append(", seasons=");
        sbT.append(this.t);
        sbT.append(", usersRecommendations=");
        return ee6.i(")", sbT, this.u);
    }
}
