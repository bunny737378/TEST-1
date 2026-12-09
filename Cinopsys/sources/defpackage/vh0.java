package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vh0 extends ph0 {
    public final String F;

    public vh0(String str) {
        str.getClass();
        this.F = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vh0) && e77.i(this.F, ((vh0) obj).F);
    }

    public final int hashCode() {
        return this.F.hashCode();
    }

    public final String toString() {
        return lra.p("AstHtmlBlock(literal=", this.F, ")");
    }
}
