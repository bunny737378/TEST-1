package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oe3 implements Callable {
    public final /* synthetic */ qe3 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ String c;

    public /* synthetic */ oe3(qe3 qe3Var, long j, String str) {
        this.a = qe3Var;
        this.b = j;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        qe3 qe3Var = this.a;
        return ((eg3) qe3Var.o.u).a(new wh1(qe3Var, this.b, this.c));
    }
}
