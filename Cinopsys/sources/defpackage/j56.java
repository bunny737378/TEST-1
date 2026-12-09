package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class j56 {
    public static final sg7 C;
    public boolean A;
    public RectF B;
    public final l56 a;
    public Outline f;
    public float j;
    public uua k;
    public ew l;
    public ew m;
    public boolean n;
    public oy1 o;
    public xv p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public int v;
    public int w;
    public int x;
    public int y;
    public long z;
    public w04 b = rn3.a;
    public eh7 c = eh7.q;
    public gt5 d = new qz4(14);
    public final h56 e = new h56(this, 0);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final vx r = new vx();

    static {
        sg7 sg7Var;
        if (e77.i(Build.FINGERPRINT, "robolectric")) {
            sg7Var = g.L;
        } else {
            sg7Var = Build.VERSION.SDK_INT >= 28 ? wg7.q : g.M;
        }
        C = sg7Var;
    }

    public j56(l56 l56Var) {
        this.a = l56Var;
        l56Var.F(false);
        this.t = 0L;
        this.u = 0L;
        this.z = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.g) {
            boolean z = this.A;
            Outline outline2 = null;
            l56 l56Var = this.a;
            if (z || l56Var.M() > 0.0f) {
                ew ewVar = this.l;
                if (ewVar != null) {
                    Path path = ewVar.a;
                    RectF rectF = this.B;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.B = rectF;
                    }
                    path.computeBounds(rectF, false);
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || path.isConvex()) {
                        outline = this.f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f = outline;
                        }
                        if (i >= 30) {
                            qg.i(outline, ewVar);
                        } else {
                            outline.setConvexPath(path);
                        }
                        outline.offset(this.v, this.w);
                        this.n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.n = true;
                        outline = null;
                    }
                    this.l = ewVar;
                    if (outline != null) {
                        outline.setAlpha(l56Var.a());
                        outline2 = outline;
                    }
                    l56Var.g(outline2, (((long) Math.round(rectF.width())) << 32) | (((long) Math.round(rectF.height())) & 4294967295L));
                    if (this.n && this.A) {
                        l56Var.F(false);
                        l56Var.j();
                    } else {
                        l56Var.F(this.A);
                    }
                } else {
                    l56Var.F(this.A);
                    Outline outline4 = this.f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f = outline4;
                    }
                    Outline outline5 = outline4;
                    long jP = d26.P(this.u);
                    long j = this.h;
                    long j2 = this.i;
                    long j3 = j2 == 9205357640488583168L ? jP : j2;
                    int i2 = (int) (j >> 32);
                    int i3 = (int) (j & 4294967295L);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3)), Math.round(Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3)), this.j);
                    outline5.setAlpha(l56Var.a());
                    l56Var.g(outline5, d26.L(j3));
                }
            } else {
                l56Var.F(false);
                l56Var.g(null, 0L);
            }
        }
        this.g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void b() {
        if (this.s && this.q == 0) {
            vx vxVar = this.r;
            j56 j56Var = (j56) vxVar.b;
            if (j56Var != null) {
                j56Var.q--;
                j56Var.b();
                vxVar.b = null;
            }
            z3a z3aVar = (z3a) vxVar.d;
            if (z3aVar != null) {
                Object[] objArr = z3aVar.b;
                long[] jArr = z3aVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    j56 j56Var2 = (j56) objArr[(i << 3) + i3];
                                    j56Var2.q--;
                                    j56Var2.b();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                z3aVar.b();
            }
            this.a.j();
        }
    }

    public final void c(my1 my1Var, j56 j56Var) {
        l56 l56Var;
        l56 l56Var2;
        float f;
        if (this.s) {
            return;
        }
        long j = this.h;
        Canvas canvasC = gs.c(my1Var);
        boolean zIsHardwareAccelerated = canvasC.isHardwareAccelerated();
        l56 l56Var3 = this.a;
        if (zIsHardwareAccelerated) {
            l56Var = l56Var3;
        } else {
            long j2 = this.t;
            float f2 = (int) (j2 >> 32);
            float f3 = f2 - this.v;
            float f4 = (int) (j2 & 4294967295L);
            float f5 = f4 - this.w;
            long j3 = this.u;
            l56Var = l56Var3;
            float f6 = f2 + ((int) (j3 >> 32)) + this.x;
            float f7 = f4 + ((int) (j3 & 4294967295L)) + this.y;
            float fA = l56Var.a();
            dm2 dm2VarM = l56Var.m();
            int iP = l56Var.P();
            if (fA < 1.0f || iP != 3 || dm2VarM != null || l56Var.l() == 1) {
                xv xvVarC = this.p;
                if (xvVarC == null) {
                    xvVarC = d26.c();
                    this.p = xvVarC;
                }
                xvVarC.d(fA);
                xvVarC.e(iP);
                xvVarC.g(dm2VarM);
                f = f3;
                canvasC.saveLayer(f, f5, f6, f7, xvVarC.a);
            } else {
                canvasC.save();
                f = f3;
            }
            canvasC.translate(f, f5);
            Matrix matrixK = l56Var.K();
            matrixK.preTranslate(this.v, this.w);
            canvasC.concat(matrixK);
            this.h = rma.h(this.h, (((long) Float.floatToRawIntBits(this.v)) << 32) | (((long) Float.floatToRawIntBits(this.w)) & 4294967295L));
        }
        a();
        if (l56Var.r()) {
            l56Var2 = l56Var;
        } else {
            try {
                l56Var2 = l56Var;
                try {
                    l56Var2.o(this.b, this.c, this, this.e);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                l56Var2 = l56Var;
            }
        }
        boolean z = false;
        boolean z2 = l56Var2.M() > 0.0f;
        if (z2) {
            my1Var.u();
        }
        boolean z3 = !zIsHardwareAccelerated && this.A;
        if (z3) {
            my1Var.j();
            uua uuaVarE = e();
            if (uuaVarE instanceof sua) {
                my1.r(my1Var, ((sua) uuaVarE).a);
            } else if (uuaVarE instanceof tua) {
                ew ewVarA = this.m;
                if (ewVarA != null) {
                    ewVarA.m();
                } else {
                    ewVarA = hw.a();
                    this.m = ewVarA;
                }
                ew.d(ewVarA, ((tua) uuaVarE).a);
                my1Var.d(ewVarA, 1);
            } else {
                if (!(uuaVarE instanceof rua)) {
                    qp3.c();
                    return;
                }
                my1Var.d(((rua) uuaVarE).a, 1);
            }
        }
        if (j56Var != null) {
            vx vxVar = j56Var.r;
            if (!vxVar.a) {
                i17.a("Only add dependencies during a tracking");
            }
            z3a z3aVar = (z3a) vxVar.d;
            if (z3aVar != null) {
                z3aVar.a(this);
            } else if (((j56) vxVar.b) != null) {
                z3a z3aVar2 = eod.a;
                z3a z3aVar3 = new z3a();
                j56 j56Var2 = (j56) vxVar.b;
                j56Var2.getClass();
                z3aVar3.a(j56Var2);
                z3aVar3.a(this);
                vxVar.d = z3aVar3;
                vxVar.b = null;
            } else {
                vxVar.b = this;
            }
            z3a z3aVar4 = (z3a) vxVar.e;
            if (z3aVar4 != null) {
                z = !z3aVar4.l(this);
            } else if (((j56) vxVar.c) != this) {
                z = true;
            } else {
                vxVar.c = null;
            }
            if (z) {
                this.q++;
            }
        }
        if (((fs) my1Var).a.isHardwareAccelerated()) {
            l56Var2.k(my1Var);
        } else {
            oy1 oy1Var = this.o;
            if (oy1Var == null) {
                oy1Var = new oy1();
                this.o = oy1Var;
            }
            ai2 ai2Var = oy1Var.t;
            w04 w04Var = this.b;
            eh7 eh7Var = this.c;
            long jP = d26.P(this.u);
            w04 w04VarB = ai2Var.b();
            eh7 eh7VarJ = ai2Var.J();
            my1 my1VarH = ai2Var.H();
            long jO = ai2Var.O();
            j56 j56Var3 = (j56) ai2Var.u;
            ai2Var.h0(w04Var);
            ai2Var.i0(eh7Var);
            ai2Var.g0(my1Var);
            ai2Var.j0(jP);
            ai2Var.u = this;
            my1Var.j();
            try {
                d(oy1Var);
                my1Var.q();
                ai2Var.h0(w04VarB);
                ai2Var.i0(eh7VarJ);
                ai2Var.g0(my1VarH);
                ai2Var.j0(jO);
                ai2Var.u = j56Var3;
            } catch (Throwable th) {
                my1Var.q();
                ai2Var.h0(w04VarB);
                ai2Var.i0(eh7VarJ);
                ai2Var.g0(my1VarH);
                ai2Var.j0(jO);
                ai2Var.u = j56Var3;
                throw th;
            }
        }
        if (z3) {
            my1Var.q();
        }
        if (z2) {
            my1Var.l();
        }
        if (!zIsHardwareAccelerated) {
            canvasC.restore();
        }
        this.h = j;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    public final void d(ph4 ph4Var) {
        vx vxVar = this.r;
        vxVar.c = (j56) vxVar.b;
        z3a z3aVar = (z3a) vxVar.d;
        if (z3aVar != null && z3aVar.h()) {
            z3a z3aVar2 = (z3a) vxVar.e;
            if (z3aVar2 == null) {
                z3a z3aVar3 = eod.a;
                z3aVar2 = new z3a();
                vxVar.e = z3aVar2;
            }
            z3aVar2.j(z3aVar);
            z3aVar.b();
        }
        vxVar.a = true;
        this.d.j(ph4Var);
        vxVar.a = false;
        j56 j56Var = (j56) vxVar.c;
        if (j56Var != null) {
            j56Var.q--;
            j56Var.b();
        }
        z3a z3aVar4 = (z3a) vxVar.e;
        if (z3aVar4 == null || !z3aVar4.h()) {
            return;
        }
        Object[] objArr = z3aVar4.b;
        long[] jArr = z3aVar4.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            j56 j56Var2 = (j56) objArr[(i << 3) + i3];
                            j56Var2.q--;
                            j56Var2.b();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        z3aVar4.b();
    }

    public final uua e() {
        uua suaVar;
        uua uuaVar = this.k;
        ew ewVar = this.l;
        if (uuaVar != null) {
            return uuaVar;
        }
        if (ewVar != null) {
            rua ruaVar = new rua(ewVar);
            this.k = ruaVar;
            return ruaVar;
        }
        long jP = d26.P(this.u);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            jP = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jP >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jP & 4294967295L)) + fIntBitsToFloat2;
        float f = this.j;
        if (f > 0.0f) {
            suaVar = new tua(ayc.j(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)));
        } else {
            suaVar = new sua(new b1d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.k = suaVar;
        return suaVar;
    }

    public final void f(w04 w04Var, eh7 eh7Var, long j, gt5 gt5Var) {
        boolean zB = a57.b(this.u, j);
        l56 l56Var = this.a;
        if (!zB) {
            this.u = j;
            long j2 = this.t;
            l56Var.p((int) (j2 >> 32), (int) (j2 & 4294967295L), j);
            if (this.i == 9205357640488583168L) {
                this.g = true;
                a();
            }
        }
        this.b = w04Var;
        this.c = eh7Var;
        this.d = gt5Var;
        l56Var.o(w04Var, eh7Var, this, this.e);
    }

    public final void g(float f) {
        l56 l56Var = this.a;
        if (l56Var.a() == f) {
            return;
        }
        l56Var.v(f);
    }

    public final void h(int i) {
        l56 l56Var = this.a;
        if (l56Var.P() == i) {
            return;
        }
        l56Var.i(i);
    }

    public final void i(boolean z) {
        if (this.A != z) {
            this.A = z;
            this.g = true;
            a();
        }
    }

    public final void j(int i) {
        l56 l56Var = this.a;
        if (l56Var.l() == i) {
            return;
        }
        l56Var.H(i);
    }

    public final void k(long j) {
        if (rma.c(this.z, j)) {
            return;
        }
        this.z = j;
        this.a.t(j);
    }

    public final void l(k5d k5dVar) {
        l56 l56Var = this.a;
        if (e77.i(l56Var.d(), k5dVar)) {
            return;
        }
        l56Var.h(k5dVar);
    }

    public final void m(long j, long j2, float f) {
        long jI = rma.i(j, (((long) Float.floatToRawIntBits(this.v)) << 32) | (((long) Float.floatToRawIntBits(this.w)) & 4294967295L));
        if (rma.c(this.h, jI) && ysf.a(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = jI;
        this.i = j2;
        this.j = f;
        a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(la3 la3Var) {
        i56 i56Var;
        if (la3Var instanceof i56) {
            i56Var = (i56) la3Var;
            int i = i56Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                i56Var.x = i - Integer.MIN_VALUE;
            } else {
                i56Var = new i56(this, la3Var);
            }
        } else {
            i56Var = new i56(this, la3Var);
        }
        Object objD = i56Var.v;
        int i2 = i56Var.x;
        if (i2 == 0) {
            d26.N(objD);
            i56Var.x = 1;
            objD = C.d(this, i56Var);
            jc3 jc3Var = jc3.q;
            if (objD == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objD);
        }
        return new hv((Bitmap) objD);
    }
}
