package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mc4 extends Exception {
    public final Throwable q;

    public mc4(Throwable th, ac3 ac3Var, yb3 yb3Var) {
        super("Coroutine dispatcher " + ac3Var + " threw an exception, context = " + yb3Var, th);
        this.q = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.q;
    }
}
