package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d0d {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;

    public d0d(String str, Integer num, String str2, String str3, String str4, String str5, String str6, Integer num2) {
        str.getClass();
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
        if (!(obj instanceof d0d)) {
            return false;
        }
        d0d d0dVar = (d0d) obj;
        return e77.i(this.a, d0dVar.a) && e77.i(this.b, d0dVar.b) && e77.i(this.c, d0dVar.c) && e77.i(this.d, d0dVar.d) && e77.i(this.e, d0dVar.e) && e77.i(this.f, d0dVar.f) && e77.i(this.g, d0dVar.g) && e77.i(this.h, d0dVar.h);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.h;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("RecentlyWatchedFromHistory(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", posterUrl=", this.d, ", fanartUrl=");
        tb2.A(sbO, this.e, ", watchedAt=", this.f, ", animeType=");
        sbO.append(this.g);
        sbO.append(", airedEpisodes=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }
}
