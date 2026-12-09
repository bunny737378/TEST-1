package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pq7 {
    public final Long a;
    public final qh3 b;

    public pq7(Long l, qh3 qh3Var) {
        this.a = l;
        this.b = qh3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq7)) {
            return false;
        }
        pq7 pq7Var = (pq7) obj;
        return e77.i(this.a, pq7Var.a) && e77.i(this.b, pq7Var.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        qh3 qh3Var = this.b;
        return iHashCode + (qh3Var != null ? qh3Var.hashCode() : 0);
    }

    public final String toString() {
        return "LevelCrossing(day=" + this.a + ", item=" + this.b + ")";
    }
}
