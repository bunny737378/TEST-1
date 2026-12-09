package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class sga extends la3 {
    public hga A;
    public Object B;
    public Object C;
    public sk4 D;
    public boolean E;
    public /* synthetic */ Object F;
    public final /* synthetic */ NotificationCheckWorker G;
    public int H;
    public sja v;
    public o37 w;
    public Context x;
    public o37 y;
    public Set z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sga(NotificationCheckWorker notificationCheckWorker, la3 la3Var) {
        super(la3Var);
        this.G = notificationCheckWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        ef8 ef8Var = NotificationCheckWorker.p;
        return this.G.m(null, null, false, null, this);
    }
}
