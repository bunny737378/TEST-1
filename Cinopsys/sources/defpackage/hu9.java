package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hu9 {
    public final String a;
    public final Integer b;
    public final String c;
    public final int d;
    public final Double e;
    public final String f;
    public final String g;

    public hu9(String str, Integer num, String str2, int i, Double d, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = i;
        this.e = d;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hu9)) {
            return false;
        }
        hu9 hu9Var = (hu9) obj;
        return e77.i(this.a, hu9Var.a) && e77.i(this.b, hu9Var.b) && e77.i(this.c, hu9Var.c) && this.d == hu9Var.d && e77.i(this.e, hu9Var.e) && e77.i(this.f, hu9Var.f) && e77.i(this.g, hu9Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iB = bjb.b(this.d, bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c), 31);
        Double d = this.e;
        int iHashCode2 = (iB + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.f;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("RatedMovieOnDay(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        cg5.w(this.d, this.c, ", userRating=", ", userRatingPrecise=", sbO);
        sbO.append(this.e);
        sbO.append(", posterUrl=");
        sbO.append(this.f);
        sbO.append(", fanartUrl=");
        return tb2.q(sbO, this.g, ")");
    }
}
