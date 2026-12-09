package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v3 extends bj5 implements Runnable {
    public h78 A;
    public Object B;

    public v3(h78 h78Var, Object obj) {
        h78Var.getClass();
        this.A = h78Var;
        this.B = obj;
    }

    public static u3 r(h78 h78Var, cu5 cu5Var, Executor executor) {
        u3 u3Var = new u3(h78Var, cu5Var);
        h78Var.a(u3Var, bv3.I(executor, u3Var));
        return u3Var;
    }

    public static t3 s(h78 h78Var, zi0 zi0Var, Executor executor) {
        t3 t3Var = new t3(h78Var, zi0Var);
        h78Var.a(t3Var, bv3.I(executor, t3Var));
        return t3Var;
    }

    @Override // defpackage.i1
    public final void f() {
        h78 h78Var = this.A;
        if ((h78Var != null) & (this.q instanceof x0)) {
            h78Var.cancel(q());
        }
        this.A = null;
        this.B = null;
    }

    @Override // defpackage.i1
    public final String m() {
        String str;
        h78 h78Var = this.A;
        Object obj = this.B;
        String strM = super.m();
        if (h78Var != null) {
            str = "inputFuture=[" + h78Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (strM != null) {
                return str.concat(strM);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        h78 h78Var = this.A;
        Object obj = this.B;
        if (((this.q instanceof x0) | (h78Var == null)) || (obj == null)) {
            return;
        }
        this.A = null;
        if (h78Var.isCancelled()) {
            p(h78Var);
            return;
        }
        try {
            try {
                Object objT = t(obj, leg.o0(h78Var));
                this.B = null;
                u(objT);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    o(th);
                } finally {
                    this.B = null;
                }
            }
        } catch (Error e) {
            o(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            o(e2.getCause());
        } catch (Exception e3) {
            o(e3);
        }
    }

    public Object t(Object obj, Object obj2) {
        zi0 zi0Var = (zi0) obj;
        h78 h78VarApply = zi0Var.apply(obj2);
        qgl.w(h78VarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zi0Var);
        return h78VarApply;
    }

    public void u(Object obj) {
        p((h78) obj);
    }
}
