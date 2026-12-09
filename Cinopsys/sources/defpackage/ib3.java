package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ib3 extends wr9 {
    public final agi q;
    public final c4h t;
    public final eq7 u;
    public final boolean v;
    public final ana w;
    public final z2h x;
    public final ww6 y;
    public final ck5 z;

    public ib3(agi agiVar, c4h c4hVar, eq7 eq7Var, boolean z, ana anaVar, z2h z2hVar, ww6 ww6Var, ck5 ck5Var) {
        this.q = agiVar;
        this.t = c4hVar;
        this.u = eq7Var;
        this.v = z;
        this.w = anaVar;
        this.x = z2hVar;
        this.y = ww6Var;
        this.z = ck5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        lb3 lb3Var = new lb3();
        lb3Var.I = this.q;
        lb3Var.J = this.t;
        lb3Var.K = this.u;
        lb3Var.L = this.v;
        lb3Var.M = this.w;
        z2h z2hVar = this.x;
        lb3Var.N = z2hVar;
        lb3Var.O = this.y;
        lb3Var.P = this.z;
        z2hVar.f = new jb3(lb3Var, (byte) 4);
        return lb3Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        lb3 lb3Var = (lb3) rr9Var;
        boolean z = lb3Var.L;
        ww6 ww6Var = lb3Var.O;
        z2h z2hVar = lb3Var.N;
        lb3Var.I = this.q;
        c4h c4hVar = this.t;
        lb3Var.J = c4hVar;
        lb3Var.K = this.u;
        boolean z2 = this.v;
        lb3Var.L = z2;
        lb3Var.M = this.w;
        z2h z2hVar2 = this.x;
        lb3Var.N = z2hVar2;
        ww6 ww6Var2 = this.y;
        lb3Var.O = ww6Var2;
        lb3Var.P = this.z;
        if (z2 != z || z2 != z || !e77.i(ww6Var2, ww6Var) || !h5h.d(c4hVar.b)) {
            leg.v0(lb3Var);
        }
        if (z2hVar2 != z2hVar) {
            z2hVar2.f = new jb3(lb3Var, (byte) 0);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ib3) {
            ib3 ib3Var = (ib3) obj;
            if (this.q.equals(ib3Var.q) && e77.i(this.t, ib3Var.t) && this.u == ib3Var.u && this.v == ib3Var.v && this.w.equals(ib3Var.w) && this.x == ib3Var.x && e77.i(this.y, ib3Var.y) && e77.i(this.z, ib3Var.z)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.z.hashCode() + ((this.y.hashCode() + ((this.x.hashCode() + ((this.w.hashCode() + ((((Boolean.hashCode(this.v) + ((((this.u.hashCode() + ((this.t.hashCode() + (this.q.hashCode() * 31)) * 31)) * 31) + 1237) * 31)) * 31) + 1237) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.q + ", value=" + this.t + ", state=" + this.u + ", readOnly=false, enabled=" + this.v + ", isPassword=false, offsetMapping=" + this.w + ", manager=" + this.x + ", imeOptions=" + this.y + ", focusRequester=" + this.z + ")";
    }
}
