package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l63 extends m63 {
    public final int a;

    public l63(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l63) && this.a == ((l63) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ConstraintsNotMet(reason=", ")");
    }
}
