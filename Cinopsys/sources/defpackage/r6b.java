package defpackage;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r6b extends iwi {
    public xo1 b;
    public float f;
    public xo1 g;
    public float k;
    public float m;
    public boolean p;
    public gdg q;
    public final ew r;
    public ew s;
    public ew t;
    public final zj7 u;
    public float c = 1.0f;
    public List d = mp4.q;
    public float e = 1.0f;
    public byte h = 0;
    public byte i = 0;
    public float j = 4.0f;
    public float l = 1.0f;
    public boolean n = true;
    public boolean o = true;

    public r6b() {
        ew ewVarA = hw.a();
        this.r = ewVarA;
        this.s = ewVarA;
        this.u = e77.H(ip7.u, new n9a((byte) 6));
    }

    @Override // defpackage.iwi
    public final void a(ph4 ph4Var) {
        gdg gdgVar;
        if (this.n) {
            v7h.r0(this.d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        xo1 xo1Var = this.b;
        if (xo1Var != null) {
            ph4.z0(ph4Var, this.s, xo1Var, this.c, null, 0, 56);
        }
        xo1 xo1Var2 = this.g;
        if (xo1Var2 != null) {
            gdg gdgVar2 = this.q;
            if (this.o || gdgVar2 == null) {
                gdg gdgVar3 = new gdg(this.f, this.j, this.h, this.i, null, 16);
                this.q = gdgVar3;
                this.o = false;
                gdgVar = gdgVar3;
            } else {
                gdgVar = gdgVar2;
            }
            ph4.z0(ph4Var, this.s, xo1Var2, this.e, gdgVar, 0, 48);
        }
    }

    public final void e() {
        float f = this.k;
        ew ewVar = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            this.s = ewVar;
            return;
        }
        ew ewVar2 = this.s;
        if (ewVar2 != ewVar) {
            int i = ewVar2.a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.s.m();
            this.s.n(i);
        } else {
            this.s = hw.a();
        }
        zj7 zj7Var = this.u;
        ((gw) zj7Var.getValue()).c(ewVar);
        float fA = ((gw) zj7Var.getValue()).a();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * fA;
        float f5 = ((this.l + f3) % 1.0f) * fA;
        if (f4 <= f5) {
            ((gw) zj7Var.getValue()).b(f4, f5, this.s);
            return;
        }
        ew ewVarA = this.t;
        if (ewVarA == null) {
            ewVarA = hw.a();
            this.t = ewVarA;
        }
        ewVarA.l();
        ((gw) zj7Var.getValue()).b(f4, fA, ewVarA);
        ew.b(this.s, ewVarA);
        ewVarA.l();
        ((gw) zj7Var.getValue()).b(0.0f, f5, ewVarA);
        ew.b(this.s, ewVarA);
    }

    public final String toString() {
        return this.r.toString();
    }
}
