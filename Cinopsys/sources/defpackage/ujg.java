package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ujg implements w04, ja3 {
    public final /* synthetic */ vjg q;
    public final fy1 t;
    public fy1 u;
    public cmb v = cmb.t;
    public final /* synthetic */ vjg w;

    public ujg(vjg vjgVar, fy1 fy1Var) {
        this.w = vjgVar;
        this.q = vjgVar;
        this.t = fy1Var;
    }

    @Override // defpackage.w04
    public final float N(long j) {
        return this.q.N(j);
    }

    @Override // defpackage.w04
    public final int N0(float f) {
        return this.q.N0(f);
    }

    @Override // defpackage.w04
    public final long T0(long j) {
        return this.q.T0(j);
    }

    @Override // defpackage.w04
    public final float W0(long j) {
        return this.q.W0(j);
    }

    @Override // defpackage.w04
    public final long Z(int i) {
        return this.q.Z(i);
    }

    @Override // defpackage.w04
    public final float b() {
        return this.q.b();
    }

    @Override // defpackage.w04
    public final long b0(float f) {
        return this.q.b0(f);
    }

    public final Object d(cmb cmbVar, ja3 ja3Var) {
        fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
        fy1Var.w();
        this.v = cmbVar;
        this.u = fy1Var;
        return fy1Var.t();
    }

    @Override // defpackage.ja3
    public final void f(Object obj) {
        vjg vjgVar = this.w;
        synchronized (vjgVar.N) {
            vjgVar.M.l(this);
        }
        this.t.f(obj);
    }

    public final long g() {
        vjg vjgVar = this.w;
        long jT0 = vjgVar.T0(rn3.S(vjgVar).T.e());
        long j = vjgVar.Q;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jT0 >> 32)) - ((int) (j >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jT0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    @Override // defpackage.w04
    public final float h0(int i) {
        return this.q.h0(i);
    }

    public final fzi k() {
        return rn3.S(this.w).T;
    }

    @Override // defpackage.w04
    public final float k0(float f) {
        return this.q.k0(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(long j, ut5 ut5Var, bd1 bd1Var) throws Throwable {
        sjg sjgVar;
        Throwable th;
        p4g p4gVar;
        fy1 fy1Var;
        if (bd1Var instanceof sjg) {
            sjgVar = (sjg) bd1Var;
            int i = sjgVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                sjgVar.y = i - Integer.MIN_VALUE;
            } else {
                sjgVar = new sjg(this, bd1Var);
            }
        } else {
            sjgVar = new sjg(this, bd1Var);
        }
        Object objP = sjgVar.w;
        int i2 = sjgVar.y;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p4gVar = sjgVar.v;
            try {
                d26.N(objP);
                p4gVar.l(cy1.q);
                return objP;
            } catch (Throwable th2) {
                th = th2;
                p4gVar.l(cy1.q);
                throw th;
            }
        }
        d26.N(objP);
        if (j <= 0 && (fy1Var = this.u) != null) {
            fy1Var.f(new acd(new dmb(j)));
        }
        p4g p4gVarA = i53.A(this.w.h1(), null, null, new y8d(j, this, (ja3) null), 3);
        try {
            sjgVar.v = p4gVarA;
            sjgVar.y = 1;
            objP = ut5Var.p(this, sjgVar);
            Object obj = jc3.q;
            if (objP == obj) {
                return obj;
            }
            p4gVar = p4gVarA;
            p4gVar.l(cy1.q);
            return objP;
        } catch (Throwable th3) {
            th = th3;
            p4gVar = p4gVarA;
            p4gVar.l(cy1.q);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(long j, ut5 ut5Var, bd1 bd1Var) throws Throwable {
        tjg tjgVar;
        if (bd1Var instanceof tjg) {
            tjgVar = (tjg) bd1Var;
            int i = tjgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                tjgVar.x = i - Integer.MIN_VALUE;
            } else {
                tjgVar = new tjg(this, bd1Var);
            }
        } else {
            tjgVar = new tjg(this, bd1Var);
        }
        Object obj = tjgVar.v;
        int i2 = tjgVar.x;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            tjgVar.x = 1;
            Object objM = m(j, ut5Var, tjgVar);
            Object obj2 = jc3.q;
            return objM == obj2 ? obj2 : objM;
        } catch (dmb unused) {
            return null;
        }
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.q.r0();
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        return ip4.q;
    }

    @Override // defpackage.w04
    public final long y(float f) {
        return this.q.y(f);
    }

    @Override // defpackage.w04
    public final float y0(float f) {
        return this.q.b() * f;
    }

    @Override // defpackage.w04
    public final long z(long j) {
        return this.q.z(j);
    }
}
