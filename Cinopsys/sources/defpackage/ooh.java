package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ooh extends rh2 {
    public boolean e0;
    public gt5 f0;
    public final qie g0;

    public ooh(boolean z, c3a c3aVar, fgd fgdVar, boolean z2, boolean z3, hgd hgdVar, gt5 gt5Var) {
        super(c3aVar, fgdVar, z2, z3, null, hgdVar, new sk((byte) 14, gt5Var, z));
        this.e0 = z;
        this.f0 = gt5Var;
        this.g0 = new qie(this, (byte) 11);
    }

    @Override // defpackage.i0
    public final void w1(l8e l8eVar) {
        j8e.w(l8eVar, this.e0 ? poh.q : poh.t);
        j8e.i(l8eVar, pp6.x);
        dc5 dc5VarG = bs.g(this.e0);
        if (dc5VarG != null) {
            j8e.m(l8eVar, dc5VarG);
        }
        j8e.f(l8eVar, new tof((Object) this, (byte) 24));
    }
}
