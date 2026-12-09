package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z29 {
    public static final y29 Companion = new y29();
    public final String a;
    public final Double b;
    public final Double c;
    public final q49 d;
    public final v49 e;

    public /* synthetic */ z29(int i, String str, Double d, Double d2, q49 q49Var, v49 v49Var) {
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
            this.d = q49Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = v49Var;
        }
    }

    public final String a() {
        return this.a;
    }

    public final Double b() {
        return this.b;
    }

    public final Double c() {
        return this.c;
    }

    public final q49 d() {
        return this.d;
    }

    public final v49 e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z29)) {
            return false;
        }
        z29 z29Var = (z29) obj;
        return e77.i(this.a, z29Var.a) && e77.i(this.b, z29Var.b) && e77.i(this.c, z29Var.c) && e77.i(this.d, z29Var.d) && e77.i(this.e, z29Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        q49 q49Var = this.d;
        int iHashCode4 = (iHashCode3 + (q49Var == null ? 0 : q49Var.hashCode())) * 31;
        v49 v49Var = this.e;
        return iHashCode4 + (v49Var != null ? v49Var.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistRatedSeason(ratedAt=" + this.a + ", rating=" + this.b + ", ratingPrecise=" + this.c + ", season=" + this.d + ", show=" + this.e + ")";
    }
}
