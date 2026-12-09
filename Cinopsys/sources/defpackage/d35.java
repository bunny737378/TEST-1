package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d35 {
    public final float a;
    public final id5 b;

    public d35(float f, id5 id5Var) {
        this.a = f;
        this.b = id5Var;
    }

    public final float a() {
        return this.a;
    }

    public final id5 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d35)) {
            return false;
        }
        d35 d35Var = (d35) obj;
        return this.a == d35Var.a && e77.i(this.b, d35Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FadeConfig(alpha=" + this.a + ", animationSpec=" + this.b + ")";
    }
}
