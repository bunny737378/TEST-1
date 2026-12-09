package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tu3 {
    public final int a;
    public final int b;

    public tu3(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tu3)) {
            return false;
        }
        tu3 tu3Var = (tu3) obj;
        return this.a == tu3Var.a && this.b == tu3Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "DayOfWeekStat(dayIndex=", ", count=", ")");
    }
}
