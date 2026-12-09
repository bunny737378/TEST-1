package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xhi {
    public final qh9 a;
    public final int b;

    public xhi(qh9 qh9Var, int i) {
        this.a = qh9Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xhi)) {
            return false;
        }
        xhi xhiVar = (xhi) obj;
        return this.a.equals(xhiVar.a) && this.b == xhiVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrendingSearchItem(summary=" + this.a + ", searchCount=" + this.b + ")";
    }
}
