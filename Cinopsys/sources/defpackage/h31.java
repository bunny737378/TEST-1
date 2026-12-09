package defpackage;

import com.cinopsys.movieshows.data.worker.BackgroundSyncWorker;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class h31 extends la3 {
    public final /* synthetic */ BackgroundSyncWorker A;
    public int B;
    public wv0 v;
    public ArrayList w;
    public Iterator x;
    public Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h31(BackgroundSyncWorker backgroundSyncWorker, la3 la3Var) {
        super(la3Var);
        this.A = backgroundSyncWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.c(this);
    }
}
