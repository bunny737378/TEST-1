package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class rb3 implements sb3 {
    public static final qb3 Companion = new qb3();
    public final double a;
    public final double b;
    public final double c;
    public final double d;

    public /* synthetic */ rb3(int i, double d, double d2, double d3, double d4) {
        if (15 != (i & 15)) {
            n7b.c0(i, 15, pb3.a.e());
            throw null;
        }
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb3)) {
            return false;
        }
        rb3 rb3Var = (rb3) obj;
        return Double.compare(this.a, rb3Var.a) == 0 && Double.compare(this.b, rb3Var.b) == 0 && Double.compare(this.c, rb3Var.c) == 0 && Double.compare(this.d, rb3Var.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + ((Double.hashCode(this.c) + ((Double.hashCode(this.b) + (Double.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Dp(topLeading=" + this.a + ", topTrailing=" + this.b + ", bottomLeading=" + this.c + ", bottomTrailing=" + this.d + ')';
    }

    public rb3() {
        this.a = 0.0d;
        this.b = 0.0d;
        this.c = 0.0d;
        this.d = 0.0d;
    }
}
