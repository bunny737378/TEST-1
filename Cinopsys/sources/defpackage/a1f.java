package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a1f {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final Integer e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;
    public final String j;
    public final Integer k;

    public a1f(String str, Integer num, String str2, String str3, Integer num2, String str4, String str5, String str6, boolean z, String str7, Integer num3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = num2;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = z;
        this.j = str7;
        this.k = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1f)) {
            return false;
        }
        a1f a1fVar = (a1f) obj;
        return e77.i(this.a, a1fVar.a) && e77.i(this.b, a1fVar.b) && e77.i(this.c, a1fVar.c) && e77.i(this.d, a1fVar.d) && e77.i(this.e, a1fVar.e) && e77.i(this.f, a1fVar.f) && e77.i(this.g, a1fVar.g) && e77.i(this.h, a1fVar.h) && this.i == a1fVar.i && e77.i(this.j, a1fVar.j) && e77.i(this.k, a1fVar.k);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        String str = this.d;
        int iHashCode2 = (iE + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iD = tb2.d((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.i);
        String str5 = this.j;
        int iHashCode6 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.k;
        return iHashCode6 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("ShowSearchRow(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", englishTitle=", this.d, ", year=");
        fk2.v(this.e, ", posterUrl=", this.f, ", network=", sbO);
        tb2.A(sbO, this.g, ", overview=", this.h, ", isAnime=");
        bjb.A(", animeType=", this.j, ", airedEpisodes=", sbO, this.i);
        return fk2.n(sbO, this.k, ")");
    }
}
