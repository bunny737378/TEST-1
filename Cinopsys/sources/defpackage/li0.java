package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class li0 extends zh0 {
    public final String F;

    public li0(String str) {
        str.getClass();
        this.F = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof li0) && e77.i(this.F, ((li0) obj).F);
    }

    public final int hashCode() {
        return this.F.hashCode();
    }

    public final String toString() {
        return lra.p("AstStrikethrough(delimiter=", this.F, ")");
    }
}
