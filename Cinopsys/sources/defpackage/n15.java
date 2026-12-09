package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n15 {
    public final Integer a;
    public final v2 b;
    public final boolean c;

    public n15(Integer num, v2 v2Var, boolean z) {
        this.a = num;
        this.b = v2Var;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n15)) {
            return false;
        }
        n15 n15Var = (n15) obj;
        return e77.i(this.a, n15Var.a) && e77.i(this.b, n15Var.b) && this.c == n15Var.c;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        v2 v2Var = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (v2Var != null ? v2Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExpandedPanel(id=");
        sb.append(this.a);
        sb.append(", titles=");
        sb.append(this.b);
        sb.append(", isLoading=");
        return lra.r(sb, this.c, ")");
    }
}
