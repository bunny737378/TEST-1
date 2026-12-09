package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class coh implements Runnable {
    public final /* synthetic */ byte q;
    public final h78 t;
    public final fy1 u;

    public /* synthetic */ coh(h78 h78Var, fy1 fy1Var, byte b) {
        this.q = b;
        this.t = h78Var;
        this.u = fy1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        h78 h78Var = this.t;
        fy1 fy1Var = this.u;
        switch (b) {
            case 0:
                if (h78Var.isCancelled()) {
                    fy1Var.a(null);
                    return;
                }
                boolean z = false;
                while (true) {
                    try {
                        try {
                            Object obj = h78Var.get();
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            fy1Var.f(obj);
                            return;
                        } catch (InterruptedException unused) {
                            z = true;
                        } catch (Throwable th) {
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    } catch (ExecutionException e) {
                        Throwable cause = e.getCause();
                        cause.getClass();
                        fy1Var.f(new acd(cause));
                        return;
                    }
                }
                break;
            default:
                if (h78Var.isCancelled()) {
                    fy1Var.a(null);
                    return;
                }
                try {
                    fy1Var.f(j3.h(h78Var));
                    return;
                } catch (ExecutionException e2) {
                    Throwable cause2 = e2.getCause();
                    if (cause2 != null) {
                        fy1Var.f(new acd(cause2));
                        return;
                    } else {
                        jf7 jf7Var = new jf7();
                        e77.U(jf7Var, e77.class.getName());
                        throw jf7Var;
                    }
                }
        }
    }
}
