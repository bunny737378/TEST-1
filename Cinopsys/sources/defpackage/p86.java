package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p86 implements ph4 {
    public final ei7 q;
    public final c96 t;

    public p86(ei7 ei7Var, c96 c96Var, u96 u96Var) {
        u96Var.getClass();
        this.q = ei7Var;
        this.t = c96Var;
    }

    @Override // defpackage.ph4
    public final void A(long j, gt5 gt5Var, j56 j56Var) {
        j56Var.getClass();
        this.q.A(j, gt5Var, j56Var);
    }

    @Override // defpackage.ph4
    public final ai2 E0() {
        return this.q.q.t;
    }

    @Override // defpackage.ph4
    public final void G(long j, long j2, long j3, float f, qh4 qh4Var, int i) {
        this.q.G(j, j2, j3, f, qh4Var, i);
    }

    @Override // defpackage.ph4
    public final void L(long j, float f, float f2, long j2, long j3, float f3, qh4 qh4Var) {
        this.q.L(j, f, f2, j2, j3, f3, qh4Var);
    }

    @Override // defpackage.w04
    public final float N(long j) {
        return this.q.q.N(j);
    }

    @Override // defpackage.w04
    public final int N0(float f) {
        return this.q.q.N0(f);
    }

    @Override // defpackage.ph4
    public final long Q0() {
        return this.q.q.Q0();
    }

    @Override // defpackage.ph4
    public final void S0(xo1 xo1Var, float f, long j, qh4 qh4Var) {
        xo1Var.getClass();
        this.q.S0(xo1Var, f, j, qh4Var);
    }

    @Override // defpackage.w04
    public final long T0(long j) {
        return this.q.q.T0(j);
    }

    @Override // defpackage.ph4
    public final void U(rt6 rt6Var, long j, dm2 dm2Var) {
        this.q.U(rt6Var, j, dm2Var);
    }

    @Override // defpackage.w04
    public final float W0(long j) {
        return this.q.q.W0(j);
    }

    @Override // defpackage.w04
    public final long Z(int i) {
        return this.q.q.Z(i);
    }

    public final Object a(l6g l6gVar) {
        l6gVar.getClass();
        return bki.p(this.t, l6gVar);
    }

    @Override // defpackage.w04
    public final float b() {
        return this.q.q.b();
    }

    @Override // defpackage.w04
    public final long b0(float f) {
        return this.q.q.b0(f);
    }

    @Override // defpackage.ph4
    public final void b1(long j, long j2, long j3, float f, int i, fw fwVar, float f2, int i2) {
        this.q.b1(j, j2, j3, f, i, fwVar, f2, i2);
    }

    public final void c(ph4 ph4Var) {
        c96 c96Var = this.t;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c96Var.v0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (c96Var.v0 & 4294967295L));
        ((p26) ph4Var.E0().t).E(fIntBitsToFloat, fIntBitsToFloat2);
        try {
            for (s76 s76Var : c96Var.C0) {
                syf syfVarR = xw2.r();
                gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                syf syfVarU = xw2.u(syfVarR);
                try {
                    float[] fArrA2 = c96Var.a2(s76Var);
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    ai2 ai2VarE0 = ph4Var.E0();
                    long jO = ai2VarE0.O();
                    ai2VarE0.H().j();
                    try {
                        ((ai2) ((p26) ai2VarE0.t).t).H().n(fArrA2);
                        j56 j56VarB = s76Var.b();
                        if (j56VarB != null) {
                            qt.t(ph4Var, j56VarB);
                        }
                        ai2VarE0.H().q();
                        ai2VarE0.j0(jO);
                    } catch (Throwable th) {
                        ai2VarE0.H().q();
                        ai2VarE0.j0(jO);
                        throw th;
                    }
                } catch (Throwable th2) {
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    throw th2;
                }
            }
            ((p26) ph4Var.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
        } catch (Throwable th3) {
            ((p26) ph4Var.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
            throw th3;
        }
    }

    public final u86 d() {
        c96 c96Var = this.t;
        u86 u86Var = c96Var.a0;
        if (u86Var != null) {
            long j = c96Var.b0;
            ArrayList arrayList = u86Var.a;
            if (u86Var.b != j) {
                u86Var = null;
                break;
            }
            Iterator it = c96Var.C0.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    if (i == arrayList.size()) {
                        break;
                    }
                    break;
                }
                s76 s76Var = (s76) it.next();
                j56 j56VarB = s76Var.b();
                if (j56VarB != null) {
                    syf syfVarR = xw2.r();
                    gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                    syf syfVarU = xw2.u(syfVarR);
                    try {
                        float[] fArrA2 = c96Var.a2(s76Var);
                        xw2.x(syfVarR, syfVarU, gt5VarE);
                        int i2 = i + 1;
                        t86 t86Var = (t86) ql2.N0(i, arrayList);
                        if (t86Var != null) {
                            long j2 = s76Var.q;
                            long jC = s76Var.c();
                            if (t86Var.a == s76Var && t86Var.b == j56VarB && t86Var.c == j2 && Arrays.equals(t86Var.e, fArrA2) && ysf.a(t86Var.d, jC)) {
                                i = i2;
                            }
                        }
                    } catch (Throwable th) {
                        xw2.x(syfVarR, syfVarU, gt5VarE);
                        throw th;
                    }
                }
                u86Var = null;
                break;
            }
            if (u86Var != null) {
                return u86Var;
            }
        }
        ArrayList arrayList2 = new ArrayList(c96Var.C0.size());
        for (s76 s76Var2 : c96Var.C0) {
            j56 j56VarB2 = s76Var2.b();
            if (j56VarB2 != null) {
                syf syfVarR2 = xw2.r();
                gt5 gt5VarE2 = syfVarR2 != null ? syfVarR2.e() : null;
                syf syfVarU2 = xw2.u(syfVarR2);
                try {
                    float[] fArrA3 = c96Var.a2(s76Var2);
                    xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                    arrayList2.add(new t86(s76Var2, j56VarB2, s76Var2.q, fArrA3, s76Var2.c()));
                } catch (Throwable th2) {
                    xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                    throw th2;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        u86 u86Var2 = arrayList2 != null ? new u86(c96Var.b0, arrayList2) : null;
        c96Var.a0 = u86Var2;
        return u86Var2;
    }

    public final w04 e() {
        return rn3.S(this.t).R;
    }

    @Override // defpackage.ph4
    public final void f1(xpc xpcVar, float f, long j) {
        this.q.f1(xpcVar, f, j);
    }

    @Override // defpackage.ph4
    public final eh7 getLayoutDirection() {
        return this.q.getLayoutDirection();
    }

    @Override // defpackage.w04
    public final float h0(int i) {
        return this.q.q.h0(i);
    }

    @Override // defpackage.ph4
    public final long i() {
        return this.q.q.i();
    }

    @Override // defpackage.w04
    public final float k0(float f) {
        return this.q.q.k0(f);
    }

    @Override // defpackage.ph4
    public final void l(ew ewVar, xo1 xo1Var, float f, qh4 qh4Var, int i) {
        ewVar.getClass();
        xo1Var.getClass();
        qh4Var.getClass();
        this.q.l(ewVar, xo1Var, f, qh4Var, i);
    }

    @Override // defpackage.ph4
    public final void l0(rt6 rt6Var, long j, long j2, long j3, float f, dm2 dm2Var, int i) {
        rt6Var.getClass();
        this.q.l0(rt6Var, j, j2, j3, f, dm2Var, i);
    }

    @Override // defpackage.ph4
    public final void n0(long j, float f, long j2, float f2, qh4 qh4Var, int i) {
        this.q.n0(j, f, j2, f2, qh4Var, i);
    }

    @Override // defpackage.ph4
    public final void o0(xo1 xo1Var, long j, long j2, float f, qh4 qh4Var, int i) {
        xo1Var.getClass();
        this.q.o0(xo1Var, j, j2, f, qh4Var, i);
    }

    @Override // defpackage.ph4
    public final void q(ew ewVar, long j, float f, qh4 qh4Var, int i) {
        ewVar.getClass();
        qh4Var.getClass();
        this.q.q(ewVar, j, f, qh4Var, i);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.q.q.r0();
    }

    @Override // defpackage.ph4
    public final void t0(long j, long j2, qh4 qh4Var) {
        this.q.t0(j, j2, qh4Var);
    }

    @Override // defpackage.ph4
    public final void v0(xo1 xo1Var, long j, long j2, long j3, float f, qh4 qh4Var) {
        xo1Var.getClass();
        this.q.v0(xo1Var, j, j2, j3, 1.0f, qh4Var);
    }

    @Override // defpackage.ph4
    public final void x0(long j, long j2, long j3, long j4, qh4 qh4Var, float f) {
        qh4Var.getClass();
        this.q.x0(j, j2, j3, j4, qh4Var, f);
    }

    @Override // defpackage.w04
    public final long y(float f) {
        return this.q.q.y(f);
    }

    @Override // defpackage.w04
    public final float y0(float f) {
        return this.q.y0(f);
    }

    @Override // defpackage.w04
    public final long z(long j) {
        return this.q.q.z(j);
    }
}
