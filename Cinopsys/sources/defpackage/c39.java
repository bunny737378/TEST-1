package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c39 {
    public static final b39 Companion = new b39();
    public final String a;
    public final Double b;
    public final Double c;
    public final v49 d;

    public /* synthetic */ c39(int i, String str, Double d, Double d2, v49 v49Var) {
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
            this.d = v49Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c39)) {
            return false;
        }
        c39 c39Var = (c39) obj;
        return e77.i(this.a, c39Var.a) && e77.i(this.b, c39Var.b) && e77.i(this.c, c39Var.c) && e77.i(this.d, c39Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        v49 v49Var = this.d;
        return iHashCode3 + (v49Var != null ? v49Var.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistRatedShow(ratedAt=" + this.a + ", rating=" + this.b + ", ratingPrecise=" + this.c + ", show=" + this.d + ")";
    }
}
