package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class rm6 implements l1g {
    public final qyc q;
    public int t;
    public int u;
    public int v;
    public int w;

    public rm6(qyc qycVar) {
        this.q = qycVar;
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws IOException {
        int i;
        int iL;
        dp1Var.getClass();
        do {
            int i2 = this.v;
            qyc qycVar = this.q;
            if (i2 == 0) {
                qycVar.B(this.w);
                this.w = 0;
                if ((this.t & 4) == 0) {
                    i = this.u;
                    int iO = mhk.o(qycVar);
                    this.v = iO;
                    int i3 = qycVar.readByte() & 255;
                    this.t = qycVar.readByte() & 255;
                    Logger logger = sm6.v;
                    if (logger.isLoggable(Level.FINE)) {
                        xt1 xt1Var = im6.a;
                        logger.fine(im6.b(true, this.u, iO, i3, this.t));
                    }
                    iL = qycVar.l() & Integer.MAX_VALUE;
                    this.u = iL;
                    if (i3 != 9) {
                        w46.k(bjb.j(i3, " != TYPE_CONTINUATION"));
                        return 0L;
                    }
                }
            } else {
                long jF = qycVar.F(dp1Var, Math.min(j, i2));
                if (jF != -1) {
                    this.v -= (int) jF;
                    return jF;
                }
            }
            return -1L;
        } while (iL == i);
        w46.k("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.q.q.d();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
