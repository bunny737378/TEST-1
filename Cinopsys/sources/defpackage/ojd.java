package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class ojd implements ja3, kc3 {
    public static final AtomicReferenceFieldUpdater t = AtomicReferenceFieldUpdater.newUpdater(ojd.class, Object.class, "result");
    public final ja3 q;
    private volatile Object result;

    public ojd(ja3 ja3Var, Object obj) {
        this.q = ja3Var;
        this.result = obj;
    }

    public final Object b() throws Throwable {
        Object obj = this.result;
        jc3 jc3Var = jc3.t;
        if (obj == jc3Var) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
            jc3 jc3Var2 = jc3.q;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jc3Var, jc3Var2)) {
                if (atomicReferenceFieldUpdater.get(this) != jc3Var) {
                    obj = this.result;
                }
            }
            return jc3.q;
        }
        if (obj == jc3.u) {
            return jc3.q;
        }
        if (obj instanceof acd) {
            throw ((acd) obj).q;
        }
        return obj;
    }

    @Override // defpackage.kc3
    public final kc3 e() {
        ja3 ja3Var = this.q;
        if (ja3Var instanceof kc3) {
            return (kc3) ja3Var;
        }
        return null;
    }

    @Override // defpackage.ja3
    public final void f(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
        while (true) {
            Object obj2 = this.result;
            jc3 jc3Var = jc3.t;
            if (obj2 == jc3Var) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, jc3Var, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != jc3Var) {
                    }
                }
                return;
            }
            jc3 jc3Var2 = jc3.q;
            if (obj2 != jc3Var2) {
                ds.r("Already resumed");
                return;
            }
            jc3 jc3Var3 = jc3.u;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, jc3Var2, jc3Var3)) {
                    this.q.f(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == jc3Var2);
        }
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        return this.q.s();
    }

    public final String toString() {
        return "SafeContinuation for " + this.q;
    }
}
