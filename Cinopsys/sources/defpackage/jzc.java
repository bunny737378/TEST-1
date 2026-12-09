package defpackage;

import java.io.EOFException;

/* JADX INFO: loaded from: classes3.dex */
public final class jzc implements m1g {
    public final uab q;
    public boolean t;
    public final ep1 u = new ep1();

    public jzc(uab uabVar) {
        this.q = uabVar;
    }

    @Override // defpackage.m1g
    public final void a0(long j) throws EOFException {
        if (!request(j)) {
            throw new EOFException(bjb.k(j, "Source doesn't contain required number of bytes (", ")."));
        }
    }

    @Override // defpackage.m1g
    public final ep1 b() {
        return this.u;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.t) {
            return;
        }
        this.t = true;
        this.q.w = true;
        ep1 ep1Var = this.u;
        ep1Var.p(ep1Var.u);
    }

    @Override // defpackage.m1g
    public final byte readByte() throws EOFException {
        a0(1L);
        return this.u.readByte();
    }

    @Override // defpackage.m1g
    public final boolean request(long j) {
        ep1 ep1Var;
        if (this.t) {
            ds.r("Source is closed.");
            return false;
        }
        if (j < 0) {
            ds.g(tb2.m("byteCount: ", j));
            return false;
        }
        do {
            ep1Var = this.u;
            if (ep1Var.u >= j) {
                return true;
            }
        } while (this.q.u(ep1Var, 8192L) != -1);
        return false;
    }

    @Override // defpackage.m1g
    public final boolean t() {
        if (this.t) {
            ds.r("Source is closed.");
            return false;
        }
        ep1 ep1Var = this.u;
        return ep1Var.t() && this.q.u(ep1Var, 8192L) == -1;
    }

    public final String toString() {
        return "buffered(" + this.q + ')';
    }

    @Override // defpackage.xxc
    public final long u(ep1 ep1Var, long j) {
        ep1Var.getClass();
        if (this.t) {
            ds.r("Source is closed.");
            return 0L;
        }
        if (j < 0) {
            ds.g(tb2.m("byteCount: ", j));
            return 0L;
        }
        ep1 ep1Var2 = this.u;
        if (ep1Var2.u == 0 && this.q.u(ep1Var2, 8192L) == -1) {
            return -1L;
        }
        return ep1Var2.u(ep1Var, Math.min(j, ep1Var2.u));
    }
}
