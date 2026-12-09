package defpackage;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class p9k extends v9k {
    public final WindowInsets.Builder e;

    public p9k(hak hakVar) {
        super(hakVar);
        WindowInsets windowInsetsB = hakVar.b();
        this.e = windowInsetsB != null ? a56.e(windowInsetsB) : zi1.d();
    }

    @Override // defpackage.v9k
    public hak b() {
        a();
        hak hakVarC = hak.c(this.e.build(), null);
        u27[] u27VarArr = this.b;
        eak eakVar = hakVarC.a;
        eakVar.w(u27VarArr);
        eakVar.v(null);
        eakVar.B(this.c);
        eakVar.C(this.d);
        return hakVarC;
    }

    @Override // defpackage.v9k
    public void e(u27 u27Var) {
        this.e.setMandatorySystemGestureInsets(u27Var.d());
    }

    @Override // defpackage.v9k
    public void f(u27 u27Var) {
        this.e.setStableInsets(u27Var.d());
    }

    @Override // defpackage.v9k
    public void g(u27 u27Var) {
        this.e.setSystemGestureInsets(u27Var.d());
    }

    @Override // defpackage.v9k
    public void h(u27 u27Var) {
        this.e.setSystemWindowInsets(u27Var.d());
    }

    @Override // defpackage.v9k
    public void i(u27 u27Var) {
        this.e.setTappableElementInsets(u27Var.d());
    }

    public p9k() {
        this.e = zi1.d();
    }
}
