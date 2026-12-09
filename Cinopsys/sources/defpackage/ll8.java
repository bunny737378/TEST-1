package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ll8 {
    public final yk0 a;
    public final String b;
    public final mx6 c;
    public final boolean d;
    public final boolean e;

    public ll8(yk0 yk0Var, String str, mx6 mx6Var, int i) {
        this(yk0Var, str, (i & 4) != 0 ? dvf.t : mx6Var, (i & 8) != 0, false);
    }

    public static ll8 a(ll8 ll8Var, String str, mx6 mx6Var, boolean z, boolean z2, int i) {
        String str2 = str;
        yk0 yk0Var = ll8Var.a;
        if ((i & 2) != 0) {
            str2 = ll8Var.b;
        }
        if ((i & 4) != 0) {
            mx6Var = ll8Var.c;
        }
        if ((i & 16) != 0) {
            z2 = ll8Var.e;
        }
        ll8Var.getClass();
        yk0Var.getClass();
        str2.getClass();
        mx6Var.getClass();
        mx6 mx6Var2 = mx6Var;
        return new ll8(yk0Var, str2, mx6Var2, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ll8)) {
            return false;
        }
        ll8 ll8Var = (ll8) obj;
        return e77.i(this.a, ll8Var.a) && e77.i(this.b, ll8Var.b) && e77.i(this.c, ll8Var.c) && this.d == ll8Var.d && this.e == ll8Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(fk2.d(this.c, bjb.e(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MatchSheetState(row=");
        sb.append(this.a);
        sb.append(", query=");
        sb.append(this.b);
        sb.append(", results=");
        b3.w(sb, this.c, ", loading=", this.d, ", failed=");
        return lra.r(sb, this.e, ")");
    }

    public ll8(yk0 yk0Var, String str, mx6 mx6Var, boolean z, boolean z2) {
        yk0Var.getClass();
        str.getClass();
        mx6Var.getClass();
        this.a = yk0Var;
        this.b = str;
        this.c = mx6Var;
        this.d = z;
        this.e = z2;
    }
}
