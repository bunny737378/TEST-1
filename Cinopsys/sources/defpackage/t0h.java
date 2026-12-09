package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t0h extends wr9 {
    public final lqd A;
    public final dsa B;
    public final wph C;
    public final tjb D;
    public final boolean q;
    public final boolean t;
    public final boolean u;
    public final w4h v;
    public final egi w;
    public final s3h x;
    public final xo1 y;
    public final boolean z;

    public t0h(boolean z, boolean z2, boolean z3, w4h w4hVar, egi egiVar, s3h s3hVar, xo1 xo1Var, boolean z4, lqd lqdVar, dsa dsaVar, wph wphVar, tjb tjbVar) {
        this.q = z;
        this.t = z2;
        this.u = z3;
        this.v = w4hVar;
        this.w = egiVar;
        this.x = s3hVar;
        this.y = xo1Var;
        this.z = z4;
        this.A = lqdVar;
        this.B = dsaVar;
        this.C = wphVar;
        this.D = tjbVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new w0h(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        u97 u97Var;
        w0h w0hVar = (w0h) rr9Var;
        boolean zW1 = w0hVar.w1();
        boolean z = w0hVar.I;
        egi egiVar = w0hVar.L;
        w4h w4hVar = w0hVar.K;
        s3h s3hVar = w0hVar.M;
        lqd lqdVar = w0hVar.P;
        boolean z2 = this.q;
        w0hVar.I = z2;
        s3h s3hVar2 = this.x;
        s3hVar2.h = z2;
        boolean z3 = this.t;
        w0hVar.J = z3;
        w4h w4hVar2 = this.v;
        w0hVar.K = w4hVar2;
        egi egiVar2 = this.w;
        w0hVar.L = egiVar2;
        w0hVar.M = s3hVar2;
        w0hVar.N = this.y;
        w0hVar.O = this.z;
        lqd lqdVar2 = this.A;
        w0hVar.P = lqdVar2;
        w0hVar.Q = this.B;
        wph wphVar = this.C;
        w0hVar.R = wphVar;
        w0hVar.S = this.D;
        w0hVar.Z.w1(egiVar2, s3hVar2, w4hVar2, z2 || z3 || this.u);
        i0h i0hVar = w0hVar.a0;
        i0hVar.I.a = null;
        i0hVar.I = wphVar;
        wphVar.a = i0hVar;
        wphVar.b = i0hVar.F ? vph.u : vph.t;
        if (!w0hVar.w1()) {
            p4g p4gVar = w0hVar.U;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            w0hVar.U = null;
            bi3 bi3Var = w0hVar.T;
            if (bi3Var != null && (u97Var = (u97) bi3Var.b.getAndSet(null)) != null) {
                u97Var.l(null);
            }
        } else if (!z || !e77.i(egiVar, egiVar2) || !zW1) {
            w0hVar.x1();
        }
        if (e77.i(egiVar, egiVar2) && e77.i(w4hVar, w4hVar2) && e77.i(s3hVar, s3hVar2) && e77.i(lqdVar, lqdVar2)) {
            return;
        }
        bf3.L(w0hVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t0h) {
            t0h t0hVar = (t0h) obj;
            if (this.q == t0hVar.q && this.t == t0hVar.t && this.u == t0hVar.u && e77.i(this.v, t0hVar.v) && e77.i(this.w, t0hVar.w) && this.x == t0hVar.x && this.y.equals(t0hVar.y) && this.z == t0hVar.z && e77.i(this.A, t0hVar.A) && this.B == t0hVar.B && e77.i(this.C, t0hVar.C) && e77.i(this.D, t0hVar.D)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.C.hashCode() + ((this.B.hashCode() + ((this.A.hashCode() + tb2.d((this.y.hashCode() + ((this.x.hashCode() + ((this.w.hashCode() + ((this.v.hashCode() + tb2.d(tb2.d(Boolean.hashCode(this.q) * 31, 31, this.t), 31, this.u)) * 31)) * 31)) * 31)) * 31, 31, this.z)) * 31)) * 31)) * 31;
        tjb tjbVar = this.D;
        return iHashCode + (tjbVar == null ? 0 : tjbVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("TextFieldCoreModifier(isFocused=", this.q, ", isDragHovered=", this.t, ", isTouchDragInProgress=");
        sbO.append(this.u);
        sbO.append(", textLayoutState=");
        sbO.append(this.v);
        sbO.append(", textFieldState=");
        sbO.append(this.w);
        sbO.append(", textFieldSelectionState=");
        sbO.append(this.x);
        sbO.append(", cursorBrush=");
        sbO.append(this.y);
        sbO.append(", writeable=");
        sbO.append(this.z);
        sbO.append(", scrollState=");
        sbO.append(this.A);
        sbO.append(", orientation=");
        sbO.append(this.B);
        sbO.append(", toolbarRequester=");
        sbO.append(this.C);
        sbO.append(", platformSelectionBehaviors=");
        sbO.append(this.D);
        sbO.append(")");
        return sbO.toString();
    }
}
