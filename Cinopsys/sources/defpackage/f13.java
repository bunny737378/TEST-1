package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f13 implements g0d {
    public final /* synthetic */ r13 q;
    public final /* synthetic */ ut9 t;

    public f13(r13 r13Var, ut9 ut9Var) {
        this.q = r13Var;
        this.t = ut9Var;
    }

    @Override // defpackage.g0d
    public final u87 d(f0d f0dVar, Object obj) {
        u87 u87VarD;
        r13 r13Var = this.q;
        r13 r13Var2 = r13Var instanceof g0d ? r13Var : null;
        u87 u87Var = u87.q;
        if (r13Var2 == null || (u87VarD = r13Var2.d(f0dVar, obj)) == null) {
            u87VarD = u87Var;
        }
        if (u87VarD != u87Var) {
            return u87VarD;
        }
        ut9 ut9Var = this.t;
        ut9Var.f = ql2.g1(ut9Var.f, new k3b(f0dVar, obj));
        return u87.t;
    }

    @Override // defpackage.g0d
    public final void b() {
    }

    @Override // defpackage.g0d
    public final void c(Object obj) {
    }
}
