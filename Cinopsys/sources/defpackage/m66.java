package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m66 {
    public final v66 a;

    public m66(v66 v66Var) {
        this.a = v66Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m66) && e77.i(this.a, ((m66) obj).a);
    }

    public final int hashCode() {
        v66 v66Var = this.a;
        if (v66Var == null) {
            return 0;
        }
        return v66Var.hashCode();
    }

    public final String toString() {
        return "Completed(result=" + this.a + ')';
    }
}
