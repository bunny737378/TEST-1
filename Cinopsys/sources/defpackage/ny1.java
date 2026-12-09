package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ny1 {
    public w04 a;
    public eh7 b;
    public my1 c;
    public long d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ny1)) {
            return false;
        }
        ny1 ny1Var = (ny1) obj;
        return e77.i(this.a, ny1Var.a) && this.b == ny1Var.b && e77.i(this.c, ny1Var.c) && ysf.a(this.d, ny1Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.a + ", layoutDirection=" + this.b + ", canvas=" + this.c + ", size=" + ysf.e(this.d) + ")";
    }
}
