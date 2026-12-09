package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h1g extends xo1 {
    public final long a;

    public h1g(long j) {
        this.a = j;
    }

    @Override // defpackage.xo1
    public final void a(float f, long j, xv xvVar) {
        xvVar.d(1.0f);
        long jC = this.a;
        if (f != 1.0f) {
            jC = wl2.c(wl2.d(jC) * f, jC);
        }
        xvVar.f(jC);
        if (xvVar.c != null) {
            xvVar.j(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h1g) {
            return ili.a(this.a, ((h1g) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return lra.p("SolidColor(value=", wl2.i(this.a), ")");
    }
}
