package defpackage;

import com.cinopsys.movieshows.data.worker.CleanupWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class lh2 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ CleanupWorker w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh2(CleanupWorker cleanupWorker, la3 la3Var) {
        super(la3Var);
        this.w = cleanupWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.c(this);
    }
}
