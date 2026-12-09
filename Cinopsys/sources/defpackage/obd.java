package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class obd implements Closeable {
    public final obd A;
    public final obd B;
    public final obd C;
    public final long D;
    public final long E;
    public final b05 F;
    public final ssh G;
    public iu1 H;
    public final boolean I;
    public final bad q;
    public final dgc t;
    public final String u;
    public final int v;
    public final i76 w;
    public final pa6 x;
    public final sbd y;
    public final w1 z;

    public obd(bad badVar, dgc dgcVar, String str, int i, i76 i76Var, pa6 pa6Var, sbd sbdVar, w1 w1Var, obd obdVar, obd obdVar2, obd obdVar3, long j, long j2, b05 b05Var, ssh sshVar) {
        badVar.getClass();
        dgcVar.getClass();
        str.getClass();
        sbdVar.getClass();
        sshVar.getClass();
        this.q = badVar;
        this.t = dgcVar;
        this.u = str;
        this.v = i;
        this.w = i76Var;
        this.x = pa6Var;
        this.y = sbdVar;
        this.z = w1Var;
        this.A = obdVar;
        this.B = obdVar2;
        this.C = obdVar3;
        this.D = j;
        this.E = j2;
        this.F = b05Var;
        this.G = sshVar;
        boolean z = false;
        if (200 <= i && i < 300) {
            z = true;
        }
        this.I = z;
    }

    public final iu1 c() {
        iu1 iu1Var = this.H;
        if (iu1Var != null) {
            return iu1Var;
        }
        int i = iu1.n;
        iu1 iu1VarK0 = leg.K0(this.x);
        this.H = iu1VarK0;
        return iu1VarK0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.y.close();
    }

    public final nbd g() {
        nbd nbdVar = new nbd();
        nbdVar.c = -1;
        nbdVar.g = sbd.q;
        nbdVar.o = ssh.h;
        nbdVar.a = this.q;
        nbdVar.b = this.t;
        nbdVar.c = this.v;
        nbdVar.d = this.u;
        nbdVar.e = this.w;
        nbdVar.f = i53.m(this.x);
        nbdVar.g = this.y;
        nbdVar.h = this.z;
        nbdVar.i = this.A;
        nbdVar.j = this.B;
        nbdVar.k = this.C;
        nbdVar.l = this.D;
        nbdVar.m = this.E;
        nbdVar.n = this.F;
        nbdVar.o = this.G;
        return nbdVar;
    }

    public final String toString() {
        return "Response{protocol=" + this.t + ", code=" + this.v + ", message=" + this.u + ", url=" + this.q.a + '}';
    }
}
