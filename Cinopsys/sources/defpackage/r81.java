package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r81 {
    public final w81 a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public r81(w81 w81Var, int i, boolean z, boolean z2) {
        w81Var.getClass();
        this.a = w81Var;
        this.b = i;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r81)) {
            return false;
        }
        r81 r81Var = (r81) obj;
        return this.a == r81Var.a && this.b == r81Var.b && this.c == r81Var.c && this.d == r81Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + tb2.d(bjb.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(level=");
        sb.append(this.a);
        sb.append(", px=");
        sb.append(this.b);
        sb.append(", light=");
        return lra.s(sb, this.c, ", back=", this.d, ")");
    }
}
