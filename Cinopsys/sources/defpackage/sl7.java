package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class sl7 extends wr9 {
    public final wr4 q;
    public final h15 t;
    public final x3g u;

    public sl7(id5 id5Var, x3g x3gVar, id5 id5Var2) {
        wr4 wr4VarE = qr4.e(0.0f, id5Var);
        h15 h15Var = new h15(new lr4(new d35(0.0f, id5Var2), (fuf) null, (p32) null, (wnd) null, (nxi) null, (LinkedHashMap) null, 126));
        this.q = wr4VarE;
        this.t = h15Var;
        this.u = x3gVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        tl7 tl7Var = new tl7();
        tl7Var.G = this.q;
        tl7Var.H = this.t;
        tl7Var.I = this.u;
        return tl7Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        tl7 tl7Var = (tl7) rr9Var;
        tl7Var.G = this.q;
        tl7Var.H = this.t;
        tl7Var.I = this.u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sl7)) {
            return false;
        }
        sl7 sl7Var = (sl7) obj;
        return e77.i(this.q, sl7Var.q) && e77.i(this.t, sl7Var.t) && e77.i(this.u, sl7Var.u);
    }

    public final int hashCode() {
        wr4 wr4Var = this.q;
        int iHashCode = (wr4Var == null ? 0 : wr4Var.hashCode()) * 31;
        h15 h15Var = this.t;
        int iHashCode2 = (iHashCode + (h15Var == null ? 0 : h15Var.hashCode())) * 31;
        x3g x3gVar = this.u;
        return iHashCode2 + (x3gVar != null ? x3gVar.hashCode() : 0);
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(enterTransition=" + this.q + ", exitTransition=" + this.t + ", placementSpec=" + this.u + ")";
    }
}
