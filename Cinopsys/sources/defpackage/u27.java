package defpackage;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class u27 {
    public static final u27 e = new u27(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public u27(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static u27 a(u27 u27Var, u27 u27Var2) {
        return b(Math.max(u27Var.a, u27Var2.a), Math.max(u27Var.b, u27Var2.b), Math.max(u27Var.c, u27Var2.c), Math.max(u27Var.d, u27Var2.d));
    }

    public static u27 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new u27(i, i2, i3, i4);
    }

    public static u27 c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return ry.p(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u27.class != obj.getClass()) {
            return false;
        }
        u27 u27Var = (u27) obj;
        return this.d == u27Var.d && this.a == u27Var.a && this.c == u27Var.c && this.b == u27Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return cg5.o(sb, this.d, '}');
    }
}
