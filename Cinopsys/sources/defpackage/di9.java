package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class di9 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final Integer g;
    public final String h;
    public final Boolean i;
    public final ea8 j;
    public final boolean k;

    public di9(int i, int i2, String str, String str2, int i3, String str3, Integer num, String str4, Boolean bool, ea8 ea8Var, boolean z) {
        ea8Var.getClass();
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = i3;
        this.f = str3;
        this.g = num;
        this.h = str4;
        this.i = bool;
        this.j = ea8Var;
        this.k = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof di9)) {
            return false;
        }
        di9 di9Var = (di9) obj;
        return this.a == di9Var.a && this.b == di9Var.b && e77.i(this.c, di9Var.c) && e77.i(this.d, di9Var.d) && this.e == di9Var.e && e77.i(this.f, di9Var.f) && e77.i(this.g, di9Var.g) && e77.i(this.h, di9Var.h) && e77.i(this.i, di9Var.i) && e77.i(this.j, di9Var.j) && this.k == di9Var.k;
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iB2 = bjb.b(this.e, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.f;
        int iHashCode2 = (iB2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.i;
        return Boolean.hashCode(this.k) + ((this.j.q.hashCode() + ((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "MemoriesCardData(heroYearsAgo=", ", heroMonthsAgo=", ", heroTitle=");
        tb2.A(sbS, this.c, ", heroEnglishTitle=", this.d, ", otherTitleCount=");
        fk2.u(this.e, ", backdropUrl=", this.f, ", backdropTmdbId=", sbS);
        fk2.v(this.g, ", backdropBackendId=", this.h, ", backdropIsMovie=", sbS);
        sbS.append(this.i);
        sbS.append(", date=");
        sbS.append(this.j);
        sbS.append(", startsAfterFirstWatch=");
        return lra.r(sbS, this.k, ")");
    }
}
