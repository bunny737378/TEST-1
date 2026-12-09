package defpackage;

import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class pga extends la3 {
    public int A;
    public o37 v;
    public sja w;
    public Set x;
    public /* synthetic */ Object y;
    public final /* synthetic */ NotificationCheckWorker z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(NotificationCheckWorker notificationCheckWorker, la3 la3Var) {
        super(la3Var);
        this.z = notificationCheckWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        ef8 ef8Var = NotificationCheckWorker.p;
        return this.z.i(null, this);
    }
}
