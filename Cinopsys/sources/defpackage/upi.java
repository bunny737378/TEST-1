package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class upi implements zj7, Serializable {
    public et5 q;
    public Object t;

    @Override // defpackage.zj7
    public final boolean a() {
        return this.t != ya6.M;
    }

    @Override // defpackage.zj7
    public final Object getValue() {
        Object obj = this.t;
        if (obj != ya6.M) {
            return obj;
        }
        et5 et5Var = this.q;
        et5Var.getClass();
        Object objB = et5Var.b();
        this.t = objB;
        this.q = null;
        return objB;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
