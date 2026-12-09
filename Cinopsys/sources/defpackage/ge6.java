package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ge6 {
    public final String a;
    public final int b;

    public ge6(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ge6)) {
            return false;
        }
        ge6 ge6Var = (ge6) obj;
        return e77.i(this.a, ge6Var.a) && this.b == ge6Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("HistoryCount(id=", this.a, ", count=", this.b, ")");
    }
}
