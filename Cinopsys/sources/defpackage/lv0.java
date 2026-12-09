package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lv0 {
    public final String a;
    public final String b;
    public final nv0 c;
    public final int d;
    public final Integer e;
    public final Integer f;

    public lv0(String str, String str2, nv0 nv0Var, int i, Integer num, Integer num2) {
        str.getClass();
        nv0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = nv0Var;
        this.d = i;
        this.e = num;
        this.f = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv0)) {
            return false;
        }
        lv0 lv0Var = (lv0) obj;
        return e77.i(this.a, lv0Var.a) && e77.i(this.b, lv0Var.b) && this.c == lv0Var.c && this.d == lv0Var.d && e77.i(this.e, lv0Var.e) && e77.i(this.f, lv0Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = bjb.b(this.d, (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31);
        Integer num = this.e;
        int iHashCode2 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("BackdropCandidate(key=", this.a, ", backdropUrl=", this.b, ", source=");
        sbT.append(this.c);
        sbT.append(", position=");
        sbT.append(this.d);
        sbT.append(", rating=");
        return fk2.o(sbT, this.e, ", tmdbId=", this.f, ")");
    }
}
