package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cdf {
    public static final bdf Companion = new bdf();
    public static final zj7[] q = {null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new b4f(20)), null, null};
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final Integer g;
    public final Integer h;
    public final String i;
    public final Boolean j;
    public final String k;
    public final Long l;
    public final fdf m;
    public final List n;
    public final fdf o;
    public final iff p;

    public /* synthetic */ cdf(int i, String str, String str2, String str3, Integer num, String str4, String str5, Integer num2, Integer num3, String str6, Boolean bool, String str7, Long l, fdf fdfVar, List list, fdf fdfVar2, iff iffVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num3;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str6;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = bool;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str7;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = l;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = fdfVar;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = list;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = fdfVar2;
        }
        if ((i & 32768) == 0) {
            this.p = null;
        } else {
            this.p = iffVar;
        }
    }

    public final String a() {
        return this.f;
    }

    public final String b() {
        return this.i;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public final iff e() {
        return this.p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cdf)) {
            return false;
        }
        cdf cdfVar = (cdf) obj;
        return e77.i(this.a, cdfVar.a) && e77.i(this.b, cdfVar.b) && e77.i(this.c, cdfVar.c) && e77.i(this.d, cdfVar.d) && e77.i(this.e, cdfVar.e) && e77.i(this.f, cdfVar.f) && e77.i(this.g, cdfVar.g) && e77.i(this.h, cdfVar.h) && e77.i(this.i, cdfVar.i) && e77.i(this.j, cdfVar.j) && e77.i(this.k, cdfVar.k) && e77.i(this.l, cdfVar.l) && e77.i(this.m, cdfVar.m) && e77.i(this.n, cdfVar.n) && e77.i(this.o, cdfVar.o) && e77.i(this.p, cdfVar.p);
    }

    public final fdf f() {
        fdf fdfVar = this.m;
        return fdfVar == null ? this.o : fdfVar;
    }

    public final String g() {
        return this.e;
    }

    public final List h() {
        return this.n;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.h;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.j;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l = this.l;
        int iHashCode12 = (iHashCode11 + (l == null ? 0 : l.hashCode())) * 31;
        fdf fdfVar = this.m;
        int iHashCode13 = (iHashCode12 + (fdfVar == null ? 0 : fdfVar.hashCode())) * 31;
        List list = this.n;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        fdf fdfVar2 = this.o;
        int iHashCode15 = (iHashCode14 + (fdfVar2 == null ? 0 : fdfVar2.hashCode())) * 31;
        iff iffVar = this.p;
        return iHashCode15 + (iffVar != null ? iffVar.hashCode() : 0);
    }

    public final String i() {
        return this.c;
    }

    public final Integer j() {
        return this.g;
    }

    public final Integer k() {
        return this.d;
    }

    public final Integer l() {
        return this.h;
    }

    public final Boolean m() {
        return this.j;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklListShow(lastWatchedAt=", this.a, ", lastWatched=", this.b, ", status=");
        b3.v(this.d, this.c, ", userRating=", ", ratedAt=", sbT);
        tb2.A(sbT, this.e, ", addedToWatchlistAt=", this.f, ", totalEpisodesCount=");
        fk2.y(sbT, this.g, ", watchedEpisodesCount=", this.h, ", animeType=");
        sbT.append(this.i);
        sbT.append(", isRewatch=");
        sbT.append(this.j);
        sbT.append(", rewatchStatus=");
        sbT.append(this.k);
        sbT.append(", rewatchId=");
        sbT.append(this.l);
        sbT.append(", show=");
        sbT.append(this.m);
        sbT.append(", seasons=");
        sbT.append(this.n);
        sbT.append(", anime=");
        sbT.append(this.o);
        sbT.append(", memo=");
        sbT.append(this.p);
        sbT.append(")");
        return sbT.toString();
    }
}
