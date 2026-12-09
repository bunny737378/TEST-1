package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p8i {
    public static final o8i Companion = new o8i();
    public static final zj7[] o = {null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new u3i(20))};
    public final int a;
    public final yyh b;
    public final Double c;
    public final Integer d;
    public final Integer e;
    public final Integer f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final bzh m;
    public final List n;

    public /* synthetic */ p8i(int i, int i2, yyh yyhVar, Double d, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, bzh bzhVar, List list) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, n8i.a.e());
            throw null;
        }
        this.a = i2;
        this.b = yyhVar;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str4;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str5;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str6;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = bzhVar;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = list;
        }
    }

    public static p8i a(p8i p8iVar, String str, String str2, int i) {
        int i2 = p8iVar.a;
        yyh yyhVar = p8iVar.b;
        Double d = p8iVar.c;
        Integer num = p8iVar.d;
        Integer num2 = p8iVar.e;
        Integer num3 = (i & 32) != 0 ? p8iVar.f : null;
        String str3 = (i & 64) != 0 ? p8iVar.g : str;
        String str4 = (i & 128) != 0 ? p8iVar.h : str2;
        String str5 = p8iVar.i;
        String str6 = p8iVar.j;
        String str7 = p8iVar.k;
        String str8 = p8iVar.l;
        bzh bzhVar = p8iVar.m;
        List list = p8iVar.n;
        p8iVar.getClass();
        yyhVar.getClass();
        return new p8i(i2, yyhVar, d, num, num2, num3, str3, str4, str5, str6, str7, str8, bzhVar, list);
    }

    public final Integer b() {
        return this.f;
    }

    public final List c() {
        return this.n;
    }

    public final String d() {
        return this.i;
    }

    public final yyh e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p8i)) {
            return false;
        }
        p8i p8iVar = (p8i) obj;
        return this.a == p8iVar.a && e77.i(this.b, p8iVar.b) && e77.i(this.c, p8iVar.c) && e77.i(this.d, p8iVar.d) && e77.i(this.e, p8iVar.e) && e77.i(this.f, p8iVar.f) && e77.i(this.g, p8iVar.g) && e77.i(this.h, p8iVar.h) && e77.i(this.i, p8iVar.i) && e77.i(this.j, p8iVar.j) && e77.i(this.k, p8iVar.k) && e77.i(this.l, p8iVar.l) && e77.i(this.m, p8iVar.m) && e77.i(this.n, p8iVar.n);
    }

    public final bzh f() {
        return this.m;
    }

    public final int g() {
        return this.a;
    }

    public final String h() {
        return this.h;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31;
        Double d = this.c;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.g;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        bzh bzhVar = this.m;
        int iHashCode12 = (iHashCode11 + (bzhVar == null ? 0 : bzhVar.hashCode())) * 31;
        List list = this.n;
        return iHashCode12 + (list != null ? list.hashCode() : 0);
    }

    public final Double i() {
        return this.c;
    }

    public final String j() {
        return this.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraktSeason(number=");
        sb.append(this.a);
        sb.append(", ids=");
        sb.append(this.b);
        sb.append(", rating=");
        sb.append(this.c);
        sb.append(", votes=");
        sb.append(this.d);
        sb.append(", episodeCount=");
        fk2.y(sb, this.e, ", airedEpisodes=", this.f, ", title=");
        tb2.A(sb, this.g, ", overview=", this.h, ", firstAired=");
        tb2.A(sb, this.i, ", updatedAt=", this.j, ", network=");
        tb2.A(sb, this.k, ", originalTitle=", this.l, ", images=");
        sb.append(this.m);
        sb.append(", episodes=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }

    public p8i(int i, yyh yyhVar, Double d, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, bzh bzhVar, List list) {
        yyhVar.getClass();
        this.a = i;
        this.b = yyhVar;
        this.c = d;
        this.d = num;
        this.e = num2;
        this.f = num3;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = str4;
        this.k = str5;
        this.l = str6;
        this.m = bzhVar;
        this.n = list;
    }

    public /* synthetic */ p8i(int i, yyh yyhVar, Integer num, String str, List list) {
        this(i, yyhVar, null, null, null, num, null, null, str, null, null, null, null, list);
    }
}
