package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ddj {
    public static final cdj Companion = new cdj();
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final Boolean e;
    public final Boolean f;
    public final Boolean g;
    public final Long h;
    public final Integer i;
    public final Integer j;
    public final Double k;
    public final kdj l;
    public final w4k m;
    public final String n;
    public final String o;
    public final qdj p;
    public final qdj q;
    public final qdj r;
    public final qdj s;
    public final qdj t;
    public final qdj u;
    public final naj v;
    public final String w;
    public final String x;

    public /* synthetic */ ddj(int i, Long l, String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, Long l2, Integer num, Integer num2, Double d, kdj kdjVar, w4k w4kVar, String str4, String str5, qdj qdjVar, qdj qdjVar2, qdj qdjVar3, qdj qdjVar4, qdj qdjVar5, qdj qdjVar6, naj najVar, String str6, String str7) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bool;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bool2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = bool3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = l2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = d;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = kdjVar;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = w4kVar;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str4;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str5;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = qdjVar;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = qdjVar2;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = qdjVar3;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = qdjVar4;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = qdjVar5;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = qdjVar6;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = najVar;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = str6;
        }
        if ((i & 8388608) == 0) {
            this.x = null;
        } else {
            this.x = str7;
        }
    }

    public final Long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ddj)) {
            return false;
        }
        ddj ddjVar = (ddj) obj;
        return e77.i(this.a, ddjVar.a) && e77.i(this.b, ddjVar.b) && e77.i(this.c, ddjVar.c) && e77.i(this.d, ddjVar.d) && e77.i(this.e, ddjVar.e) && e77.i(this.f, ddjVar.f) && e77.i(this.g, ddjVar.g) && e77.i(this.h, ddjVar.h) && e77.i(this.i, ddjVar.i) && e77.i(this.j, ddjVar.j) && e77.i(this.k, ddjVar.k) && e77.i(this.l, ddjVar.l) && e77.i(this.m, ddjVar.m) && e77.i(this.n, ddjVar.n) && e77.i(this.o, ddjVar.o) && e77.i(this.p, ddjVar.p) && e77.i(this.q, ddjVar.q) && e77.i(this.r, ddjVar.r) && e77.i(this.s, ddjVar.s) && e77.i(this.t, ddjVar.t) && e77.i(this.u, ddjVar.u) && e77.i(this.v, ddjVar.v) && e77.i(this.w, ddjVar.w) && e77.i(this.x, ddjVar.x);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.g;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Long l2 = this.h;
        int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.i;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.j;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.k;
        int iHashCode11 = (iHashCode10 + (d == null ? 0 : d.hashCode())) * 31;
        kdj kdjVar = this.l;
        int iHashCode12 = (iHashCode11 + (kdjVar == null ? 0 : kdjVar.hashCode())) * 31;
        w4k w4kVar = this.m;
        int iHashCode13 = (iHashCode12 + (w4kVar == null ? 0 : w4kVar.hashCode())) * 31;
        String str4 = this.n;
        int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.o;
        int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
        qdj qdjVar = this.p;
        int iHashCode16 = (iHashCode15 + (qdjVar == null ? 0 : qdjVar.hashCode())) * 31;
        qdj qdjVar2 = this.q;
        int iHashCode17 = (iHashCode16 + (qdjVar2 == null ? 0 : qdjVar2.hashCode())) * 31;
        qdj qdjVar3 = this.r;
        int iHashCode18 = (iHashCode17 + (qdjVar3 == null ? 0 : qdjVar3.hashCode())) * 31;
        qdj qdjVar4 = this.s;
        int iHashCode19 = (iHashCode18 + (qdjVar4 == null ? 0 : qdjVar4.hashCode())) * 31;
        qdj qdjVar5 = this.t;
        int iHashCode20 = (iHashCode19 + (qdjVar5 == null ? 0 : qdjVar5.hashCode())) * 31;
        qdj qdjVar6 = this.u;
        int iHashCode21 = (iHashCode20 + (qdjVar6 == null ? 0 : qdjVar6.hashCode())) * 31;
        naj najVar = this.v;
        int iHashCode22 = (iHashCode21 + (najVar == null ? 0 : najVar.hashCode())) * 31;
        String str6 = this.w;
        int iHashCode23 = (iHashCode22 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.x;
        return iHashCode23 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrComment(id=", this.a, ", target=", this.b, ", text=");
        tb2.A(sbN, this.c, ", lang=", this.d, ", spoiler=");
        sbN.append(this.e);
        sbN.append(", isLong=");
        sbN.append(this.f);
        sbN.append(", hidden=");
        sbN.append(this.g);
        sbN.append(", parentId=");
        sbN.append(this.h);
        sbN.append(", likes=");
        fk2.y(sbN, this.i, ", replies=", this.j, ", rating=");
        sbN.append(this.k);
        sbN.append(", interactions=");
        sbN.append(this.l);
        sbN.append(", user=");
        sbN.append(this.m);
        sbN.append(", commentAddedAt=");
        sbN.append(this.n);
        sbN.append(", commentUpdatedAt=");
        sbN.append(this.o);
        sbN.append(", movie=");
        sbN.append(this.p);
        sbN.append(", show=");
        sbN.append(this.q);
        sbN.append(", season=");
        sbN.append(this.r);
        sbN.append(", episode=");
        sbN.append(this.s);
        sbN.append(", person=");
        sbN.append(this.t);
        sbN.append(", list=");
        sbN.append(this.u);
        sbN.append(", attachment=");
        sbN.append(this.v);
        sbN.append(", reaction=");
        return cg5.r(sbN, this.w, ", source=", this.x, ")");
    }
}
