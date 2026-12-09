package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class he4 {
    public final float a;
    public final long b;

    public he4(float f, long j) {
        this.a = f;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof he4)) {
            return false;
        }
        he4 he4Var = (he4) obj;
        return Float.compare(this.a, he4Var.a) == 0 && ili.a(this.b, he4Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "DonutSlice(value=" + this.a + ", color=" + wl2.i(this.b) + ")";
    }
}
