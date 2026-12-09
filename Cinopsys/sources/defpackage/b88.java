package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b88 extends c88 implements ls7 {
    public final ns7 w;
    public final /* synthetic */ d3a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b88(d3a d3aVar, ns7 ns7Var, cla claVar) {
        super(d3aVar, claVar);
        this.x = d3aVar;
        this.w = ns7Var;
    }

    @Override // defpackage.c88
    public final void b() {
        this.w.h().f(this);
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        ns7 ns7Var2 = this.w;
        ds7 ds7Var = ns7Var2.h().i;
        if (ds7Var == ds7.q) {
            this.x.h(this.q);
            return;
        }
        ds7 ds7Var2 = null;
        while (ds7Var2 != ds7Var) {
            a(e());
            ds7Var2 = ds7Var;
            ds7Var = ns7Var2.h().i;
        }
    }

    @Override // defpackage.c88
    public final boolean d(ns7 ns7Var) {
        return this.w == ns7Var;
    }

    @Override // defpackage.c88
    public final boolean e() {
        return this.w.h().i.compareTo(ds7.v) >= 0;
    }
}
