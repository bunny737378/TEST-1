package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xt7 {
    public final mx6 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public xt7(mx6 mx6Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        mx6Var.getClass();
        this.a = mx6Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
    }

    public static xt7 a(xt7 xt7Var, mx6 mx6Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
        if ((i & 1) != 0) {
            mx6Var = xt7Var.a;
        }
        mx6 mx6Var2 = mx6Var;
        if ((i & 2) != 0) {
            z = xt7Var.b;
        }
        boolean z7 = z;
        if ((i & 4) != 0) {
            z2 = xt7Var.c;
        }
        boolean z8 = z2;
        if ((i & 8) != 0) {
            z3 = xt7Var.d;
        }
        boolean z9 = z3;
        if ((i & 16) != 0) {
            z4 = xt7Var.e;
        }
        boolean z10 = z4;
        if ((i & 32) != 0) {
            z5 = xt7Var.f;
        }
        boolean z11 = z5;
        if ((i & 64) != 0) {
            z6 = xt7Var.g;
        }
        xt7Var.getClass();
        mx6Var2.getClass();
        return new xt7(mx6Var2, z7, z8, z9, z10, z11, z6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xt7)) {
            return false;
        }
        xt7 xt7Var = (xt7) obj;
        return e77.i(this.a, xt7Var.a) && this.b == xt7Var.b && this.c == xt7Var.c && this.d == xt7Var.d && this.e == xt7Var.e && this.f == xt7Var.f && this.g == xt7Var.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LikedListsUiState(lists=");
        sb.append(this.a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", isLoadingMore=");
        ee6.t(sb, this.c, ", hasMore=", this.d, ", isHidden=");
        ee6.t(sb, this.e, ", isError=", this.f, ", loadMoreFailed=");
        return lra.r(sb, this.g, ")");
    }
}
