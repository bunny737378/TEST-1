package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h38 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final mx6 e;

    public h38(boolean z, boolean z2, boolean z3, boolean z4, mx6 mx6Var) {
        mx6Var.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = mx6Var;
    }

    public static h38 a(h38 h38Var, boolean z, boolean z2, boolean z3, mx6 mx6Var, int i) {
        if ((i & 1) != 0) {
            z = h38Var.a;
        }
        boolean z4 = z;
        if ((i & 2) != 0) {
            z2 = h38Var.b;
        }
        boolean z5 = z2;
        if ((i & 4) != 0) {
            z3 = h38Var.c;
        }
        boolean z6 = z3;
        boolean z7 = (i & 8) != 0 ? h38Var.d : true;
        if ((i & 16) != 0) {
            mx6Var = h38Var.e;
        }
        mx6 mx6Var2 = mx6Var;
        h38Var.getClass();
        mx6Var2.getClass();
        return new h38(z4, z5, z6, z7, mx6Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h38)) {
            return false;
        }
        h38 h38Var = (h38) obj;
        return this.a == h38Var.a && this.b == h38Var.b && this.c == h38Var.c && this.d == h38Var.d && e77.i(this.e, h38Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("ListDetailsSheetState(isOpen=", this.a, ", isLoading=", this.b, ", error=");
        ee6.t(sbO, this.c, ", loaded=", this.d, ", people=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }
}
