package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ti2 {
    public final float a;
    public final float b;

    public ti2(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ti2)) {
            return false;
        }
        float f = this.a;
        float f2 = this.b;
        if (f > f2) {
            ti2 ti2Var = (ti2) obj;
            if (ti2Var.a > ti2Var.b) {
                return true;
            }
        }
        ti2 ti2Var2 = (ti2) obj;
        return f == ti2Var2.a && f2 == ti2Var2.b;
    }

    public final int hashCode() {
        float f = this.a;
        float f2 = this.b;
        if (f > f2) {
            return -1;
        }
        return Float.hashCode(f2) + (Float.hashCode(f) * 31);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
