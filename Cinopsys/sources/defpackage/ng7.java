package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ng7 implements w2d, bc3 {
    public final yb3 q;
    public final ut5 t;
    public final da3 u;
    public p4g v;

    public ng7(yb3 yb3Var, ut5 ut5Var) {
        this.q = yb3Var;
        this.t = ut5Var;
        this.u = bv3.a(yb3Var.O(this));
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.yb3
    public final yb3 E(xb3 xb3Var) {
        return i53.D(this, xb3Var);
    }

    @Override // defpackage.yb3
    public final yb3 O(yb3 yb3Var) {
        return i53.G(this, yb3Var);
    }

    @Override // defpackage.yb3
    public final wb3 R(xb3 xb3Var) {
        return i53.u(this, xb3Var);
    }

    @Override // defpackage.w2d
    public final void a() {
        p4g p4gVar = this.v;
        if (p4gVar != null) {
            p4gVar.H(new i15());
        }
        this.v = null;
    }

    @Override // defpackage.w2d
    public final void d() {
        p4g p4gVar = this.v;
        if (p4gVar != null) {
            p4gVar.H(new i15());
        }
        this.v = null;
    }

    @Override // defpackage.w2d
    public final void e() {
        p4g p4gVar = this.v;
        if (p4gVar != null) {
            p4gVar.l(v76.b("Old job was still running!", null));
        }
        this.v = i53.A(this.u, null, null, this.t, 3);
    }

    @Override // defpackage.wb3
    public final xb3 getKey() {
        return ya6.w;
    }

    @Override // defpackage.bc3
    public final void w(yb3 yb3Var, Throwable th) throws Throwable {
        o13 o13Var = (o13) yb3Var.R(o13.t);
        if (o13Var != null) {
            yy1.L0(th, new m12(o13Var, this, (byte) 8));
        }
        bc3 bc3Var = (bc3) this.q.R(ya6.w);
        if (bc3Var == null) {
            throw th;
        }
        bc3Var.w(yb3Var, th);
    }
}
