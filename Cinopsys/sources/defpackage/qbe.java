package defpackage;

import androidx.glance.session.SessionWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class qbe extends la3 {
    public int v;
    public Object w;
    public /* synthetic */ Object x;
    public final /* synthetic */ SessionWorker y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qbe(SessionWorker sessionWorker, la3 la3Var) {
        super(la3Var);
        this.y = sessionWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.c(this);
    }
}
