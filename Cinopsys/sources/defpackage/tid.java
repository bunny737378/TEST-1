package defpackage;

import android.os.Trace;

/* JADX INFO: loaded from: classes3.dex */
public final class tid implements gt5 {
    public final /* synthetic */ uid q;
    public final /* synthetic */ j56 t;
    public final /* synthetic */ p86 u;
    public final /* synthetic */ p06 v;

    public tid(uid uidVar, j56 j56Var, p86 p86Var, p06 p06Var) {
        this.q = uidVar;
        this.t = j56Var;
        this.u = p86Var;
        this.v = p06Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        ph4 ph4Var = (ph4) obj;
        ph4Var.getClass();
        Trace.beginSection("HazeGlass.compose");
        try {
            this.q.q(ph4Var, this.t, this.u, this.v, 1.0f);
            return woi.a;
        } finally {
            Trace.endSection();
        }
    }
}
