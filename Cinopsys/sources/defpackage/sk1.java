package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sk1 implements e96, g96, f96, h96 {
    public final gt5 a;
    public final et5 b;
    public boolean c;
    public w86 d;
    public boolean e;
    public boolean f;
    public final ch8 g;
    public int h;
    public final lk1 i;
    public xo1 j;
    public boolean k;
    public vad l;
    public rk1 m;
    public y76 n;
    public p96 o;

    public sk1() {
        ta1 ta1Var = new ta1((byte) 10);
        qk1 qk1Var = qk1.z;
        this.a = ta1Var;
        this.b = qk1Var;
        this.e = true;
        this.g = new ch8(50);
        this.i = new lk1();
        x76 x76Var = x76.a;
        this.l = a86.c(x76Var, x76Var);
        this.m = new qpd(this);
        this.n = x76Var;
        p96.a.getClass();
        this.o = n96.b;
    }

    @Override // defpackage.e96
    public final void a() {
        b();
    }

    @Override // defpackage.g96
    public final void b() {
        if (this.c) {
            this.c = false;
            this.m.b();
            zt.c(this);
            this.d = null;
        }
    }

    @Override // defpackage.h96
    public final void c() {
        this.m.c();
    }

    @Override // defpackage.h96
    public final void d() {
        this.m.d();
    }

    @Override // defpackage.f96
    public final boolean e() {
        return rpe.W(this.l.d);
    }

    @Override // defpackage.f96
    public final void f(p86 p86Var, Object obj) {
        ((hk1) obj).getClass();
        s(p86Var, p86Var);
    }

    @Override // defpackage.f96
    public final boolean g() {
        return this.m.e();
    }

    @Override // defpackage.f96
    public final void h(p86 p86Var, Object obj) {
    }

    @Override // defpackage.h96
    public final boolean i() {
        return this.m.i();
    }

    @Override // defpackage.f96
    public final boolean j(Object obj) {
        ((hk1) obj).getClass();
        if (this.l.f != 0.0f) {
            return true;
        }
        this.k = false;
        return false;
    }

    @Override // defpackage.f96
    public final boolean k() {
        return this.l.i != null;
    }

    @Override // defpackage.g96
    public final void l(w86 w86Var) {
        w86Var.getClass();
        if (this.c) {
            return;
        }
        this.c = true;
        this.d = w86Var;
        this.m.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    @Override // defpackage.g96
    public final void m(w86 w86Var, Object obj, u96 u96Var) {
        hk1 hk1Var = (hk1) obj;
        w86Var.getClass();
        hk1Var.getClass();
        u96Var.getClass();
        this.n = hk1Var.a;
        p96 p96Var = (p96) w86Var.a(q96.a);
        if (!e77.i(this.o, p96Var)) {
            if (!e77.i(this.o, p96Var)) {
                this.o = p96Var;
            }
            w86Var.b();
        }
        y76 y76Var = (y76) w86Var.a(a86.a);
        vad vadVar = this.l;
        vad vadVarC = a86.c(y76Var, this.n);
        if (!e77.i(vadVar, vadVarC)) {
            this.l = vadVarC;
            this.k = true;
            if (!e77.i(vadVar.h, vadVarC.h)) {
                this.j = null;
            }
            if (cf4.c(vadVar.b, vadVarC.b) && rpe.W(vadVar.d) == rpe.W(vadVarC.d)) {
                if ((vadVar.i != null) != (vadVarC.i != null)) {
                    this.f = true;
                }
            } else {
                this.f = true;
            }
        }
        if (this.k) {
            this.e = true;
            if (!this.f) {
                w86Var.b();
            } else {
                this.f = false;
                w86Var.a.J1();
            }
        }
    }

    @Override // defpackage.e96
    public final void n(gji gjiVar) {
        w86 w86Var = this.d;
        if (w86Var != null) {
            this.m.h(w86Var, gjiVar);
        }
        zt.c(this);
    }

    @Override // defpackage.e96
    public final b1d o(v86 v86Var, Object obj) {
        ((hk1) obj).getClass();
        float fY0 = v86Var.q.y0(this.l.b);
        b1d b1dVar = v86Var.t;
        return fY0 >= 1.0f ? b1dVar.h(fY0) : b1dVar;
    }

    @Override // defpackage.e96
    public final void p(p86 p86Var, Object obj) {
        ((hk1) obj).getClass();
        try {
            s(p86Var, p86Var);
            this.m.f(p86Var, p86Var);
        } finally {
            this.k = false;
        }
    }

    public final xo1 q() {
        s96 s96Var = this.l.h;
        if (s96Var == null) {
            return null;
        }
        xo1 xo1Var = this.j;
        if (xo1Var != null) {
            return xo1Var;
        }
        xo1 xo1Var2 = (xo1) this.a.j(s96Var);
        this.j = xo1Var2;
        return xo1Var2;
    }

    public final float r() {
        float fE0 = u6e.e0(this.o);
        Bitmap bitmap = nk1.a;
        int i = Build.VERSION.SDK_INT;
        if (31 <= i && i < 33 && fE0 != 1.0f) {
            vad vadVar = this.l;
            s96 s96Var = vadVar.h;
            fv7 fv7Var = vadVar.g;
            if (fv7Var == null || !zt.r(fv7Var)) {
                List<b86> list = this.l.e;
                if (!list.isEmpty()) {
                    for (b86 b86Var : list) {
                        if (!(b86Var instanceof ubh) || !zt.r(((ubh) b86Var).a)) {
                        }
                    }
                }
            }
            return 1.0f;
        }
        return fE0;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    public final void s(p86 p86Var, p86 p86Var2) {
        rk1 qpdVar;
        rk1 n5dVar;
        Object acdVar;
        c96 c96Var = p86Var2.t;
        if (this.e) {
            boolean z = Build.VERSION.SDK_INT >= 31 && gs.c(p86Var.E0().H()).isHardwareAccelerated();
            if (this.l.a) {
                n5dVar = this.m;
                if (!z) {
                    if (!(n5dVar instanceof y5d)) {
                        n5dVar = null;
                        if (y5d.t) {
                            try {
                                acdVar = new y5d(this, rn3.Q(c96Var), (Context) bki.p(c96Var, st.b));
                            } catch (Throwable th) {
                                acdVar = new acd(th);
                            }
                            if (dcd.a(acdVar) != null) {
                                y5d.t = false;
                            }
                            n5dVar = (y5d) (acdVar instanceof acd ? null : acdVar);
                        }
                    }
                    if (n5dVar == null) {
                        qpdVar = this.m;
                        if (!(qpdVar instanceof qpd)) {
                            qpdVar = new qpd(this);
                        }
                        n5dVar = qpdVar;
                    }
                } else if (!(n5dVar instanceof n5d)) {
                    n5dVar = new n5d(this);
                }
            } else {
                qpdVar = this.m;
                if (!(qpdVar instanceof qpd)) {
                    qpdVar = new qpd(this);
                }
                n5dVar = qpdVar;
            }
            if (!n5dVar.equals(this.m)) {
                if (this.c) {
                    this.m.b();
                }
                this.m = n5dVar;
            }
            this.e = false;
        }
    }
}
