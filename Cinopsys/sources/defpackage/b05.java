package defpackage;

import android.content.Context;
import java.io.IOException;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public final class b05 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public b05(Context context, String str, xv2 xv2Var, boolean z, boolean z2) {
        xv2Var.getClass();
        this.c = context;
        this.d = str;
        this.e = xv2Var;
        this.a = z;
        this.b = z2;
    }

    public static IOException a(b05 b05Var, boolean z, IOException iOException, int i) {
        boolean z2 = (i & 4) == 0;
        boolean z3 = (i & 8) == 0;
        if (iOException != null) {
            b05Var.f(iOException);
        }
        if (z3) {
            dz4 dz4Var = ((uyc) b05Var.c).w;
            if (iOException != null) {
                dz4Var.getClass();
            } else {
                dz4Var.getClass();
            }
        }
        if (z2) {
            dz4 dz4Var2 = ((uyc) b05Var.c).w;
            if (iOException != null) {
                dz4Var2.getClass();
            } else {
                dz4Var2.getClass();
            }
        }
        return ((uyc) b05Var.c).g(b05Var, z3 && !z, z2 && !z, z2 && z, z3 && z, iOException);
    }

    public final zz4 b(bad badVar, boolean z) {
        badVar.getClass();
        this.a = z;
        ead eadVar = badVar.d;
        eadVar.getClass();
        long jA = eadVar.a();
        ((uyc) this.c).w.getClass();
        return new zz4(this, ((d05) this.e).d(badVar, jA), jA, false);
    }

    public final vyc c() {
        c05 c05VarJ = ((d05) this.e).j();
        vyc vycVar = c05VarJ instanceof vyc ? (vyc) c05VarJ : null;
        if (vycVar != null) {
            return vycVar;
        }
        ds.r("no connection for CONNECT tunnels");
        return null;
    }

    public final gzc d(obd obdVar) throws IOException {
        b05 b05Var;
        try {
            String strB = obdVar.x.b("Content-Type");
            if (strB == null) {
                strB = null;
            }
            long jF = ((d05) this.e).f(obdVar);
            b05Var = this;
            try {
                return new gzc(strB, jF, new qyc(new a05(b05Var, ((d05) this.e).a(obdVar), jF, false)));
            } catch (IOException e) {
                e = e;
                IOException iOException = e;
                ((uyc) b05Var.c).w.getClass();
                b05Var.f(iOException);
                throw iOException;
            }
        } catch (IOException e2) {
            e = e2;
            b05Var = this;
        }
    }

    public final nbd e(boolean z) throws IOException {
        try {
            nbd nbdVarE = ((d05) this.e).e(z);
            if (nbdVarE != null) {
                nbdVarE.n = this;
            }
            return nbdVarE;
        } catch (IOException e) {
            ((uyc) this.c).w.getClass();
            f(e);
            throw e;
        }
    }

    public final void f(IOException iOException) {
        this.b = true;
        ((d05) this.e).j().f((uyc) this.c, iOException);
    }

    public final w1 g() throws SocketException {
        uyc uycVar = (uyc) this.c;
        if (uycVar.C) {
            ds.r("Check failed.");
            return null;
        }
        uycVar.C = true;
        uycVar.x.i();
        synchronized (uycVar) {
            if (uycVar.K == null) {
                throw new IllegalStateException("Check failed.");
            }
            if (uycVar.G || uycVar.H) {
                throw new IllegalStateException("Check failed.");
            }
            if (uycVar.E) {
                throw new IllegalStateException("Check failed.");
            }
            if (!uycVar.F) {
                throw new IllegalStateException("Check failed.");
            }
            uycVar.F = false;
            uycVar.G = true;
            uycVar.H = true;
        }
        c05 c05VarJ = ((d05) this.e).j();
        c05VarJ.getClass();
        vyc vycVar = (vyc) c05VarJ;
        vycVar.e.setSoTimeout(0);
        vycVar.e();
        return new w1(this);
    }

    public b05(uyc uycVar, e05 e05Var, d05 d05Var) {
        e05Var.getClass();
        this.c = uycVar;
        this.d = e05Var;
        this.e = d05Var;
    }
}
