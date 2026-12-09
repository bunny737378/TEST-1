package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kbb implements vb3 {
    public final float q;

    public kbb(float f) {
        this.q = f;
        if (f < 0.0f || f > 100.0f) {
            m17.a("The percent should be in the range of [0, 100]");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kbb) && Float.compare(this.q, ((kbb) obj).q) == 0;
    }

    @Override // defpackage.vb3
    public final float h(long j, w04 w04Var) {
        return (this.q / 100.0f) * ysf.b(j);
    }

    public final int hashCode() {
        return Float.hashCode(this.q);
    }

    public final String toString() {
        return "CornerSize(size = " + this.q + "%)";
    }
}
