package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xh0 extends zh0 {
    public final String F;
    public final String G;

    public xh0(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.F = str;
        this.G = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xh0)) {
            return false;
        }
        xh0 xh0Var = (xh0) obj;
        return e77.i(this.F, xh0Var.F) && e77.i(this.G, xh0Var.G);
    }

    public final int hashCode() {
        return this.G.hashCode() + (this.F.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("AstImage(title=", this.F, ", destination=", this.G, ")");
    }
}
