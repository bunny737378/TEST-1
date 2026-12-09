package defpackage;

import com.cinopsys.movieshows.data.worker.DriveBackupWorker;

/* JADX INFO: loaded from: classes3.dex */
public final class fj4 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ DriveBackupWorker w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj4(DriveBackupWorker driveBackupWorker, ja3 ja3Var) {
        super(ja3Var);
        this.w = driveBackupWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        ef8 ef8Var = DriveBackupWorker.j;
        return this.w.g(this);
    }
}
