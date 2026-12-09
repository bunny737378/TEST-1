package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kg7 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public kg7(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kg7)) {
            return false;
        }
        kg7 kg7Var = (kg7) obj;
        return this.a == kg7Var.a && this.b == kg7Var.b && this.c == kg7Var.c && this.d == kg7Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return cg5.p(cg5.s(this.a, this.b, "Lately(last7=", ", prior7=", ", last30="), this.c, ", prior30=", this.d, ")");
    }
}
