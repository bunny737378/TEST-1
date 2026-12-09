package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ii0 extends ph0 {
    public final int F;
    public final char G;

    public ii0(char c, int i) {
        this.F = i;
        this.G = c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ii0)) {
            return false;
        }
        ii0 ii0Var = (ii0) obj;
        return this.F == ii0Var.F && this.G == ii0Var.G;
    }

    public final int hashCode() {
        return Character.hashCode(this.G) + (Integer.hashCode(this.F) * 31);
    }

    public final String toString() {
        return "AstOrderedList(startNumber=" + this.F + ", delimiter=" + this.G + ")";
    }
}
