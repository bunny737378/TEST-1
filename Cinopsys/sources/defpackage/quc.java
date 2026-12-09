package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class quc {
    public final mx6 a;
    public final int b;
    public final double c;

    public quc(mx6 mx6Var, int i, double d) {
        mx6Var.getClass();
        this.a = mx6Var;
        this.b = i;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof quc)) {
            return false;
        }
        quc qucVar = (quc) obj;
        return e77.i(this.a, qucVar.a) && this.b == qucVar.b && Double.compare(this.c, qucVar.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "RatingSpread(counts=" + this.a + ", total=" + this.b + ", mean=" + this.c + ")";
    }
}
