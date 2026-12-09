package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k7j {
    public final String a;
    public final nj3 b;

    public k7j(String str, nj3 nj3Var) {
        str.getClass();
        this.a = str;
        this.b = nj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7j)) {
            return false;
        }
        k7j k7jVar = (k7j) obj;
        return e77.i(this.a, k7jVar.a) && e77.i(this.b, k7jVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        nj3 nj3Var = this.b;
        return iHashCode + (nj3Var == null ? 0 : nj3Var.hashCode());
    }

    public final String toString() {
        return "WatchlistAddedNotice(title=" + this.a + ", listSheet=" + this.b + ")";
    }
}
