package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ul7 {
    public final int a;
    public final int b;

    public ul7(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (!(i >= 0)) {
            m17.a("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        m17.a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ul7)) {
            return false;
        }
        ul7 ul7Var = (ul7) obj;
        return this.a == ul7Var.a && this.b == ul7Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "Interval(start=", ", end=", ")");
    }
}
