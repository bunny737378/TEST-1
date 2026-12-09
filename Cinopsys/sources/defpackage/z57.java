package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z57 implements xr9 {
    public final rbh q;
    public final rm5 t;
    public final yy u;
    public final Object v;
    public byte w;
    public long x;
    public fy1 y;

    public z57(rbh rbhVar) {
        rm5 rm5Var = new rm5((byte) 20);
        this.q = rbhVar;
        this.t = rm5Var;
        this.u = new yy(new ok5(this, (byte) 9));
        this.v = new Object();
        this.w = (byte) 5;
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.yb3
    public final yb3 E(xb3 xb3Var) {
        return i53.D(this, xb3Var);
    }

    @Override // defpackage.xr9
    public final Object K(ja3 ja3Var, gt5 gt5Var) {
        return this.u.K(ja3Var, gt5Var);
    }

    @Override // defpackage.yb3
    public final yb3 O(yb3 yb3Var) {
        return i53.G(this, yb3Var);
    }

    @Override // defpackage.yb3
    public final wb3 R(xb3 xb3Var) {
        return i53.u(this, xb3Var);
    }

    public final void a() {
        synchronized (this.v) {
            fy1 fy1Var = this.y;
            if (fy1Var != null) {
                fy1Var.a(null);
            }
        }
    }
}
