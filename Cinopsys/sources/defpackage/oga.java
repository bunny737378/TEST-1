package defpackage;

import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class oga extends la3 {
    public String v;
    public /* synthetic */ Object w;
    public final /* synthetic */ NotificationCheckWorker x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oga(NotificationCheckWorker notificationCheckWorker, la3 la3Var) {
        super(la3Var);
        this.x = notificationCheckWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        ef8 ef8Var = NotificationCheckWorker.p;
        return this.x.h(null, this);
    }
}
