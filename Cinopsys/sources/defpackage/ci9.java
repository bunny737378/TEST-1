package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ci9 {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;

    public ci9(String str, Integer num, String str2, String str3, String str4, String str5, String str6, Integer num2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci9)) {
            return false;
        }
        ci9 ci9Var = (ci9) obj;
        return e77.i(this.a, ci9Var.a) && e77.i(this.b, ci9Var.b) && e77.i(this.c, ci9Var.c) && e77.i(this.d, ci9Var.d) && e77.i(this.e, ci9Var.e) && e77.i(this.f, ci9Var.f) && e77.i(this.g, ci9Var.g) && e77.i(this.h, ci9Var.h);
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
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.h;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MediaWithWatchDate(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", posterUrl=", this.d, ", fanartUrl=");
        tb2.A(sbO, this.e, ", watchedAt=", this.f, ", animeType=");
        sbO.append(this.g);
        sbO.append(", airedEpisodes=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }
}
