package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class n5d implements rk1 {
    public final sk1 a;
    public final lk1 b;
    public final ArrayList c = new ArrayList();
    public final tb1 d;
    public j56 e;
    public ysf f;
    public f56 g;
    public boolean h;
    public m5d i;

    public n5d(sk1 sk1Var) {
        this.a = sk1Var;
        this.b = (lk1) sk1Var.b.b();
        tb1 tb1Var = new tb1();
        tb1Var.a = 9205357640488583168L;
        tb1Var.b = 9205357640488583168L;
        tb1Var.c = -1;
        tb1Var.d = new xo1[0];
        this.d = tb1Var;
    }

    public final l5d a(int i) {
        while (true) {
            ArrayList arrayList = this.c;
            if (arrayList.size() > i) {
                return (l5d) arrayList.get(i);
            }
            arrayList.add(new l5d((lk1) this.a.b.b()));
        }
    }

    @Override // defpackage.rk1
    public final void b() {
        k();
    }

    @Override // defpackage.rk1
    public final void c() {
        k();
    }

    @Override // defpackage.rk1
    public final void d() {
        this.h = false;
        this.i = null;
    }

    @Override // defpackage.rk1
    public final void f(p86 p86Var, p86 p86Var2) {
        p86 p86Var3;
        p86 p86Var4;
        sk1 sk1Var = this.a;
        if (sk1Var.l.f != 0.0f) {
            float fR = sk1Var.r();
            c96 c96Var = p86Var2.t;
            long jL = d26.L(ysf.d(fR, c96Var.u0));
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (jL >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jL & 4294967295L))) & 4294967295L);
            if (!c96Var.F1()) {
                j56 j56Var = this.e;
                if (j56Var != null) {
                    if (j56Var.s) {
                        this.i = null;
                        this.h = false;
                        j56Var = null;
                    }
                    if (j56Var != null) {
                        j56 j56Var2 = this.h ? j56Var : null;
                        if (j56Var2 != null) {
                            ysf ysfVar = this.f;
                            if (ysfVar == null ? false : ysf.a(ysfVar.a, jFloatToRawIntBits)) {
                                j(p86Var, j56Var2, p86Var2, fR);
                                return;
                            } else {
                                this.h = false;
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            float f = fR;
            m5d m5dVar = new m5d(p86Var2.d(), f, jFloatToRawIntBits, rn3.U(fR, c96Var.u0), c96Var.v0, sk1Var.l.d);
            j56 j56Var3 = this.e;
            if (j56Var3 == null || j56Var3.s) {
                f56 f56VarQ = rn3.Q(c96Var);
                this.g = f56VarQ;
                f56VarQ.getClass();
                this.e = f56VarQ.b();
                this.f = new ysf(jFloatToRawIntBits);
                this.h = false;
                this.i = null;
            } else {
                ysf ysfVar2 = this.f;
                if (!(ysfVar2 == null ? false : ysf.a(ysfVar2.a, jFloatToRawIntBits))) {
                    this.f = new ysf(jFloatToRawIntBits);
                    this.h = false;
                    this.i = null;
                }
            }
            j56 j56VarW = this.e;
            j56VarW.getClass();
            if (e77.i(this.i, m5dVar)) {
                p86Var3 = p86Var;
                p86Var4 = p86Var2;
            } else {
                if (Build.VERSION.SDK_INT == 31) {
                    zt.c(sk1Var);
                }
                p86Var3 = p86Var;
                p86Var4 = p86Var2;
                j56VarW = rn3.w(p86Var3, p86Var4, sk1Var.l.d, f, c96Var.u0, j56VarW, 32);
                f = f;
                if (j56VarW == null) {
                    return;
                } else {
                    this.i = m5dVar;
                }
            }
            this.h = true;
            j(p86Var3, j56VarW, p86Var4, f);
        }
    }

    @Override // defpackage.rk1
    public final boolean g() {
        j56 j56Var;
        return (!this.h || (j56Var = this.e) == null || j56Var.s) ? false : true;
    }

    @Override // defpackage.rk1
    public final void h(w86 w86Var, gji gjiVar) {
        w86Var.getClass();
        if (gjiVar.q >= 40) {
            k();
            w86Var.b();
        }
    }

    public final void j(p86 p86Var, j56 j56Var, p86 p86Var2, float f) {
        boolean zK = this.a.k();
        j56Var.i(zK);
        c96 c96Var = p86Var2.t;
        rn3.y(p86Var, c96Var.v0 ^ (-9223372034707292160L), rn3.U(f, c96Var.u0), zK, new tq(this, j56Var, p86Var2, f));
    }

    public final void k() {
        f56 f56Var;
        j56 j56Var = this.e;
        if (j56Var != null && (f56Var = this.g) != null) {
            f56Var.a(j56Var);
        }
        this.e = null;
        this.f = null;
        lk1 lk1Var = this.b;
        lk1Var.c = null;
        lk1Var.d = null;
        lk1Var.e = null;
        lk1Var.f = null;
        lk1Var.g = null;
        lk1Var.h = null;
        l(0);
        this.g = null;
        this.h = false;
        this.i = null;
    }

    public final void l(int i) {
        while (true) {
            ArrayList arrayList = this.c;
            if (arrayList.size() <= i) {
                break;
            }
            l5d l5dVar = (l5d) arrayList.remove(arrayList.size() - 1);
            lk1 lk1Var = l5dVar.a;
            lk1Var.c = null;
            lk1Var.d = null;
            lk1Var.e = null;
            lk1Var.f = null;
            lk1Var.g = null;
            lk1Var.h = null;
            l5dVar.b.c();
        }
        if (i == 0) {
            tb1 tb1Var = this.d;
            tb1Var.c = -1;
            tb1Var.d = new xo1[0];
        }
    }
}
