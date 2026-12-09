package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ju9 {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final String h;
    public final Integer i;

    public ju9(int i, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = i;
        this.h = str6;
        this.i = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju9)) {
            return false;
        }
        ju9 ju9Var = (ju9) obj;
        return e77.i(this.a, ju9Var.a) && e77.i(this.b, ju9Var.b) && e77.i(this.c, ju9Var.c) && e77.i(this.d, ju9Var.d) && e77.i(this.e, ju9Var.e) && e77.i(this.f, ju9Var.f) && this.g == ju9Var.g && e77.i(this.h, ju9Var.h) && e77.i(this.i, ju9Var.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        String str = this.d;
        int iHashCode2 = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iB = bjb.b(this.g, (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.h;
        int iHashCode4 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.i;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("WatchedMovieWithFanart(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", fanartUrl=", this.d, ", posterUrl=");
        tb2.A(sbO, this.e, ", watchedAt=", this.f, ", plays=");
        fk2.u(this.g, ", animeType=", this.h, ", airedEpisodes=", sbO);
        return fk2.n(sbO, this.i, ")");
    }
}
