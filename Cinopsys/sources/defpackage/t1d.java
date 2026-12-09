package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t1d implements u1d {
    public final float q;

    public t1d(float f) {
        this.q = f;
        qgl.g0(f, "width");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof t1d) && cf4.c(this.q, ((t1d) obj).q);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.q);
    }

    public final String toString() {
        return lra.p("Edge(width=", cf4.d(this.q), ")");
    }
}
