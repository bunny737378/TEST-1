package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class tbe extends r0 implements bc3 {
    public final /* synthetic */ rbh t;
    public final /* synthetic */ rc0 u;
    public final /* synthetic */ Context v;

    /* JADX WARN: Illegal instructions before constructor call */
    public tbe(rbh rbhVar, rc0 rc0Var, Context context) {
        ya6 ya6Var = ya6.w;
        this.t = rbhVar;
        this.u = rc0Var;
        this.v = context;
        super(ya6Var);
    }

    @Override // defpackage.bc3
    public final void w(yb3 yb3Var, Throwable th) {
        rc0 rc0Var = this.u;
        Context context = this.v;
        rbh rbhVar = this.t;
        i53.A(rbhVar, null, null, new y7a(rc0Var, context, th, rbhVar, (ja3) null, (byte) 12), 3);
    }
}
