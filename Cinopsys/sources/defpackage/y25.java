package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y25 {
    public final int a;
    public final int b;

    public y25(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y25)) {
            return false;
        }
        y25 y25Var = (y25) obj;
        return this.a == y25Var.a && this.b == y25Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "ExtrasCoverage(watchedTitles=", ", coveredTitles=", ")");
    }
}
