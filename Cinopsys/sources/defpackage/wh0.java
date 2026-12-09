package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wh0 extends zh0 {
    public final String F;

    public wh0(String str) {
        str.getClass();
        this.F = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wh0) && e77.i(this.F, ((wh0) obj).F);
    }

    public final int hashCode() {
        return this.F.hashCode();
    }

    public final String toString() {
        return lra.p("AstHtmlInline(literal=", this.F, ")");
    }
}
