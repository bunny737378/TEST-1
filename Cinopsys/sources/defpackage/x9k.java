package defpackage;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class x9k extends w9k {
    public u27 s;

    public x9k(hak hakVar, x9k x9kVar) {
        super(hakVar, x9kVar);
        this.s = null;
        this.s = x9kVar.s;
    }

    @Override // defpackage.eak
    public hak b() {
        return hak.c(this.c.consumeStableInsets(), null);
    }

    @Override // defpackage.eak
    public hak c() {
        return hak.c(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // defpackage.eak
    public final u27 l() {
        u27 u27Var = this.s;
        if (u27Var != null) {
            return u27Var;
        }
        WindowInsets windowInsets = this.c;
        u27 u27VarB = u27.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.s = u27VarB;
        return u27VarB;
    }

    @Override // defpackage.eak
    public boolean s() {
        return this.c.isConsumed();
    }

    @Override // defpackage.eak
    public void z(u27 u27Var) {
        this.s = u27Var;
    }

    public x9k(hak hakVar, WindowInsets windowInsets) {
        super(hakVar, windowInsets);
        this.s = null;
    }
}
