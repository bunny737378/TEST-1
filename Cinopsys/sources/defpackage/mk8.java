package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mk8 {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final int f;

    public mk8(String str, String str2, String str3, Integer num, String str4, int i) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = str4;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mk8)) {
            return false;
        }
        mk8 mk8Var = (mk8) obj;
        return e77.i(this.a, mk8Var.a) && e77.i(this.b, mk8Var.b) && e77.i(this.c, mk8Var.c) && e77.i(this.d, mk8Var.d) && e77.i(this.e, mk8Var.e) && this.f == mk8Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        return Integer.hashCode(this.f) + bjb.e((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MarathonRow(showBackendId=", this.a, ", title=", this.b, ", posterUrl=");
        b3.v(this.d, this.c, ", tmdbId=", ", day=", sbT);
        sbT.append(this.e);
        sbT.append(", episodes=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
