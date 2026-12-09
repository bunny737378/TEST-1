package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t82 extends u82 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final Integer f;

    public t82(Integer num, Integer num2, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = num;
        this.f = num2;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t82)) {
            return false;
        }
        t82 t82Var = (t82) obj;
        return e77.i(this.a, t82Var.a) && e77.i(this.b, t82Var.b) && e77.i(this.c, t82Var.c) && e77.i(this.d, t82Var.d) && e77.i(this.e, t82Var.e) && e77.i(this.f, t82Var.f);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("Movie(movieBackendId=", this.a, ", title=", this.b, ", posterUrl=");
        tb2.A(sbT, this.c, ", backdropUrl=", this.d, ", runtime=");
        return fk2.o(sbT, this.e, ", tmdbId=", this.f, ")");
    }
}
