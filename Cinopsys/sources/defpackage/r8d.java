package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class r8d extends qf7 implements gt5 {
    public final /* synthetic */ z8d t;
    public final /* synthetic */ b1d u;
    public final /* synthetic */ gt5 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8d(z8d z8dVar, b1d b1dVar, gt5 gt5Var) {
        super(1);
        this.t = z8dVar;
        this.u = b1dVar;
        this.v = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        bk7 bk7Var = (bk7) obj;
        bk7Var.getClass();
        long jC = bk7Var.c();
        b1d b1dVarG = qgl.g(xg7.I((int) (jC >> 32), (int) (jC & 4294967295L)), d26.P(bk7Var.a()));
        z8d z8dVar = this.t;
        return Boolean.valueOf(((Boolean) z8dVar.i.p(this.u, b1dVarG)).booleanValue() && z8dVar.r.contains(bk7Var.getKey()) && ((Boolean) this.v.j(bk7Var)).booleanValue());
    }
}
