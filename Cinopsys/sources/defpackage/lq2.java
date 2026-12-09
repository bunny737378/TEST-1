package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lq2 {
    public final boolean a;
    public final mx6 b;
    public final boolean c;

    public lq2(mx6 mx6Var, int i) {
        boolean z = (i & 1) == 0;
        mx6Var = (i & 2) != 0 ? null : mx6Var;
        boolean z2 = (i & 4) == 0;
        this.a = z;
        this.b = mx6Var;
        this.c = z2;
    }

    public final mx6 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lq2)) {
            return false;
        }
        lq2 lq2Var = (lq2) obj;
        return this.a == lq2Var.a && e77.i(this.b, lq2Var.b) && this.c == lq2Var.c;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        mx6 mx6Var = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (mx6Var == null ? 0 : mx6Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommentRepliesState(isLoading=");
        sb.append(this.a);
        sb.append(", replies=");
        sb.append(this.b);
        sb.append(", failed=");
        return lra.r(sb, this.c, ")");
    }
}
