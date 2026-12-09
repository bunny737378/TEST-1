package defpackage;

import android.os.Build;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tq implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ tq(float f, l1d l1dVar, ir irVar, l1d l1dVar2) {
        this.q = (byte) 0;
        this.t = f;
        this.u = l1dVar;
        this.w = irVar;
        this.v = l1dVar2;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0292  */
    /* JADX WARN: Code duplicated, block: B:91:0x02a5 A[LOOP:0: B:77:0x0254->B:91:0x02a5, LOOP_END] */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        woi woiVar;
        int i;
        xo1 xo1VarJ;
        float fA;
        byte b = this.q;
        float f = this.t;
        woi woiVar2 = woi.a;
        Object obj2 = this.w;
        Object obj3 = this.v;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                l1d l1dVar = (l1d) obj4;
                ir irVar = (ir) obj2;
                l1d l1dVar2 = (l1d) obj3;
                a30 a30Var = (a30) obj;
                f4b f4bVar = a30Var.e;
                if ((((Number) f4bVar.getValue()).floatValue() >= f || l1dVar.q <= f) && (((Number) f4bVar.getValue()).floatValue() <= f || l1dVar.q >= f)) {
                    irVar.a(((Number) f4bVar.getValue()).floatValue(), ((Number) a30Var.b()).floatValue());
                    l1dVar2.q = ((Number) a30Var.b()).floatValue();
                    l1dVar.q = ((Number) f4bVar.getValue()).floatValue();
                } else {
                    float fFloatValue = ((Number) f4bVar.getValue()).floatValue();
                    if (f == 0.0f) {
                        f = 0.0f;
                    } else if (f <= 0.0f ? fFloatValue >= f : fFloatValue <= f) {
                        f = fFloatValue;
                    }
                    irVar.a(f, ((Number) a30Var.b()).floatValue());
                    l1dVar2.q = Float.isNaN(((Number) a30Var.b()).floatValue()) ? 0.0f : ((Number) a30Var.b()).floatValue();
                    l1dVar.q = f;
                    a30Var.a();
                }
                return woiVar2;
            case 1:
                final n5d n5dVar = (n5d) obj4;
                final j56 j56Var = (j56) obj3;
                final p86 p86Var = (p86) obj2;
                c96 c96Var = p86Var.t;
                final ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                sk1 sk1Var = n5dVar.a;
                s96 s96Var = sk1Var.l.h;
                final float f2 = this.t;
                if (s96Var != null) {
                    lk1 lk1Var = n5dVar.b;
                    j56Var.getClass();
                    if (Build.VERSION.SDK_INT >= 33) {
                        n5dVar.l(0);
                        lk1 lk1Var2 = n5dVar.b;
                        lk1Var2.a(j56Var, zt.o(sk1Var, p86Var, f2, 0.0f, 0.0f, null, 0.0f, 0L, null, null, false, s96Var, lk1Var2, 12284));
                        j56Var.g(sk1Var.l.f);
                        qt.t(ph4Var, j56Var);
                        woiVar = woiVar2;
                    } else {
                        if (f2 == 1.0f) {
                            lk1Var.a(j56Var, null);
                            j56Var.g(1.0f);
                            vad vadVar = sk1Var.l;
                            final List list = vadVar.e;
                            final float f3 = vadVar.c;
                            float f4 = vadVar.b;
                            if (Float.isNaN(f4)) {
                                f4 = 0.0f;
                            }
                            vad vadVar2 = sk1Var.l;
                            fv7 fv7Var = vadVar2.g;
                            float f5 = vadVar2.f;
                            long jP = d26.P(j56Var.u);
                            float f6 = 0.0f;
                            boolean z = fv7Var != null || f5 < 1.0f;
                            woiVar = woiVar2;
                            if (z) {
                                my1 my1VarH = ph4Var.E0().H();
                                b1d b1dVarG = qgl.g(0L, jP);
                                xv xvVarC = d26.c();
                                xvVarC.d(f5);
                                my1VarH.t(b1dVarG, xvVarC);
                            }
                            final m1d m1dVar = new m1d();
                            tb1 tb1Var = n5dVar.d;
                            final float f7 = f4;
                            ut5 ut5Var = new ut5() { // from class: o5d
                                @Override // defpackage.ut5
                                public final Object p(Object obj5, Object obj6) {
                                    xo1 xo1Var = (xo1) obj5;
                                    float fFloatValue2 = ((Float) obj6).floatValue();
                                    xo1Var.getClass();
                                    m1d m1dVar2 = m1dVar;
                                    int i2 = m1dVar2.q;
                                    m1dVar2.q = i2 + 1;
                                    n5d n5dVar2 = n5dVar;
                                    lk1 lk1Var3 = n5dVar2.a(i2).a;
                                    x85 x85Var = n5dVar2.a(i2).b;
                                    p86 p86Var2 = p86Var;
                                    j56 j56VarA = x85Var.a(rn3.Q(p86Var2.t), 0L);
                                    j56 j56Var2 = j56Var;
                                    long j = j56Var2.u;
                                    p5d p5dVar = new p5d(j56Var2, (byte) 0);
                                    ph4 ph4Var2 = ph4Var;
                                    ph4Var2.A(j, p5dVar, j56VarA);
                                    lk1Var3.a(j56VarA, zt.o(n5dVar2.a, p86Var2, f2, f7 * fFloatValue2, f3, list, fFloatValue2, 0L, xo1Var, null, false, null, lk1Var3, 15808));
                                    j56VarA.g(1.0f);
                                    qt.t(ph4Var2, j56VarA);
                                    return woi.a;
                                }
                            };
                            float fY0 = ph4Var.E0().b().y0(64.0f);
                            long j = s96Var.b;
                            long j2 = s96Var.c;
                            long jI = ph4Var.i();
                            int i2 = (int) (j & 4294967295L);
                            if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
                                i2 = (int) (jI & 4294967295L);
                            }
                            float fIntBitsToFloat = Float.intBitsToFloat(i2);
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI >> 32));
                            if (0.0f <= fIntBitsToFloat2) {
                                fIntBitsToFloat2 = 0.0f;
                            }
                            int i3 = (int) (j2 & 4294967295L);
                            if (Float.intBitsToFloat(i3) == Float.POSITIVE_INFINITY) {
                                i3 = (int) (jI & 4294967295L);
                            }
                            float fIntBitsToFloat3 = Float.intBitsToFloat(i3);
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jI & 4294967295L));
                            float fHypot = (float) Math.hypot(fIntBitsToFloat2 - 0.0f, (fIntBitsToFloat3 > fIntBitsToFloat4 ? fIntBitsToFloat4 : fIntBitsToFloat3) - fIntBitsToFloat);
                            if (Math.abs(fHypot) > Float.MAX_VALUE || fHypot < 0.0f) {
                                ds.i("Gradient length must be finite and nonnegative");
                            } else if (Math.abs(fY0) > Float.MAX_VALUE || fY0 <= 0.0f) {
                                ds.i("Step height must be finite and positive");
                            } else {
                                float fCeil = (float) Math.ceil(fHypot / fY0);
                                if (Math.abs(fCeil) > Float.MAX_VALUE || fCeil > 2.147483646E9d) {
                                    ds.i("Gradient layer count exceeds the supported integer range");
                                } else {
                                    int i4 = (int) fCeil;
                                    if (i4 < 2) {
                                        i4 = 2;
                                    }
                                    u47 u47Var = new u47(0, i4, 1);
                                    int i5 = u47Var.t;
                                    int i6 = u47Var.u;
                                    if ((i6 > 0 && i5 >= 0) || (i6 < 0 && i5 <= 0)) {
                                        int i7 = 0;
                                        while (true) {
                                            int i8 = i6;
                                            float fW = tl8.w(f6, 1.0f, s96Var.a.b(i7 / i4));
                                            if (i4 == tb1Var.c) {
                                                i = i5;
                                                if (!rma.c(j, tb1Var.a) || !rma.c(j2, tb1Var.b)) {
                                                }
                                                xo1VarJ = ((xo1[]) tb1Var.d)[i7];
                                                if (xo1VarJ == null) {
                                                    xo1VarJ = o7g.J(s96Var, i4, i7);
                                                    ((xo1[]) tb1Var.d)[i7] = xo1VarJ;
                                                }
                                                ut5Var.p(xo1VarJ, Float.valueOf(fW));
                                                if (i7 != i) {
                                                    i7 += i8;
                                                    i5 = i;
                                                    i6 = i8;
                                                    f6 = 0.0f;
                                                }
                                            } else {
                                                i = i5;
                                            }
                                            tb1Var.c = i4;
                                            tb1Var.a = j;
                                            tb1Var.b = j2;
                                            tb1Var.d = new xo1[i4 + 1];
                                            xo1VarJ = ((xo1[]) tb1Var.d)[i7];
                                            if (xo1VarJ == null) {
                                                xo1VarJ = o7g.J(s96Var, i4, i7);
                                                ((xo1[]) tb1Var.d)[i7] = xo1VarJ;
                                            }
                                            ut5Var.p(xo1VarJ, Float.valueOf(fW));
                                            if (i7 != i) {
                                                i7 += i8;
                                                i5 = i;
                                                i6 = i8;
                                                f6 = 0.0f;
                                            }
                                        }
                                    }
                                    n5dVar.l(m1dVar.q);
                                    if (fv7Var != null) {
                                        long j3 = c96Var.v0;
                                        if (((((j3 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || rma.c(j3, 0L)) {
                                            ph4.U0(ph4Var, fv7Var, c96Var.v0 ^ (-9223372034707292160L), jP, 0.0f, null, 6, 56);
                                        } else {
                                            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j3 >> 32));
                                            float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j3 & 4294967295L));
                                            ((p26) ph4Var.E0().t).E(fIntBitsToFloat5, fIntBitsToFloat6);
                                            try {
                                                ph4.U0(ph4Var, fv7Var, c96Var.v0 ^ (-9223372034707292160L), jP, 0.0f, null, 6, 56);
                                                ((p26) ph4Var.E0().t).E(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                            } catch (Throwable th) {
                                                ((p26) ph4Var.E0().t).E(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                                throw th;
                                            }
                                        }
                                    }
                                    if (z) {
                                        ph4Var.E0().H().q();
                                    }
                                }
                            }
                            return null;
                        }
                        woiVar = woiVar2;
                        n5dVar.l(0);
                        xo1 xo1VarQ = sk1Var.q();
                        if (xo1VarQ == null) {
                            ds.r("Required value was null.");
                            return null;
                        }
                        lk1Var.a(j56Var, zt.o(sk1Var, p86Var, f2, 0.0f, 0.0f, null, 0.0f, 0L, null, xo1VarQ, true, null, n5dVar.b, 13308));
                        j56Var.g(sk1Var.l.f);
                        qt.t(ph4Var, j56Var);
                    }
                } else {
                    woiVar = woiVar2;
                    n5dVar.l(0);
                    lk1 lk1Var3 = n5dVar.b;
                    lk1Var3.a(j56Var, zt.o(sk1Var, p86Var, f2, 0.0f, 0.0f, null, 0.0f, 0L, null, null, false, null, lk1Var3, 16380));
                    j56Var.g(sk1Var.l.f);
                    qt.t(ph4Var, j56Var);
                }
                return woiVar;
            case 2:
                l1d l1dVar3 = (l1d) obj4;
                hqd hqdVar = (hqd) obj3;
                jyf jyfVar = (jyf) obj2;
                a30 a30Var2 = (a30) obj;
                float fAbs = Math.abs(((Number) a30Var2.e.getValue()).floatValue());
                float fAbs2 = Math.abs(f);
                f4b f4bVar2 = a30Var2.e;
                if (fAbs >= fAbs2) {
                    float fM = bv3.m(((Number) f4bVar2.getValue()).floatValue(), f);
                    bv3.g(a30Var2, hqdVar, jyfVar, fM - l1dVar3.q);
                    a30Var2.a();
                    l1dVar3.q = fM;
                } else {
                    bv3.g(a30Var2, hqdVar, jyfVar, ((Number) f4bVar2.getValue()).floatValue() - l1dVar3.q);
                    l1dVar3.q = ((Number) f4bVar2.getValue()).floatValue();
                }
                return woiVar2;
            default:
                l1d l1dVar4 = (l1d) obj4;
                hqd hqdVar2 = (hqd) obj3;
                gt5 gt5Var = (gt5) obj2;
                a30 a30Var3 = (a30) obj;
                float fM2 = bv3.m(((Number) a30Var3.e.getValue()).floatValue(), f);
                float f8 = fM2 - l1dVar4.q;
                try {
                    fA = hqdVar2.a(f8);
                    break;
                } catch (CancellationException unused) {
                    a30Var3.a();
                    fA = 0.0f;
                }
                gt5Var.j(Float.valueOf(fA));
                if (Math.abs(f8 - fA) > 0.5f || fM2 != ((Number) a30Var3.e.getValue()).floatValue()) {
                    a30Var3.a();
                }
                l1dVar4.q += fA;
                return woiVar2;
        }
    }

    public /* synthetic */ tq(float f, l1d l1dVar, hqd hqdVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = f;
        this.u = l1dVar;
        this.v = hqdVar;
        this.w = gt5Var;
    }

    public /* synthetic */ tq(n5d n5dVar, j56 j56Var, p86 p86Var, float f) {
        this.q = (byte) 1;
        this.u = n5dVar;
        this.v = j56Var;
        this.w = p86Var;
        this.t = f;
    }
}
