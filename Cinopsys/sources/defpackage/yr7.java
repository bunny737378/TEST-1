package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yr7 implements zr7 {
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;
    public final boolean i;

    public yr7(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = z;
        this.i = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yr7)) {
            return false;
        }
        yr7 yr7Var = (yr7) obj;
        return e77.i(this.a, yr7Var.a) && e77.i(this.b, yr7Var.b) && e77.i(this.c, yr7Var.c) && e77.i(this.d, yr7Var.d) && e77.i(this.e, yr7Var.e) && e77.i(this.f, yr7Var.f) && e77.i(this.g, yr7Var.g) && this.h == yr7Var.h && this.i == yr7Var.i;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        Integer num2 = this.d;
        int iHashCode2 = (iE + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        return Boolean.hashCode(this.i) + tb2.d((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.h);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("Show(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", network=", sbO);
        tb2.A(sbO, this.e, ", posterUrl=", this.f, ", overview=");
        bvc.x(this.g, ", isAnime=", ", isAnimeFilm=", sbO, this.h);
        return lra.r(sbO, this.i, ")");
    }
}
