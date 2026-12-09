package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n32 {
    public final boolean a;
    public final double b;

    public n32(boolean z, double d) {
        this.a = z;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n32)) {
            return false;
        }
        n32 n32Var = (n32) obj;
        return this.a == n32Var.a && Double.compare(this.b, n32Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Change(up=" + this.a + ", ratio=" + this.b + ")";
    }
}
