package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qj9 {
    public final String a;
    public final String b;
    public final int c;
    public final Double d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final String i;
    public final Integer j;
    public final wh9 k;

    public qj9(String str, String str2, int i, Double d, String str3, boolean z, boolean z2, String str4, String str5, Integer num, wh9 wh9Var) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = d;
        this.e = str3;
        this.f = z;
        this.g = z2;
        this.h = str4;
        this.i = str5;
        this.j = num;
        this.k = wh9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj9)) {
            return false;
        }
        qj9 qj9Var = (qj9) obj;
        return e77.i(this.a, qj9Var.a) && e77.i(this.b, qj9Var.b) && this.c == qj9Var.c && e77.i(this.d, qj9Var.d) && e77.i(this.e, qj9Var.e) && this.f == qj9Var.f && this.g == qj9Var.g && e77.i(this.h, qj9Var.h) && e77.i(this.i, qj9Var.i) && e77.i(this.j, qj9Var.j) && this.k == qj9Var.k;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = bjb.b(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        Double d = this.d;
        int iD = tb2.d(tb2.d(bjb.e((iB + (d == null ? 0 : d.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g);
        String str2 = this.h;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.j;
        return this.k.hashCode() + ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MemoryRating(title=", this.a, ", englishTitle=", this.b, ", rating=");
        sbT.append(this.c);
        sbT.append(", ratingPrecise=");
        sbT.append(this.d);
        sbT.append(", backendId=");
        bvc.x(this.e, ", openAsMovie=", ", isAnime=", sbT, this.f);
        bjb.A(", posterUrl=", this.h, ", fanartUrl=", sbT, this.g);
        b3.v(this.j, this.i, ", tmdbId=", ", mediaType=", sbT);
        sbT.append(this.k);
        sbT.append(")");
        return sbT.toString();
    }
}
