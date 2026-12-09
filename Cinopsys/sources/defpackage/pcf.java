package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pcf {
    public static final ocf Companion = new ocf();
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final Boolean f;
    public final String g;
    public final Long h;
    public final scf i;
    public final iff j;

    public /* synthetic */ pcf(int i, String str, String str2, Integer num, String str3, String str4, Boolean bool, String str5, Long l, scf scfVar, iff iffVar) {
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
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bool;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = l;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = scfVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = iffVar;
        }
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.a;
    }

    public final iff c() {
        return this.j;
    }

    public final scf d() {
        return this.i;
    }

    public final String e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pcf)) {
            return false;
        }
        pcf pcfVar = (pcf) obj;
        return e77.i(this.a, pcfVar.a) && e77.i(this.b, pcfVar.b) && e77.i(this.c, pcfVar.c) && e77.i(this.d, pcfVar.d) && e77.i(this.e, pcfVar.e) && e77.i(this.f, pcfVar.f) && e77.i(this.g, pcfVar.g) && e77.i(this.h, pcfVar.h) && e77.i(this.i, pcfVar.i) && e77.i(this.j, pcfVar.j);
    }

    public final String f() {
        return this.b;
    }

    public final Integer g() {
        return this.c;
    }

    public final Boolean h() {
        return this.f;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.h;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        scf scfVar = this.i;
        int iHashCode9 = (iHashCode8 + (scfVar == null ? 0 : scfVar.hashCode())) * 31;
        iff iffVar = this.j;
        return iHashCode9 + (iffVar != null ? iffVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklListMovie(lastWatchedAt=", this.a, ", status=", this.b, ", userRating=");
        fk2.v(this.c, ", ratedAt=", this.d, ", addedToWatchlistAt=", sbT);
        sbT.append(this.e);
        sbT.append(", isRewatch=");
        sbT.append(this.f);
        sbT.append(", rewatchStatus=");
        sbT.append(this.g);
        sbT.append(", rewatchId=");
        sbT.append(this.h);
        sbT.append(", movie=");
        sbT.append(this.i);
        sbT.append(", memo=");
        sbT.append(this.j);
        sbT.append(")");
        return sbT.toString();
    }
}
