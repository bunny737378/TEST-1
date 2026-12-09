package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yg4 extends rr9 implements qh7 {
    public jr G;
    public ut5 H;
    public dsa I;
    public boolean J;

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI = sa9Var.I(j);
        boolean z = true;
        if (!ab9Var.u0() || !this.J) {
            k3b k3bVar = (k3b) this.H.p(new a57((((long) libVarI.q) << 32) | (((long) libVarI.t) & 4294967295L)), new g63(j));
            qw3 qw3Var = (qw3) k3bVar.q;
            Object obj = k3bVar.t;
            jr jrVar = this.G;
            qw3 qw3VarC = jrVar.c();
            f4b f4bVar = jrVar.l;
            if (!e77.i(qw3VarC, qw3Var)) {
                jrVar.m.setValue(qw3Var);
                r4a r4aVar = jrVar.f;
                v4a v4aVar = r4aVar.b;
                v4a v4aVar2 = r4aVar.b;
                boolean zF = v4aVar.f();
                if (zF) {
                    try {
                        ir irVar = jrVar.n;
                        float f = jrVar.c().f(obj);
                        if (!Float.isNaN(f)) {
                            irVar.a(f, 0.0f);
                            f4bVar.setValue(null);
                        }
                        jrVar.g.setValue(obj);
                        jrVar.h.setValue(obj);
                        v4aVar2.g(null);
                    } catch (Throwable th) {
                        v4aVar2.g(null);
                        throw th;
                    }
                }
                if (!zF) {
                    f4bVar.setValue(obj);
                }
            }
            this.J = true;
        }
        if (!ab9Var.u0() && !this.J) {
            z = false;
        }
        this.J = z;
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new f5(ab9Var, this, libVarI, (byte) 29));
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.J = false;
    }
}
