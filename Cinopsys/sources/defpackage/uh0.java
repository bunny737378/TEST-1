package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uh0 extends ph0 {
    public final int F;

    public uh0(int i) {
        this.F = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uh0) && this.F == ((uh0) obj).F;
    }

    public final int hashCode() {
        return Integer.hashCode(this.F);
    }

    public final String toString() {
        return tb2.k(this.F, "AstHeading(level=", ")");
    }
}
