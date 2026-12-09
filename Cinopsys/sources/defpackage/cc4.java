package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class cc4 extends cq5 {
    public boolean t;
    public final /* synthetic */ kc4 u;
    public final /* synthetic */ dc4 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc4(l1g l1gVar, kc4 kc4Var, dc4 dc4Var) {
        super(l1gVar);
        this.u = kc4Var;
        this.v = dc4Var;
    }

    @Override // defpackage.cq5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.t) {
            return;
        }
        this.t = true;
        kc4 kc4Var = this.u;
        dc4 dc4Var = this.v;
        synchronized (kc4Var) {
            int i = dc4Var.h - 1;
            dc4Var.h = i;
            if (i == 0 && dc4Var.f) {
                kc4Var.z(dc4Var);
            }
        }
    }
}
