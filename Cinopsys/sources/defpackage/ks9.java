package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ks9 {
    public final int a;
    public final int b;

    public ks9(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ks9)) {
            return false;
        }
        ks9 ks9Var = (ks9) obj;
        return this.a == ks9Var.a && this.b == ks9Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "StreakDataPoint(episodes=", ", movies=", ")");
    }
}
