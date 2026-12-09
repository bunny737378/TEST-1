package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e20 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ zz u;

    public /* synthetic */ e20(long j, zz zzVar, byte b) {
        this.q = b;
        this.t = j;
        this.u = zzVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        zz zzVar = this.u;
        switch (b) {
            case 0:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float fFloatValue = ((Number) zzVar.getValue()).floatValue() * Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                ph4.H0(ph4Var, this.t, ((long) Float.floatToRawIntBits(ph4Var.getLayoutDirection() == eh7.t ? Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - fFloatValue : 0.0f)) << 32, (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)))) & 4294967295L), 0.0f, null, 0, 120);
                break;
            case 1:
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                float fY0 = ph4Var2.y0(3.0f);
                float fFloatValue2 = ((Number) zzVar.getValue()).floatValue() * 360.0f;
                if (fFloatValue2 > 0.0f) {
                    ph4.V(ph4Var2, this.t, -90.0f, fFloatValue2, 0L, 0L, 0.0f, new gdg(fY0, 0.0f, 1, 0, null, 26), 880);
                }
                break;
            default:
                ph4 ph4Var3 = (ph4) obj;
                ph4Var3.getClass();
                if (((Number) zzVar.getValue()).floatValue() > 0.0f) {
                    v76.G(ph4Var3, f8d.a.a(ph4Var3.i(), ph4Var3.getLayoutDirection(), ph4Var3), this.t, ((Number) zzVar.getValue()).floatValue(), 56);
                }
                break;
        }
        return woiVar;
    }
}
