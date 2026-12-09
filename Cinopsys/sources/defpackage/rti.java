package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rti {
    public final Integer A;
    public final long a;
    public final long b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final Integer f;
    public final int g;
    public final int h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final long m;
    public final String n;
    public final Integer o;
    public final Integer p;
    public final Long q;
    public final String r;
    public final Integer s;
    public final Integer t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final Integer z;

    public /* synthetic */ rti(long j, long j2, String str, boolean z, boolean z2, Integer num, int i, int i2, String str2, String str3, String str4, String str5, long j3, String str6, Integer num2, Integer num3, Long l, String str7, Integer num4, Integer num5, String str8, String str9, String str10, String str11, String str12, Integer num6, Integer num7, int i3) {
        this(j, j2, str, z, z2, num, i, i2, str2, str3, str4, str5, j3, (i3 & 8192) != 0 ? null : str6, (i3 & 16384) != 0 ? null : num2, (32768 & i3) != 0 ? null : num3, (65536 & i3) != 0 ? null : l, (131072 & i3) != 0 ? null : str7, (262144 & i3) != 0 ? null : num4, (524288 & i3) != 0 ? null : num5, (1048576 & i3) != 0 ? null : str8, (2097152 & i3) != 0 ? null : str9, (4194304 & i3) != 0 ? null : str10, (8388608 & i3) != 0 ? null : str11, (16777216 & i3) != 0 ? null : str12, (33554432 & i3) != 0 ? null : num6, (i3 & 67108864) != 0 ? null : num7);
    }

    public static rti a(rti rtiVar, String str, long j, String str2, Integer num, Integer num2, Long l, String str3, Integer num3, Integer num4, String str4, String str5, String str6, String str7, int i) {
        long j2 = rtiVar.a;
        long j3 = rtiVar.b;
        String str8 = rtiVar.c;
        boolean z = rtiVar.d;
        boolean z2 = rtiVar.e;
        Integer num5 = rtiVar.f;
        int i2 = rtiVar.g;
        int i3 = rtiVar.h;
        String str9 = rtiVar.i;
        String str10 = rtiVar.j;
        String str11 = rtiVar.k;
        String str12 = (i & 2048) != 0 ? rtiVar.l : str;
        long j4 = (i & 4096) != 0 ? rtiVar.m : j;
        String str13 = (i & 8192) != 0 ? rtiVar.n : str2;
        long j5 = j4;
        Integer num6 = (i & 16384) != 0 ? rtiVar.o : num;
        Integer num7 = (32768 & i) != 0 ? rtiVar.p : num2;
        Long l2 = (65536 & i) != 0 ? rtiVar.q : l;
        String str14 = (131072 & i) != 0 ? rtiVar.r : str3;
        Integer num8 = (262144 & i) != 0 ? rtiVar.s : num3;
        Integer num9 = (524288 & i) != 0 ? rtiVar.t : num4;
        String str15 = (1048576 & i) != 0 ? rtiVar.u : str4;
        String str16 = (2097152 & i) != 0 ? rtiVar.v : str5;
        String str17 = (4194304 & i) != 0 ? rtiVar.w : str6;
        String str18 = (i & 8388608) != 0 ? rtiVar.x : str7;
        String str19 = rtiVar.y;
        Integer num10 = rtiVar.z;
        Integer num11 = rtiVar.A;
        rtiVar.getClass();
        str8.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        return new rti(j2, j3, str8, z, z2, num5, i2, i3, str9, str10, str11, str12, j5, str13, num6, num7, l2, str14, num8, num9, str15, str16, str17, str18, str19, num10, num11);
    }

    public final String A() {
        return this.k;
    }

    public final Integer B() {
        return this.f;
    }

    public final long b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.j;
    }

    public final Integer e() {
        return this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rti)) {
            return false;
        }
        rti rtiVar = (rti) obj;
        return this.a == rtiVar.a && this.b == rtiVar.b && e77.i(this.c, rtiVar.c) && this.d == rtiVar.d && this.e == rtiVar.e && e77.i(this.f, rtiVar.f) && this.g == rtiVar.g && this.h == rtiVar.h && e77.i(this.i, rtiVar.i) && e77.i(this.j, rtiVar.j) && e77.i(this.k, rtiVar.k) && e77.i(this.l, rtiVar.l) && this.m == rtiVar.m && e77.i(this.n, rtiVar.n) && e77.i(this.o, rtiVar.o) && e77.i(this.p, rtiVar.p) && e77.i(this.q, rtiVar.q) && e77.i(this.r, rtiVar.r) && e77.i(this.s, rtiVar.s) && e77.i(this.t, rtiVar.t) && e77.i(this.u, rtiVar.u) && e77.i(this.v, rtiVar.v) && e77.i(this.w, rtiVar.w) && e77.i(this.x, rtiVar.x) && e77.i(this.y, rtiVar.y) && e77.i(this.z, rtiVar.z) && e77.i(this.A, rtiVar.A);
    }

    public final String f() {
        return this.u;
    }

    public final Integer g() {
        return this.A;
    }

    public final String h() {
        return this.y;
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(bjb.e(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        Integer num = this.f;
        int iB = bjb.b(this.h, bjb.b(this.g, (iD + (num == null ? 0 : num.hashCode())) * 31, 31), 31);
        String str = this.i;
        int iD2 = bjb.d(bjb.e(bjb.e(bjb.e((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.j), 31, this.k), 31, this.l), 31, this.m);
        String str2 = this.n;
        int iHashCode = (iD2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.o;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.p;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.q;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.r;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num4 = this.s;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.t;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str4 = this.u;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.v;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.w;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.x;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.y;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num6 = this.z;
        int iHashCode13 = (iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.A;
        return iHashCode13 + (num7 != null ? num7.hashCode() : 0);
    }

    public final Integer i() {
        return this.z;
    }

    public final String j() {
        return this.n;
    }

    public final long k() {
        return this.m;
    }

    public final String l() {
        return this.l;
    }

    public final Integer m() {
        return this.o;
    }

    public final String n() {
        return this.i;
    }

    public final int o() {
        return this.g;
    }

    public final String p() {
        return this.w;
    }

    public final String q() {
        return this.v;
    }

    public final long r() {
        return this.b;
    }

    public final String s() {
        return this.x;
    }

    public final int t() {
        return this.h;
    }

    public final String toString() {
        StringBuilder sbU = bjb.u(this.a, "UserCommentEntity(commentId=", ", parentId=");
        sbU.append(this.b);
        sbU.append(", commentText=");
        sbU.append(this.c);
        sbU.append(", spoiler=");
        sbU.append(this.d);
        sbU.append(", review=");
        sbU.append(this.e);
        sbU.append(", userRating=");
        sbU.append(this.f);
        sbU.append(", likes=");
        sbU.append(this.g);
        sbU.append(", replyCount=");
        sbU.append(this.h);
        sbU.append(", language=");
        sbU.append(this.i);
        tb2.A(sbU, ", createdAt=", this.j, ", updatedAt=", this.k);
        sbU.append(", itemType=");
        sbU.append(this.l);
        sbU.append(", itemTraktId=");
        sbU.append(this.m);
        sbU.append(", itemTitle=");
        sbU.append(this.n);
        sbU.append(", itemYear=");
        sbU.append(this.o);
        sbU.append(", tmdbId=");
        sbU.append(this.p);
        sbU.append(", showTraktId=");
        sbU.append(this.q);
        sbU.append(", showTitle=");
        sbU.append(this.r);
        sbU.append(", seasonNumber=");
        sbU.append(this.s);
        sbU.append(", episodeNumber=");
        sbU.append(this.t);
        tb2.A(sbU, ", episodeTitle=", this.u, ", listSlug=", this.v);
        tb2.A(sbU, ", listOwnerSlug=", this.w, ", posterUrl=", this.x);
        sbU.append(", gifUrl=");
        sbU.append(this.y);
        sbU.append(", gifWidth=");
        sbU.append(this.z);
        sbU.append(", gifHeight=");
        sbU.append(this.A);
        sbU.append(")");
        return sbU.toString();
    }

    public final boolean u() {
        return this.e;
    }

    public final Integer v() {
        return this.s;
    }

    public final String w() {
        return this.r;
    }

    public final Long x() {
        return this.q;
    }

    public final boolean y() {
        return this.d;
    }

    public final Integer z() {
        return this.p;
    }

    public rti(long j, long j2, String str, boolean z, boolean z2, Integer num, int i, int i2, String str2, String str3, String str4, String str5, long j3, String str6, Integer num2, Integer num3, Long l, String str7, Integer num4, Integer num5, String str8, String str9, String str10, String str11, String str12, Integer num6, Integer num7) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = num;
        this.g = i;
        this.h = i2;
        this.i = str2;
        this.j = str3;
        this.k = str4;
        this.l = str5;
        this.m = j3;
        this.n = str6;
        this.o = num2;
        this.p = num3;
        this.q = l;
        this.r = str7;
        this.s = num4;
        this.t = num5;
        this.u = str8;
        this.v = str9;
        this.w = str10;
        this.x = str11;
        this.y = str12;
        this.z = num6;
        this.A = num7;
    }
}
