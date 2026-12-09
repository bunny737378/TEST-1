package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f34 implements m34 {
    public final int a;
    public final int b;

    public f34(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f34)) {
            return false;
        }
        f34 f34Var = (f34) obj;
        return this.a == f34Var.a && this.b == f34Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "SelectMonth(year=", ", month=", ")");
    }
}
