package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k1j {
    public static final j1j Companion = new j1j();
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final Integer h;
    public final String i;
    public final Integer j;
    public final String k;
    public final Integer l;
    public final Integer m;
    public final String n;
    public final Integer o;
    public final Integer p;
    public final Integer q;
    public final Integer r;
    public final Integer s;
    public final String t;
    public final String u;
    public final String v;

    public /* synthetic */ k1j(int i, String str, Long l, String str2, String str3, String str4, String str5, Integer num, Integer num2, String str6, Integer num3, String str7, Integer num4, Integer num5, String str8, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, String str9, String str10, String str11) {
        if (28 != (i & 28)) {
            n7b.c0(i, 28, i1j.a.e());
            throw null;
        }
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
        this.c = str2;
        this.d = str3;
        this.e = str4;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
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
            this.i = str6;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num3;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str7;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = num4;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = num5;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str8;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num6;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = num7;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = num8;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = num9;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = num10;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = str9;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = str10;
        }
        if ((i & 2097152) == 0) {
            this.v = null;
        } else {
            this.v = str11;
        }
    }

    public final String a() {
        String str = this.a;
        if (str == null) {
            str = null;
            Long l = this.b;
            String strValueOf = l != null ? String.valueOf(l.longValue()) : null;
            if (strValueOf != null) {
                return strValueOf;
            }
            ds.r("WatchHistoryBackup has neither backendHistoryId nor traktHistoryId");
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1j)) {
            return false;
        }
        k1j k1jVar = (k1j) obj;
        return e77.i(this.a, k1jVar.a) && e77.i(this.b, k1jVar.b) && e77.i(this.c, k1jVar.c) && e77.i(this.d, k1jVar.d) && e77.i(this.e, k1jVar.e) && e77.i(this.f, k1jVar.f) && e77.i(this.g, k1jVar.g) && e77.i(this.h, k1jVar.h) && e77.i(this.i, k1jVar.i) && e77.i(this.j, k1jVar.j) && e77.i(this.k, k1jVar.k) && e77.i(this.l, k1jVar.l) && e77.i(this.m, k1jVar.m) && e77.i(this.n, k1jVar.n) && e77.i(this.o, k1jVar.o) && e77.i(this.p, k1jVar.p) && e77.i(this.q, k1jVar.q) && e77.i(this.r, k1jVar.r) && e77.i(this.s, k1jVar.s) && e77.i(this.t, k1jVar.t) && e77.i(this.u, k1jVar.u) && e77.i(this.v, k1jVar.v);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iE = bjb.e(bjb.e(bjb.e((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c), 31, this.d), 31, this.e);
        String str2 = this.f;
        int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.j;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.l;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.m;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str5 = this.n;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num6 = this.o;
        int iHashCode11 = (iHashCode10 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.p;
        int iHashCode12 = (iHashCode11 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.q;
        int iHashCode13 = (iHashCode12 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.r;
        int iHashCode14 = (iHashCode13 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.s;
        int iHashCode15 = (iHashCode14 + (num10 == null ? 0 : num10.hashCode())) * 31;
        String str6 = this.t;
        int iHashCode16 = (iHashCode15 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.u;
        int iHashCode17 = (iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.v;
        return iHashCode17 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchHistoryBackup(backendHistoryId=");
        sb.append(this.a);
        sb.append(", traktHistoryId=");
        sb.append(this.b);
        sb.append(", watchedAt=");
        tb2.A(sb, this.c, ", action=", this.d, ", mediaType=");
        tb2.A(sb, this.e, ", mediaBackendId=", this.f, ", mediaTraktId=");
        fk2.y(sb, this.g, ", mediaTmdbId=", this.h, ", mediaTitle=");
        b3.v(this.j, this.i, ", mediaYear=", ", showBackendId=", sb);
        b3.v(this.l, this.k, ", showTraktId=", ", showTmdbId=", sb);
        fk2.v(this.m, ", showTitle=", this.n, ", seasonNumber=", sb);
        fk2.y(sb, this.o, ", episodeNumber=", this.p, ", runtime=");
        fk2.y(sb, this.q, ", watchedHour=", this.r, ", watchedDayOfWeek=");
        fk2.v(this.s, ", stillUrl=", this.t, ", provenance=", sb);
        return cg5.r(sb, this.u, ", kind=", this.v, ")");
    }

    public k1j(String str, String str2, String str3, String str4, String str5, Integer num, String str6, Integer num2, String str7, Integer num3, String str8, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, String str9, String str10, String str11) {
        bjb.z(str2, str3, str4);
        this.a = str;
        this.b = null;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = null;
        this.h = num;
        this.i = str6;
        this.j = num2;
        this.k = str7;
        this.l = null;
        this.m = num3;
        this.n = str8;
        this.o = num4;
        this.p = num5;
        this.q = num6;
        this.r = num7;
        this.s = num8;
        this.t = str9;
        this.u = str10;
        this.v = str11;
    }
}
