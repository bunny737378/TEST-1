package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y0h extends wr9 {
    public final c4a A;
    public final egi q;
    public final w4h t;
    public final s3h u;
    public final uq3 v;
    public final boolean w;
    public final xd7 x;
    public final boolean y;
    public final c3a z;

    public y0h(egi egiVar, w4h w4hVar, s3h s3hVar, uq3 uq3Var, boolean z, xd7 xd7Var, boolean z2, c3a c3aVar, c4a c4aVar) {
        this.q = egiVar;
        this.t = w4hVar;
        this.u = s3hVar;
        this.v = uq3Var;
        this.w = z;
        this.x = xd7Var;
        this.y = z2;
        this.z = c3aVar;
        this.A = c4aVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new h1h(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        p4g p4gVar;
        h1h h1hVar = (h1h) rr9Var;
        vjg vjgVar = h1hVar.R;
        rk5 rk5Var = h1hVar.Q;
        boolean z = h1hVar.L;
        egi egiVar = h1hVar.I;
        xd7 xd7Var = h1hVar.M;
        s3h s3hVar = h1hVar.K;
        c3a c3aVar = h1hVar.O;
        c4a c4aVar = h1hVar.P;
        egi egiVar2 = this.q;
        h1hVar.I = egiVar2;
        h1hVar.J = this.t;
        s3h s3hVar2 = this.u;
        h1hVar.K = s3hVar2;
        boolean z2 = this.w;
        h1hVar.L = z2;
        xd7 xd7Var2 = this.x;
        h1hVar.M = xd7Var2;
        h1hVar.N = this.y;
        c3a c3aVar2 = this.z;
        h1hVar.O = c3aVar2;
        c4a c4aVar2 = this.A;
        h1hVar.P = c4aVar2;
        byte b = 0;
        if (z2 != z || !e77.i(egiVar2, egiVar) || !xd7Var2.equals(xd7Var) || !e77.i(c4aVar2, c4aVar)) {
            if (!z2) {
                h1hVar.x1();
            } else if (h1hVar.z1() || h1hVar.Y != null) {
                h1hVar.B1(false);
            }
        }
        if (z2 != z || z2 != z || xd7Var2.a() != xd7Var.a()) {
            leg.v0(h1hVar);
        }
        if (s3hVar2 != s3hVar) {
            vjgVar.v1();
            if (h1hVar.F) {
                s3hVar2.m = h1hVar.Z;
                if (h1hVar.z1() && (p4gVar = h1hVar.V) != null) {
                    p4gVar.l(null);
                    h1hVar.V = i53.A(h1hVar.h1(), null, null, new g1h(s3hVar2, null, b), 3);
                }
            }
            s3hVar2.l = new b1h(h1hVar, (byte) 2);
        }
        if (!e77.i(c3aVar2, c3aVar)) {
            vjgVar.v1();
            if (rk5Var.F) {
                rk5Var.x1(c3aVar2);
            }
        }
        if (z2 != z) {
            if (!z2) {
                h1hVar.u1(rk5Var);
            } else {
                h1hVar.t1(rk5Var);
                rk5Var.x1(c3aVar2);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y0h) {
            y0h y0hVar = (y0h) obj;
            if (e77.i(this.q, y0hVar.q) && e77.i(this.t, y0hVar.t) && this.u == y0hVar.u && e77.i(this.v, y0hVar.v) && this.w == y0hVar.w && this.x.equals(y0hVar.x) && this.y == y0hVar.y && e77.i(this.z, y0hVar.z) && e77.i(this.A, y0hVar.A)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.u.hashCode() + ((this.t.hashCode() + (this.q.hashCode() * 31)) * 31)) * 31;
        uq3 uq3Var = this.v;
        int iHashCode2 = (((this.z.hashCode() + tb2.d((this.x.hashCode() + ((((Boolean.hashCode(this.w) + ((iHashCode + (uq3Var == null ? 0 : uq3Var.hashCode())) * 31)) * 31) + 1237) * 31)) * 961, 31, this.y)) * 31) + 1237) * 31;
        c4a c4aVar = this.A;
        return iHashCode2 + (c4aVar != null ? c4aVar.hashCode() : 0);
    }

    public final String toString() {
        return "TextFieldDecoratorModifier(textFieldState=" + this.q + ", textLayoutState=" + this.t + ", textFieldSelectionState=" + this.u + ", filter=" + this.v + ", enabled=" + this.w + ", readOnly=false, keyboardOptions=" + this.x + ", keyboardActionHandler=null, singleLine=" + this.y + ", interactionSource=" + this.z + ", isPassword=false, stylusHandwritingTrigger=" + this.A + ")";
    }
}
