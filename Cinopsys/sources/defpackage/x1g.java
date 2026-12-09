package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class x1g implements AutoCloseable {
    public final wp1 q;

    public /* synthetic */ x1g(wp1 wp1Var) {
        this.q = wp1Var;
    }

    public final void c(dp1 dp1Var) {
        this.q.D(dp1Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.q.close();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x1g) {
            return this.q.equals(((x1g) obj).q);
        }
        return false;
    }

    public final void g(mb5 mb5Var, p6b p6bVar) throws Throwable {
        wp1 wp1Var = this.q;
        pyc pycVarL = bn1.l(mb5Var.B(p6bVar, false));
        try {
            s06.l(wp1Var.D(pycVarL));
            try {
                pycVarL.close();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                pycVarL.close();
            } catch (Throwable th3) {
                gq4.G(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "SourceResponseBody(source=" + this.q + ")";
    }
}
