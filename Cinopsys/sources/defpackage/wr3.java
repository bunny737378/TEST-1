package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wr3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ k3b t;

    public /* synthetic */ wr3(k3b k3bVar, byte b) {
        this.q = b;
        this.t = k3bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        k3b k3bVar = this.t;
        switch (b) {
            case 0:
                j8e.j((l8e) obj, (String) k3bVar.q);
                return woiVar;
            case 1:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                ph4.U0(ph4Var, new fv7(bn1.O(k3bVar.q, k3bVar.t), null, 0L, 2139095040L), 0L, 0L, 0.0f, null, 0, 126);
                ph4.X0(ph4Var, wl2.c(0.85f, -4294967296L), fIntBitsToFloat * 0.18f, (((long) Float.floatToRawIntBits(fIntBitsToFloat * 0.7f)) << 32) | (((long) Float.floatToRawIntBits(0.28f * fIntBitsToFloat2)) & 4294967295L), 0.0f, null, 0, 120);
                float f = 0.05f * fIntBitsToFloat2;
                float f2 = f / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                float f3 = fIntBitsToFloat * 0.1f;
                ph4.H(ph4Var, -4294967296L, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(0.72f * fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.8f * fIntBitsToFloat)) << 32), jFloatToRawIntBits, null, 0.0f, 240);
                ph4.H(ph4Var, wl2.c(0.7f, -4294967296L), (((long) Float.floatToRawIntBits(fIntBitsToFloat2 * 0.81f)) & 4294967295L) | (((long) Float.floatToRawIntBits(f3)) << 32), (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat * 0.5f)) << 32), jFloatToRawIntBits, null, 0.0f, 240);
                return woiVar;
            default:
                return awa.l(false, null, k3bVar, (ym9) obj);
        }
    }
}
