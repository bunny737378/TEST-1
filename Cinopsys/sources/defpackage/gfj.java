package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gfj {
    public static final ffj Companion = new ffj();
    public final String a;
    public final Long b;
    public final vkj c;
    public final Long d;
    public final vkj e;
    public final Long f;
    public final Integer g;
    public final Integer h;
    public final String i;
    public final String j;
    public final Boolean k;
    public final String l;
    public final String m;
    public final Double n;
    public final String o;

    public /* synthetic */ gfj(int i, String str, Long l, vkj vkjVar, Long l2, vkj vkjVar2, Long l3, Integer num, Integer num2, String str2, String str3, Boolean bool, String str4, String str5, Double d, String str6) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = vkjVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = vkjVar2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str3;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = bool;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str4;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str5;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = d;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str6;
        }
    }

    public final Long a() {
        return this.b;
    }

    public final vkj b() {
        return this.c;
    }

    public final Integer c() {
        return this.h;
    }

    public final String d() {
        return this.i;
    }

    public final String e() {
        return this.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gfj)) {
            return false;
        }
        gfj gfjVar = (gfj) obj;
        return e77.i(this.a, gfjVar.a) && e77.i(this.b, gfjVar.b) && e77.i(this.c, gfjVar.c) && e77.i(this.d, gfjVar.d) && e77.i(this.e, gfjVar.e) && e77.i(this.f, gfjVar.f) && e77.i(this.g, gfjVar.g) && e77.i(this.h, gfjVar.h) && e77.i(this.i, gfjVar.i) && e77.i(this.j, gfjVar.j) && e77.i(this.k, gfjVar.k) && e77.i(this.l, gfjVar.l) && e77.i(this.m, gfjVar.m) && e77.i(this.n, gfjVar.n) && e77.i(this.o, gfjVar.o);
    }

    public final Double f() {
        return this.n;
    }

    public final Long g() {
        return this.f;
    }

    public final Integer h() {
        return this.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        vkj vkjVar = this.c;
        int iHashCode3 = (iHashCode2 + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        Long l2 = this.d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        vkj vkjVar2 = this.e;
        int iHashCode5 = (iHashCode4 + (vkjVar2 == null ? 0 : vkjVar2.hashCode())) * 31;
        Long l3 = this.f;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.k;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.l;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d = this.n;
        int iHashCode14 = (iHashCode13 + (d == null ? 0 : d.hashCode())) * 31;
        String str6 = this.o;
        return iHashCode14 + (str6 != null ? str6.hashCode() : 0);
    }

    public final Long i() {
        return this.d;
    }

    public final String j() {
        return this.m;
    }

    public final String k() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrCompactItem(type=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", ids=");
        sb.append(this.c);
        sb.append(", showId=");
        sb.append(this.d);
        sb.append(", showIds=");
        sb.append(this.e);
        sb.append(", seasonId=");
        sb.append(this.f);
        sb.append(", seasonNumber=");
        fk2.y(sb, this.g, ", number=", this.h, ", playId=");
        tb2.A(sb, this.i, ", watchedAt=", this.j, ", watchedAtUnknown=");
        sb.append(this.k);
        sb.append(", status=");
        sb.append(this.l);
        sb.append(", trackedAt=");
        fk2.z(sb, this.m, ", rating=", this.n, ", ratedAt=");
        return tb2.q(sb, this.o, ")");
    }

    public gfj(String str, Long l, vkj vkjVar, Long l2, Long l3, Integer num, Integer num2, String str2, String str3, Boolean bool, String str4, String str5, Double d, String str6, int i) {
        Long l4 = (i & 8) != 0 ? null : l2;
        Long l5 = (i & 32) != 0 ? null : l3;
        Integer num3 = (i & 64) != 0 ? null : num;
        Integer num4 = (i & 128) != 0 ? null : num2;
        String str7 = (i & 256) != 0 ? null : str2;
        String str8 = (i & 512) != 0 ? null : str3;
        Boolean bool2 = (i & 1024) != 0 ? null : bool;
        String str9 = (i & 2048) != 0 ? null : str4;
        String str10 = (i & 4096) != 0 ? null : str5;
        Double d2 = (i & 8192) != 0 ? null : d;
        String str11 = (i & 16384) != 0 ? null : str6;
        this.a = str;
        this.b = l;
        this.c = vkjVar;
        this.d = l4;
        this.e = null;
        this.f = l5;
        this.g = num3;
        this.h = num4;
        this.i = str7;
        this.j = str8;
        this.k = bool2;
        this.l = str9;
        this.m = str10;
        this.n = d2;
        this.o = str11;
    }
}
