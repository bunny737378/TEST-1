package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class oi1 extends cq5 {
    public final /* synthetic */ byte t = 0;
    public Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi1(l1g l1gVar, eu1 eu1Var) {
        super(l1gVar);
        this.u = eu1Var;
    }

    @Override // defpackage.cq5, defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws Exception {
        switch (this.t) {
            case 0:
                try {
                    return super.F(dp1Var, j);
                } catch (Exception e) {
                    this.u = e;
                    throw e;
                }
            default:
                return super.F(dp1Var, j);
        }
    }

    @Override // defpackage.cq5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.t) {
            case 1:
                ((eu1) this.u).t.close();
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    public /* synthetic */ oi1(l1g l1gVar) {
        super(l1gVar);
    }
}
