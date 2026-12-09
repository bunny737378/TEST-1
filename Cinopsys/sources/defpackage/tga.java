package defpackage;

import android.graphics.Bitmap;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class tga extends la3 {
    public String A;
    public Bitmap B;
    public /* synthetic */ Object C;
    public final /* synthetic */ NotificationCheckWorker D;
    public int E;
    public jv1 v;
    public String w;
    public o37 x;
    public String y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tga(NotificationCheckWorker notificationCheckWorker, la3 la3Var) {
        super(la3Var);
        this.D = notificationCheckWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        ef8 ef8Var = NotificationCheckWorker.p;
        return this.D.n(null, null, null, null, this);
    }
}
