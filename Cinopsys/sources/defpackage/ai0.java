package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ai0 extends zh0 {
    public final String F;
    public final String G;

    public ai0(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.F = str;
        this.G = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ai0)) {
            return false;
        }
        ai0 ai0Var = (ai0) obj;
        return e77.i(this.F, ai0Var.F) && e77.i(this.G, ai0Var.G);
    }

    public final int hashCode() {
        return this.G.hashCode() + (this.F.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("AstLink(destination=", this.F, ", title=", this.G, ")");
    }
}
