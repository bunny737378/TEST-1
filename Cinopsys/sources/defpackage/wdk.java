package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public abstract class wdk {
    public static final String a = df8.g("WorkerWrapper");

    public static final Object a(h78 h78Var, o78 o78Var, ojg ojgVar) {
        Object obj;
        try {
            byte b = 0;
            if (!h78Var.isDone()) {
                fy1 fy1Var = new fy1(1, ayc.J(ojgVar));
                fy1Var.w();
                h78Var.a(new coh(h78Var, fy1Var, b), w74.q);
                fy1Var.y(new wy((Object) o78Var, (Object) h78Var, (byte) 3));
                return fy1Var.t();
            }
            while (true) {
                try {
                    obj = h78Var.get();
                    break;
                } catch (InterruptedException unused) {
                    b = 1;
                } catch (Throwable th) {
                    if (b != 0) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (b != 0) {
                Thread.currentThread().interrupt();
            }
            return obj;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            cause.getClass();
            throw cause;
        }
    }
}
