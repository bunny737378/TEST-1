package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ll1 {
    public final float a;
    public final xo1 b;

    public ll1(float f, xo1 xo1Var) {
        this.a = f;
        this.b = xo1Var;
    }

    public final xo1 a() {
        return this.b;
    }

    public final float b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ll1)) {
            return false;
        }
        ll1 ll1Var = (ll1) obj;
        return cf4.c(this.a, ll1Var.a) && this.b.equals(ll1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + cf4.d(this.a) + ", brush=" + this.b + ")";
    }
}
