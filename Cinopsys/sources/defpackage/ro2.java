package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ro2 implements sr9 {
    public final sr9 q;
    public final sr9 t;

    public ro2(sr9 sr9Var, sr9 sr9Var2) {
        this.q = sr9Var;
        this.t = sr9Var2;
    }

    @Override // defpackage.sr9
    public final Object a(ut5 ut5Var, Object obj) {
        return this.t.a(ut5Var, this.q.a(ut5Var, obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ro2)) {
            return false;
        }
        ro2 ro2Var = (ro2) obj;
        return this.q.equals(ro2Var.q) && e77.i(this.t, ro2Var.t);
    }

    @Override // defpackage.sr9
    public final boolean f(gt5 gt5Var) {
        return this.q.f(gt5Var) && this.t.f(gt5Var);
    }

    public final int hashCode() {
        return (this.t.hashCode() * 31) + this.q.hashCode();
    }

    public final String toString() {
        StringBuilder sb = (StringBuilder) a(new oo2((byte) 1), new StringBuilder("["));
        sb.append("]");
        return sb.toString();
    }
}
