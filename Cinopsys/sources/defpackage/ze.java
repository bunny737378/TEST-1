package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ze {
    public final wv0 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final long h;
    public final Integer i;
    public final String j;
    public final Integer k;
    public final Integer l;
    public final Integer m;
    public final y62 n;
    public final Long o;
    public final String p;

    public /* synthetic */ ze(wv0 wv0Var, String str, String str2, String str3, String str4, String str5, long j, long j2, Integer num, String str6, Integer num2, Integer num3, Integer num4, y62 y62Var, Long l, String str7, int i) {
        this(wv0Var, str, str2, str3, str4, str5, j, j2, num, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : num2, (i & 2048) != 0 ? null : num3, num4, y62Var, (i & 16384) != 0 ? null : l, str7);
    }

    public static boolean c(ze zeVar) {
        gu3 gu3Var = gu3.a;
        return gu3.A() >= zeVar.h;
    }

    public final long a() {
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        return (this.n == y62.t || e77.i(this.p, "scrobble") || j3 <= 0) ? j : ((j3 * 95) / 100) + j2;
    }

    public final boolean b() {
        return e77.i(this.c, "episode");
    }

    public final boolean d() {
        return e77.i(this.c, "movie");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ze)) {
            return false;
        }
        ze zeVar = (ze) obj;
        return this.a == zeVar.a && e77.i(this.b, zeVar.b) && e77.i(this.c, zeVar.c) && e77.i(this.d, zeVar.d) && e77.i(this.e, zeVar.e) && e77.i(this.f, zeVar.f) && this.g == zeVar.g && this.h == zeVar.h && e77.i(this.i, zeVar.i) && e77.i(this.j, zeVar.j) && e77.i(this.k, zeVar.k) && e77.i(this.l, zeVar.l) && e77.i(this.m, zeVar.m) && this.n == zeVar.n && e77.i(this.o, zeVar.o) && e77.i(this.p, zeVar.p);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iD = bjb.d(bjb.d((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.g), 31, this.h);
        Integer num = this.i;
        int iHashCode2 = (iD + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.k;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.l;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.m;
        int iHashCode6 = (this.n.hashCode() + ((iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31)) * 31;
        Long l = this.o;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.p;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActiveCheckIn(backend=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", mediaType=");
        tb2.A(sb, this.c, ", title=", this.d, ", posterUrl=");
        tb2.A(sb, this.e, ", backdropUrl=", this.f, ", startedAt=");
        sb.append(this.g);
        bjb.B(sb, ", expiresAt=", this.h, ", runtime=");
        fk2.v(this.i, ", showBackendId=", this.j, ", seasonNumber=", sb);
        fk2.y(sb, this.k, ", episodeNumber=", this.l, ", tmdbId=");
        sb.append(this.m);
        sb.append(", origin=");
        sb.append(this.n);
        sb.append(", historyId=");
        sb.append(this.o);
        sb.append(", action=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }

    public ze(wv0 wv0Var, String str, String str2, String str3, String str4, String str5, long j, long j2, Integer num, String str6, Integer num2, Integer num3, Integer num4, y62 y62Var, Long l, String str7) {
        wv0Var.getClass();
        str.getClass();
        str3.getClass();
        y62Var.getClass();
        this.a = wv0Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = j;
        this.h = j2;
        this.i = num;
        this.j = str6;
        this.k = num2;
        this.l = num3;
        this.m = num4;
        this.n = y62Var;
        this.o = l;
        this.p = str7;
    }
}
