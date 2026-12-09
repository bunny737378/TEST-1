package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vj1 {
    public final v2 a;
    public final v2 b;
    public final boolean c;

    public vj1(v2 v2Var, v2 v2Var2, boolean z) {
        v2Var.getClass();
        v2Var2.getClass();
        this.a = v2Var;
        this.b = v2Var2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vj1)) {
            return false;
        }
        vj1 vj1Var = (vj1) obj;
        return e77.i(this.a, vj1Var.a) && e77.i(this.b, vj1Var.b) && this.c == vj1Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ee6.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlockedUsersUiState(users=");
        sb.append(this.a);
        sb.append(", comments=");
        sb.append(this.b);
        sb.append(", loaded=");
        return lra.r(sb, this.c, ")");
    }
}
