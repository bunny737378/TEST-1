package defpackage;

import com.cinopsys.movieshows.data.worker.BackgroundSyncWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class i31 extends la3 {
    public int A;
    public xe8 v;
    public wv0 w;
    public wv0 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ BackgroundSyncWorker z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i31(BackgroundSyncWorker backgroundSyncWorker, la3 la3Var) {
        super(la3Var);
        this.z = backgroundSyncWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        xe8 xe8Var = BackgroundSyncWorker.i;
        return this.z.g(null, this);
    }
}
