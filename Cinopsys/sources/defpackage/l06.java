package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l06 implements m06 {
    public final float a;
    public final w06 b;

    public l06(float f, w06 w06Var) {
        w06Var.getClass();
        this.a = f;
        this.b = w06Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l06)) {
            return false;
        }
        l06 l06Var = (l06) obj;
        return Float.compare(this.a, l06Var.a) == 0 && e77.i(this.b, l06Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Runtime(scaleFactor=" + this.a + ", plan=" + this.b + ")";
    }
}
