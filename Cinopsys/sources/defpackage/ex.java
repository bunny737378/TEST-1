package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class ex extends rr9 implements s13, dla, nh4, zg7 {
    public final u57 G;
    public final f04 H;
    public float I;
    public boolean K;
    public egd O;
    public pfd P;
    public qfd Q;
    public long J = 0;
    public final p3a L = new p3a();
    public final yz M = bf3.a(0.0f);
    public final yz N = bf3.a(0.0f);

    public ex(u57 u57Var, f04 f04Var) {
        this.G = u57Var;
        this.H = f04Var;
    }

    @Override // defpackage.dla
    public final void I0() {
        t1(true);
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) throws Throwable {
        ai2 ai2Var;
        long j;
        ei7Var.a();
        oy1 oy1Var = ei7Var.q;
        my1 my1VarH = oy1Var.t.H();
        qfd qfdVar = this.Q;
        if (qfdVar != null) {
            egd egdVarT1 = t1(false);
            float f = egdVarT1.d instanceof cgd ? 0.1f : 0.0f;
            qfdVar.e(f, ul8.R(this.I), this.J, egdVarT1.c.a());
            qfdVar.draw(gs.c(my1VarH));
        }
        float fFloatValue = ((Number) this.M.d()).floatValue();
        if (fFloatValue > 0.0f) {
            egd egdVarT2 = t1(false);
            long jC = wl2.c(fFloatValue, egdVarT2.c.a());
            if (egdVarT2.a) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (oy1Var.i() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L));
                ai2 ai2Var2 = oy1Var.t;
                long jO = ai2Var2.O();
                ai2Var2.H().j();
                try {
                    ((p26) ai2Var2.t).h(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, 1);
                    try {
                        ai2Var = ai2Var2;
                        j = jO;
                        try {
                            ph4.X0(ei7Var, jC, this.I, 0L, 0.0f, null, 0, 124);
                            lra.v(ai2Var, j);
                        } catch (Throwable th) {
                            th = th;
                            lra.v(ai2Var, j);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ai2Var = ai2Var2;
                        j = jO;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    ai2Var = ai2Var2;
                    j = jO;
                }
            } else {
                ph4.X0(ei7Var, jC, this.I, 0L, 0.0f, null, 0, 124);
            }
        }
        if (((Number) this.N.d()).floatValue() > 0.0f) {
            t1(false);
        }
    }

    @Override // defpackage.zg7, defpackage.cb9
    public final void d(long j) {
        this.K = true;
        this.J = d26.P(j);
        if (v1(t1(false))) {
            leg.u0(this);
        }
        p3a p3aVar = this.L;
        Object[] objArr = p3aVar.a;
        int i = p3aVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            u1((qqb) objArr[i2]);
        }
        p3aVar.e();
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.rr9
    public final void l1() {
        t1(false);
        i53.A(h1(), null, null, new vt(this, null, (byte) 19), 3);
    }

    @Override // defpackage.rr9
    public final void m1() {
        pfd pfdVar = this.P;
        if (pfdVar != null) {
            pfdVar.a(this);
        }
        this.O = null;
        this.K = false;
        this.J = 0L;
        this.I = 0.0f;
        this.L.e();
    }

    public final egd t1(boolean z) {
        boolean z2;
        egd egdVar = this.O;
        o1d o1dVar = new o1d();
        if (z || egdVar == null) {
            ual.T(this, new f6a(o1dVar, this, (byte) 8));
            Object obj = o1dVar.q;
            if (obj == null) {
                e77.X("resolvedConfiguration");
                throw null;
            }
            z2 = !((egd) obj).equals(egdVar);
        } else {
            o1dVar.q = egdVar;
            z2 = false;
        }
        Object obj2 = o1dVar.q;
        if (obj2 == null) {
            e77.X("resolvedConfiguration");
            throw null;
        }
        egd egdVar2 = (egd) obj2;
        this.O = egdVar2;
        if (z2) {
            v1(egdVar2);
            leg.u0(this);
        }
        Object obj3 = o1dVar.q;
        if (obj3 != null) {
            return (egd) obj3;
        }
        e77.X("resolvedConfiguration");
        throw null;
    }

    public final void u1(qqb qqbVar) {
        qfd qfdVar;
        if (!(qqbVar instanceof oqb)) {
            if (qqbVar instanceof pqb) {
                qfd qfdVar2 = this.Q;
                if (qfdVar2 != null) {
                    qfdVar2.d();
                    return;
                }
                return;
            }
            if (!(qqbVar instanceof nqb) || (qfdVar = this.Q) == null) {
                return;
            }
            qfdVar.d();
            return;
        }
        oqb oqbVar = (oqb) qqbVar;
        long j = this.J;
        float f = this.I;
        pfd pfdVar = this.P;
        if (pfdVar == null) {
            Object obj = (View) bki.p(this, st.f);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    ds.g(bjb.m(obj, "Couldn't find a valid parent for ", ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?"));
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    pfd pfdVar2 = new pfd(viewGroup.getContext());
                    viewGroup.addView(pfdVar2);
                    pfdVar = pfdVar2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof pfd) {
                        pfdVar = (pfd) childAt;
                        break;
                    }
                    i++;
                }
            }
            this.P = pfdVar;
        }
        qfd qfdVarB = pfdVar.b(this);
        egd egdVarT1 = t1(false);
        qfdVarB.b(oqbVar, egdVarT1.a, j, ul8.R(f), egdVarT1.c.a(), egdVarT1.d instanceof cgd ? 0.1f : 0.0f, new qi(this, (byte) 4));
        this.Q = qfdVarB;
        leg.u0(this);
    }

    public final boolean v1(egd egdVar) {
        float fY0;
        if (!this.K) {
            return false;
        }
        w04 w04Var = rn3.S(this).R;
        if (Float.isNaN(egdVar.b)) {
            boolean z = egdVar.a;
            long j = this.J;
            fY0 = rma.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L)) / 2.0f;
            if (z) {
                fY0 += w04Var.y0(10.0f);
            }
        } else {
            fY0 = w04Var.y0(egdVar.b);
        }
        boolean z2 = this.I == fY0;
        boolean z3 = !z2;
        if (!z2) {
            this.I = fY0;
        }
        return z3;
    }
}
