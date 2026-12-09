package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ti0 extends zh0 {
    public final String F;

    public ti0(String str) {
        str.getClass();
        this.F = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ti0) && e77.i(this.F, ((ti0) obj).F);
    }

    public final int hashCode() {
        return this.F.hashCode();
    }

    public final String toString() {
        return lra.p("AstText(literal=", this.F, ")");
    }
}
