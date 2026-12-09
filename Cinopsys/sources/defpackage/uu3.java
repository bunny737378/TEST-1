package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uu3 {
    public final ea8 a;
    public final ea8 b;

    public uu3(ea8 ea8Var, ea8 ea8Var2) {
        ea8Var2.getClass();
        this.a = ea8Var;
        this.b = ea8Var2;
    }

    public final int a() {
        return ia8.a(this.a, this.b) + 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uu3)) {
            return false;
        }
        uu3 uu3Var = (uu3) obj;
        return this.a.equals(uu3Var.a) && e77.i(this.b, uu3Var.b);
    }

    public final int hashCode() {
        return this.b.q.hashCode() + (this.a.q.hashCode() * 31);
    }

    public final String toString() {
        return "DayRun(start=" + this.a + ", end=" + this.b + ")";
    }
}
