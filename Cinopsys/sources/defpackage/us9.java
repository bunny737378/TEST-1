package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class us9 {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;
    public final String h;
    public final Integer i;

    public us9(int i, int i2, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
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
        if (!(obj instanceof us9)) {
            return false;
        }
        us9 us9Var = (us9) obj;
        return e77.i(this.a, us9Var.a) && e77.i(this.b, us9Var.b) && e77.i(this.c, us9Var.c) && e77.i(this.d, us9Var.d) && e77.i(this.e, us9Var.e) && this.f == us9Var.f && this.g == us9Var.g && e77.i(this.h, us9Var.h) && e77.i(this.i, us9Var.i);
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
        int iB = bjb.b(this.g, bjb.b(this.f, (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31);
        String str4 = this.h;
        int iHashCode5 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.i;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MostPlayedFromHistory(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", fanartUrl=", this.d, ", posterUrl=");
        cg5.w(this.f, this.e, ", plays=", ", totalRuntime=", sbO);
        fk2.u(this.g, ", animeType=", this.h, ", airedEpisodes=", sbO);
        return fk2.n(sbO, this.i, ")");
    }
}
