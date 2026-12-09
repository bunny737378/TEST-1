package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class f5l extends rqh {
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;
    public final AtomicReferenceFieldUpdater f;
    public final AtomicReferenceFieldUpdater g;
    public final AtomicReferenceFieldUpdater h;

    public f5l(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.d = atomicReferenceFieldUpdater;
        this.e = atomicReferenceFieldUpdater2;
        this.f = atomicReferenceFieldUpdater3;
        this.g = atomicReferenceFieldUpdater4;
        this.h = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.rqh
    public final void O(p9l p9lVar, p9l p9lVar2) {
        this.e.lazySet(p9lVar, p9lVar2);
    }

    @Override // defpackage.rqh
    public final void Q(p9l p9lVar, Thread thread) {
        this.d.lazySet(p9lVar, thread);
    }

    @Override // defpackage.rqh
    public final boolean R(ibl iblVar, v1l v1lVar, v1l v1lVar2) {
        return nsh.A(this.g, iblVar, v1lVar, v1lVar2);
    }

    @Override // defpackage.rqh
    public final boolean S(ibl iblVar, Object obj, Object obj2) {
        return nsh.A(this.h, iblVar, obj, obj2);
    }

    @Override // defpackage.rqh
    public final boolean T(ibl iblVar, p9l p9lVar, p9l p9lVar2) {
        return nsh.A(this.f, iblVar, p9lVar, p9lVar2);
    }
}
