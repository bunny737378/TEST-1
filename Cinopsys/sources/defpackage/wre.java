package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wre {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final int e;
    public final Double f;
    public final boolean g;
    public final String h;
    public final Integer i;
    public final String j;
    public final String k;

    public wre(String str, Integer num, String str2, String str3, int i, Double d, boolean z, String str4, Integer num2, String str5, String str6) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = d;
        this.g = z;
        this.h = str4;
        this.i = num2;
        this.j = str5;
        this.k = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wre)) {
            return false;
        }
        wre wreVar = (wre) obj;
        return e77.i(this.a, wreVar.a) && e77.i(this.b, wreVar.b) && e77.i(this.c, wreVar.c) && e77.i(this.d, wreVar.d) && this.e == wreVar.e && e77.i(this.f, wreVar.f) && this.g == wreVar.g && e77.i(this.h, wreVar.h) && e77.i(this.i, wreVar.i) && e77.i(this.j, wreVar.j) && e77.i(this.k, wreVar.k);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        String str = this.d;
        int iB = bjb.b(this.e, (iE + (str == null ? 0 : str.hashCode())) * 31, 31);
        Double d = this.f;
        int iD = tb2.d((iB + (d == null ? 0 : d.hashCode())) * 31, 31, this.g);
        String str2 = this.h;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("RatedShowOnDay(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", englishTitle=", this.d, ", userRating=");
        sbO.append(this.e);
        sbO.append(", userRatingPrecise=");
        sbO.append(this.f);
        sbO.append(", isAnime=");
        bjb.A(", animeType=", this.h, ", airedEpisodes=", sbO, this.g);
        fk2.v(this.i, ", posterUrl=", this.j, ", fanartUrl=", sbO);
        return tb2.q(sbO, this.k, ")");
    }
}
