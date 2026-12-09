package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rh0 extends zh0 {
    public final String F;

    public rh0(String str) {
        this.F = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof rh0) && this.F.equals(((rh0) obj).F);
        }
        return true;
    }

    public final int hashCode() {
        return this.F.hashCode();
    }

    public final String toString() {
        return lra.p("AstEmphasis(delimiter=", this.F, ")");
    }
}
