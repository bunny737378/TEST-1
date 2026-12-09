package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class rd7 extends wr9 {
    public final gt5 q;
    public final gt5 t;

    public rd7(gt5 gt5Var, gt5 gt5Var2) {
        this.q = gt5Var;
        this.t = gt5Var2;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        td7 td7Var = new td7();
        td7Var.G = this.q;
        td7Var.H = this.t;
        return td7Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        td7 td7Var = (td7) rr9Var;
        td7Var.G = this.q;
        td7Var.H = this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rd7)) {
            return false;
        }
        rd7 rd7Var = (rd7) obj;
        return this.q == rd7Var.q && this.t == rd7Var.t;
    }

    public final int hashCode() {
        gt5 gt5Var = this.q;
        int iHashCode = (gt5Var != null ? gt5Var.hashCode() : 0) * 31;
        gt5 gt5Var2 = this.t;
        return iHashCode + (gt5Var2 != null ? gt5Var2.hashCode() : 0);
    }
}
