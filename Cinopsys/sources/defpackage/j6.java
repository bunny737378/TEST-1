package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j6 {
    public final v2 a;
    public final boolean b;

    public j6(int i) {
        this(dvf.t, (i & 2) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j6)) {
            return false;
        }
        j6 j6Var = (j6) obj;
        return e77.i(this.a, j6Var.a) && this.b == j6Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AccountUsageUiState(rows=" + this.a + ", loaded=" + this.b + ")";
    }

    public j6(v2 v2Var, boolean z) {
        v2Var.getClass();
        this.a = v2Var;
        this.b = z;
    }
}
