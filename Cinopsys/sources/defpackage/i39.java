package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i39 {
    public static final h39 Companion = new h39();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Double e;
    public final Double f;
    public final ts8 g;

    public /* synthetic */ i39(int i, String str, String str2, String str3, String str4, Double d, Double d2, ts8 ts8Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = d;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = d2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = ts8Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i39)) {
            return false;
        }
        i39 i39Var = (i39) obj;
        return e77.i(this.a, i39Var.a) && e77.i(this.b, i39Var.b) && e77.i(this.c, i39Var.c) && e77.i(this.d, i39Var.d) && e77.i(this.e, i39Var.e) && e77.i(this.f, i39Var.f) && e77.i(this.g, i39Var.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.e;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f;
        int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
        ts8 ts8Var = this.g;
        return iHashCode6 + (ts8Var != null ? ts8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MdblistRatingRow(id=", this.a, ", itemType=", this.b, ", ratedAt=");
        tb2.A(sbT, this.c, ", ratedDate=", this.d, ", rating=");
        sbT.append(this.e);
        sbT.append(", ratingPrecise=");
        sbT.append(this.f);
        sbT.append(", target=");
        sbT.append(this.g);
        sbT.append(")");
        return sbT.toString();
    }
}
