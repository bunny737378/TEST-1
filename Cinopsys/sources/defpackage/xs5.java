package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xs5 {
    public final mx6 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public xs5(mx6 mx6Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        mx6Var.getClass();
        this.a = mx6Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
    }

    public static xs5 a(mx6 mx6Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        mx6Var.getClass();
        return new xs5(mx6Var, z, z2, z3, z4, z5, z6);
    }

    public static /* synthetic */ xs5 b(xs5 xs5Var, mx6 mx6Var, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        if ((i & 1) != 0) {
            mx6Var = xs5Var.a;
        }
        mx6 mx6Var2 = mx6Var;
        if ((i & 2) != 0) {
            z = xs5Var.b;
        }
        boolean z5 = z;
        if ((i & 4) != 0) {
            z2 = xs5Var.c;
        }
        boolean z6 = z2;
        if ((i & 8) != 0) {
            z3 = xs5Var.d;
        }
        boolean z7 = z3;
        boolean z8 = (i & 16) != 0 ? xs5Var.e : true;
        boolean z9 = (i & 32) != 0 ? xs5Var.f : false;
        if ((i & 64) != 0) {
            z4 = xs5Var.g;
        }
        xs5Var.getClass();
        return a(mx6Var2, z5, z6, z7, z8, z9, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xs5)) {
            return false;
        }
        xs5 xs5Var = (xs5) obj;
        return e77.i(this.a, xs5Var.a) && this.b == xs5Var.b && this.c == xs5Var.c && this.d == xs5Var.d && this.e == xs5Var.e && this.f == xs5Var.f && this.g == xs5Var.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FriendActivityUiState(rows=");
        sb.append(this.a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", isLoadingMore=");
        ee6.t(sb, this.c, ", isRefreshing=", this.d, ", endReached=");
        ee6.t(sb, this.e, ", throttled=", this.f, ", error=");
        return lra.r(sb, this.g, ")");
    }

    public xs5() {
        this(dvf.t, false, false, false, false, false, false);
    }
}
