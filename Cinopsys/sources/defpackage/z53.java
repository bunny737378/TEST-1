package defpackage;

import androidx.work.impl.workers.ConstraintTrackingWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class z53 extends la3 {
    public o78 v;
    public /* synthetic */ Object w;
    public final /* synthetic */ ConstraintTrackingWorker x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z53(ConstraintTrackingWorker constraintTrackingWorker, la3 la3Var) {
        super(la3Var);
        this.x = constraintTrackingWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.h(this);
    }
}
