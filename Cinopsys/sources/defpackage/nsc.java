package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nsc {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final String g;
    public final Integer h;

    public nsc(int i, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
        this.g = str5;
        this.h = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nsc)) {
            return false;
        }
        nsc nscVar = (nsc) obj;
        return e77.i(this.a, nscVar.a) && e77.i(this.b, nscVar.b) && e77.i(this.c, nscVar.c) && e77.i(this.d, nscVar.d) && e77.i(this.e, nscVar.e) && this.f == nscVar.f && e77.i(this.g, nscVar.g) && e77.i(this.h, nscVar.h);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        String str = this.d;
        int iHashCode2 = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iB = bjb.b(this.f, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.g;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.h;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("RatedMediaWithPoster(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", posterUrl=", this.d, ", fanartUrl=");
        cg5.w(this.f, this.e, ", userRating=", ", animeType=", sbO);
        sbO.append(this.g);
        sbO.append(", airedEpisodes=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }
}
