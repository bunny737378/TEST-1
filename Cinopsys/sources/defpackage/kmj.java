package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class kmj {
    public static final jmj Companion = new jmj();
    public static final zj7[] v = {null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new avi(24)), null, null, null, null, null, null, null, null, null, null, null};
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final Boolean e;
    public final String f;
    public final String g;
    public final Integer h;
    public final Integer i;
    public final List j;
    public final Boolean k;
    public final String l;
    public final String m;
    public final whj n;
    public final Integer o;
    public final String p;
    public final bpj q;
    public final soj r;
    public final tmj s;
    public final String t;
    public final String u;

    public /* synthetic */ kmj(int i, Long l, String str, String str2, String str3, Boolean bool, String str4, String str5, Integer num, Integer num2, List list, Boolean bool2, String str6, String str7, whj whjVar, Integer num3, String str8, bpj bpjVar, soj sojVar, tmj tmjVar, String str9, String str10) {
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
            this.h = num;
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
            this.k = bool2;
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
            this.n = whjVar;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num3;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str8;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = bpjVar;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = sojVar;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = tmjVar;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = str9;
        }
        if ((i & 1048576) == 0) {
            this.u = null;
        } else {
            this.u = str10;
        }
    }

    public static kmj a(kmj kmjVar, Boolean bool) {
        Long l = kmjVar.a;
        String str = kmjVar.b;
        String str2 = kmjVar.c;
        String str3 = kmjVar.d;
        String str4 = kmjVar.f;
        String str5 = kmjVar.g;
        Integer num = kmjVar.h;
        Integer num2 = kmjVar.i;
        List list = kmjVar.j;
        Boolean bool2 = kmjVar.k;
        String str6 = kmjVar.l;
        String str7 = kmjVar.m;
        whj whjVar = kmjVar.n;
        Integer num3 = kmjVar.o;
        String str8 = kmjVar.p;
        bpj bpjVar = kmjVar.q;
        soj sojVar = kmjVar.r;
        tmj tmjVar = kmjVar.s;
        String str9 = kmjVar.t;
        String str10 = kmjVar.u;
        kmjVar.getClass();
        return new kmj(l, str, str2, str3, bool, str4, str5, num, num2, list, bool2, str6, str7, whjVar, num3, str8, bpjVar, sojVar, tmjVar, str9, str10);
    }

    public final Boolean b() {
        return this.e;
    }

    public final String c() {
        return this.c;
    }

    public final Long d() {
        return this.a;
    }

    public final tmj e() {
        return this.s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kmj)) {
            return false;
        }
        kmj kmjVar = (kmj) obj;
        return e77.i(this.a, kmjVar.a) && e77.i(this.b, kmjVar.b) && e77.i(this.c, kmjVar.c) && e77.i(this.d, kmjVar.d) && e77.i(this.e, kmjVar.e) && e77.i(this.f, kmjVar.f) && e77.i(this.g, kmjVar.g) && e77.i(this.h, kmjVar.h) && e77.i(this.i, kmjVar.i) && e77.i(this.j, kmjVar.j) && e77.i(this.k, kmjVar.k) && e77.i(this.l, kmjVar.l) && e77.i(this.m, kmjVar.m) && e77.i(this.n, kmjVar.n) && e77.i(this.o, kmjVar.o) && e77.i(this.p, kmjVar.p) && e77.i(this.q, kmjVar.q) && e77.i(this.r, kmjVar.r) && e77.i(this.s, kmjVar.s) && e77.i(this.t, kmjVar.t) && e77.i(this.u, kmjVar.u);
    }

    public final Integer f() {
        return this.h;
    }

    public final String g() {
        return this.t;
    }

    public final String h() {
        return this.u;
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
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List list = this.j;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.k;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.m;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        whj whjVar = this.n;
        int iHashCode14 = (iHashCode13 + (whjVar == null ? 0 : whjVar.hashCode())) * 31;
        Integer num3 = this.o;
        int iHashCode15 = (iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str8 = this.p;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        bpj bpjVar = this.q;
        int iHashCode17 = (iHashCode16 + (bpjVar == null ? 0 : bpjVar.hashCode())) * 31;
        soj sojVar = this.r;
        int iHashCode18 = (iHashCode17 + (sojVar == null ? 0 : sojVar.hashCode())) * 31;
        tmj tmjVar = this.s;
        int iHashCode19 = (iHashCode18 + (tmjVar == null ? 0 : tmjVar.hashCode())) * 31;
        String str9 = this.t;
        int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.u;
        return iHashCode20 + (str10 != null ? str10.hashCode() : 0);
    }

    public final Boolean i() {
        return this.k;
    }

    public final String j() {
        return this.l;
    }

    public final String k() {
        return this.b;
    }

    public final Integer l() {
        return this.o;
    }

    public final soj m() {
        return this.r;
    }

    public final String n() {
        return this.p;
    }

    public final List o() {
        return this.j;
    }

    public final String p() {
        return this.d;
    }

    public final String q() {
        return this.f;
    }

    public final String r() {
        return this.g;
    }

    public final Integer s() {
        return this.i;
    }

    public final boolean t() {
        return e77.i(this.m, "dynamic");
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrList(id=", this.a, ", name=", this.b, ", description=");
        tb2.A(sbN, this.c, ", privacy=", this.d, ", allowComments=");
        sbN.append(this.e);
        sbN.append(", sortBy=");
        sbN.append(this.f);
        sbN.append(", sortHow=");
        b3.v(this.h, this.g, ", itemsCount=", ", totalItems=", sbN);
        sbN.append(this.i);
        sbN.append(", preview=");
        sbN.append(this.j);
        sbN.append(", locked=");
        sbN.append(this.k);
        sbN.append(", lockedReason=");
        sbN.append(this.l);
        sbN.append(", kind=");
        sbN.append(this.m);
        sbN.append(", dynamic=");
        sbN.append(this.n);
        sbN.append(", newItems=");
        fk2.v(this.o, ", ownerUsername=", this.p, ", permissions=", sbN);
        sbN.append(this.q);
        sbN.append(", owner=");
        sbN.append(this.r);
        sbN.append(", interactions=");
        sbN.append(this.s);
        sbN.append(", listCreatedAt=");
        sbN.append(this.t);
        sbN.append(", listUpdatedAt=");
        return tb2.q(sbN, this.u, ")");
    }

    public final boolean u() {
        bpj bpjVar = this.q;
        return !(bpjVar != null ? e77.i(bpjVar.a, Boolean.FALSE) : false);
    }

    public kmj(Long l, String str, String str2, String str3, Boolean bool, String str4, String str5, Integer num, Integer num2, List list, Boolean bool2, String str6, String str7, whj whjVar, Integer num3, String str8, bpj bpjVar, soj sojVar, tmj tmjVar, String str9, String str10) {
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bool;
        this.f = str4;
        this.g = str5;
        this.h = num;
        this.i = num2;
        this.j = list;
        this.k = bool2;
        this.l = str6;
        this.m = str7;
        this.n = whjVar;
        this.o = num3;
        this.p = str8;
        this.q = bpjVar;
        this.r = sojVar;
        this.s = tmjVar;
        this.t = str9;
        this.u = str10;
    }
}
