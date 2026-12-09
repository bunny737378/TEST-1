package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class g3 extends zsk {
    public final AtomicReferenceFieldUpdater j;
    public final AtomicReferenceFieldUpdater k;
    public final AtomicReferenceFieldUpdater l;
    public final AtomicReferenceFieldUpdater m;
    public final AtomicReferenceFieldUpdater n;

    public g3(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.j = atomicReferenceFieldUpdater;
        this.k = atomicReferenceFieldUpdater2;
        this.l = atomicReferenceFieldUpdater3;
        this.m = atomicReferenceFieldUpdater4;
        this.n = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.zsk
    public final void P(i3 i3Var, i3 i3Var2) {
        this.k.lazySet(i3Var, i3Var2);
    }

    @Override // defpackage.zsk
    public final void Q(i3 i3Var, Thread thread) {
        this.j.lazySet(i3Var, thread);
    }

    @Override // defpackage.zsk
    public final boolean m(j3 j3Var, f3 f3Var, f3 f3Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.m;
            if (atomicReferenceFieldUpdater.compareAndSet(j3Var, f3Var, f3Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(j3Var) == f3Var);
        return false;
    }

    @Override // defpackage.zsk
    public final boolean n(j3 j3Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.n;
            if (atomicReferenceFieldUpdater.compareAndSet(j3Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(j3Var) == obj);
        return false;
    }

    @Override // defpackage.zsk
    public final boolean o(j3 j3Var, i3 i3Var, i3 i3Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.l;
            if (atomicReferenceFieldUpdater.compareAndSet(j3Var, i3Var, i3Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(j3Var) == i3Var);
        return false;
    }
}
