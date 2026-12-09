package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bo7 implements u2d {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yqd t;

    public /* synthetic */ bo7(yqd yqdVar, byte b) {
        this.q = b;
        this.t = yqdVar;
    }

    @Override // defpackage.u2d
    public final void F(ci7 ci7Var) {
        byte b = this.q;
        yqd yqdVar = this.t;
        switch (b) {
            case 0:
                ((do7) yqdVar).k = ci7Var;
                break;
            default:
                ((fp7) yqdVar).g = ci7Var;
                break;
        }
    }
}
