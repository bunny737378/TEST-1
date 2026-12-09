package defpackage;

import androidx.lifecycle.DefaultLifecycleObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class ts7 implements gad, DefaultLifecycleObserver {
    public final ss7 q;
    public final u97 t;

    public ts7(ss7 ss7Var, u97 u97Var) {
        this.q = ss7Var;
        this.t = u97Var;
    }

    @Override // defpackage.gad
    public final void b() {
        this.q.f(this);
    }

    @Override // defpackage.gad
    public final Object d(ja3 ja3Var) {
        return gk7.m(this.q, ja3Var);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(ns7 ns7Var) {
        this.t.l(null);
    }

    @Override // defpackage.gad
    public final void start() {
        this.q.a(this);
    }
}
