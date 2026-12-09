package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iti {
    public static final hti Companion = new hti();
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

    public /* synthetic */ iti(int i, long j, long j2, String str, boolean z, boolean z2, Integer num, int i2, int i3, String str2, String str3, String str4, String str5, long j3, String str6, Integer num2, Integer num3, Long l, String str7, Integer num4, Integer num5, String str8, String str9, String str10, String str11) {
        if (7685 != (i & 7685)) {
            n7b.c0(i, 7685, gti.a.e());
            throw null;
        }
        this.a = j;
        if ((i & 2) == 0) {
            this.b = 0L;
        } else {
            this.b = j2;
        }
        this.c = str;
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i & 64) == 0) {
            this.g = 0;
        } else {
            this.g = i2;
        }
        if ((i & 128) == 0) {
            this.h = 0;
        } else {
            this.h = i3;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str2;
        }
        this.j = str3;
        this.k = str4;
        this.l = str5;
        this.m = j3;
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str6;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num2;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = num3;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = l;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = str7;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = num4;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = num5;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = str8;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = str9;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = str10;
        }
        if ((i & 8388608) == 0) {
            this.x = null;
        } else {
            this.x = str11;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iti)) {
            return false;
        }
        iti itiVar = (iti) obj;
        return this.a == itiVar.a && this.b == itiVar.b && e77.i(this.c, itiVar.c) && this.d == itiVar.d && this.e == itiVar.e && e77.i(this.f, itiVar.f) && this.g == itiVar.g && this.h == itiVar.h && e77.i(this.i, itiVar.i) && e77.i(this.j, itiVar.j) && e77.i(this.k, itiVar.k) && e77.i(this.l, itiVar.l) && this.m == itiVar.m && e77.i(this.n, itiVar.n) && e77.i(this.o, itiVar.o) && e77.i(this.p, itiVar.p) && e77.i(this.q, itiVar.q) && e77.i(this.r, itiVar.r) && e77.i(this.s, itiVar.s) && e77.i(this.t, itiVar.t) && e77.i(this.u, itiVar.u) && e77.i(this.v, itiVar.v) && e77.i(this.w, itiVar.w) && e77.i(this.x, itiVar.x);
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
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = bjb.u(this.a, "UserCommentBackup(commentId=", ", parentId=");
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
        sbU.append(")");
        return sbU.toString();
    }

    public iti(long j, long j2, String str, boolean z, boolean z2, Integer num, int i, int i2, String str2, String str3, String str4, String str5, long j3, String str6, Integer num2, Integer num3, Long l, String str7, Integer num4, Integer num5, String str8, String str9, String str10, String str11) {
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
    }
}
