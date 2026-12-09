package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class s8e extends r5e {
    public final /* synthetic */ AtomicReferenceArray y;

    public s8e(long j, s8e s8eVar, int i) {
        super(j, s8eVar, i);
        this.y = new AtomicReferenceArray(r8e.f);
    }

    @Override // defpackage.r5e
    public final int g() {
        return r8e.f;
    }

    @Override // defpackage.r5e
    public final void h(int i, yb3 yb3Var) {
        this.y.set(i, r8e.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.v + ", hashCode=" + hashCode() + ']';
    }
}
