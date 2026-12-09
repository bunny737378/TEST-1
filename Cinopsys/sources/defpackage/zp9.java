package defpackage;

import com.cinopsys.movieshows.data.worker.MirrorWorker;

/* JADX INFO: loaded from: classes3.dex */
public final class zp9 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ MirrorWorker w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp9(MirrorWorker mirrorWorker, la3 la3Var) {
        super(la3Var);
        this.w = mirrorWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        ef8 ef8Var = MirrorWorker.i;
        return this.w.h(null, this);
    }
}
