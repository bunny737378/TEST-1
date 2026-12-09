package defpackage;

import com.cinopsys.movieshows.data.worker.LocalBackupWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class ba8 extends la3 {
    public boolean v;
    public /* synthetic */ Object w;
    public final /* synthetic */ LocalBackupWorker x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba8(LocalBackupWorker localBackupWorker, la3 la3Var) {
        super(la3Var);
        this.x = localBackupWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.c(this);
    }
}
