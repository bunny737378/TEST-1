package defpackage;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class z9k extends y9k {
    public u27 t;
    public u27 u;
    public u27 v;

    public z9k(hak hakVar, WindowInsets windowInsets) {
        super(hakVar, windowInsets);
        this.t = null;
        this.u = null;
        this.v = null;
    }

    @Override // defpackage.eak
    public u27 k() {
        u27 u27Var = this.u;
        if (u27Var != null) {
            return u27Var;
        }
        u27 u27VarC = u27.c(this.c.getMandatorySystemGestureInsets());
        this.u = u27VarC;
        return u27VarC;
    }

    @Override // defpackage.eak
    public u27 m() {
        u27 u27Var = this.t;
        if (u27Var != null) {
            return u27Var;
        }
        u27 u27VarC = u27.c(this.c.getSystemGestureInsets());
        this.t = u27VarC;
        return u27VarC;
    }

    @Override // defpackage.eak
    public u27 o() {
        u27 u27Var = this.v;
        if (u27Var != null) {
            return u27Var;
        }
        u27 u27VarC = u27.c(this.c.getTappableElementInsets());
        this.v = u27VarC;
        return u27VarC;
    }

    @Override // defpackage.w9k, defpackage.eak
    public hak r(int i, int i2, int i3, int i4) {
        return hak.c(this.c.inset(i, i2, i3, i4), null);
    }

    public z9k(hak hakVar, z9k z9kVar) {
        super(hakVar, z9kVar);
        this.t = null;
        this.u = null;
        this.v = null;
    }

    @Override // defpackage.x9k, defpackage.eak
    public void z(u27 u27Var) {
    }
}
