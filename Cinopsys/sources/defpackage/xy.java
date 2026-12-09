package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class xy implements Choreographer.FrameCallback {
    public final /* synthetic */ fy1 q;
    public final /* synthetic */ gt5 t;

    public xy(fy1 fy1Var, yy yyVar, gt5 gt5Var) {
        this.q = fy1Var;
        this.t = gt5Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object acdVar;
        try {
            acdVar = this.t.j(Long.valueOf(j));
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        this.q.f(acdVar);
    }
}
