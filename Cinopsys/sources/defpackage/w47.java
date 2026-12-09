package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w47 {
    public static final w47 e = new w47(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public w47(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final long a() {
        return (((long) ((e() / 2) + this.a)) << 32) | (((long) ((b() / 2) + this.b)) & 4294967295L);
    }

    public final int b() {
        return this.d - this.b;
    }

    public final long c() {
        return (((long) e()) << 32) | (((long) b()) & 4294967295L);
    }

    public final long d() {
        return (((long) this.a) << 32) | (((long) this.b) & 4294967295L);
    }

    public final int e() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w47)) {
            return false;
        }
        w47 w47Var = (w47) obj;
        return this.a == w47Var.a && this.b == w47Var.b && this.c == w47Var.c && this.d == w47Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return cg5.p(cg5.s(this.a, this.b, "IntRect.fromLTRB(", ", ", ", "), this.c, ", ", this.d, ")");
    }
}
