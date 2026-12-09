package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bd5 {
    public final boolean a;
    public final gt5 b;

    public bd5(gt5 gt5Var, boolean z) {
        gt5Var.getClass();
        this.a = z;
        this.b = gt5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd5)) {
            return false;
        }
        bd5 bd5Var = (bd5) obj;
        return this.a == bd5Var.a && e77.i(this.b, bd5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FilterToggle(checked=" + this.a + ", onChange=" + this.b + ")";
    }
}
