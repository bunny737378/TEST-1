package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mi0 extends zh0 {
    public final String F;

    public mi0(String str) {
        str.getClass();
        this.F = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mi0) && e77.i(this.F, ((mi0) obj).F);
    }

    public final int hashCode() {
        return this.F.hashCode();
    }

    public final String toString() {
        return lra.p("AstStrongEmphasis(delimiter=", this.F, ")");
    }
}
