package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q88 {
    public final pu3 a;
    public final o37 b;

    public q88(pu3 pu3Var, o37 o37Var) {
        pu3Var.getClass();
        this.a = pu3Var;
        this.b = o37Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q88)) {
            return false;
        }
        q88 q88Var = (q88) obj;
        return this.a == q88Var.a && this.b.equals(q88Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LocalAirs(day=" + this.a + ", instant=" + this.b + ")";
    }
}
