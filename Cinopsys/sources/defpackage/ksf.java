package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ksf extends znk {
    public Object t;
    public Object u;
    public z3a v;
    public z3a w;
    public s32 x;
    public final iqd y;
    public final bh z;

    public ksf() {
        super((byte) 3);
        this.y = new iqd((Object) this, (byte) 9);
        m0 m0Var = new m0(this, (byte) 11);
        xyf.b(xyf.a);
        synchronized (xyf.d) {
            xyf.i = ql2.g1(xyf.i, m0Var);
        }
        this.z = new bh(m0Var, (byte) 9);
    }

    @Override // defpackage.znk
    public final void j(s32 s32Var) {
        this.u = null;
        this.w = null;
    }

    @Override // defpackage.znk
    public final void k() {
        synchronized (this.q) {
            this.t = this.u;
            if (this.w == null) {
                this.v = null;
            } else {
                z3a z3aVar = this.v;
                if (z3aVar == null) {
                    z3a z3aVar2 = eod.a;
                    z3aVar = new z3a();
                    this.v = z3aVar;
                }
                this.v = this.w;
                this.w = z3aVar;
            }
        }
    }

    @Override // defpackage.znk
    public final void l() {
        this.z.d();
        this.u = null;
        this.w = null;
        synchronized (this.q) {
            this.x = null;
            this.t = null;
            this.v = null;
        }
    }

    @Override // defpackage.znk
    public final gt5 u(s32 s32Var) {
        s32 s32Var2 = this.x;
        if (s32Var2 != null && !s32Var2.equals(s32Var)) {
            gpb.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.x = s32Var;
        return this.y;
    }

    @Override // defpackage.znk
    public final void v(s32 s32Var) {
        this.x = null;
        this.u = null;
        this.w = null;
        k();
    }
}
