package defpackage;

import com.cinopsys.movieshows.data.worker.SyncWorker;

/* JADX INFO: loaded from: classes.dex */
public final class zug extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ SyncWorker w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zug(SyncWorker syncWorker, la3 la3Var) {
        super(la3Var);
        this.w = syncWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        ef8 ef8Var = SyncWorker.i;
        return this.w.h(this);
    }
}
