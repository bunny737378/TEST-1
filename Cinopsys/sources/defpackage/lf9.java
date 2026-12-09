package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lf9 {
    public final qh9 a;
    public final String b;
    public final boolean c;

    public lf9(qh9 qh9Var, String str, boolean z) {
        this.a = qh9Var;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lf9)) {
            return false;
        }
        lf9 lf9Var = (lf9) obj;
        return this.a.equals(lf9Var.a) && e77.i(this.b, lf9Var.b) && this.c == lf9Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaRelation(summary=");
        sb.append(this.a);
        sb.append(", relationType=");
        sb.append(this.b);
        sb.append(", isDirect=");
        return lra.r(sb, this.c, ")");
    }
}
