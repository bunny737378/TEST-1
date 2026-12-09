package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.data.worker.BackgroundSyncWorker;
import com.cinopsys.movieshows.data.worker.SyncWorker;

/* JADX INFO: loaded from: classes.dex */
public final class nck {
    public final Context a;

    public nck(Context context) {
        context.getClass();
        this.a = context;
    }

    public static void b(nck nckVar, int i) {
        boolean z = (i & 1) == 0;
        boolean z2 = (i & 2) == 0;
        boolean z3 = (i & 4) == 0;
        boolean z4 = (i & 8) == 0;
        boolean z5 = (i & 16) == 0;
        nckVar.getClass();
        ef8 ef8Var = SyncWorker.i;
        uug.f(nckVar.a, z, z2, z3, z4, z5);
    }

    public final void a(wv0 wv0Var) {
        wv0Var.getClass();
        xe8 xe8Var = BackgroundSyncWorker.i;
        xe8.x(this.a, wv0Var);
    }
}
