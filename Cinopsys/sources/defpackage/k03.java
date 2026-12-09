package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class k03 extends wu0 {
    public final hc3 c;
    public ut5 d;
    public rp1 e;
    public p4g f;
    public boolean g;

    public k03(hc3 hc3Var, kpb kpbVar) {
        super(kpbVar);
        this.c = hc3Var;
        byte b = 2;
        this.d = new sy(b, null, b);
    }

    @Override // defpackage.wu0
    public final void b() {
        rp1 rp1Var = this.e;
        if (rp1Var != null) {
            rp1Var.c(new CancellationException("onBack cancelled"), true);
        }
        p4g p4gVar = this.f;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.e = null;
        this.f = null;
        this.g = false;
    }

    @Override // defpackage.wu0
    public final void c() {
        if (this.e != null && !this.g) {
            b();
        }
        ja3 ja3Var = null;
        if (this.e == null) {
            this.g = false;
            this.e = rn3.d(-2, 4, hp1.q);
            this.f = i53.A(this.c, null, null, new a0(this, ja3Var, (byte) 26), 3);
        }
        rp1 rp1Var = this.e;
        if (rp1Var != null) {
            rp1Var.d(null);
        }
        this.g = false;
    }

    @Override // defpackage.wu0
    public final void d(tu0 tu0Var) {
        rp1 rp1Var = this.e;
        if (rp1Var != null) {
            rp1Var.j(tu0Var);
        }
    }

    @Override // defpackage.wu0
    public final void e() {
        b();
        if (super.a()) {
            this.g = true;
            this.e = rn3.d(-2, 4, hp1.q);
            this.f = i53.A(this.c, null, null, new a0(this, null, (byte) 26), 3);
        }
    }

    public final void f(boolean z) {
        p4g p4gVar;
        if (!z && super.a() && (p4gVar = this.f) != null && !p4gVar.c()) {
            b();
        }
        this.a.f(z);
        this.b.i(z);
    }
}
