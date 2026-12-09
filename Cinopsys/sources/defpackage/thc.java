package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class thc extends sz3 implements p8a {
    public boolean I;
    public et5 J;
    public boolean K;
    public whc L;
    public float M;
    public final w8a N;
    public final b4b O;
    public final b4b P;

    public thc(boolean z, et5 et5Var, boolean z2, whc whcVar, float f) {
        this.I = z;
        this.J = et5Var;
        this.K = z2;
        this.L = whcVar;
        this.M = f;
        za7 za7Var = x8a.a;
        this.N = new w8a(this, null);
        this.O = new b4b(0.0f);
        this.P = new b4b(0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A1(float f, la3 la3Var) {
        shc shcVar;
        if (la3Var instanceof shc) {
            shcVar = (shc) la3Var;
            int i = shcVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                shcVar.y = i - Integer.MIN_VALUE;
            } else {
                shcVar = new shc(this, la3Var);
            }
        } else {
            shcVar = new shc(this, la3Var);
        }
        Object obj = shcVar.w;
        int i2 = shcVar.y;
        if (i2 == 0) {
            d26.N(obj);
            if (this.I) {
                return new Float(0.0f);
            }
            b4b b4bVar = this.P;
            if (b4bVar.h() * 0.5f > z1()) {
                this.J.b();
            }
            if (b4bVar.h() == 0.0f || f < 0.0f) {
                f = 0.0f;
            }
            shcVar.v = f;
            shcVar.y = 1;
            Object objW1 = w1(shcVar);
            Object obj2 = jc3.q;
            if (objW1 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f = shcVar.v;
            d26.N(obj);
        }
        B1(0.0f);
        return new Float(f);
    }

    public final void B1(float f) {
        this.P.i(f);
    }

    public final void C1(float f) {
        this.O.i(f);
    }

    @Override // defpackage.p8a
    public final long K0(int i, long j, long j2) {
        if (this.L.a.e() || !this.K || i != 1) {
            return 0L;
        }
        long jY1 = y1(j2);
        i53.A(h1(), null, null, new l26(this, null, (byte) 16), 3);
        return jY1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.p8a
    public final Object P0(long j, ja3 ja3Var) {
        rhc rhcVar;
        if (ja3Var instanceof rhc) {
            rhcVar = (rhc) ja3Var;
            int i = rhcVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rhcVar.x = i - Integer.MIN_VALUE;
            } else {
                rhcVar = new rhc(this, (la3) ja3Var);
            }
        } else {
            rhcVar = new rhc(this, (la3) ja3Var);
        }
        Object objA1 = rhcVar.v;
        int i2 = rhcVar.x;
        if (i2 == 0) {
            d26.N(objA1);
            float fE = qxi.e(j);
            rhcVar.x = 1;
            objA1 = A1(fE, rhcVar);
            Object obj = jc3.q;
            if (objA1 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA1);
        }
        return qxi.a(qsh.a(0.0f, ((Number) objA1).floatValue()));
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        if (this.L.a.e() || !this.K || i != 1 || Float.intBitsToFloat((int) (4294967295L & j)) >= 0.0f) {
            return 0L;
        }
        return y1(j);
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.rr9
    public final void l1() {
        t1(this.N);
        i53.A(h1(), null, null, new x40(this, null, (byte) 13), 3);
        C1(this.I ? z1() : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, woi] */
    public final Object w1(la3 la3Var) {
        phc phcVar;
        if (la3Var instanceof phc) {
            phcVar = (phc) la3Var;
            int i = phcVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                phcVar.x = i - Integer.MIN_VALUE;
            } else {
                phcVar = new phc(this, la3Var);
            }
        } else {
            phcVar = new phc(this, la3Var);
        }
        Object obj = phcVar.v;
        int i2 = phcVar.x;
        try {
            if (i2 == 0) {
                d26.N(obj);
                whc whcVar = this.L;
                phcVar.x = 1;
                Object objA = whcVar.a(phcVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            B1(0.0f);
            C1(0.0f);
            this = woi.a;
            return this;
        } catch (Throwable th) {
            this.B1(0.0f);
            this.C1(0.0f);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x1(la3 la3Var) {
        qhc qhcVar;
        if (la3Var instanceof qhc) {
            qhcVar = (qhc) la3Var;
            int i = qhcVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qhcVar.x = i - Integer.MIN_VALUE;
            } else {
                qhcVar = new qhc(this, la3Var);
            }
        } else {
            qhcVar = new qhc(this, la3Var);
        }
        Object obj = qhcVar.v;
        int i2 = qhcVar.x;
        try {
            if (i2 == 0) {
                d26.N(obj);
                whc whcVar = this.L;
                qhcVar.x = 1;
                Object objB = whcVar.b(qhcVar);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            if (this.F) {
                B1(z1());
                C1(z1());
            }
            return woi.a;
        } catch (Throwable th) {
            if (this.F) {
                B1(z1());
                C1(z1());
            }
            throw th;
        }
    }

    public final long y1(long j) {
        float fZ1;
        float f = 0.0f;
        if (!this.I) {
            b4b b4bVar = this.P;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L)) + b4bVar.h();
            if (fIntBitsToFloat < 0.0f) {
                fIntBitsToFloat = 0.0f;
            }
            float fH = fIntBitsToFloat - b4bVar.h();
            B1(fIntBitsToFloat);
            if (b4bVar.h() * 0.5f <= z1()) {
                fZ1 = b4bVar.h() * 0.5f;
            } else {
                float fT = zsk.t(Math.abs((b4bVar.h() * 0.5f) / z1()) - 1.0f, 0.0f, 2.0f);
                fZ1 = z1() + (z1() * (fT - (((float) Math.pow(fT, 2.0d)) / 4.0f)));
            }
            C1(fZ1);
            f = fH;
        }
        return ((long) Float.floatToRawIntBits(f)) & 4294967295L;
    }

    public final int z1() {
        return rn3.S(this).R.N0(this.M);
    }
}
