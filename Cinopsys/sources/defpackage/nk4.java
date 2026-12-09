package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nk4 {
    public final String a;
    public final int b;
    public final String c;
    public final Double d;
    public final String e;
    public final Integer f;
    public final Double g;
    public final Integer h;
    public final Integer i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;

    public nk4(String str, int i, String str2, Double d, String str3, Integer num, Double d2, Integer num2, Integer num3, String str4, String str5, String str6, String str7, String str8, String str9) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = d;
        this.e = str3;
        this.f = num;
        this.g = d2;
        this.h = num2;
        this.i = num3;
        this.j = str4;
        this.k = str5;
        this.l = str6;
        this.m = str7;
        this.n = str8;
        this.o = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk4)) {
            return false;
        }
        nk4 nk4Var = (nk4) obj;
        return e77.i(this.a, nk4Var.a) && this.b == nk4Var.b && e77.i(this.c, nk4Var.c) && e77.i(this.d, nk4Var.d) && e77.i(this.e, nk4Var.e) && e77.i(this.f, nk4Var.f) && e77.i(this.g, nk4Var.g) && e77.i(this.h, nk4Var.h) && e77.i(this.i, nk4Var.i) && e77.i(this.j, nk4Var.j) && e77.i(this.k, nk4Var.k) && e77.i(this.l, nk4Var.l) && e77.i(this.m, nk4Var.m) && e77.i(this.n, nk4Var.n) && e77.i(this.o, nk4Var.o);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        Double d = this.d;
        int iHashCode = (iE + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Double d2 = this.g;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.l;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.n;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.o;
        return iHashCode11 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("DroppedSeasonRow(showBackendId=", this.b, this.a, ", seasonNumber=", ", hiddenAt=");
        fk2.z(sbN, this.c, ", hiddenRating=", this.d, ", showTitle=");
        b3.v(this.f, this.e, ", showYear=", ", showRating=", sbN);
        sbN.append(this.g);
        sbN.append(", showUserRating=");
        sbN.append(this.h);
        sbN.append(", showTmdbId=");
        fk2.v(this.i, ", cachedTitle=", this.j, ", posterUrl=", sbN);
        tb2.A(sbN, this.k, ", fanartUrl=", this.l, ", posterColors=");
        tb2.A(sbN, this.m, ", network=", this.n, ", englishTitle=");
        return tb2.q(sbN, this.o, ")");
    }
}
