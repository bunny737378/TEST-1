package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ec5 {
    public final boolean a;
    public final Integer b;
    public final int c;
    public final boolean d;

    public ec5(boolean z, Integer num, int i, boolean z2) {
        this.a = z;
        this.b = num;
        this.c = i;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec5)) {
            return false;
        }
        ec5 ec5Var = (ec5) obj;
        return this.a == ec5Var.a && e77.i(this.b, ec5Var.b) && this.c == ec5Var.c && this.d == ec5Var.d;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Integer num = this.b;
        return Boolean.hashCode(this.d) + bjb.b(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "FilmShare(counted=" + this.a + ", year=" + this.b + ", minutes=" + this.c + ", rated=" + this.d + ")";
    }
}
