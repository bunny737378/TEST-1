package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class yjd implements zj7, Serializable {
    public static final AtomicReferenceFieldUpdater u = AtomicReferenceFieldUpdater.newUpdater(yjd.class, Object.class, "t");
    public volatile et5 q;
    public volatile Object t;

    @Override // defpackage.zj7
    public final boolean a() {
        return this.t != ya6.M;
    }

    @Override // defpackage.zj7
    public final Object getValue() {
        Object obj = this.t;
        ya6 ya6Var = ya6.M;
        if (obj != ya6Var) {
            return obj;
        }
        et5 et5Var = this.q;
        if (et5Var != null) {
            Object objB = et5Var.b();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, ya6Var, objB)) {
                if (atomicReferenceFieldUpdater.get(this) != ya6Var) {
                }
            }
            this.q = null;
            return objB;
        }
        return this.t;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
