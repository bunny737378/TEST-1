package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ys3 {
    public final ea8 a;
    public final ea8 b;

    public ys3(ea8 ea8Var, ea8 ea8Var2) {
        ea8Var.getClass();
        ea8Var2.getClass();
        this.a = ea8Var;
        this.b = ea8Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ys3)) {
            return false;
        }
        ys3 ys3Var = (ys3) obj;
        return e77.i(this.a, ys3Var.a) && e77.i(this.b, ys3Var.b);
    }

    public final int hashCode() {
        return this.b.q.hashCode() + (this.a.q.hashCode() * 31);
    }

    public final String toString() {
        return "DateSpan(start=" + this.a + ", endInclusive=" + this.b + ")";
    }
}
