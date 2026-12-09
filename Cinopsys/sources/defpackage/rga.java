package defpackage;

import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes.dex */
public final class rga extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ NotificationCheckWorker w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rga(NotificationCheckWorker notificationCheckWorker, la3 la3Var) {
        super(la3Var);
        this.w = notificationCheckWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        ef8 ef8Var = NotificationCheckWorker.p;
        return this.w.l(this);
    }
}
