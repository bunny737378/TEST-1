package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kff {
    public final Double a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final Integer l;
    public final String m;

    public kff(Double d, Integer num, String str, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num3, String str9) {
        this.a = d;
        this.b = num;
        this.c = str;
        this.d = num2;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = str8;
        this.l = num3;
        this.m = str9;
    }

    public final String a() {
        return this.m;
    }

    public final String b() {
        return this.k;
    }

    public final String c() {
        return this.j;
    }

    public final String d() {
        return this.f;
    }

    public final String e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kff)) {
            return false;
        }
        kff kffVar = (kff) obj;
        return e77.i(this.a, kffVar.a) && e77.i(this.b, kffVar.b) && e77.i(this.c, kffVar.c) && e77.i(this.d, kffVar.d) && e77.i(this.e, kffVar.e) && e77.i(this.f, kffVar.f) && e77.i(this.g, kffVar.g) && e77.i(this.h, kffVar.h) && e77.i(this.i, kffVar.i) && e77.i(this.j, kffVar.j) && e77.i(this.k, kffVar.k) && e77.i(this.l, kffVar.l) && e77.i(this.m, kffVar.m);
    }

    public final String f() {
        return this.h;
    }

    public final String g() {
        return this.e;
    }

    public final Integer h() {
        return this.d;
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.k;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num3 = this.l;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str9 = this.m;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final Double i() {
        return this.a;
    }

    public final String j() {
        return this.c;
    }

    public final String k() {
        return this.i;
    }

    public final Integer l() {
        return this.l;
    }

    public final Integer m() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowMetadataExtract(simklRating=");
        sb.append(this.a);
        sb.append(", totalEpisodes=");
        sb.append(this.b);
        sb.append(", status=");
        b3.v(this.d, this.c, ", runtime=", ", overview=", sb);
        tb2.A(sb, this.e, ", fanartUrl=", this.f, ", genres=");
        tb2.A(sb, this.g, ", network=", this.h, ", title=");
        tb2.A(sb, this.i, ", englishTitle=", this.j, ", animeType=");
        b3.v(this.l, this.k, ", tmdbId=", ", airsTimezone=", sb);
        return tb2.q(sb, this.m, ")");
    }

    public /* synthetic */ kff(Double d, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(d, num, str, num2, str2, str3, str4, str5, str6, null, null, num3, str7);
    }
}
