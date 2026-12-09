package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a99 {
    public static final z89 Companion = new z89();
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final zs8 g;

    public /* synthetic */ a99(int i, zs8 zs8Var, Integer num, Integer num2, String str, String str2, String str3, String str4) {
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
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = zs8Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a99)) {
            return false;
        }
        a99 a99Var = (a99) obj;
        return e77.i(this.a, a99Var.a) && e77.i(this.b, a99Var.b) && e77.i(this.c, a99Var.c) && e77.i(this.d, a99Var.d) && e77.i(this.e, a99Var.e) && e77.i(this.f, a99Var.f) && e77.i(this.g, a99Var.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        zs8 zs8Var = this.g;
        return iHashCode6 + (zs8Var != null ? zs8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MdblistWatchlistItem(watchlistAt=", this.a, ", mediatype=", this.b, ", title=");
        b3.v(this.d, this.c, ", year=", ", runtime=", sbT);
        fk2.v(this.e, ", status=", this.f, ", ids=", sbT);
        sbT.append(this.g);
        sbT.append(")");
        return sbT.toString();
    }
}
