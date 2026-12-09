package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c48 {
    public static final b48 Companion = new b48();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public /* synthetic */ c48(int i, int i2, int i3, int i4, int i5, int i6) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i4;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i5;
        }
        if ((i & 16) == 0) {
            this.e = 0;
        } else {
            this.e = i6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c48)) {
            return false;
        }
        c48 c48Var = (c48) obj;
        return this.a == c48Var.a && this.b == c48Var.b && this.c == c48Var.c && this.d == c48Var.d && this.e == c48Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ListItemsCounts(movies=", ", shows=", ", seasons=");
        lra.B(sbS, this.c, ", episodes=", this.d, ", people=");
        return bjb.r(sbS, this.e, ")");
    }
}
