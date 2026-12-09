package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r14 {
    public final d5g a;
    public final e4a b;
    public final et5 c;

    public r14(d5g d5gVar, e4a e4aVar, et5 et5Var) {
        d5gVar.getClass();
        e4aVar.getClass();
        et5Var.getClass();
        this.a = d5gVar;
        this.b = e4aVar;
        this.c = et5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r14)) {
            return false;
        }
        r14 r14Var = (r14) obj;
        return e77.i(this.a, r14Var.a) && this.b.equals(r14Var.b) && e77.i(this.c, r14Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DetailBarState(morphProgress=" + this.a + ", contentVisible=" + this.b + ", titlePillProgress=" + this.c + ")";
    }
}
