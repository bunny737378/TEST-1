package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ir5 {
    public final int a;
    public final short b;
    public final short c;

    /* JADX WARN: Multi-variable type inference failed */
    public ir5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ir5)) {
            return false;
        }
        ir5 ir5Var = (ir5) obj;
        return this.a == ir5Var.a && this.b == ir5Var.b && this.c == ir5Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "Frame(top=", ", bottom=", ", footer="), this.c, ")");
    }
}
