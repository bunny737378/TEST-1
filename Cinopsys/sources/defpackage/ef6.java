package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ef6 {
    public final mx6 a;
    public final mx6 b;
    public final int c;
    public final boolean d;
    public final boolean e;

    /* JADX WARN: Illegal instructions before constructor call */
    public ef6(mx6 mx6Var, mx6 mx6Var2, int i, boolean z, int i2) {
        int i3 = i2 & 1;
        dvf dvfVar = dvf.t;
        this(i3 != 0 ? dvfVar : mx6Var, (i2 & 2) != 0 ? dvfVar : mx6Var2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? true : z, false);
    }

    public static ef6 a(ef6 ef6Var, boolean z) {
        mx6 mx6Var = ef6Var.a;
        mx6 mx6Var2 = ef6Var.b;
        int i = ef6Var.c;
        boolean z2 = ef6Var.d;
        mx6Var.getClass();
        mx6Var2.getClass();
        return new ef6(mx6Var, mx6Var2, i, z2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef6)) {
            return false;
        }
        ef6 ef6Var = (ef6) obj;
        return e77.i(this.a, ef6Var.a) && e77.i(this.b, ef6Var.b) && this.c == ef6Var.c && this.d == ef6Var.d && this.e == ef6Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(bjb.b(this.c, fk2.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HistoryTab(items=");
        sb.append(this.a);
        sb.append(", groups=");
        sb.append(this.b);
        sb.append(", page=");
        bvc.y(sb, this.c, ", hasMore=", this.d, ", isLoading=");
        return lra.r(sb, this.e, ")");
    }

    public ef6(mx6 mx6Var, mx6 mx6Var2, int i, boolean z, boolean z2) {
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = mx6Var;
        this.b = mx6Var2;
        this.c = i;
        this.d = z;
        this.e = z2;
    }
}
