package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qti {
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
    public final long k;
    public final String l;
    public final Integer m;
    public final String n;
    public final Integer o;
    public final Long p;
    public final String q;
    public final Integer r;
    public final Integer s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final euh x;

    public qti(long j, long j2, String str, boolean z, boolean z2, Integer num, int i, int i2, String str2, String str3, long j3, String str4, Integer num2, String str5, Integer num3, Long l, String str6, Integer num4, Integer num5, String str7, String str8, String str9, String str10, euh euhVar) {
        bjb.z(str, str2, str3);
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
        this.k = j3;
        this.l = str4;
        this.m = num2;
        this.n = str5;
        this.o = num3;
        this.p = l;
        this.q = str6;
        this.r = num4;
        this.s = num5;
        this.t = str7;
        this.u = str8;
        this.v = str9;
        this.w = str10;
        this.x = euhVar;
    }

    public static qti a(qti qtiVar, String str, String str2, String str3, String str4, int i) {
        long j = qtiVar.a;
        long j2 = qtiVar.b;
        String str5 = (i & 4) != 0 ? qtiVar.c : str;
        boolean z = qtiVar.d;
        boolean z2 = qtiVar.e;
        Integer num = qtiVar.f;
        int i2 = qtiVar.g;
        int i3 = qtiVar.h;
        String str6 = qtiVar.i;
        String str7 = qtiVar.j;
        long j3 = qtiVar.k;
        String str8 = (i & 2048) != 0 ? qtiVar.l : str2;
        Integer num2 = qtiVar.m;
        String str9 = qtiVar.n;
        Integer num3 = qtiVar.o;
        Long l = qtiVar.p;
        String str10 = (i & 65536) != 0 ? qtiVar.q : str3;
        Integer num4 = qtiVar.r;
        Integer num5 = qtiVar.s;
        String str11 = qtiVar.t;
        String str12 = qtiVar.u;
        String str13 = qtiVar.v;
        String str14 = (i & 4194304) != 0 ? qtiVar.w : str4;
        euh euhVar = qtiVar.x;
        str5.getClass();
        str6.getClass();
        str7.getClass();
        return new qti(j, j2, str5, z, z2, num, i2, i3, str6, str7, j3, str8, num2, str9, num3, l, str10, num4, num5, str11, str12, str13, str14, euhVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qti)) {
            return false;
        }
        qti qtiVar = (qti) obj;
        return this.a == qtiVar.a && this.b == qtiVar.b && e77.i(this.c, qtiVar.c) && this.d == qtiVar.d && this.e == qtiVar.e && e77.i(this.f, qtiVar.f) && this.g == qtiVar.g && this.h == qtiVar.h && e77.i(this.i, qtiVar.i) && e77.i(this.j, qtiVar.j) && this.k == qtiVar.k && e77.i(this.l, qtiVar.l) && e77.i(this.m, qtiVar.m) && e77.i(this.n, qtiVar.n) && e77.i(this.o, qtiVar.o) && e77.i(this.p, qtiVar.p) && e77.i(this.q, qtiVar.q) && e77.i(this.r, qtiVar.r) && e77.i(this.s, qtiVar.s) && e77.i(this.t, qtiVar.t) && e77.i(this.u, qtiVar.u) && e77.i(this.v, qtiVar.v) && e77.i(this.w, qtiVar.w) && e77.i(this.x, qtiVar.x);
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(bjb.e(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        Integer num = this.f;
        int iD2 = bjb.d(bjb.e(bjb.e(bjb.b(this.h, bjb.b(this.g, (iD + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31, this.i), 31, this.j), 31, this.k);
        String str = this.l;
        int iHashCode = (iD2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.m;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.n;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.o;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.p;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.q;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num4 = this.r;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.s;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str4 = this.t;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.u;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.v;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.w;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        euh euhVar = this.x;
        return iHashCode12 + (euhVar != null ? euhVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = bjb.u(this.a, "UserCommentDisplay(commentId=", ", parentId=");
        sbU.append(this.b);
        sbU.append(", text=");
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
        sbU.append(", createdAt=");
        sbU.append(this.i);
        sbU.append(", itemType=");
        sbU.append(this.j);
        sbU.append(", itemTraktId=");
        sbU.append(this.k);
        sbU.append(", itemTitle=");
        sbU.append(this.l);
        sbU.append(", itemYear=");
        sbU.append(this.m);
        sbU.append(", posterUrl=");
        sbU.append(this.n);
        sbU.append(", tmdbId=");
        sbU.append(this.o);
        sbU.append(", showTraktId=");
        sbU.append(this.p);
        sbU.append(", showTitle=");
        sbU.append(this.q);
        sbU.append(", seasonNumber=");
        sbU.append(this.r);
        sbU.append(", episodeNumber=");
        sbU.append(this.s);
        sbU.append(", episodeTitle=");
        sbU.append(this.t);
        tb2.A(sbU, ", listSlug=", this.u, ", listOwnerSlug=", this.v);
        sbU.append(", language=");
        sbU.append(this.w);
        sbU.append(", gif=");
        sbU.append(this.x);
        sbU.append(")");
        return sbU.toString();
    }
}
