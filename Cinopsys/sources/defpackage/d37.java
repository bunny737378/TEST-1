package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d37 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public d37(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d37)) {
            return false;
        }
        d37 d37Var = (d37) obj;
        return this.a == d37Var.a && this.b == d37Var.b && this.c == d37Var.c && this.d == d37Var.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return cg5.p(cg5.s(this.a, this.b, "InsetsValues(left=", ", top=", ", right="), this.c, ", bottom=", this.d, ")");
    }
}
