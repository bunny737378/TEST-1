package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class cvg implements zj7, Serializable {
    public et5 q;
    public volatile Object t = ya6.M;
    public final Object u = this;

    public cvg(et5 et5Var) {
        this.q = et5Var;
    }

    @Override // defpackage.zj7
    public final boolean a() {
        return this.t != ya6.M;
    }

    @Override // defpackage.zj7
    public final Object getValue() {
        Object objB;
        Object obj = this.t;
        ya6 ya6Var = ya6.M;
        if (obj != ya6Var) {
            return obj;
        }
        synchronized (this.u) {
            objB = this.t;
            if (objB == ya6Var) {
                et5 et5Var = this.q;
                et5Var.getClass();
                objB = et5Var.b();
                this.t = objB;
                this.q = null;
            }
        }
        return objB;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
