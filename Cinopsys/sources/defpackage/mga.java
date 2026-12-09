package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes.dex */
public final class mga extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ NotificationCheckWorker B;
    public int C;
    public sja v;
    public o37 w;
    public pp6 x;
    public Context y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mga(NotificationCheckWorker notificationCheckWorker, la3 la3Var) {
        super(la3Var);
        this.B = notificationCheckWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        ef8 ef8Var = NotificationCheckWorker.p;
        return this.B.g(this);
    }
}
