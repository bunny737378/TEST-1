package defpackage;

import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class qga extends la3 {
    public s2d v;
    public kga w;
    public /* synthetic */ Object x;
    public final /* synthetic */ NotificationCheckWorker y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qga(NotificationCheckWorker notificationCheckWorker, la3 la3Var) {
        super(la3Var);
        this.y = notificationCheckWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        ef8 ef8Var = NotificationCheckWorker.p;
        return this.y.j(null, null, this);
    }
}
