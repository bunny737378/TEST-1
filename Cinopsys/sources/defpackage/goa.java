package defpackage;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public final class goa {
    public final Runnable a;
    public final cvg b = new cvg(new qs7(this, 11));

    public goa(Runnable runnable) {
        this.a = runnable;
    }

    public final void a(ns7 ns7Var, boa boaVar) {
        boaVar.getClass();
        final ss7 ss7VarH = ns7Var.h();
        if (ss7VarH.i == ds7.q) {
            return;
        }
        aoa aoaVar = new aoa(boaVar, new coa(ns7Var, boaVar));
        boaVar.a.add(aoaVar);
        aoaVar.j(false);
        c6a.a(b().c, aoaVar);
        final kx3 kx3Var = new kx3(aoaVar, this, ss7VarH);
        ss7VarH.a(kx3Var);
        boaVar.c.add(new AutoCloseable() { // from class: doa
            @Override // java.lang.AutoCloseable
            public final void close() {
                ss7VarH.f(kx3Var);
            }
        });
    }

    public final eoa b() {
        return (eoa) this.b.getValue();
    }

    public final void c(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        b().c.c(new vna(onBackInvokedDispatcher, 0), 1);
        b().c.c(new zna(onBackInvokedDispatcher, 1000000), 0);
    }
}
