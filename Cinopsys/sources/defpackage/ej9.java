package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ej9 {
    public final boolean a;
    public final yd9 b;
    public final mx6 c;
    public final boolean d;
    public final v30 e;

    public ej9(boolean z, yd9 yd9Var, mx6 mx6Var, boolean z2, v30 v30Var) {
        mx6Var.getClass();
        this.a = z;
        this.b = yd9Var;
        this.c = mx6Var;
        this.d = z2;
        this.e = v30Var;
    }

    public static ej9 a(ej9 ej9Var, boolean z, yd9 yd9Var, mx6 mx6Var, boolean z2, v30 v30Var, int i) {
        if ((i & 1) != 0) {
            z = ej9Var.a;
        }
        boolean z3 = z;
        if ((i & 2) != 0) {
            yd9Var = ej9Var.b;
        }
        yd9 yd9Var2 = yd9Var;
        if ((i & 4) != 0) {
            mx6Var = ej9Var.c;
        }
        mx6 mx6Var2 = mx6Var;
        if ((i & 8) != 0) {
            z2 = ej9Var.d;
        }
        boolean z4 = z2;
        if ((i & 16) != 0) {
            v30Var = ej9Var.e;
        }
        v30 v30Var2 = v30Var;
        ej9Var.getClass();
        mx6Var2.getClass();
        v30Var2.getClass();
        return new ej9(z3, yd9Var2, mx6Var2, z4, v30Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej9)) {
            return false;
        }
        ej9 ej9Var = (ej9) obj;
        return this.a == ej9Var.a && e77.i(this.b, ej9Var.b) && e77.i(this.c, ej9Var.c) && this.d == ej9Var.d && this.e == ej9Var.e;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        yd9 yd9Var = this.b;
        return this.e.hashCode() + tb2.d(fk2.d(this.c, (iHashCode + (yd9Var == null ? 0 : yd9Var.hashCode())) * 31, 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MemoriesUiState(isLoading=");
        sb.append(this.a);
        sb.append(", error=");
        sb.append(this.b);
        sb.append(", days=");
        b3.w(sb, this.c, ", startsAfterFirstWatch=", this.d, ", titleLanguage=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }

    public ej9() {
        this(true, null, dvf.t, false, v30.u);
    }
}
