package defpackage;

import androidx.work.impl.workers.ConstraintTrackingWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class x53 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ ConstraintTrackingWorker w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x53(ConstraintTrackingWorker constraintTrackingWorker, la3 la3Var) {
        super(la3Var);
        this.w = constraintTrackingWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.g(null, null, null, this);
    }
}
