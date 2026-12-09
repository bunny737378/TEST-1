package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oi0 extends ph0 {
    public final boolean F;
    public final pi0 G;

    public oi0(boolean z, pi0 pi0Var) {
        this.F = z;
        this.G = pi0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi0)) {
            return false;
        }
        oi0 oi0Var = (oi0) obj;
        return this.F == oi0Var.F && this.G == oi0Var.G;
    }

    public final int hashCode() {
        return this.G.hashCode() + (Boolean.hashCode(this.F) * 31);
    }

    public final String toString() {
        return "AstTableCell(header=" + this.F + ", alignment=" + this.G + ")";
    }
}
