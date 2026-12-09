package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dud {
    public static final cud Companion = new cud();
    public final String a;
    public final Integer b;
    public final int c;
    public final String d;
    public final Integer e;
    public final Integer f;
    public final Integer g;
    public final boolean h;
    public final String i;
    public final String j;
    public final Integer k;
    public final Double l;
    public final String m;
    public final boolean n;
    public final Integer o;

    public /* synthetic */ dud(int i, String str, Integer num, int i2, String str2, Integer num2, Integer num3, Integer num4, boolean z, String str3, String str4, Integer num5, Double d, String str5, boolean z2, Integer num6) {
        if (4 != (i & 4)) {
            n7b.c0(i, 4, bud.a.e());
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
            this.b = num;
        }
        this.c = i2;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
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
            this.g = num4;
        }
        if ((i & 128) == 0) {
            this.h = false;
        } else {
            this.h = z;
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
            this.k = num5;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = d;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str5;
        }
        if ((i & 8192) == 0) {
            this.n = false;
        } else {
            this.n = z2;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num6;
        }
    }

    public final String a() {
        return this.m;
    }

    public final String b() {
        String str = this.a;
        if (str == null) {
            str = null;
            Integer num = this.b;
            String strValueOf = num != null ? String.valueOf(num.intValue()) : null;
            if (strValueOf != null) {
                return strValueOf;
            }
            ds.r("SeasonBackup has neither showBackendId nor showTraktId");
        }
        return str;
    }

    public final int c() {
        return this.c;
    }

    public final Integer d() {
        return this.k;
    }

    public final Double e() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dud)) {
            return false;
        }
        dud dudVar = (dud) obj;
        return e77.i(this.a, dudVar.a) && e77.i(this.b, dudVar.b) && this.c == dudVar.c && e77.i(this.d, dudVar.d) && e77.i(this.e, dudVar.e) && e77.i(this.f, dudVar.f) && e77.i(this.g, dudVar.g) && this.h == dudVar.h && e77.i(this.i, dudVar.i) && e77.i(this.j, dudVar.j) && e77.i(this.k, dudVar.k) && e77.i(this.l, dudVar.l) && e77.i(this.m, dudVar.m) && this.n == dudVar.n && e77.i(this.o, dudVar.o);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iB = bjb.b(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str2 = this.d;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.g;
        int iD = tb2.d((iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31, 31, this.h);
        String str3 = this.i;
        int iHashCode5 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num5 = this.k;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Double d = this.l;
        int iHashCode8 = (iHashCode7 + (d == null ? 0 : d.hashCode())) * 31;
        String str5 = this.m;
        int iD2 = tb2.d((iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.n);
        Integer num6 = this.o;
        return iD2 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("SeasonBackup(showBackendId=", this.a, ", showTraktId=", this.b, ", seasonNumber=");
        fk2.u(this.c, ", backendId=", this.d, ", traktId=", sbO);
        fk2.y(sbO, this.e, ", tmdbId=", this.f, ", completedEpisodes=");
        sbO.append(this.g);
        sbO.append(", isInWatchlist=");
        sbO.append(this.h);
        sbO.append(", watchlistedAt=");
        tb2.A(sbO, this.i, ", lastWatchedAt=", this.j, ", userRating=");
        fk2.x(sbO, this.k, ", userRatingPrecise=", this.l, ", ratedAt=");
        bvc.x(this.m, ", ratingRemoteConfirmed=", ", airedEpisodes=", sbO, this.n);
        return fk2.n(sbO, this.o, ")");
    }

    public dud(String str, int i, String str2, Integer num, Integer num2, boolean z, String str3, String str4, Integer num3, Double d, String str5, boolean z2, Integer num4) {
        this.a = str;
        this.b = null;
        this.c = i;
        this.d = str2;
        this.e = null;
        this.f = num;
        this.g = num2;
        this.h = z;
        this.i = str3;
        this.j = str4;
        this.k = num3;
        this.l = d;
        this.m = str5;
        this.n = z2;
        this.o = num4;
    }
}
