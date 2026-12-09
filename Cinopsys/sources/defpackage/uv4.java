package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uv4 {
    public final String a;
    public final rm9 b;
    public final mx6 c;
    public final boolean d;
    public final int e;
    public final boolean f;
    public final mx6 g;

    public uv4(String str, rm9 rm9Var, mx6 mx6Var, boolean z, int i, boolean z2, mx6 mx6Var2) {
        str.getClass();
        rm9Var.getClass();
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = str;
        this.b = rm9Var;
        this.c = mx6Var;
        this.d = z;
        this.e = i;
        this.f = z2;
        this.g = mx6Var2;
    }

    public static uv4 a(uv4 uv4Var, String str, mx6 mx6Var, boolean z, int i, mx6 mx6Var2, int i2) {
        if ((i2 & 1) != 0) {
            str = uv4Var.a;
        }
        String str2 = str;
        rm9 rm9Var = uv4Var.b;
        if ((i2 & 4) != 0) {
            mx6Var = uv4Var.c;
        }
        mx6 mx6Var3 = mx6Var;
        if ((i2 & 8) != 0) {
            z = uv4Var.d;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            i = uv4Var.e;
        }
        int i3 = i;
        boolean z3 = uv4Var.f;
        if ((i2 & 64) != 0) {
            mx6Var2 = uv4Var.g;
        }
        mx6 mx6Var4 = mx6Var2;
        uv4Var.getClass();
        str2.getClass();
        rm9Var.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        return new uv4(str2, rm9Var, mx6Var3, z2, i3, z3, mx6Var4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uv4)) {
            return false;
        }
        uv4 uv4Var = (uv4) obj;
        return e77.i(this.a, uv4Var.a) && e77.i(this.b, uv4Var.b) && e77.i(this.c, uv4Var.c) && this.d == uv4Var.d && this.e == uv4Var.e && this.f == uv4Var.f && e77.i(this.g, uv4Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + tb2.d(bjb.b(this.e, tb2.d(fk2.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31, this.d), 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodePlacement(key=");
        sb.append(this.a);
        sb.append(", episode=");
        sb.append(this.b);
        sb.append(", targets=");
        b3.w(sb, this.c, ", sure=", this.d, ", at=");
        bvc.y(sb, this.e, ", removal=", this.f, ", others=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
