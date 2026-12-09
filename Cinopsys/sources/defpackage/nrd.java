package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class nrd {
    public yqd a;
    public vu b;
    public bg5 c;
    public dsa d;
    public boolean e;
    public s8a f;
    public final xqd g;
    public final uqd h;
    public boolean i;
    public byte j = 1;
    public hqd k = bv3.b;
    public final krd l = new krd(this);
    public final iqd m = new iqd((Object) this, (byte) 1);

    public nrd(yqd yqdVar, vu vuVar, bg5 bg5Var, dsa dsaVar, boolean z, s8a s8aVar, xqd xqdVar, uqd uqdVar) {
        this.a = yqdVar;
        this.b = vuVar;
        this.c = bg5Var;
        this.d = dsaVar;
        this.e = z;
        this.f = s8aVar;
        this.g = xqdVar;
        this.h = uqdVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, la3 la3Var) throws Throwable {
        ird irdVar;
        nrd nrdVar;
        Throwable th;
        n1d n1dVar;
        if (la3Var instanceof ird) {
            irdVar = (ird) la3Var;
            int i = irdVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                irdVar.y = i - Integer.MIN_VALUE;
            } else {
                irdVar = new ird(this, la3Var);
            }
        } else {
            irdVar = new ird(this, la3Var);
        }
        Object obj = irdVar.w;
        int i2 = irdVar.y;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n1dVar = irdVar.v;
            try {
                d26.N(obj);
                nrdVar = this;
                nrdVar.i = false;
                return qxi.a(n1dVar.q);
            } catch (Throwable th2) {
                th = th2;
                nrdVar = this;
                nrdVar.i = false;
                throw th;
            }
        }
        d26.N(obj);
        n1d n1dVar2 = new n1d();
        n1dVar2.q = j;
        this.i = true;
        try {
            k4a k4aVar = k4a.q;
            nrdVar = this;
            try {
                jrd jrdVar = new jrd(nrdVar, n1dVar2, j, null);
                irdVar.v = n1dVar2;
                irdVar.y = 1;
                Object objG = nrdVar.g(k4aVar, jrdVar, irdVar);
                jc3 jc3Var = jc3.q;
                if (objG == jc3Var) {
                    return jc3Var;
                }
                n1dVar = n1dVar2;
                nrdVar.i = false;
                return qxi.a(n1dVar.q);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                nrdVar.i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            nrdVar = this;
        }
    }

    public final boolean b() {
        vu vuVar;
        return this.a.d() || this.a.c() || ((vuVar = this.b) != null && vuVar.e());
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, boolean z, la3 la3Var) {
        lrd lrdVar;
        long jB;
        mrd mrdVar;
        vu vuVar;
        jc3 jc3Var;
        qxi qxiVarA;
        if (la3Var instanceof lrd) {
            lrdVar = (lrd) la3Var;
            int i = lrdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lrdVar.x = i - Integer.MIN_VALUE;
            } else {
                lrdVar = new lrd(this, la3Var);
            }
        } else {
            lrdVar = new lrd(this, la3Var);
        }
        Object obj = lrdVar.v;
        int i2 = lrdVar.x;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        if (z) {
            bg5 bg5Var = this.c;
            n3 n3Var = p3.a;
            if (!(bg5Var instanceof vw3)) {
                if (this.d == dsa.t) {
                    jB = qxi.b(j, 0.0f, 0.0f, 1);
                } else {
                    jB = qxi.b(j, 0.0f, 0.0f, 2);
                }
                mrdVar = new mrd(this, null);
                vuVar = this.b;
                jc3Var = jc3.q;
                if (vuVar == null && b()) {
                    lrdVar.x = 1;
                    if (vuVar.b(jB, mrdVar, lrdVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    qxiVarA = qxi.a(jB);
                    lrdVar.x = 2;
                    if (mrdVar.p(qxiVarA, lrdVar) == jc3Var) {
                        return jc3Var;
                    }
                }
            }
        } else {
            if (this.d == dsa.t) {
                jB = qxi.b(j, 0.0f, 0.0f, 1);
            } else {
                jB = qxi.b(j, 0.0f, 0.0f, 2);
            }
            mrdVar = new mrd(this, null);
            vuVar = this.b;
            jc3Var = jc3.q;
            if (vuVar == null) {
            }
            qxiVarA = qxi.a(jB);
            lrdVar.x = 2;
            if (mrdVar.p(qxiVarA, lrdVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    public final long d(hqd hqdVar, long j, int i) {
        w8a w8aVar = this.f.a;
        w8a w8aVarU1 = w8aVar != null ? w8aVar.u1() : null;
        long jC0 = w8aVarU1 != null ? w8aVarU1.c0(i, j) : 0L;
        long jH = rma.h(j, jC0);
        long jF = f(i(hqdVar.a(h(f(rma.a(0.0f, this.d == dsa.t ? 1 : 2, jH))))));
        xqd xqdVar = this.g;
        if (xqdVar.F) {
            gt gtVar = (gt) rn3.T(xqdVar);
            if (Build.VERSION.SDK_INT < 36 || ms.a() < 3600001) {
                h50.b(gtVar.getViewTreeObserver());
            } else {
                x50.a(gtVar.getViewTreeObserver());
            }
        }
        long jH2 = rma.h(jH, jF);
        w8a w8aVar2 = this.f.a;
        w8a w8aVarU2 = w8aVar2 != null ? w8aVar2.u1() : null;
        return rma.i(rma.i(jC0, jF), w8aVarU2 != null ? w8aVarU2.K0(i, jF, jH2) : 0L);
    }

    public final float e(float f) {
        return this.e ? f * (-1.0f) : f;
    }

    public final long f(long j) {
        return this.e ? rma.j(-1.0f, j) : j;
    }

    public final Object g(k4a k4aVar, ut5 ut5Var, la3 la3Var) {
        Object objB = this.a.b(k4aVar, new oza((byte) 24, (ja3) null, (Object) this, (Object) ut5Var), la3Var);
        return objB == jc3.q ? objB : woi.a;
    }

    public final float h(long j) {
        return Float.intBitsToFloat((int) (this.d == dsa.t ? j >> 32 : j & 4294967295L));
    }

    public final long i(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        return this.d == dsa.t ? ((long) Float.floatToRawIntBits(f)) << 32 : ((long) Float.floatToRawIntBits(f)) & 4294967295L;
    }
}
