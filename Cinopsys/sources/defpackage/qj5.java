package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qj5 {
    public final uj5 a;
    public final gt b;
    public final z3a c;
    public final z3a d;
    public boolean e;

    public qj5(uj5 uj5Var, gt gtVar) {
        this.a = uj5Var;
        this.b = gtVar;
        z3a z3aVar = eod.a;
        this.c = new z3a();
        this.d = new z3a();
    }

    public final void a() {
        if (this.e) {
            return;
        }
        yh yhVar = new yh(this);
        p3a p3aVar = this.b.K0;
        if (!p3aVar.f(yhVar)) {
            p3aVar.b(yhVar);
        }
        this.e = true;
    }
}
