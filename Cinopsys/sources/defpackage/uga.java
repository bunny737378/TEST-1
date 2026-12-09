package defpackage;

import android.graphics.Bitmap;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class uga extends la3 {
    public String A;
    public String B;
    public Bitmap C;
    public /* synthetic */ Object D;
    public final /* synthetic */ NotificationCheckWorker E;
    public int F;
    public n0a v;
    public String w;
    public o37 x;
    public String y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uga(NotificationCheckWorker notificationCheckWorker, la3 la3Var) {
        super(la3Var);
        this.E = notificationCheckWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        ef8 ef8Var = NotificationCheckWorker.p;
        return this.E.o(null, null, null, this);
    }
}
