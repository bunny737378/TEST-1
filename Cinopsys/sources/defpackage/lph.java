package defpackage;

import com.cinopsys.movieshows.data.worker.TokenRefreshWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class lph extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ TokenRefreshWorker w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lph(TokenRefreshWorker tokenRefreshWorker, la3 la3Var) {
        super(la3Var);
        this.w = tokenRefreshWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.c(this);
    }
}
