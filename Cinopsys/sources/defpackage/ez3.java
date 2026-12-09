package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class ez3 implements b1g {
    public final dz3 a;
    public b1g b;

    public ez3(dz3 dz3Var) {
        this.a = dz3Var;
    }

    @Override // defpackage.b1g
    public final boolean a() {
        return true;
    }

    @Override // defpackage.b1g
    public final boolean b(SSLSocket sSLSocket) {
        return this.a.b(sSLSocket);
    }

    @Override // defpackage.b1g
    public final String c(SSLSocket sSLSocket) {
        b1g b1gVarE = e(sSLSocket);
        if (b1gVarE != null) {
            return b1gVarE.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.b1g
    public final void d(SSLSocket sSLSocket, String str, List list, xt1 xt1Var) {
        b1g b1gVarE = e(sSLSocket);
        if (b1gVarE != null) {
            b1gVarE.d(sSLSocket, str, list, xt1Var);
        }
    }

    public final synchronized b1g e(SSLSocket sSLSocket) {
        if (this.b == null && this.a.b(sSLSocket)) {
            this.b = this.a.i(sSLSocket);
        }
        return this.b;
    }
}
