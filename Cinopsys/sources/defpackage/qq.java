package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qq implements qyf {
    public final /* synthetic */ jr a;
    public final /* synthetic */ gt5 b;
    public final /* synthetic */ pq c;

    public qq(jr jrVar, gt5 gt5Var, pq pqVar) {
        this.a = jrVar;
        this.b = gt5Var;
        this.c = pqVar;
    }

    @Override // defpackage.qyf
    public final float a(float f, float f2) {
        return 0.0f;
    }

    @Override // defpackage.qyf
    public final float b(float f) {
        jr jrVar = this.a;
        float f2 = jrVar.f();
        Object objR = bn1.r(jrVar.c(), f2, f, this.b, this.c);
        if (!((Boolean) jrVar.a.j(objR)).booleanValue()) {
            objR = jrVar.h.getValue();
        }
        return jrVar.c().f(objR) - f2;
    }
}
