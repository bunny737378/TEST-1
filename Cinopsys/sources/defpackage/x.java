package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends bj5 implements Runnable {
    public static final /* synthetic */ int D = 0;
    public h78 A;
    public Class B;
    public Object C;

    public x(h78 h78Var, Class cls, Object obj) {
        this.A = h78Var;
        this.B = cls;
        this.C = obj;
    }

    @Override // defpackage.i1
    public final void f() {
        h78 h78Var = this.A;
        if ((h78Var != null) & (this.q instanceof x0)) {
            h78Var.cancel(q());
        }
        this.A = null;
        this.B = null;
        this.C = null;
    }

    @Override // defpackage.i1
    public final String m() {
        String str;
        h78 h78Var = this.A;
        Class cls = this.B;
        Object obj = this.C;
        String strM = super.m();
        if (h78Var != null) {
            str = "inputFuture=[" + h78Var + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (strM != null) {
                return str.concat(strM);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }

    public Object r(Object obj, Throwable th) {
        zi0 zi0Var = (zi0) obj;
        h78 h78VarApply = zi0Var.apply(th);
        qgl.w(h78VarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zi0Var);
        return h78VarApply;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objO0;
        h78 h78Var = this.A;
        Class cls = this.B;
        Object obj = this.C;
        if ((((h78Var == null) | (cls == null)) || (obj == null)) || (this.q instanceof x0)) {
            return;
        }
        this.A = null;
        try {
            th = h78Var instanceof t1 ? ((t1) h78Var).d() : null;
            objO0 = th == null ? leg.o0(h78Var) : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + h78Var.getClass() + " threw " + e.getClass() + " without a cause");
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            n(objO0);
            return;
        }
        if (!cls.isInstance(th)) {
            p(h78Var);
            return;
        }
        try {
            Object objR = r(obj, th);
            this.B = null;
            this.C = null;
            s(objR);
        } catch (Throwable th2) {
            try {
                if (th2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                o(th2);
            } finally {
                this.B = null;
                this.C = null;
            }
        }
    }

    public void s(Object obj) {
        p((h78) obj);
    }
}
