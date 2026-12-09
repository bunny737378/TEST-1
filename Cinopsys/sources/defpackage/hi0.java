package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hi0 {
    public final di0 a;
    public final boolean b;
    public final Integer c;

    public hi0(di0 di0Var, boolean z, Integer num) {
        di0Var.getClass();
        this.a = di0Var;
        this.b = z;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hi0)) {
            return false;
        }
        hi0 hi0Var = (hi0) obj;
        return e77.i(this.a, hi0Var.a) && this.b == hi0Var.b && e77.i(this.c, hi0Var.c);
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        return iD + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AstNodeTraversalEntry(astNode=");
        sb.append(this.a);
        sb.append(", isVisited=");
        sb.append(this.b);
        sb.append(", formatIndex=");
        return fk2.n(sb, this.c, ")");
    }
}
