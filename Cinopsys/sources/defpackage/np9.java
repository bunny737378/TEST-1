package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class np9 {
    public final un9 a;
    public final vm9 b;

    public np9(un9 un9Var, vm9 vm9Var) {
        un9Var.getClass();
        this.a = un9Var;
        this.b = vm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof np9)) {
            return false;
        }
        np9 np9Var = (np9) obj;
        return this.a == np9Var.a && this.b == np9Var.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vm9 vm9Var = this.b;
        return iHashCode + (vm9Var == null ? 0 : vm9Var.hashCode());
    }

    public final String toString() {
        return "NotCopied(reason=" + this.a + ", hold=" + this.b + ")";
    }
}
