package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hn3 {
    public final ea8 a;
    public final long b;

    public hn3(ea8 ea8Var, long j) {
        this.a = ea8Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hn3)) {
            return false;
        }
        hn3 hn3Var = (hn3) obj;
        return this.a.equals(hn3Var.a) && this.b == hn3Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.q.hashCode() * 31);
    }

    public final String toString() {
        return "DailyScreenTime(date=" + this.a + ", minutes=" + this.b + ")";
    }
}
