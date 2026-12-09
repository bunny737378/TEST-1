package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class m56 implements s0b {
    public float[] A;
    public boolean B;
    public int F;
    public uua H;
    public boolean I;
    public boolean J;
    public boolean L;
    public j56 q;
    public final f56 t;
    public final gt u;
    public ut5 v;
    public bca w;
    public boolean y;
    public long x = 9223372034707292159L;
    public final float[] z = vl8.a();
    public w04 C = bv3.b(1.0f);
    public eh7 D = eh7.q;
    public final oy1 E = new oy1();
    public long G = v7h.I(0.5f, 0.5f);
    public boolean K = true;
    public final d2 M = new d2(this, 23);

    public m56(j56 j56Var, f56 f56Var, gt gtVar, ut5 ut5Var, bca bcaVar) {
        this.q = j56Var;
        this.t = f56Var;
        this.u = gtVar;
        this.v = ut5Var;
        this.w = bcaVar;
    }

    public final float[] a() {
        float[] fArrA = this.A;
        if (fArrA == null) {
            fArrA = vl8.a();
            this.A = fArrA;
        }
        if (this.J) {
            this.J = false;
            float[] fArrB = b();
            if (this.K) {
                return fArrB;
            }
            if (!leg.w0(fArrB, fArrA)) {
                fArrA[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrA[0])) {
            return null;
        }
        return fArrA;
    }

    public final float[] b() {
        boolean z = this.I;
        float[] fArr = this.z;
        if (z) {
            j56 j56Var = this.q;
            long jW = j56Var.z;
            l56 l56Var = j56Var.a;
            if ((9223372034707292159L & jW) == 9205357640488583168L) {
                jW = qt.w(d26.P(this.x));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jW >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jW & 4294967295L));
            float fE = l56Var.E();
            float fX = l56Var.x();
            float fG = l56Var.G();
            float fQ = l56Var.q();
            float fS = l56Var.s();
            float fB = l56Var.b();
            float fN = l56Var.N();
            double d = ((double) fG) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float f = -fSin;
            float f2 = (fX * fCos) - (0.0f * fSin);
            float f3 = (0.0f * fCos) + (fX * fSin);
            double d2 = ((double) fQ) * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d2);
            float fCos2 = (float) Math.cos(d2);
            float f4 = -fSin2;
            float f5 = fSin * fSin2;
            float f6 = fSin * fCos2;
            float f7 = fCos * fSin2;
            float f8 = fCos * fCos2;
            float f9 = (f3 * fSin2) + (fE * fCos2);
            float f10 = (f3 * fCos2) + ((-fE) * fSin2);
            double d3 = ((double) fS) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d3);
            float fCos3 = (float) Math.cos(d3);
            float f11 = -fSin3;
            float f12 = (fCos3 * f5) + (f11 * fCos2);
            float f13 = (f5 * fSin3) + (fCos2 * fCos3);
            float f14 = fSin3 * fCos;
            float f15 = f13 * fB;
            float f16 = f14 * fB;
            float f17 = ((fSin3 * f6) + (fCos3 * f4)) * fB;
            float f18 = f12 * fN;
            float f19 = fCos * fCos3 * fN;
            float f20 = ((fCos3 * f6) + (f11 * f4)) * fN;
            float f21 = f7 * 1.0f;
            float f22 = f * 1.0f;
            float f23 = f8 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f15;
                fArr[1] = f16;
                fArr[2] = f17;
                fArr[3] = 0.0f;
                fArr[4] = f18;
                fArr[5] = f19;
                fArr[6] = f20;
                fArr[7] = 0.0f;
                fArr[8] = f21;
                fArr[9] = f22;
                fArr[10] = f23;
                fArr[11] = 0.0f;
                float f24 = -fIntBitsToFloat;
                fArr[12] = ((f15 * f24) - (fIntBitsToFloat2 * f18)) + f9 + fIntBitsToFloat;
                fArr[13] = ((f16 * f24) - (fIntBitsToFloat2 * f19)) + f2 + fIntBitsToFloat2;
                fArr[14] = ((f24 * f17) - (fIntBitsToFloat2 * f20)) + f10;
                fArr[15] = 1.0f;
            }
            this.I = false;
            this.K = ual.N(fArr);
        }
        return fArr;
    }

    public final void c() {
        if (this.B || this.y) {
            return;
        }
        this.u.invalidate();
        f(true);
    }

    public final void d(long j) {
        boolean zO = gt.o();
        gt gtVar = this.u;
        if (zO) {
            gtVar.P(-4.0f);
        }
        j56 j56Var = this.q;
        if (!r47.b(j56Var.t, j)) {
            j56Var.t = j;
            j56Var.a.p((int) (j >> 32), (int) (j & 4294967295L), j56Var.u);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            p37.l(gtVar);
        } else {
            gtVar.invalidate();
        }
    }

    public final void e(long j) {
        if (a57.b(j, this.x)) {
            return;
        }
        if (gt.o()) {
            this.u.P(-4.0f);
        }
        this.x = j;
        c();
    }

    public final void f(boolean z) {
        if (z != this.B) {
            this.B = z;
            gt gtVar = this.u;
            p3a p3aVar = gtVar.U;
            boolean z2 = gtVar.W;
            if (!z) {
                if (z2) {
                    return;
                }
                p3aVar.l(this);
                p3a p3aVar2 = gtVar.V;
                if (p3aVar2 != null) {
                    p3aVar2.l(this);
                    return;
                }
                return;
            }
            if (!z2) {
                p3aVar.b(this);
                return;
            }
            p3a p3aVar3 = gtVar.V;
            if (p3aVar3 == null) {
                p3aVar3 = new p3a();
                gtVar.V = p3aVar3;
            }
            p3aVar3.b(this);
        }
    }

    public final void g() {
        gt.o();
        if (this.B) {
            if (!yfi.b(this.G, v7h.I(0.5f, 0.5f)) && !a57.b(this.q.u, this.x)) {
                this.q.k((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.G >> 32)) * ((int) (this.x >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.G & 4294967295L)) * ((int) (this.x & 4294967295L)))) & 4294967295L));
            }
            this.q.f(this.C, this.D, this.x, this.M);
            f(false);
        }
    }
}
