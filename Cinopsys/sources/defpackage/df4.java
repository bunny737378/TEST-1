package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class df4 implements vb3 {
    public final float q;

    public df4(float f) {
        this.q = f;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof df4) && cf4.c(this.q, ((df4) obj).q);
        }
        return true;
    }

    @Override // defpackage.vb3
    public final float h(long j, w04 w04Var) {
        return w04Var.y0(this.q);
    }

    public final int hashCode() {
        return Float.hashCode(this.q);
    }

    public final String toString() {
        return "CornerSize(size = " + this.q + ".dp)";
    }
}
