package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mrc {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final String g;
    public final Integer h;

    public mrc(int i, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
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
        if (!(obj instanceof mrc)) {
            return false;
        }
        mrc mrcVar = (mrc) obj;
        return e77.i(this.a, mrcVar.a) && e77.i(this.b, mrcVar.b) && e77.i(this.c, mrcVar.c) && e77.i(this.d, mrcVar.d) && e77.i(this.e, mrcVar.e) && this.f == mrcVar.f && e77.i(this.g, mrcVar.g) && e77.i(this.h, mrcVar.h);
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
        int iB = bjb.b(this.f, (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.g;
        int iHashCode5 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.h;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("RatedMediaFromHistory(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", posterUrl=", this.d, ", fanartUrl=");
        cg5.w(this.f, this.e, ", userRating=", ", animeType=", sbO);
        sbO.append(this.g);
        sbO.append(", airedEpisodes=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }
}
