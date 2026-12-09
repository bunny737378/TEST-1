package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ks8 {
    public static final js8 Companion = new js8();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Double e;
    public final fs8 f;
    public final ts8 g;

    public /* synthetic */ ks8(int i, String str, String str2, String str3, String str4, Double d, fs8 fs8Var, ts8 ts8Var) {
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
            this.f = fs8Var;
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
        if (!(obj instanceof ks8)) {
            return false;
        }
        ks8 ks8Var = (ks8) obj;
        return e77.i(this.a, ks8Var.a) && e77.i(this.b, ks8Var.b) && e77.i(this.c, ks8Var.c) && e77.i(this.d, ks8Var.d) && e77.i(this.e, ks8Var.e) && e77.i(this.f, ks8Var.f) && e77.i(this.g, ks8Var.g);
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
        fs8 fs8Var = this.f;
        int iHashCode6 = (iHashCode5 + (fs8Var == null ? 0 : fs8Var.hashCode())) * 31;
        ts8 ts8Var = this.g;
        return iHashCode6 + (ts8Var != null ? ts8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MdblistFollowingActivityItem(id=", this.a, ", category=", this.b, ", itemType=");
        tb2.A(sbT, this.c, ", activityAt=", this.d, ", rating=");
        sbT.append(this.e);
        sbT.append(", user=");
        sbT.append(this.f);
        sbT.append(", target=");
        sbT.append(this.g);
        sbT.append(")");
        return sbT.toString();
    }
}
