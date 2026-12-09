package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ws9 {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;
    public final String h;
    public final Integer i;

    public ws9(int i, int i2, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
        this.g = i2;
        this.h = str5;
        this.i = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ws9)) {
            return false;
        }
        ws9 ws9Var = (ws9) obj;
        return e77.i(this.a, ws9Var.a) && e77.i(this.b, ws9Var.b) && e77.i(this.c, ws9Var.c) && e77.i(this.d, ws9Var.d) && e77.i(this.e, ws9Var.e) && this.f == ws9Var.f && this.g == ws9Var.g && e77.i(this.h, ws9Var.h) && e77.i(this.i, ws9Var.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        String str = this.d;
        int iHashCode2 = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iB = bjb.b(this.g, bjb.b(this.f, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.h;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.i;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MostPlayedWithFanart(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", fanartUrl=", this.d, ", posterUrl=");
        cg5.w(this.f, this.e, ", plays=", ", totalRuntime=", sbO);
        fk2.u(this.g, ", animeType=", this.h, ", airedEpisodes=", sbO);
        return fk2.n(sbO, this.i, ")");
    }
}
