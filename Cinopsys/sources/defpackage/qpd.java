package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qpd implements rk1 {
    public final sk1 a;
    public final x85 b = new x85();
    public final x85 c = new x85();

    public qpd(sk1 sk1Var) {
        this.a = sk1Var;
    }

    @Override // defpackage.rk1
    public final void b() {
        this.b.c();
        this.c.c();
    }

    @Override // defpackage.rk1
    public final void c() {
        this.b.c();
        this.c.c();
    }

    @Override // defpackage.rk1
    public final boolean e() {
        return true;
    }

    @Override // defpackage.rk1
    public final void f(p86 p86Var, p86 p86Var2) {
        sk1 sk1Var = this.a;
        vad vadVar = sk1Var.l;
        vadVar.getClass();
        b86 wbhVar = (b86) ql2.M0(vadVar.e);
        if (wbhVar != null) {
            float f = sk1Var.l.b;
            if (Float.isNaN(f)) {
                f = 0.0f;
            }
            if (wbhVar instanceof wbh) {
                if (Float.isNaN(f)) {
                    mp7 mp7Var = w76.a;
                    f = 20.0f;
                }
                long j = ((wbh) wbhVar).a;
                float fD = wl2.d(j) * ((f / 72.0f) + 1.0f);
                if (fD > 1.0f) {
                    fD = 1.0f;
                }
                long jC = wl2.c(fD, j);
                if (jC == 16) {
                    ds.i("color must be specified");
                    return;
                }
                wbhVar = new wbh(jC);
            }
        } else {
            wbhVar = null;
        }
        x85 x85Var = this.c;
        x85 x85Var2 = this.b;
        if (wbhVar == null) {
            x85Var2.c();
            x85Var.c();
            return;
        }
        float f2 = sk1Var.l.f;
        if (f2 >= 1.0f) {
            x85Var2.c();
            dbg.O(p86Var, wbhVar, p86Var2, 0L, 0L, sk1Var.l.g, sk1Var.q(), x85Var, 12);
        } else {
            j56 j56VarA = x85Var2.a(rn3.Q(p86Var2.t), 0L);
            j56VarA.g(f2);
            p86Var.A(d26.O(p86Var.i()), new zf1(wbhVar, p86Var2, this, (byte) 3), j56VarA);
            qt.t(p86Var, j56VarA);
        }
    }

    @Override // defpackage.rk1
    public final void h(w86 w86Var, gji gjiVar) {
        w86Var.getClass();
        if (gjiVar.q >= 40) {
            this.b.c();
            this.c.c();
        }
    }

    @Override // defpackage.rk1
    public final void d() {
    }
}
