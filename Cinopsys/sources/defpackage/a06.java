package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a06 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yz t;
    public final /* synthetic */ long u;

    public /* synthetic */ a06(yz yzVar, long j, byte b) {
        this.q = b;
        this.t = yzVar;
        this.u = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        long j = this.u;
        yz yzVar = this.t;
        switch (b) {
            case 0:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float fFloatValue = ((Number) yzVar.d()).floatValue();
                if (fFloatValue > 0.0f && fFloatValue < 1.0f) {
                    ph4.X0(ph4Var, wl2.c((1.0f - fFloatValue) * 0.35f, j), lra.D(fFloatValue, 0.6f, 1.0f, ysf.b(ph4Var.i()) / 2.0f), 0L, 0.0f, new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0, 108);
                }
                break;
            default:
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                oy1 oy1Var = ei7Var.q;
                ei7Var.a();
                float fFloatValue2 = ((Number) yzVar.d()).floatValue() / 0.33333334f;
                if (fFloatValue2 > 0.0f && fFloatValue2 < 1.0f) {
                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (oy1Var.i() >> 32)) * 3.0f * fFloatValue2) + (-Float.intBitsToFloat((int) (oy1Var.i() >> 32)));
                    List listO = bn1.O(new wl2(0L), new wl2(wl2.c(0.4f, j)), new wl2(0L));
                    long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(fIntBitsToFloat - (Float.intBitsToFloat((int) (oy1Var.i() >> 32)) * 0.35f))) << 32;
                    float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (oy1Var.i() >> 32)) * 0.35f) + fIntBitsToFloat;
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L));
                    ph4.U0(ei7Var, new fv7(listO, null, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L)), 0L, 0L, 0.0f, null, 0, 126);
                }
                break;
        }
        return woiVar;
    }
}
