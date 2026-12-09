package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s82 extends u82 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final int g;
    public final int h;
    public final Integer i;

    public s82(int i, int i2, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        bjb.z(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = num;
        this.g = i;
        this.h = i2;
        this.i = num2;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s82)) {
            return false;
        }
        s82 s82Var = (s82) obj;
        return e77.i(this.a, s82Var.a) && e77.i(this.b, s82Var.b) && e77.i(this.c, s82Var.c) && e77.i(this.d, s82Var.d) && e77.i(this.e, s82Var.e) && e77.i(this.f, s82Var.f) && this.g == s82Var.g && this.h == s82Var.h && e77.i(this.i, s82Var.i);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f;
        int iB = bjb.b(this.h, bjb.b(this.g, (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31), 31);
        Integer num2 = this.i;
        return iB + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("Episode(episodeBackendId=", this.a, ", showBackendId=", this.b, ", title=");
        tb2.A(sbT, this.c, ", posterUrl=", this.d, ", backdropUrl=");
        b3.v(this.f, this.e, ", runtime=", ", seasonNumber=", sbT);
        lra.B(sbT, this.g, ", episodeNumber=", this.h, ", showTmdbId=");
        return fk2.n(sbT, this.i, ")");
    }
}
