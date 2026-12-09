package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class z32 extends u32 {
    public final my0 v;
    public final byte w;

    /* JADX WARN: Multi-variable type inference failed */
    public z32(my0 my0Var, int i, yb3 yb3Var, int i2, hp1 hp1Var) {
        super(yb3Var, i2, hp1Var);
        this.v = my0Var;
        this.w = i;
    }

    @Override // defpackage.u32
    public final String d() {
        return "concurrency=" + ((int) this.w);
    }

    @Override // defpackage.u32
    public final Object e(vsb vsbVar, ja3 ja3Var) {
        int i = r8e.a;
        q8e q8eVar = new q8e(this.w);
        x8e x8eVar = new x8e(vsbVar);
        yb3 yb3Var = ((la3) ja3Var).t;
        yb3Var.getClass();
        Object objA = this.v.a(new y32((u97) yb3Var.R(akd.H), q8eVar, vsbVar, x8eVar, (byte) 0), ja3Var);
        return objA == jc3.q ? objA : woi.a;
    }

    @Override // defpackage.u32
    public final u32 f(yb3 yb3Var, int i, hp1 hp1Var) {
        return new z32(this.v, this.w, yb3Var, i, hp1Var);
    }

    @Override // defpackage.u32
    public final s32 h(hc3 hc3Var) {
        ut5 vtVar = new vt(this, null, (byte) 2);
        vsb vsbVar = new vsb(bf3.R(hc3Var, this.q), rn3.d(this.t, 4, hp1.q));
        vsbVar.u0(lc3.q, vsbVar, vtVar);
        return vsbVar;
    }
}
