package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jf0 {
    public final mx6 a;
    public final mx6 b;
    public final mx6 c;
    public final boolean d;
    public final boolean e;

    public jf0(mx6 mx6Var, mx6 mx6Var2, mx6 mx6Var3, int i) {
        int i2 = i & 1;
        dvf dvfVar = dvf.t;
        mx6Var = i2 != 0 ? dvfVar : mx6Var;
        mx6Var2 = (i & 2) != 0 ? dvfVar : mx6Var2;
        mx6Var3 = (i & 4) != 0 ? dvfVar : mx6Var3;
        boolean z = (i & 8) == 0;
        boolean z2 = (i & 16) == 0;
        mx6Var.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        this.a = mx6Var;
        this.b = mx6Var2;
        this.c = mx6Var3;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jf0)) {
            return false;
        }
        jf0 jf0Var = (jf0) obj;
        return this.a.equals(jf0Var.a) && this.b.equals(jf0Var.b) && this.c.equals(jf0Var.c) && this.d == jf0Var.d && this.e == jf0Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(fk2.d(this.c, fk2.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtworkGalleryState(posters=");
        sb.append(this.a);
        sb.append(", backdrops=");
        sb.append(this.b);
        sb.append(", logos=");
        b3.w(sb, this.c, ", loading=", this.d, ", failed=");
        return lra.r(sb, this.e, ")");
    }
}
