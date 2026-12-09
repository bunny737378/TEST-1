package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ut4 {
    public final int a;
    public final int b;

    public ut4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut4)) {
            return false;
        }
        ut4 ut4Var = (ut4) obj;
        return this.a == ut4Var.a && this.b == ut4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "WatchedCounts(totalWatched=", ", airedWatched=", ")");
    }
}
