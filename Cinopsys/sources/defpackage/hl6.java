package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hl6 {
    public final int a;
    public final int b;

    public hl6(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hl6)) {
            return false;
        }
        hl6 hl6Var = (hl6) obj;
        return this.a == hl6Var.a && this.b == hl6Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "HourlyWatchStat(hour=", ", count=", ")");
    }
}
