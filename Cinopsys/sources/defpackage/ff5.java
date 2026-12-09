package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ff5 {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final Integer g;
    public final String h;
    public final Integer i;
    public final Integer j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final Integer o;

    public ff5(String str, String str2, String str3, Integer num, String str4, String str5, Integer num2, String str6, Integer num3, Integer num4, String str7, String str8, String str9, String str10, Integer num5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str7.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = str4;
        this.f = str5;
        this.g = num2;
        this.h = str6;
        this.i = num3;
        this.j = num4;
        this.k = str7;
        this.l = str8;
        this.m = str9;
        this.n = str10;
        this.o = num5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ff5)) {
            return false;
        }
        ff5 ff5Var = (ff5) obj;
        return e77.i(this.a, ff5Var.a) && e77.i(this.b, ff5Var.b) && e77.i(this.c, ff5Var.c) && e77.i(this.d, ff5Var.d) && e77.i(this.e, ff5Var.e) && e77.i(this.f, ff5Var.f) && e77.i(this.g, ff5Var.g) && e77.i(this.h, ff5Var.h) && e77.i(this.i, ff5Var.i) && e77.i(this.j, ff5Var.j) && e77.i(this.k, ff5Var.k) && e77.i(this.l, ff5Var.l) && e77.i(this.m, ff5Var.m) && e77.i(this.n, ff5Var.n) && e77.i(this.o, ff5Var.o);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.j;
        int iE2 = bjb.e((iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31, 31, this.k);
        String str4 = this.l;
        int iHashCode7 = (iE2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.n;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num5 = this.o;
        return iHashCode9 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("FirstLastPlayFromHistory(backendHistoryId=", this.a, ", mediaType=", this.b, ", mediaBackendId=");
        b3.v(this.d, this.c, ", mediaTmdbId=", ", mediaTitle=", sbT);
        tb2.A(sbT, this.e, ", showBackendId=", this.f, ", showTmdbId=");
        fk2.v(this.g, ", showTitle=", this.h, ", seasonNumber=", sbT);
        fk2.y(sbT, this.i, ", episodeNumber=", this.j, ", watchedAt=");
        tb2.A(sbT, this.k, ", fanartUrl=", this.l, ", posterUrl=");
        tb2.A(sbT, this.m, ", animeType=", this.n, ", airedEpisodes=");
        return fk2.n(sbT, this.o, ")");
    }
}
