package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jl7 implements u2d {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yqd t;

    public /* synthetic */ jl7(yqd yqdVar, byte b) {
        this.q = b;
        this.t = yqdVar;
    }

    @Override // defpackage.u2d
    public final void F(ci7 ci7Var) {
        byte b = this.q;
        yqd yqdVar = this.t;
        switch (b) {
            case 0:
                ((ml7) yqdVar).i = ci7Var;
                break;
            default:
                ((u2b) yqdVar).z.setValue(ci7Var);
                break;
        }
    }
}
