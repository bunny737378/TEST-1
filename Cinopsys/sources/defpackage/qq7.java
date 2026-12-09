package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qq7 {
    public final w81 a;
    public final int b;
    public final boolean c;
    public final Long d;
    public final qh3 e;

    public qq7(w81 w81Var, int i, boolean z, Long l, qh3 qh3Var) {
        w81Var.getClass();
        this.a = w81Var;
        this.b = i;
        this.c = z;
        this.d = l;
        this.e = qh3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qq7)) {
            return false;
        }
        qq7 qq7Var = (qq7) obj;
        return this.a == qq7Var.a && this.b == qq7Var.b && this.c == qq7Var.c && e77.i(this.d, qq7Var.d) && e77.i(this.e, qq7Var.e);
    }

    public final int hashCode() {
        int iD = tb2.d(bjb.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        Long l = this.d;
        int iHashCode = (iD + (l == null ? 0 : l.hashCode())) * 31;
        qh3 qh3Var = this.e;
        return iHashCode + (qh3Var != null ? qh3Var.hashCode() : 0);
    }

    public final String toString() {
        return "LevelRow(level=" + this.a + ", threshold=" + this.b + ", reached=" + this.c + ", earnedOn=" + this.d + ", item=" + this.e + ")";
    }
}
