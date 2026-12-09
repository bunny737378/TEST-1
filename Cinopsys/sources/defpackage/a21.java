package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a21 {
    public final j31 a;
    public final mx6 b;
    public final mx6 c;
    public final boolean d;
    public final boolean e;

    public a21(j31 j31Var, mx6 mx6Var, mx6 mx6Var2, boolean z, int i) {
        j31Var = (i & 1) != 0 ? null : j31Var;
        int i2 = i & 2;
        dvf dvfVar = dvf.t;
        mx6Var = i2 != 0 ? dvfVar : mx6Var;
        mx6Var2 = (i & 4) != 0 ? dvfVar : mx6Var2;
        boolean z2 = (i & 8) == 0;
        z = (i & 16) != 0 ? false : z;
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = j31Var;
        this.b = mx6Var;
        this.c = mx6Var2;
        this.d = z2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a21)) {
            return false;
        }
        a21 a21Var = (a21) obj;
        return e77.i(this.a, a21Var.a) && this.b.equals(a21Var.b) && this.c.equals(a21Var.c) && this.d == a21Var.d && this.e == a21Var.e;
    }

    public final int hashCode() {
        j31 j31Var = this.a;
        return Boolean.hashCode(this.e) + tb2.d(fk2.d(this.c, fk2.d(this.b, (j31Var == null ? 0 : j31Var.hashCode()) * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackgroundGalleryState(title=");
        sb.append(this.a);
        sb.append(", backdrops=");
        sb.append(this.b);
        sb.append(", posters=");
        b3.w(sb, this.c, ", loading=", this.d, ", failed=");
        return lra.r(sb, this.e, ")");
    }
}
