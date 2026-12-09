package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d5d {
    public final e5d a;
    public final et5 b;

    public d5d(e5d e5dVar, et5 et5Var) {
        e5dVar.getClass();
        this.a = e5dVar;
        this.b = et5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5d)) {
            return false;
        }
        d5d d5dVar = (d5d) obj;
        return this.a == d5dVar.a && e77.i(this.b, d5dVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        et5 et5Var = this.b;
        return iHashCode + (et5Var == null ? 0 : et5Var.hashCode());
    }

    public final String toString() {
        return "RemovalRatingChoice(prompt=" + this.a + ", onConfirmAndRemoveRating=" + this.b + ")";
    }
}
