package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x1j {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final String h;
    public final Integer i;
    public final String j;
    public final String k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final String o;
    public final Integer p;
    public final Integer q;
    public final Integer r;
    public final long s;
    public final se6 t;
    public final re6 u;
    public final int v;
    public final long w;
    public final long x;

    public /* synthetic */ x1j(String str, String str2, String str3, String str4, String str5, Integer num, String str6, Integer num2, String str7, String str8, Integer num3, Integer num4, Integer num5, String str9, Integer num6, Integer num7, Integer num8, long j, se6 se6Var, re6 re6Var, int i) {
        this(0L, str, str2, str3, str4, str5, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : num2, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : num3, (i & 4096) != 0 ? null : num4, (i & 8192) != 0 ? null : num5, (i & 16384) != 0 ? null : str9, (32768 & i) != 0 ? null : num6, num7, num8, (262144 & i) != 0 ? 0L : j, se6Var, (i & 1048576) != 0 ? re6.q : re6Var, 0, 0L, 0L);
    }

    public static x1j a(x1j x1jVar, String str, long j, int i) {
        long j2 = x1jVar.a;
        String str2 = (i & 2) != 0 ? x1jVar.b : str;
        String str3 = x1jVar.c;
        String str4 = x1jVar.d;
        String str5 = x1jVar.e;
        String str6 = x1jVar.f;
        Integer num = x1jVar.g;
        String str7 = x1jVar.h;
        Integer num2 = x1jVar.i;
        String str8 = x1jVar.j;
        String str9 = x1jVar.k;
        Integer num3 = x1jVar.l;
        Integer num4 = x1jVar.m;
        Integer num5 = x1jVar.n;
        String str10 = x1jVar.o;
        Integer num6 = x1jVar.p;
        Integer num7 = x1jVar.q;
        Integer num8 = x1jVar.r;
        long j3 = (i & 262144) != 0 ? x1jVar.s : j;
        se6 se6Var = (i & 524288) != 0 ? x1jVar.t : se6.v;
        re6 re6Var = x1jVar.u;
        int i2 = x1jVar.v;
        long j4 = x1jVar.w;
        long j5 = x1jVar.x;
        x1jVar.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        se6Var.getClass();
        re6Var.getClass();
        return new x1j(j2, str2, str3, str4, str5, str6, num, str7, num2, str8, str9, num3, num4, num5, str10, num6, num7, num8, j3, se6Var, re6Var, i2, j4, j5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1j)) {
            return false;
        }
        x1j x1jVar = (x1j) obj;
        return this.a == x1jVar.a && e77.i(this.b, x1jVar.b) && e77.i(this.c, x1jVar.c) && e77.i(this.d, x1jVar.d) && e77.i(this.e, x1jVar.e) && e77.i(this.f, x1jVar.f) && e77.i(this.g, x1jVar.g) && e77.i(this.h, x1jVar.h) && e77.i(this.i, x1jVar.i) && e77.i(this.j, x1jVar.j) && e77.i(this.k, x1jVar.k) && e77.i(this.l, x1jVar.l) && e77.i(this.m, x1jVar.m) && e77.i(this.n, x1jVar.n) && e77.i(this.o, x1jVar.o) && e77.i(this.p, x1jVar.p) && e77.i(this.q, x1jVar.q) && e77.i(this.r, x1jVar.r) && this.s == x1jVar.s && this.t == x1jVar.t && this.u == x1jVar.u && this.v == x1jVar.v && this.w == x1jVar.w && this.x == x1jVar.x;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(bjb.e(bjb.e(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        Integer num = this.g;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.l;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.m;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.n;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str4 = this.o;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num6 = this.p;
        int iHashCode10 = (iHashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.q;
        int iHashCode11 = (iHashCode10 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.r;
        return Long.hashCode(this.x) + bjb.d(bjb.b(this.v, (this.u.hashCode() + ((this.t.hashCode() + bjb.d((iHashCode11 + (num8 != null ? num8.hashCode() : 0)) * 31, 31, this.s)) * 31)) * 31, 31), 31, this.w);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "WatchHistoryEntity(id=", ", backendHistoryId=", this.b);
        tb2.A(sbJ, ", watchedAt=", this.c, ", action=", this.d);
        tb2.A(sbJ, ", mediaType=", this.e, ", mediaBackendId=", this.f);
        sbJ.append(", mediaTmdbId=");
        sbJ.append(this.g);
        sbJ.append(", mediaTitle=");
        sbJ.append(this.h);
        sbJ.append(", mediaYear=");
        sbJ.append(this.i);
        sbJ.append(", showBackendId=");
        sbJ.append(this.j);
        sbJ.append(", showTitle=");
        sbJ.append(this.k);
        sbJ.append(", seasonNumber=");
        sbJ.append(this.l);
        sbJ.append(", episodeNumber=");
        sbJ.append(this.m);
        sbJ.append(", runtime=");
        sbJ.append(this.n);
        sbJ.append(", stillUrl=");
        sbJ.append(this.o);
        sbJ.append(", showTmdbId=");
        sbJ.append(this.p);
        sbJ.append(", watchedHour=");
        sbJ.append(this.q);
        sbJ.append(", watchedDayOfWeek=");
        sbJ.append(this.r);
        bjb.B(sbJ, ", createdAt=", this.s, ", provenance=");
        sbJ.append(this.t);
        sbJ.append(", kind=");
        sbJ.append(this.u);
        sbJ.append(", seedAttempts=");
        sbJ.append(this.v);
        sbJ.append(", lastSeedAt=");
        sbJ.append(this.w);
        sbJ.append(", pushedAt=");
        sbJ.append(this.x);
        sbJ.append(")");
        return sbJ.toString();
    }

    public x1j(long j, String str, String str2, String str3, String str4, String str5, Integer num, String str6, Integer num2, String str7, String str8, Integer num3, Integer num4, Integer num5, String str9, Integer num6, Integer num7, Integer num8, long j2, se6 se6Var, re6 re6Var, int i, long j3, long j4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        se6Var.getClass();
        re6Var.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = num;
        this.h = str6;
        this.i = num2;
        this.j = str7;
        this.k = str8;
        this.l = num3;
        this.m = num4;
        this.n = num5;
        this.o = str9;
        this.p = num6;
        this.q = num7;
        this.r = num8;
        this.s = j2;
        this.t = se6Var;
        this.u = re6Var;
        this.v = i;
        this.w = j3;
        this.x = j4;
    }
}
