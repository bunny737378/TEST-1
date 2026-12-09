package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pf2 implements gt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ long u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ pf2(int i, mx6 mx6Var, yz yzVar, mzf mzfVar, long j) {
        this.t = i;
        this.v = mx6Var;
        this.w = yzVar;
        this.x = mzfVar;
        this.u = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.x;
        Object obj3 = this.w;
        Object obj4 = this.v;
        int i = this.t;
        switch (b) {
            case 0:
                xqe xqeVar = (xqe) obj4;
                et5 et5Var = (et5) obj3;
                et5 et5Var2 = (et5) obj2;
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                try {
                    float f = xqeVar.e.f();
                    int iIntValue = i - ((Number) et5Var.b()).intValue();
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    float f2 = iIntValue - f;
                    if (((Number) et5Var2.b()).floatValue() >= 1.0f && ((Number) et5Var.b()).intValue() > 0 && f2 >= 1.0f) {
                        ph4.H0(ph4Var, this.u, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)))) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 0.0f, null, 0, 120);
                    }
                } catch (IllegalStateException unused) {
                }
                break;
            default:
                mx6 mx6Var = (mx6) obj4;
                yz yzVar = (yz) obj3;
                mzf mzfVar = (mzf) obj2;
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                if (i >= 0 && i < mx6Var.size()) {
                    Object objD = yzVar.d();
                    if (e77.i((b1d) objD, b1d.e)) {
                        objD = null;
                    }
                    b1d b1dVar = (b1d) objD;
                    if (b1dVar != null || (b1dVar = (b1d) mzfVar.get(Integer.valueOf(i))) != null) {
                        float fY0 = ph4Var2.y0(2.0f);
                        float fMin = Math.min(ph4Var2.y0(6.0f) + b1dVar.d, Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)) - fY0);
                        float f3 = b1dVar.a;
                        ph4.H0(ph4Var2, this.u, (((long) Float.floatToRawIntBits(fMin)) & 4294967295L) | (((long) Float.floatToRawIntBits(f3)) << 32), (((long) Float.floatToRawIntBits(b1dVar.c - f3)) << 32) | (((long) Float.floatToRawIntBits(fY0)) & 4294967295L), 0.0f, null, 0, 120);
                    }
                }
                break;
        }
        return woiVar;
        return woiVar;
    }

    public /* synthetic */ pf2(xqe xqeVar, int i, et5 et5Var, et5 et5Var2, long j) {
        this.v = xqeVar;
        this.t = i;
        this.w = et5Var;
        this.x = et5Var2;
        this.u = j;
    }
}
