package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xu0 {
    public final c6a a;
    public final goa b;

    public xu0(c6a c6aVar, goa goaVar) {
        this.a = c6aVar;
        this.b = goaVar;
        if ((c6aVar == null ? goaVar : c6aVar) != null) {
            return;
        }
        ds.i("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        throw null;
    }

    public final void a(wu0 wu0Var) {
        c6a c6aVar = this.a;
        if (c6aVar != null) {
            c6a.a(c6aVar, wu0Var.b);
            return;
        }
        goa goaVar = this.b;
        if (goaVar == null) {
            ds.r("Unreachable");
            return;
        }
        vu0 vu0Var = wu0Var.a;
        vu0Var.getClass();
        aoa aoaVar = new aoa(vu0Var, new coa(null, vu0Var));
        vu0Var.a.add(aoaVar);
        c6a.a(goaVar.b().c, aoaVar);
    }

    public final void b(wu0 wu0Var) throws Exception {
        if (this.a != null) {
            wu0Var.b.h();
        } else if (this.b != null) {
            wu0Var.a.e();
        } else {
            ds.r("Unreachable");
        }
    }
}
