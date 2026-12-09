package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ya implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ya(float f, Object obj, byte b) {
        this.q = b;
        this.t = f;
        this.u = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        boolean zA;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.u;
        float f = this.t;
        switch (b) {
            case 0:
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                oy1 oy1Var = ei7Var.q;
                ei7Var.a();
                float fFloatValue = ((Number) ((et5) obj2).b()).floatValue();
                if (fFloatValue > 0.0f && fFloatValue < 1.0f) {
                    float fY0 = ei7Var.y0(f);
                    float fD = lra.D(fFloatValue, 1.8f, -0.9f, fY0);
                    float f2 = fY0 * 0.32f;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (oy1Var.i() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)) / 2.0f)) & 4294967295L);
                    long j = fb.e;
                    float f3 = (fD - f2) * 0.707f;
                    float f4 = (fD + f2) * 0.707f;
                    ph4.U0(ei7Var, new fv7(bn1.O(new wl2(j), new wl2(fb.f), new wl2(j)), null, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L)), rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L))), 0L, 0L, 0.0f, null, 9, 62);
                }
                return woiVar;
            case 1:
                xcd xcdVar = (xcd) obj;
                float fH = ((xqe) obj2).e.j.h();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (xcdVar.I & 4294967295L));
                if (!Float.isNaN(fH) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
                    xcdVar.o(rpe.F(xcdVar, f));
                    xcdVar.p(rpe.G(xcdVar, f));
                    xcdVar.v(v7h.I(0.5f, (fH + fIntBitsToFloat) / fIntBitsToFloat));
                }
                return woiVar;
            case 2:
                j1d j1dVar = (j1d) obj2;
                zg4 zg4Var = (zg4) obj;
                boolean zI = e77.i(zg4Var.g0(), "waiting");
                boolean z = false;
                if (zg4Var.q0() == null) {
                    zA = false;
                } else {
                    dsa dsaVarQ0 = zg4Var.q0();
                    dsaVarQ0.getClass();
                    zA = hh4.a(dsaVarQ0, f);
                }
                if (j1dVar.q || (zI && zA)) {
                    z = true;
                }
                j1dVar.q = z;
                return Boolean.valueOf(!z);
            case 3:
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                xcdVar2.c(zsk.t(1.0f - (((b4b) obj2).h() / f), 0.0f, 1.0f));
                return woiVar;
            case 4:
                yj2 yj2Var = (yj2) obj2;
                xcd xcdVar3 = (xcd) obj;
                xcdVar3.getClass();
                xcdVar3.c(f);
                xcdVar3.o(tl8.w(1.0f, 0.88f, yj2Var.c()));
                xcdVar3.p(tl8.w(1.0f, 0.88f, yj2Var.c()));
                xcdVar3.D(yj2Var.b.h());
                xcdVar3.v(yfi.a(0.0f, xcdVar3.E));
                return woiVar;
            default:
                xcd xcdVar4 = (xcd) obj;
                xcdVar4.getClass();
                xcdVar4.o(f);
                xcdVar4.p(f);
                xcdVar4.v(v7h.I(((ab9) obj2).getLayoutDirection() != eh7.t ? 0.0f : 1.0f, 0.0f));
                return woiVar;
        }
    }

    public /* synthetic */ ya(Object obj, float f, byte b) {
        this.q = b;
        this.u = obj;
        this.t = f;
    }
}
