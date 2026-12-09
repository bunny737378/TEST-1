package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w29 {
    public static final v29 Companion = new v29();
    public final String a;
    public final Double b;
    public final Double c;
    public final ay8 d;

    public /* synthetic */ w29(int i, String str, Double d, Double d2, ay8 ay8Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = ay8Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w29)) {
            return false;
        }
        w29 w29Var = (w29) obj;
        return e77.i(this.a, w29Var.a) && e77.i(this.b, w29Var.b) && e77.i(this.c, w29Var.c) && e77.i(this.d, w29Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        ay8 ay8Var = this.d;
        return iHashCode3 + (ay8Var != null ? ay8Var.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistRatedMovie(ratedAt=" + this.a + ", rating=" + this.b + ", ratingPrecise=" + this.c + ", movie=" + this.d + ")";
    }
}
