package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vl9 {
    public final float a;
    public final long b;

    public vl9(float f, long j) {
        this.a = f;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl9)) {
            return false;
        }
        vl9 vl9Var = (vl9) obj;
        return Float.compare(this.a, vl9Var.a) == 0 && ili.a(this.b, vl9Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "MeterSegment(value=" + this.a + ", color=" + wl2.i(this.b) + ")";
    }
}
