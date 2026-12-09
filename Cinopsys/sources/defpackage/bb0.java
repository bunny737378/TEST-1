package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bb0 {
    public final ha0 a;
    public final boolean b;

    public bb0(ha0 ha0Var, boolean z) {
        ha0Var.getClass();
        this.a = ha0Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb0)) {
            return false;
        }
        bb0 bb0Var = (bb0) obj;
        return e77.i(this.a, bb0Var.a) && this.b == bb0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AppIconUiState(current=" + this.a + ", isPremium=" + this.b + ")";
    }
}
