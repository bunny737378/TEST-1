package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w21 {
    public final String a;
    public final mx6 b;
    public final mx6 c;
    public final boolean d;
    public final boolean e;

    public w21(String str, mx6 mx6Var, mx6 mx6Var2, boolean z, boolean z2) {
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = str;
        this.b = mx6Var;
        this.c = mx6Var2;
        this.d = z;
        this.e = z2;
    }

    public static w21 a(w21 w21Var, String str, mx6 mx6Var, mx6 mx6Var2, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            str = w21Var.a;
        }
        String str2 = str;
        if ((i & 2) != 0) {
            mx6Var = w21Var.b;
        }
        mx6 mx6Var3 = mx6Var;
        if ((i & 4) != 0) {
            mx6Var2 = w21Var.c;
        }
        mx6 mx6Var4 = mx6Var2;
        if ((i & 8) != 0) {
            z = w21Var.d;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = w21Var.e;
        }
        str2.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        return new w21(str2, mx6Var3, mx6Var4, z3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w21)) {
            return false;
        }
        w21 w21Var = (w21) obj;
        return this.a.equals(w21Var.a) && e77.i(this.b, w21Var.b) && e77.i(this.c, w21Var.c) && this.d == w21Var.d && this.e == w21Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(fk2.d(this.c, fk2.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackgroundSearchState(query=");
        sb.append(this.a);
        sb.append(", results=");
        sb.append(this.b);
        sb.append(", suggestions=");
        b3.w(sb, this.c, ", loading=", this.d, ", failed=");
        return lra.r(sb, this.e, ")");
    }
}
