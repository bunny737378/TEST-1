package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t29 {
    public static final s29 Companion = new s29();
    public final String a;
    public final Double b;
    public final Double c;
    public final wr8 d;
    public final v49 e;

    public /* synthetic */ t29(int i, String str, Double d, Double d2, wr8 wr8Var, v49 v49Var) {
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
            this.d = wr8Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = v49Var;
        }
    }

    public final wr8 a() {
        return this.d;
    }

    public final String b() {
        return this.a;
    }

    public final Double c() {
        return this.b;
    }

    public final Double d() {
        return this.c;
    }

    public final v49 e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t29)) {
            return false;
        }
        t29 t29Var = (t29) obj;
        return e77.i(this.a, t29Var.a) && e77.i(this.b, t29Var.b) && e77.i(this.c, t29Var.c) && e77.i(this.d, t29Var.d) && e77.i(this.e, t29Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        wr8 wr8Var = this.d;
        int iHashCode4 = (iHashCode3 + (wr8Var == null ? 0 : wr8Var.hashCode())) * 31;
        v49 v49Var = this.e;
        return iHashCode4 + (v49Var != null ? v49Var.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistRatedEpisode(ratedAt=" + this.a + ", rating=" + this.b + ", ratingPrecise=" + this.c + ", episode=" + this.d + ", show=" + this.e + ")";
    }
}
