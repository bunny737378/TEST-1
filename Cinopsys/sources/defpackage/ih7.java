package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class ih7 extends wr9 {
    public final Object q;

    public ih7(Object obj) {
        this.q = obj;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        jh7 jh7Var = new jh7();
        jh7Var.G = this.q;
        return jh7Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((jh7) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ih7) && this.q.equals(((ih7) obj).q);
        }
        return true;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return bjb.m(this.q, "LayoutIdElement(layoutId=", ")");
    }
}
