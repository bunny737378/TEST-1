package defpackage;

import androidx.lifecycle.DefaultLifecycleObserver;

/* JADX INFO: loaded from: classes.dex */
public final class lb0 implements DefaultLifecycleObserver {
    public final fs7 q;

    public lb0(fs7 fs7Var) {
        this.q = fs7Var;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(ns7 ns7Var) {
        this.q.b();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(ns7 ns7Var) {
        this.q.a();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(ns7 ns7Var) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(ns7 ns7Var) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(ns7 ns7Var) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(ns7 ns7Var) {
    }
}
