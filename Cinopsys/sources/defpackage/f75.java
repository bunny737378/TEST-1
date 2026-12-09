package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f75 {
    public final mx6 a;
    public final boolean b;
    public final yd9 c;
    public final boolean d;
    public final boolean e;

    public /* synthetic */ f75(int i, v2 v2Var, boolean z) {
        this((i & 1) != 0 ? null : v2Var, false, null, (i & 8) != 0 ? false : z, false);
    }

    public static f75 a(f75 f75Var, mx6 mx6Var, boolean z, yd9 yd9Var, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            mx6Var = f75Var.a;
        }
        mx6 mx6Var2 = mx6Var;
        if ((i & 2) != 0) {
            z = f75Var.b;
        }
        boolean z4 = z;
        if ((i & 4) != 0) {
            yd9Var = f75Var.c;
        }
        yd9 yd9Var2 = yd9Var;
        if ((i & 8) != 0) {
            z2 = f75Var.d;
        }
        boolean z5 = z2;
        if ((i & 16) != 0) {
            z3 = f75Var.e;
        }
        f75Var.getClass();
        return new f75(mx6Var2, z4, yd9Var2, z5, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f75)) {
            return false;
        }
        f75 f75Var = (f75) obj;
        return e77.i(this.a, f75Var.a) && this.b == f75Var.b && e77.i(this.c, f75Var.c) && this.d == f75Var.d && this.e == f75Var.e;
    }

    public final int hashCode() {
        mx6 mx6Var = this.a;
        int iD = tb2.d((mx6Var == null ? 0 : mx6Var.hashCode()) * 31, 31, this.b);
        yd9 yd9Var = this.c;
        return Boolean.hashCode(this.e) + tb2.d((iD + (yd9Var != null ? yd9Var.hashCode() : 0)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FavouritesTab(items=");
        sb.append(this.a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", error=");
        sb.append(this.c);
        sb.append(", canLoadMore=");
        sb.append(this.d);
        sb.append(", isLoadingMore=");
        return lra.r(sb, this.e, ")");
    }

    public f75(mx6 mx6Var, boolean z, yd9 yd9Var, boolean z2, boolean z3) {
        this.a = mx6Var;
        this.b = z;
        this.c = yd9Var;
        this.d = z2;
        this.e = z3;
    }
}
