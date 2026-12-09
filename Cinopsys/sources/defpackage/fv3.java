package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fv3 implements Comparable {
    public final int q;
    public final int t;

    public fv3(int i, int i2) {
        this.q = i;
        this.t = i2;
        if (i2 >= 0) {
            return;
        }
        ds.g(bjb.C(i2, "Digits must be non-negative, but was "));
        throw null;
    }

    public final int a(int i) {
        int[] iArr = lyb.V;
        int i2 = this.q;
        int i3 = this.t;
        if (i == i3) {
            return i2;
        }
        return i > i3 ? i2 * iArr[i - i3] : i2 / iArr[i3 - i];
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        fv3 fv3Var = (fv3) obj;
        fv3Var.getClass();
        int iMax = Math.max(this.t, fv3Var.t);
        return e77.s(a(iMax), fv3Var.a(iMax));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fv3)) {
            return false;
        }
        fv3 fv3Var = (fv3) obj;
        int iMax = Math.max(this.t, fv3Var.t);
        return e77.s(a(iMax), fv3Var.a(iMax)) == 0;
    }

    public final int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = lyb.V[this.t];
        int i2 = this.q;
        sb.append(i2 / i);
        sb.append('.');
        sb.append(xcg.f1(String.valueOf((i2 % i) + i), "1"));
        return sb.toString();
    }
}
