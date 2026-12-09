package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nra {
    public final float a;
    public final Comparable b;

    public nra(float f, Comparable comparable) {
        this.a = f;
        this.b = comparable;
        if (Math.abs(f) > Float.MAX_VALUE) {
            ds.i("shortestDimension must be finite");
            throw null;
        }
        if (cf4.b(f, 0.0f) > 0) {
            return;
        }
        ds.i("shortestDimension must be positive");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nra)) {
            return false;
        }
        nra nraVar = (nra) obj;
        return cf4.c(this.a, nraVar.a) && this.b.equals(nraVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "OpticalSizePoint(shortestDimension=" + cf4.d(this.a) + ", value=" + this.b + ")";
    }
}
