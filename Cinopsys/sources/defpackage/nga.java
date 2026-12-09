package defpackage;

import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes.dex */
public final class nga extends la3 {
    public v4a v;
    public Object w;
    public /* synthetic */ Object x;
    public final /* synthetic */ NotificationCheckWorker y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nga(NotificationCheckWorker notificationCheckWorker, la3 la3Var) {
        super(la3Var);
        this.y = notificationCheckWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.c(this);
    }
}
