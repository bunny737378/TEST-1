package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class g73 extends rr9 implements s13, cb9 {
    public dsa G;
    public final nrd H;
    public boolean I;
    public po1 J;
    public final uqd K;
    public boolean M;
    public boolean O;
    public final vgl L = new vgl((byte) 4);
    public long N = -1;

    public g73(dsa dsaVar, nrd nrdVar, boolean z, po1 po1Var, uqd uqdVar) {
        this.G = dsaVar;
        this.H = nrdVar;
        this.I = z;
        this.J = po1Var;
        this.K = uqdVar;
    }

    public static boolean w1(g73 g73Var, b1d b1dVar, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = g73Var.v1();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long jY1 = g73Var.y1(b1dVar, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (jY1 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jY1 & 4294967295L))) <= 0.5f;
    }

    @Override // defpackage.cb9
    public final void d(long j) {
        int iS;
        long j2;
        long jV1 = v1();
        this.N = j;
        int iOrdinal = this.G.ordinal();
        if (iOrdinal == 0) {
            iS = e77.s((int) (j & 4294967295L), (int) (jV1 & 4294967295L));
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return;
            }
            iS = e77.s((int) (j >> 32), (int) (jV1 >> 32));
        }
        if (iS < 0) {
            if (this.I) {
                j2 = 0;
            } else {
                j2 = this.G == dsa.q ? ((long) (((int) (jV1 & 4294967295L)) - ((int) (j & 4294967295L)))) & 4294967295L : ((long) (((int) (jV1 >> 32)) - ((int) (j >> 32)))) << 32;
            }
            long j3 = j2;
            b1d b1dVar = (b1d) this.K.b();
            if (b1dVar == null || this.O || this.M || !w1(this, b1dVar, jV1, 0L, 2) || w1(this, b1dVar, 0L, j3, 1)) {
                return;
            }
            this.M = true;
            x1(j3);
        }
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t1(lo1 lo1Var, la3 la3Var) {
        d73 d73Var;
        if (la3Var instanceof d73) {
            d73Var = (d73) la3Var;
            int i = d73Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                d73Var.x = i - Integer.MIN_VALUE;
            } else {
                d73Var = new d73(this, la3Var);
            }
        } else {
            d73Var = new d73(this, la3Var);
        }
        Object obj = d73Var.v;
        int i2 = d73Var.x;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        b1d b1dVar = (b1d) lo1Var.b();
        if (b1dVar != null && !w1(this, b1dVar, 0L, 0L, 3)) {
            d73Var.x = 1;
            fy1 fy1Var = new fy1(1, ayc.J(d73Var));
            fy1Var.w();
            c73 c73Var = new c73(lo1Var, fy1Var);
            vgl vglVar = this.L;
            h4a h4aVar = (h4a) vglVar.t;
            b1d b1dVar2 = (b1d) lo1Var.b();
            if (b1dVar2 == null) {
                fy1Var.f(woiVar);
            } else {
                fy1Var.y(new zh1(vglVar, c73Var, (byte) 5));
                u47 u47VarB0 = zsk.b0(0, h4aVar.u);
                int i3 = u47VarB0.q;
                int i4 = u47VarB0.t;
                if (i3 > i4) {
                    h4aVar.a(0, c73Var);
                    break;
                }
                while (true) {
                    b1d b1dVar3 = (b1d) ((c73) h4aVar.q[i4]).a.b();
                    if (b1dVar3 != null) {
                        b1d b1dVarI = b1dVar2.i(b1dVar3);
                        if (!b1dVarI.equals(b1dVar2)) {
                            if (!b1dVarI.equals(b1dVar3)) {
                                CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                int i5 = h4aVar.u - 1;
                                if (i5 <= i4) {
                                    while (true) {
                                        ((c73) h4aVar.q[i4]).b.a(cancellationException);
                                        if (i5 == i4) {
                                            break;
                                        }
                                        i5++;
                                    }
                                }
                            }
                        } else {
                            h4aVar.a(i4 + 1, c73Var);
                            break;
                        }
                    }
                    if (i4 == i3) {
                        h4aVar.a(0, c73Var);
                        break;
                    }
                    i4--;
                }
                if (!this.O) {
                    x1(0L);
                }
            }
            Object objT = fy1Var.t();
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    public final float u1(po1 po1Var, long j) {
        float f;
        b1d b1dVar;
        int iCompare;
        long j2 = this.N;
        h4a h4aVar = (h4a) this.L.t;
        int i = h4aVar.u - 1;
        Object[] objArr = h4aVar.q;
        if (i < objArr.length) {
            b1dVar = null;
            while (true) {
                if (i < 0) {
                    f = 0.0f;
                    break;
                }
                b1d b1dVar2 = (b1d) ((c73) objArr[i]).a.b();
                if (b1dVar2 != null) {
                    long jF = b1dVar2.f();
                    long jP = d26.P(v1());
                    f = 0.0f;
                    int iOrdinal = this.G.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jF & 4294967295L)), Float.intBitsToFloat((int) (jP & 4294967295L)));
                    } else {
                        if (iOrdinal != 1) {
                            qp3.c();
                            return 0.0f;
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jF >> 32)), Float.intBitsToFloat((int) (jP >> 32)));
                    }
                    if (iCompare > 0) {
                        if (b1dVar != null) {
                            break;
                        }
                        b1dVar = b1dVar2;
                        break;
                    }
                    b1dVar = b1dVar2;
                }
                i--;
            }
        } else {
            f = 0.0f;
            b1dVar = null;
        }
        if (b1dVar == null) {
            b1d b1dVar3 = this.M ? (b1d) this.K.b() : null;
            if (b1dVar3 == null) {
                return f;
            }
            b1dVar = b1dVar3;
        }
        long jP2 = d26.P(j2);
        int iOrdinal2 = this.G.ordinal();
        if (iOrdinal2 == 0) {
            float f2 = b1dVar.b;
            return po1Var.a(f2 - ((int) (j & 4294967295L)), b1dVar.d - f2, Float.intBitsToFloat((int) (jP2 & 4294967295L)));
        }
        if (iOrdinal2 == 1) {
            float f3 = b1dVar.a;
            return po1Var.a(f3 - ((int) (j >> 32)), b1dVar.c - f3, Float.intBitsToFloat((int) (jP2 >> 32)));
        }
        qp3.c();
        return f;
    }

    public final long v1() {
        long j = this.N;
        if (a57.b(j, -1L)) {
            return 0L;
        }
        return j;
    }

    public final void x1(long j) {
        po1 po1Var = this.J;
        if (po1Var == null) {
            po1Var = (po1) bki.p(this, ro1.a);
        }
        po1 po1Var2 = po1Var;
        if (this.O) {
            m17.c("launchAnimation called when previous animation was running");
        }
        po1 po1Var3 = this.J;
        if (po1Var3 == null) {
            po1Var3 = (po1) bki.p(this, ro1.a);
        }
        po1Var3.getClass();
        po1.a.getClass();
        fri friVar = new fri(oo1.b);
        i53.A(h1(), null, lc3.v, new f73(this, friVar, po1Var2, j, null, (byte) 0), 1);
    }

    public final long y1(b1d b1dVar, long j, long j2) {
        long jP = d26.P(j);
        int iOrdinal = this.G.ordinal();
        if (iOrdinal == 0) {
            po1 po1Var = this.J;
            if (po1Var == null) {
                po1Var = (po1) bki.p(this, ro1.a);
            }
            float f = b1dVar.b;
            return ((long) Float.floatToRawIntBits(po1Var.a(f - ((int) (j2 & 4294967295L)), b1dVar.d - f, Float.intBitsToFloat((int) (jP & 4294967295L))))) & 4294967295L;
        }
        if (iOrdinal != 1) {
            qp3.c();
            return 0L;
        }
        po1 po1Var2 = this.J;
        if (po1Var2 == null) {
            po1Var2 = (po1) bki.p(this, ro1.a);
        }
        float f2 = b1dVar.a;
        return ((long) Float.floatToRawIntBits(po1Var2.a(f2 - ((int) (j2 >> 32)), b1dVar.c - f2, Float.intBitsToFloat((int) (jP >> 32))))) << 32;
    }
}
