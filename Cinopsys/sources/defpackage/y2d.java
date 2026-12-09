package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y2d extends r0 implements bc3 {
    public final /* synthetic */ o13 t;
    public final /* synthetic */ z2d u;

    /* JADX WARN: Illegal instructions before constructor call */
    public y2d(o13 o13Var, z2d z2dVar) {
        ya6 ya6Var = ya6.w;
        this.t = o13Var;
        this.u = z2dVar;
        super(ya6Var);
    }

    @Override // defpackage.bc3
    public final void w(yb3 yb3Var, Throwable th) throws Throwable {
        o13 o13Var = this.t;
        z2d z2dVar = this.u;
        yy1.L0(th, new m12(o13Var, z2dVar, (byte) 8));
        bc3 bc3Var = (bc3) z2dVar.q.R(ya6.w);
        if (bc3Var == null) {
            throw th;
        }
        bc3Var.w(yb3Var, th);
    }
}
