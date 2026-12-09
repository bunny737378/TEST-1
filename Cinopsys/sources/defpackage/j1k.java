package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j1k {
    public final ylj a;
    public final o37 b;

    public j1k(ylj yljVar, o37 o37Var) {
        this.a = yljVar;
        this.b = o37Var;
    }

    public final ylj a() {
        return this.a;
    }

    public final o37 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1k)) {
            return false;
        }
        j1k j1kVar = (j1k) obj;
        return this.a.equals(j1kVar.a) && e77.i(this.b, j1kVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        o37 o37Var = this.b;
        return iHashCode + (o37Var == null ? 0 : o37Var.hashCode());
    }

    public final String toString() {
        return "Activities(body=" + this.a + ", visibleUntil=" + this.b + ")";
    }
}
