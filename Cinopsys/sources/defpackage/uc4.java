package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class uc4 implements Executor {
    public final ac3 q;

    public uc4(ac3 ac3Var) {
        this.q = ac3Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) throws mc4 {
        ac3 ac3Var = this.q;
        ip4 ip4Var = ip4.q;
        if (oc4.c(ac3Var, ip4Var)) {
            oc4.b(ac3Var, ip4Var, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.q.toString();
    }
}
