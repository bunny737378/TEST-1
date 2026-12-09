package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yh0 extends ph0 {
    public final String F;

    public yh0(String str) {
        str.getClass();
        this.F = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yh0) && e77.i(this.F, ((yh0) obj).F);
    }

    public final int hashCode() {
        return this.F.hashCode();
    }

    public final String toString() {
        return lra.p("AstIndentedCodeBlock(literal=", this.F, ")");
    }
}
