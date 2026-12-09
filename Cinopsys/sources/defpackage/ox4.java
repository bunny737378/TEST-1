package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ox4 {
    public final int a;
    public final int b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final Integer g;
    public final Double h;
    public final String i;

    public ox4(int i, int i2, Double d, Integer num, Integer num2, String str, String str2, String str3, String str4) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = num;
        this.e = str2;
        this.f = str3;
        this.g = num2;
        this.h = d;
        this.i = str4;
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.f;
    }

    public final Double d() {
        return this.h;
    }

    public final Integer e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ox4)) {
            return false;
        }
        ox4 ox4Var = (ox4) obj;
        return this.a == ox4Var.a && this.b == ox4Var.b && e77.i(this.c, ox4Var.c) && e77.i(this.d, ox4Var.d) && e77.i(this.e, ox4Var.e) && e77.i(this.f, ox4Var.f) && e77.i(this.g, ox4Var.g) && e77.i(this.h, ox4Var.h) && e77.i(this.i, ox4Var.i);
    }

    public final int f() {
        return this.a;
    }

    public final String g() {
        return this.i;
    }

    public final String h() {
        return this.e;
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.h;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        String str4 = this.i;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final Integer i() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "EpisodeSummaryRow(seasonNumber=", ", episodeNumber=", ", backendId=");
        b3.v(this.d, this.c, ", tmdbId=", ", title=", sbS);
        tb2.A(sbS, this.e, ", firstAired=", this.f, ", runtime=");
        fk2.x(sbS, this.g, ", rating=", this.h, ", stillUrl=");
        return tb2.q(sbS, this.i, ")");
    }
}
