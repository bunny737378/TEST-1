package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kn9 implements mn9 {
    public final un9 a;
    public final vm9 b;

    public kn9(un9 un9Var) {
        this.a = un9Var;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kn9)) {
            return false;
        }
        kn9 kn9Var = (kn9) obj;
        return this.a == kn9Var.a && this.b == kn9Var.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vm9 vm9Var = this.b;
        return iHashCode + (vm9Var == null ? 0 : vm9Var.hashCode());
    }

    public final String toString() {
        return "NotCopied(reason=" + this.a + ", hold=" + this.b + ")";
    }

    public kn9(un9 un9Var, vm9 vm9Var) {
        this.a = un9Var;
        this.b = vm9Var;
    }
}
