package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n58 {
    public final int a;
    public final int b;
    public final Integer c;
    public final boolean d;

    public n58(int i, int i2, Integer num, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = num;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n58)) {
            return false;
        }
        n58 n58Var = (n58) obj;
        return this.a == n58Var.a && this.b == n58Var.b && e77.i(this.c, n58Var.c) && this.d == n58Var.d;
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        Integer num = this.c;
        return Boolean.hashCode(this.d) + ((iB + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ListProgress(watched=", ", total=", ", minutesLeft=");
        sbS.append(this.c);
        sbS.append(", timeIsMoviesOnly=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
