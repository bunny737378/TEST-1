package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class izc implements ytf {
    public final wsf q;

    public izc(wsf wsfVar) {
        this.q = wsfVar;
    }

    @Override // defpackage.ytf
    public final Object b(ja3 ja3Var) {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof izc) && this.q.equals(((izc) obj).q);
        }
        return true;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "RealSizeResolver(size=" + this.q + ")";
    }
}
